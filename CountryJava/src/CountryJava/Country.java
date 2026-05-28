package CountryJava;

public abstract class Country { //Abstraction, Unit 7

    private String name;
    private String region;
    private long population;
    private String capital;
    //Encapsulation - Unit 3

    public Country(String name, String region, long population, String capital) {
        this.name = name;
        this.region = region;
        this.population = population;
        this.capital = capital;
    } //Constructor - Unit 1

    public String getName() { return name; }
    public String getRegion() { return region; }
    public long getpop() { return population; }
    public String getCapital() { return capital; }

    public String getSummary() { //buils formatted text for displaying
        return "Name: " + name +
                "\nCapital: " + capital +
                "\nPopulation: " + String.format("%,d", population) + //adds commas to population
                "\nRegion: " + region;
    }
}