package com.phonecompany.billing.TelephoneBillCalculator.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@AllArgsConstructor
@Data
public class CallRecord {

    long phoneNumber; // I take it 0 prefixes can be ignored, otherwise we would need to deal with Strings and bring some enhanced deduplication logic in
    Date start;
    Date end;
}
