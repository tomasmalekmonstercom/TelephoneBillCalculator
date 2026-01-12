package com.phonecompany.billing.TelephoneBillCalculator.service;

import com.phonecompany.billing.TelephoneBillCalculator.model.CallRecord;
import com.phonecompany.billing.TelephoneBillCalculator.model.RatedCallRecord;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@Service
public class PromoPricingService implements PricingService{

    private static final int highPriceInclusiveStart = 8 * 60;
    private static final int highPriceExclusiveEnd = 16 * 60;

    private static final double headHighPrice = 1.;
    private static final double headLowPrice = .5;
    private static final double tailPrice = .2;
    private static final int headMinuteLimit = 5;

    @Override
    public RatedCallRecord rateCallRecord(CallRecord callRecord) {
        // not considering timezones
        long totalSeconds = ChronoUnit.SECONDS.between(callRecord.getStart().toInstant(), callRecord.getEnd().toInstant());
        int totalMinutes = Math.ceilDiv((int)totalSeconds, 60);

        int firstMinute = callRecord.getStart().getHours() * 60 + callRecord.getStart().getMinutes();
        int headMinutes = Math.min(headMinuteLimit, totalMinutes);

        double price = getPrice(totalMinutes, headMinutes, firstMinute);
        return new RatedCallRecord(price, callRecord);
    }

    private static double getPrice(int totalMinutes, int headMinutes, int firstMinute) {
        int tailMinutes = Math.max(totalMinutes - headMinuteLimit, 0);
        double price = tailMinutes * tailPrice + headMinutes * headLowPrice;

        if (firstMinute > highPriceInclusiveStart - headMinuteLimit && firstMinute <= highPriceExclusiveEnd) {
            int highPriceHeadMinutes = Math.min(firstMinute - highPriceInclusiveStart + headMinuteLimit, headMinuteLimit)
                    + Math.min(highPriceExclusiveEnd - firstMinute, headMinuteLimit);
            price += highPriceHeadMinutes * (headHighPrice - headLowPrice);
        }
        return price;
    }

    @Override
    public BigDecimal aggregateRatedCallRecords(Map<Long, List<RatedCallRecord>> ratedCallRecordsByNumber) {

        if (ratedCallRecordsByNumber.isEmpty()) {
            return new BigDecimal("0.0");
        }

        double sum = 0.;
        double promoNumberPrice = 0.;
        long promoNumber = 0;
        int promoNumberCallCount = 0;

        Iterator<Map.Entry<Long, List<RatedCallRecord>>> iterator = ratedCallRecordsByNumber.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Long, List<RatedCallRecord>> pair = iterator.next();
            double sumByNumber = pair.getValue().stream().map(RatedCallRecord::getPrice).mapToDouble(Double::doubleValue).sum();
            sum += sumByNumber;

            int countByNumber = pair.getValue().size();
            if (countByNumber > promoNumberCallCount || (countByNumber == promoNumberCallCount && pair.getKey() > promoNumber)) {
                promoNumberPrice = sumByNumber;
                promoNumber = pair.getKey();
                promoNumberCallCount = countByNumber;
            }
        }

        return new BigDecimal(sum - promoNumberPrice);
    }
}
