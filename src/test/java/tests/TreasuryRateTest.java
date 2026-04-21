package org.example.tests;

import org.example.models.TreasuryRate;
import org.example.Steps.TreasuryRateSteps;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class TreasuryRateTest {


    private TreasuryRateSteps steps;

    @BeforeClass
    public void setUp() {
        steps = new TreasuryRateSteps();
        steps.getRates().deserializeRates();
    }

    @Test
    public void validateStatusCode() {
        Assert.assertEquals(
                steps.getResponse().statusCode(),
                200,
                "სტატუს კოდი 200 უნდა იყოს!"
        );
    }

    @Test
    public void validateResponseNotEmpty() {
        List<TreasuryRate> rates = steps.getRatesList();
        Assert.assertFalse(
                rates.isEmpty(),
                "rates სია ცარიელი არ უნდა იყოს!"
        );
    }

    @Test
    public void validateUsdGelExists() {
        List<TreasuryRate> rates = steps.getRatesList();

        boolean found = false;
        for (TreasuryRate rate : rates) {
            if ("USD/GEL".equals(rate.getCurrencyPair())) {
                found = true;
                break;
            }
        }

        Assert.assertTrue(found, "USD/GEL უნდა იყოს სიაში!");
    }

    @Test

    public void validateNumericFields() {
        List<TreasuryRate> rates = steps.getRatesList();

        for (TreasuryRate rate : rates) {
            Assert.assertNotNull(
                    rate.getRate(),
                    "rate არ უნდა იყოს null!"
            );
            Assert.assertTrue(
                    rate.getRate() > 0,
                    "rate უნდა იყოს 0-ზე მეტი!"
            );
        }
    }
}