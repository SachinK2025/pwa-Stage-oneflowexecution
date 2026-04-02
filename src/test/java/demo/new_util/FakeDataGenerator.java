package demo.new_util;

import net.datafaker.Faker;

public class FakeDataGenerator {

    private static final Faker faker = new Faker();

    public static String generateFormYear() {
        return String.valueOf(faker.number().numberBetween(2015, 2025));
    }

    public static String generateEmployeeSocialSecurityNumber() {
        return faker.idNumber().ssnValid();
    }

    public static String generateEmployerIdentificationNumber() {
        return faker.regexify("\\d{2}-\\d{7}");
    }

    public static String generateEmployerName() {
        return faker.company().name();
    }

    public static String generateEmployerAddress() {
        return faker.address().streetAddress();
    }

    public static String generateEmployerCity() {
        return faker.address().city();
    }

    public static String generateEmployerState() {
        return faker.address().stateAbbr();
    }

    public static String generateEmployerZipCode() {
        return faker.address().zipCode();
    }

    public static String generateEmployeeFirstName() {
        return faker.name().firstName();
    }

    public static String generateEmployeeLastName() {
        return faker.name().lastName();
    }

    public static String generateEmployeeMiddleNameOrInitial() {
        return faker.name().nameWithMiddle().split(" ")[1]; // Extract middle name
    }

    public static String generateEmployeeSuffix() {
        return faker.name().suffix();
    }

    public static String generateEmployeeAddress() {
        return faker.address().streetAddress();
    }

    public static String generateEmployeeCity() {
        return faker.address().city();
    }

    public static String generateEmployeeState() {
        return faker.address().stateAbbr();
    }

    public static String generateEmployeeZipCode() {
        return faker.address().zipCode();
    }

    public static String generateWagesTipsOtherCompensation() {
        return faker.commerce().price(10000.00, 100000.00);
    }

    public static String generateFederalIncomeTaxWithheld() {
        return faker.commerce().price(1000.00, 5000.00);
    }

    public static String generateSocialSecurityWages() {
        return faker.commerce().price(10000.00, 100000.00);
    }

    public static String generateSocialSecurityTaxWithheld() {
        return faker.commerce().price(1000.00, 5000.00);
    }

    public static String generateMedicareWagesAndTips() {
        return faker.commerce().price(10000.00, 100000.00);
    }

    public static String generateMedicareTaxWithheld() {
        return faker.commerce().price(500.00, 2000.00);
    }

    public static String generateSocialSecurityTips() {
        return faker.commerce().price(500.00, 2000.00);
    }

    public static String generateAllocatedTips() {
        return faker.commerce().price(500.00, 2000.00);
    }

    public static String generateState() {
        return faker.address().stateAbbr();
    }

    public static String generateEmployerStateIdNumber() {
        return faker.regexify("\\d{8}");
    }

    public static String generateStateWagesTipsEtc() {
        return faker.commerce().price(10000.00, 100000.00);
    }

    public static String generateStateIncomeTax() {
        return faker.commerce().price(1000.00, 5000.00);
    }

    public static String generateLocalWagesTipsEtc() {
        return faker.commerce().price(5000.00, 20000.00);
    }

    public static String generateLocalIncomeTax() {
        return faker.commerce().price(500.00, 2000.00);
    }

    public static String generateLocalityName() {
        return faker.address().cityName();
    }

    public static String generateState2() {
        return faker.address().stateAbbr();
    }

    public static String generateEmployerStateIdNumber2() {
        return faker.regexify("\\d{8}");
    }

    public static String generateStateWagesTipsEtc2() {
        return faker.commerce().price(10000.00, 100000.00);
    }

    public static String generateStateIncomeTax2() {
        return faker.commerce().price(1000.00, 5000.00);
    }

    public static String generateLocalWagesTipsEtc2() {
        return faker.commerce().price(5000.00, 20000.00);
    }

    public static String generateLocalIncomeTax2() {
        return faker.commerce().price(500.00, 2000.00);
    }

    public static String generateLocalityName2() {
        return faker.address().cityName();
    }
}