package sit707_week5;

import org.junit.Assert;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

public class WeatherControllerTest {

    private static WeatherController wController;
    private static double[] recordedTemperatures;
    private static double expectedMin;
    private static double expectedMax;
    private static double expectedAverage;

    @BeforeClass
    public static void setUpClass() {
        System.out.println("=== Setting up WeatherControllerTest ===");

        // Arrange
        wController = WeatherController.getInstance();

        int nHours = wController.getTotalHours();
        recordedTemperatures = new double[nHours];

        double sum = 0;
        expectedMin = Double.MAX_VALUE;
        expectedMax = Double.MIN_VALUE;

        for (int i = 0; i < nHours; i++) {
            recordedTemperatures[i] = wController.getTemperatureForHour(i + 1);
            sum += recordedTemperatures[i];

            if (recordedTemperatures[i] < expectedMin) {
                expectedMin = recordedTemperatures[i];
            }

            if (recordedTemperatures[i] > expectedMax) {
                expectedMax = recordedTemperatures[i];
            }
        }

        expectedAverage = sum / nHours;
    }

    @AfterClass
    public static void tearDownClass() {
        System.out.println("=== Closing WeatherControllerTest ===");

        if (wController != null) {
            wController.close();
        }
    }

    @Test
    public void testStudentIdentity() {
        String studentId = "225139402";   // replace if needed
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Manshant Singh";   // replace if needed
        Assert.assertNotNull("Student name is null", studentName);
    }

    @Test
    public void testTemperatureMin() {
        System.out.println("+++ testTemperatureMin +++");

        // Act
        double actualMin = wController.getTemperatureMinFromCache();

        // Assert
        Assert.assertEquals(expectedMin, actualMin, 0.0001);
    }

    @Test
    public void testTemperatureMax() {
        System.out.println("+++ testTemperatureMax +++");

        // Act
        double actualMax = wController.getTemperatureMaxFromCache();

        // Assert
        Assert.assertEquals(expectedMax, actualMax, 0.0001);
    }

    @Test
    public void testTemperatureAverage() {
        System.out.println("+++ testTemperatureAverage +++");

        // Act
        double actualAverage = wController.getTemperatureAverageFromCache();

        // Assert
        Assert.assertEquals(expectedAverage, actualAverage, 0.0001);
    }

    @Test
    public void testTemperaturePersist() {
        /*
         * Remove below comments ONLY for 5.3C task.
         */
    }
}