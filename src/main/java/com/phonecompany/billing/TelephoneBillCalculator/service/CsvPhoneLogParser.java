package com.phonecompany.billing.TelephoneBillCalculator.service;

import com.phonecompany.billing.TelephoneBillCalculator.model.CallRecord;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.*;

@Component
public class CsvPhoneLogParser implements PhoneLogParser {

    private final String delimiter = ",";
    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    @Override
    // the decision to parse into a list first is driven by modularity
    public List<CallRecord> parseLog(String phoneLog) {

        List<CallRecord> records = new ArrayList<>();
        try (Scanner scanner = new Scanner(phoneLog)) {
            while (scanner.hasNextLine()) {
                records.add(parseRecord(scanner.nextLine()));
            }
        }
        return records;
    }

    @Override
    public CallRecord parseRecord(String csvLine) {

        try (Scanner rowScanner = new Scanner(csvLine)) {
            rowScanner.useDelimiter(delimiter);
            // this is fragile and only made under assumption the input is always correct
            // i'd rather check the number of elements carefully and throw exceptions
            long number = Long.parseLong(rowScanner.next());
            Date start = new Date(Instant.from(dateTimeFormatter.parse(rowScanner.next())).toEpochMilli());
            Date end = new Date(Instant.from(dateTimeFormatter.parse(rowScanner.next())).toEpochMilli());
            return new CallRecord(number, start, end);
        }
    }
}
