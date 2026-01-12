package com.phonecompany.billing.TelephoneBillCalculator.service;

import com.phonecompany.billing.TelephoneBillCalculator.model.CallRecord;
import com.phonecompany.billing.TelephoneBillCalculator.model.RatedCallRecord;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class PromoPricingServiceTest {

    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    private PromoPricingService service;
    @BeforeEach
    void setUp() {
        service = new PromoPricingService();
    }

    @ParameterizedTest
    @CsvSource(textBlock = """
            13-01-2020 18:10:15,13-01-2020 18:12:57,0.6
            """)
    void promoPricingService_rateCallRecord(String from, String to, String expectedPrice) {

        Date start = new Date(Instant.from(dateTimeFormatter.parse(from)).toEpochMilli());
        Date end = new Date(Instant.from(dateTimeFormatter.parse(to)).toEpochMilli());
        CallRecord record = new CallRecord(123, start, end);
        RatedCallRecord ratedCallRecord = service.rateCallRecord(record);

        Assertions.assertEquals(Double.parseDouble(expectedPrice), ratedCallRecord.getPrice());
    }
}
