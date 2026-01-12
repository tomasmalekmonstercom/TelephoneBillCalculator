package com.phonecompany.billing.TelephoneBillCalculator.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@AllArgsConstructor
@Data
public class RatedCallRecord {
    Double price;
    CallRecord record;
}
