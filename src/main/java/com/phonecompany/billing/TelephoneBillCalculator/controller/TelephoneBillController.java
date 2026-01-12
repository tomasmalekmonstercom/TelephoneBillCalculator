package com.phonecompany.billing.TelephoneBillCalculator.controller;

import com.phonecompany.billing.TelephoneBillCalculator.controller.configuration.ControllerConstants;
import com.phonecompany.billing.TelephoneBillCalculator.service.TelephoneBillCalculator;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

@RestController
@RequestMapping(ControllerConstants.V1_MAPPING_PREFIX + "/bills")
@AllArgsConstructor
@Slf4j
public class TelephoneBillController {

    private final TelephoneBillCalculator service;

    //    @Operation(description = "Posting a phone log for billing")
//    @ApiResponse(responseCode = "200", description = "success", content = @Content(mediaType = MediaType.TEXT_PLAIN_VALUE, schema = @Schema(type = "BigDecimal")))
    @PostMapping(value = "", consumes = MediaType.APPLICATION_JSON_VALUE)
    public BigDecimal calculateBill(//@Parameter(description = "Phone Log Request")
                               @RequestBody String phoneLog) {

        return service.calculate(phoneLog);
    }
}