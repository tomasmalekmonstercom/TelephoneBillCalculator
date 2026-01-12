package com.phonecompany.billing.TelephoneBillCalculator.service;

import com.phonecompany.billing.TelephoneBillCalculator.model.CallRecord;
import com.phonecompany.billing.TelephoneBillCalculator.model.RatedCallRecord;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface PricingService {

    RatedCallRecord rateCallRecord(CallRecord callRecord);
    BigDecimal aggregateRatedCallRecords(Map<Long, List<RatedCallRecord>> ratedCallRecordsByNumber);
}
