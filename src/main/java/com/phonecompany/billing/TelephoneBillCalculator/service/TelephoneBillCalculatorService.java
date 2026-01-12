package com.phonecompany.billing.TelephoneBillCalculator.service;

import com.phonecompany.billing.TelephoneBillCalculator.model.CallRecord;
import com.phonecompany.billing.TelephoneBillCalculator.model.RatedCallRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TelephoneBillCalculatorService implements TelephoneBillCalculator {

    PhoneLogParser parser;
    PricingService pricingService;

    @Override
    public BigDecimal calculate(String phoneLog) {

        List<CallRecord> callRecords = parser.parseLog(phoneLog);
        Map<Long, List<RatedCallRecord>> ratedCallRecordsByNumber = rateCallRecords(callRecords);
        return pricingService.aggregateRatedCallRecords(ratedCallRecordsByNumber);
    }

    private Map<Long, List<RatedCallRecord>> rateCallRecords(List<CallRecord> callRecords) {

        Map<Long, List<RatedCallRecord>> map = new HashMap<>();
        for (CallRecord callRecord: callRecords) {
            RatedCallRecord ratedCallRecord = pricingService.rateCallRecord(callRecord);
            if (!map.containsKey(callRecord.getPhoneNumber())) {
                map.put(callRecord.getPhoneNumber(), new ArrayList<>());
            }
            map.get(callRecord.getPhoneNumber()).add(ratedCallRecord);
        }
        return map;
    }
}
