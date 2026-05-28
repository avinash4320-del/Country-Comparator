package CountryJava;

public class BasicCountry extends Country { //inherits country, Inheritance - Unit 2

    public BasicCountry(String name, String region, long population, String capital) {
        super(name, region, population, capital); //calls parent constructor
    }
}