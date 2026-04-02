package demo.new_util;

import net.datafaker.Faker;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

import java.io.BufferedWriter;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;

public class CSVWrite {
    public static void readFile() throws Exception {
        String path = "C:Template.csv";
        Reader reader = Files.newBufferedReader(Paths.get(path));
        // parse the file into csv values
        CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT);

        for (CSVRecord csvRecord : csvParser) {
            // Accessing Values by Column Index
            String firstName = csvRecord.get(0);
            String lastName = csvRecord.get(1);
            String email = csvRecord.get(2);
            String secondaryEmail = csvRecord.get(3);
            String contactType = csvRecord.get(4);
            String jobTitle = csvRecord.get(5);
            String phone = csvRecord.get(6);
            String contactId = csvRecord.get(7);
            System.out.println("Record No - " + csvRecord.getRecordNumber());
            System.out.println("---------------");
            System.out.println("firstName : " + firstName);
            System.out.println("lastName : " + lastName);
            System.out.println("email : " + email);
            System.out.println("secondaryEmail : " + secondaryEmail);
            System.out.println("contactType : " + contactType);
            System.out.println("jobTitle : " + jobTitle);
            System.out.println("phone : " + phone);
            System.out.println("contactId : " + contactId);
            System.out.println("--------------- ");
        }
    }


    public static void contactWriter() throws Exception{
        String CSV_File_Path = "src/test/resources/Template.csv";
        Faker faker = new Faker();

        BufferedWriter writer = Files.newBufferedWriter(Paths.get(CSV_File_Path));
        CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT
                .withHeader("First Name*", "Last Name*", "Email*", "Secondary Email", "Contact Type*", "Job Title", "Phone", "Contact ID"));

        csvPrinter.printRecord(
                faker.lorem().characters(11),
                faker.lorem().characters(13),
                faker.lorem().characters(15)+"@gmail.com",
                faker.lorem().characters(14)+"@gmail.com",
                "Contractor",
                faker.job().title(),
                "Mobile: " + faker.number().randomNumber( 10, true),
                "C00" + faker.number().randomNumber(5, true));
        csvPrinter.flush();
        csvPrinter.close();
    }

}
