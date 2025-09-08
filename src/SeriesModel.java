public class SeriesModel {
    public String seriesId;
    public String seriesName;
    public String seriesAge;
    public int seriesNumberOfEpisodes;


    // Constructor to initialize all fields
    public SeriesModel(String seriesId, String seriesName, String seriesAge, int seriesNumberOfEpisodes) {
        this.seriesId = seriesId;
        this.seriesName = seriesName;
        this.seriesAge = seriesAge;
        this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }


    // Getters only (no setters)
    public String getSeriesId() {
        return seriesId;
    }

    public String getSeriesName() {
        return seriesName;
    }

    public String getSeriesAge() {
        return seriesAge;
    }

    public int getSeriesNumberOfEpisodes() {
        return seriesNumberOfEpisodes;
    }
}
