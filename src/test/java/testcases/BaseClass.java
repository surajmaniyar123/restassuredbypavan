package testcases;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.List;

import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import routes.Routes;
import utils.ConfigReader;

import java.time.format.DateTimeFormatter;
import java.time.LocalDate;

public class BaseClass 
{

    ConfigReader configReader;                    // Utility class to read config values

    // For logging requests and responses in RestAssured
    RequestLoggingFilter requestLoggingFilter;    // Logs outgoing requests
    ResponseLoggingFilter responseLoggingFilter;  // Logs incoming responses

    // ==========================
    // Setup Method
    // ==========================
    @BeforeClass
    public void setup() throws FileNotFoundException 
    {
    	RestAssured.useRelaxedHTTPSValidation(); // Disable SSL certificate validation for HTTPS requests
        RestAssured.baseURI = Routes.BASE_URL;   // Set the base URL for all API requests //Next time no need to call base URL as we used RestAssured interface

        configReader = new ConfigReader();       // Initialize config reader 

        // Setup filters for logging requests and responses to a file
        FileOutputStream fos = new FileOutputStream(".\\logs\\test_logging.log"); // File to store logs
        PrintStream log = new PrintStream(fos, true);                               // PrintStream for logging

        requestLoggingFilter = new RequestLoggingFilter(log);                       // Initialize request logger
        responseLoggingFilter = new ResponseLoggingFilter(log);                     // Initialize response logger

        RestAssured.filters(requestLoggingFilter, responseLoggingFilter);          // Attach filters to RestAssured
    }

    // ==========================
    // Helper Methods
    // ==========================

    // Check if a list of integers is sorted in descending order
    boolean isSortedDesceding(List<Integer> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) < list.get(i + 1)) {  // If current element is less than next, not descending
                return false;
            }
        }
        return true; // List is sorted in descending order
    }

    // Check if a list of integers is sorted in ascending order
    boolean isSortedAsceding(List<Integer> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) > list.get(i + 1)) {  // If current element is greater than next, not ascending
                return false;
            }
        }
        return true; // List is sorted in ascending order
    }

    // Formatter to parse dates in "yyyy-MM-dd" format
    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // Validate if all cart dates fall within the specified start and end date range
    public boolean validateCartDatesWithinRange(List<String> cartDates, String startDate, String endDate) {
        LocalDate start = LocalDate.parse(startDate, FORMATTER);  // Parse start date
        LocalDate end = LocalDate.parse(endDate, FORMATTER);      // Parse end date

        for (String dateTime : cartDates)
        {
            LocalDate cartDate = LocalDate.parse(dateTime.substring(0, 10), FORMATTER); // Extract date part only
            if (cartDate.isBefore(start) || cartDate.isAfter(end)) 
            {                     // Check if date is outside range
                return false;  // Immediately return false if any date is out of range
            }
        }
        return true; // All dates are within range
    }
}
