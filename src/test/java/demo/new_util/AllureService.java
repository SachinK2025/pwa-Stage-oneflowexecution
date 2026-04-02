package demo.new_util;

import org.apache.hc.core5.http.Header;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.entity.mime.MultipartEntityBuilder;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.io.entity.StringEntity;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class AllureService {

    Path resultsDirectory = Paths.get("target","allure-results");

    private final String ALLURE_RESULTS_DIRECTORY = resultsDirectory.toFile().getAbsolutePath();
    private static final String ALLURE_SERVER = "https://allure.ctitechnology.com/api";
    private static final String PROJECT_ID = "pwa";
    private static final String SECURITY_USER = "allure_cti_user";
    private static final String SECURITY_PASS = "tcp-allure-pass7789";
    private static final int BATCH_SIZE = 20;

    private final CloseableHttpClient httpClient;
    private String csrfToken;

    public AllureService() {
        this.httpClient = HttpClients.createDefault();
    }

    public void sendAllureResultsAndGenerateReport() {
        try {
            List<Path> files = Files.list(Path.of(ALLURE_RESULTS_DIRECTORY))
                    .filter(Files::isRegularFile)
                    .toList();

            if (files.isEmpty()) {
                System.out.println("No files to send in " + ALLURE_RESULTS_DIRECTORY);
                return;
            }

            // Authenticate and get CSRF token
            if (!loginAndGetCsrfToken()) {
                System.err.println("Failed to authenticate and retrieve CSRF token.");
                return;
            }

            // Cleanup results
            cleanupResults();

            // Batch and send files
            List<List<Path>> batches = createBatches(files, BATCH_SIZE);
            int batchNumber = 1;
            for (List<Path> batch : batches) {
                System.out.println("Sending batch " + batchNumber + " of " + batches.size());
                sendBatch(batch);
                batchNumber++;
            }

            // Generate the report
            String reportUrl = generateReport();
            if (reportUrl != null) {
                System.out.println("Allure Report URL: " + reportUrl);
            }

        } catch (Exception e) {
            System.err.println("Error while processing Allure results: ");
            e.printStackTrace();
        }
    }

    private boolean loginAndGetCsrfToken() throws Exception {
        HttpPost loginRequest = new HttpPost(ALLURE_SERVER + "/allure-docker-service/login");
        loginRequest.setEntity(new StringEntity(
                String.format("{\"username\":\"%s\",\"password\":\"%s\"}", SECURITY_USER, SECURITY_PASS),
                ContentType.APPLICATION_JSON
        ));

        try (CloseableHttpResponse response = httpClient.execute(loginRequest)) {
            if (response.getCode() == 200) {
                // Get all "Set-Cookie" headers
                Header[] setCookieHeaders = response.getHeaders("Set-Cookie");

                for (Header header : setCookieHeaders) {
                    String cookie = header.getValue();
                    if (cookie.contains("csrf_access_token")) {
                        csrfToken = cookie.split("csrf_access_token=")[1].split(";")[0];
                        System.out.println("CSRF Token: " + csrfToken);
                        return true;
                    }
                }

                System.err.println("CSRF token not found in cookies.");
            } else {
                System.err.println("Login failed with response code: " + response.getCode());
            }
        }

        return false;
    }

    private void sendBatch(List<Path> batch) throws Exception {
        HttpPost sendRequest = new HttpPost(ALLURE_SERVER + "/allure-docker-service/send-results?project_id=" + PROJECT_ID);
        MultipartEntityBuilder entityBuilder = MultipartEntityBuilder.create();

        for (Path file : batch) {
            entityBuilder.addBinaryBody("files[]", file.toFile(), ContentType.APPLICATION_OCTET_STREAM, file.getFileName().toString());
        }

        sendRequest.setEntity(entityBuilder.build());
        sendRequest.setHeader("X-CSRF-TOKEN", csrfToken);

        try (CloseableHttpResponse response = httpClient.execute(sendRequest)) {
            if (response.getCode() == 200) {
                System.out.println("Batch sent successfully.");
            } else {
                System.err.println("Failed to send batch. Response code: " + response.getCode());
            }
        }
    }

    private void cleanupResults() throws IOException {
        HttpGet cleanupRequest = new HttpGet(ALLURE_SERVER + "/allure-docker-service/clean-results?project_id=" + PROJECT_ID);
        cleanupRequest.setHeader("X-CSRF-TOKEN", csrfToken);
        try (CloseableHttpResponse response = httpClient.execute(cleanupRequest)) {
            if (response.getCode() == 200) {
                System.out.println("Successfully cleaned up previous results.");
            } else {
                System.err.println("Failed to clean up results. Status code: " + response.getCode());
            }
        }
    }

    private String generateReport() throws Exception {
        HttpGet generateRequest = new HttpGet(ALLURE_SERVER + "/allure-docker-service/generate-report?project_id=" + PROJECT_ID +
                "&execution_name=execution_from_java_code&execution_from=http://google.com&execution_type=bamboo");
        generateRequest.setHeader("X-CSRF-TOKEN", csrfToken);

        try (CloseableHttpResponse response = httpClient.execute(generateRequest)) {
            if (response.getCode() == 200) {
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(response.getEntity().getContent()))) {
                    String responseBody = reader.lines().reduce("", String::concat);
                    String reportUrl = responseBody.replaceAll(".*\"report_url\":\"([^\"]+)\".*", "$1");
                    return reportUrl.isEmpty() ? null : reportUrl;
                }
            } else {
                System.err.println("Failed to generate report. Response code: " + response.getCode());
            }
        }
        return null;
    }

    private List<List<Path>> createBatches(List<Path> files, int batchSize) {
        List<List<Path>> batches = new ArrayList<>();
        for (int i = 0; i < files.size(); i += batchSize) {
            batches.add(files.subList(i, Math.min(i + batchSize, files.size())));
        }
        return batches;
    }

    public void close() throws IOException {
        httpClient.close();
    }
}
