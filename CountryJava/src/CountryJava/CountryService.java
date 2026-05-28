package CountryJava;

import java.util.HashMap;
import java.util.Map;

public class CountryService {

    private RestCountriesWrapper rcw;
    private Map<String, Country> map; //Hashmap from Unit 8, Stores countries user has already searched

    public CountryService() {
        rcw = new RestCountriesWrapper();
        map = new HashMap<>();
    }

    public Country getCountry(String name) {

        if (map.containsKey(name)) {
            return map.get(name);
        } //if already searched, returns saved version, makes the code run faster

        try {
            String data = rcw.getCountryByName(name, "name,capital,population,region"); //Getting the details of the input countries, gets JSON string
            if (data == null) {
                return null;
            }

            String countryName = extract(data, "common");
            String capital = extract(data, "capital").replace("[", "").replace("]", "");
            String region = extract(data, "region");
            int start = data.indexOf("\"population\"");
            start = data.indexOf(":", start) + 1;

            while (data.charAt(start) == ' ') {
                start++;
            }

            int end = start;
            while (end < data.length() && Character.isDigit(data.charAt(end))) {
                end++;
            }

            long population = Long.parseLong(data.substring(start, end)); //converts string to number

            Country c = new BasicCountry(countryName, region, population, capital); //creates an object to represent the country
            map.put(name, c); //saves the country for later

            return c;

        } catch (Exception e) {
            return null;
        }
    } //Try and Catch blocks, File I/O, Unit 5

    //to extract string from json
    private String extract(String data, String key) { //data - Full JSON text from api, key - what we are looking for
        try {
            int start = data.indexOf("\"" + key + "\""); //looks for population or capital
            if (start == -1) {
                return ""; //if key not found, empty string is returned
            }

            start = data.indexOf(":", start) + 1;

            while (start < data.length() &&
                    (data.charAt(start) == ' ' ||
                            data.charAt(start) == '\"' ||
                            data.charAt(start) == '[')) {
                start++;
            } //skips spaces , " and [

            int end = start; //starts scanning from where the value actually begins

            while (end < data.length() &&
                    data.charAt(end) != '\"' &&
                    data.charAt(end) != ',' &&
                    data.charAt(end) != ']') {
                end++;
            } //keeps moving until it hits  " , comma or [ which is the end of Array - Unit 4
            //Even though arrays were not created, the program interacts with the array returned by the api

            return data.substring(start, end).trim();

        } catch (Exception e) {
            return "Something went wrong";
        }
    }
}