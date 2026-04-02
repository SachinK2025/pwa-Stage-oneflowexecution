package demo.new_util;

import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.input.SAXBuilder;
import org.jdom2.output.XMLOutputter;

import java.io.*;
import java.util.List;

public class XmlCombiner {
    public XmlCombiner() {
        // Constructor for initializing XmlCombiner class
    }

    public void combineXmlFiles(List<String> fileNames, String outputFileName) {
        try {
            Document combinedDocument = new Document(new Element("combinedRoot")); // Create combined document

            SAXBuilder builder = new SAXBuilder();

            for (String fileName : fileNames) {
                File inputFile = new File(fileName);
                Document document = builder.build(inputFile);
                Element rootElement = document.getRootElement();

                // Detach the root element from its parent before adding it to the combined document
                rootElement.detach();

                // Add the root element to the combined document
                combinedDocument.getRootElement().addContent(rootElement);
            }

            // Output the combined document to the output file
            FileWriter writer = new FileWriter(outputFileName);
            new XMLOutputter().output(combinedDocument, writer);
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void reduceXMLFileSize(String inputFilePath, String outputFilePath) {
        try {
            // Open input and output streams
            BufferedReader reader = new BufferedReader(new FileReader(inputFilePath));
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath));

            String line;
            while ((line = reader.readLine()) != null) {
                // Remove unnecessary whitespace
                line = line.trim();

                // Example: Remove comments (if applicable)
                if (line.startsWith("<!--") && line.endsWith("-->")) {
                    continue; // Skip comments
                }

                // Example: Simplify attribute usage (if applicable)
                line = line.replaceAll("attribute=\"value\"", "attr=\"v\"");

                // Write modified line to output file
                writer.write(line);
                writer.newLine(); // Add newline character
            }

            // Close input and output streams
            reader.close();
            writer.close();

            System.out.println("XML file size reduced successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        XmlCombiner xmlCombiner = new XmlCombiner();
        List<String> xmlFiles = List.of("target/cucumber-reports/Cucumber1.xml", "target/cucumber-reports/Cucumber2.xml", "target/cucumber-reports/Cucumber3.xml", "target/cucumber-reports/Cucumber4.xml", "target/cucumber-reports/Cucumber5.xml", "target/cucumber-reports/Cucumber6.xml", "target/cucumber-reports/Cucumber7.xml", "target/cucumber-reports/Cucumber8.xml");
        String combinedOutputFile = "target/cucumber-reports/combined.xml";
        xmlCombiner.combineXmlFiles(xmlFiles, combinedOutputFile);
    }
}
