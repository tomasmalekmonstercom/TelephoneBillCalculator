package com.phonecompany.billing.TelephoneBillCalculator.service;

import com.phonecompany.billing.TelephoneBillCalculator.model.CallRecord;

import java.util.Date;
import java.util.List;

public interface PhoneLogParser {
    List<CallRecord> parseLog(String phoneLog);
    CallRecord parseRecord(String record);
}
