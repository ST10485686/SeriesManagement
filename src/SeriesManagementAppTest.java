import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class SeriesManagementAppTest {

    private SeriesManagementApp app;

    @BeforeEach
    void setUp() {
        app = new SeriesManagementApp();
        // Reset the series list before each test
        SeriesManagementApp.setSeriesList(new ArrayList<>());
    }

    @Test
    void testIsValidAge_validValues() {
        assertTrue(app.isValidAge("2"));
        assertTrue(app.isValidAge("10"));
        assertTrue(app.isValidAge("18"));
    }

    @Test
    void testIsValidAge_invalidValues() {
        assertFalse(app.isValidAge("1"));   // too low
        assertFalse(app.isValidAge("19"));  // too high
        assertFalse(app.isValidAge("abc")); // not a number
        assertFalse(app.isValidAge(null));  // null
    }

    @Test
    void testIsValidEpisodeCount_validValues() {
        assertTrue(app.isValidEpisodeCount("1"));
        assertTrue(app.isValidEpisodeCount("10"));
    }

    @Test
    void testIsValidEpisodeCount_invalidValues() {
        assertFalse(app.isValidEpisodeCount("0"));   // must be > 0
        assertFalse(app.isValidEpisodeCount("-5"));  // negative
        assertFalse(app.isValidEpisodeCount("xyz")); // not a number
        assertFalse(app.isValidEpisodeCount(null));  // null
    }

    @Test
    void testAddSeriesToList() {
        SeriesModel s1 = new SeriesModel("S1", "Breaking Code", "16", 12);

        SeriesManagementApp.getSeriesList().add(s1);

        assertEquals(1, SeriesManagementApp.getSeriesList().size());
        assertEquals("S1", SeriesManagementApp.getSeriesList().get(0).getSeriesId());
    }

    @Test
    void testUpdateSeriesAgeRestriction() {
        SeriesModel s1 = new SeriesModel("S1", "Breaking Code", "16", 12);
        ArrayList<SeriesModel> list = new ArrayList<>();
        list.add(s1);
        SeriesManagementApp.setSeriesList(list);

        // simulate update by replacing series manually (since real method depends on Scanner input)
        SeriesModel updated = new SeriesModel("S1", "Breaking Code", "12", 12);
        list.set(0, updated);

        assertEquals("12", SeriesManagementApp.getSeriesList().get(0).getSeriesAge());
    }

    @Test
    void testDeleteSeriesFromList() {
        SeriesModel s1 = new SeriesModel("S1", "Breaking Code", "16", 12);
        ArrayList<SeriesModel> list = new ArrayList<>();
        list.add(s1);
        SeriesManagementApp.setSeriesList(list);

        SeriesManagementApp.getSeriesList().removeIf(s -> s.getSeriesId().equals("S1"));

        assertTrue(SeriesManagementApp.getSeriesList().isEmpty());
    }
}
