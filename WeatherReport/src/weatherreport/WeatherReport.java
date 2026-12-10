/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package weatherreport;

import java.util.Scanner;
import java.net.URL;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

public class WeatherReport
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        String weather;
       
        System.out.println("Which US station would you like to retrieve the weather data for? (Most of them begin with 'K')");
        String stationChoice = "";
        stationChoice = input.nextLine().toUpperCase();
       
        weather = retrieveWeatherData(stationChoice, input);
        while (weather.startsWith("error"))
        {
            System.out.println();
            System.out.println("Error: cannot find that station. Which US station would you like to retrieve the weather data for?");
            System.out.println("You can find a list of stations at:");
            System.out.println("https://en.wikipedia.org/wiki/List_of_airports_by_ICAO_code:_KA-KH");
            System.out.println("https://en.wikipedia.org/wiki/List_of_airports_by_ICAO_code:_KI-KP");
            System.out.println("https://en.wikipedia.org/wiki/List_of_airports_by_ICAO_code:_KR-KZ");
            System.out.println();
            stationChoice = "";
            stationChoice = input.nextLine();
            weather = retrieveWeatherData(stationChoice, input);
        }
        
        System.out.println();
       
        String location = parseLocation(weather);
        String station = parseStation(weather);
        System.out.println("For " + station + " at " + location + ":");
       
        double temperatureF = parseTemperatureF(weather);
        double temperatureC = parseTemperatureC(weather);
        System.out.print("The current temperature is " + temperatureF + "° Fahrenheit, or ");//add Celsius
        System.out.println( + temperatureC + "° Celsius");
        String humidity = parseHumidity(weather);
        System.out.println("The relative humidity is " + humidity + "%");
        System.out.println();
        
        String currentWeather = parseSky(weather);
        System.out.println("The current weather is " + currentWeather);
       
        String windDirectionSpeed = parseWindDirectionSpeed(weather);
        System.out.println("The wind is going " + windDirectionSpeed);
        
        String visibility = parseVisibility(weather);
        System.out.println("Current visibility is " + visibility + " miles");
       
        System.out.println();
        String observationTime = parseObservationTime(weather);
        System.out.println(observationTime);
    }
   
    public static String retrieveWeatherData(String stationChoice, Scanner input)
    {
        String station = stationChoice;
        String url = "https://weather.gov/xml/current_obs/" + station + ".xml";
        String weatherData = "";
        String weatherLine;
       
        try (BufferedReader inFile = new BufferedReader(new InputStreamReader(new URL(url).openStream())))
        {
            // Read in the first line of the weather file.
            weatherLine = inFile.readLine();
           
            // Loop through the entire weather file one line at a time until the end (weatherLine will be null).
            while (weatherLine != null) {
                weatherData += weatherLine + "\n";
                weatherLine = inFile.readLine();
            }
           
        }
        catch (IOException ioException)
        {
            // If an error occurs, save the error message in the weatherData variable.
            weatherData += "error" + ioException;
        }
       
        return weatherData;
    }
            public static String parseLocation(String urlData)
    {
       
        String location = "";
        int index = urlData.indexOf("location");
        int Endindex = urlData.indexOf("/location");
       
        if (index >= 0)
        {location = urlData.substring(index + 9, Endindex -1);}
       
        return location;
    }
   
    public static double parseTemperatureF(String urlData)
    {
        double temperatureF = 0;
        int index = urlData.indexOf("temp_f");
       
        if (index >= 0)
        {
            String stringTemperatureF = urlData.substring(index + 7, index + 11);
            temperatureF = Double.parseDouble(stringTemperatureF);
        }
       
        return temperatureF;
    }
   
    public static double parseTemperatureC(String urlData)
    {
        double temperatureC = 0;
        int index = urlData.indexOf("temp_c");
       
        if (index >= 0)
        {
            //System.out.println(urlData);
            String stringTemperatureC = urlData.substring(index + 7, index + 10);
            //System.out.println(stringTemperatureC);
            temperatureC = Double.parseDouble(stringTemperatureC);
        }
       
        return temperatureC;
    }
   
        public static String parseObservationTime(String urlData)
    {
       
        String observationTime = "";
        int index = urlData.indexOf("observation_time");
        int Endindex = urlData.indexOf("/observation_time");
       
        if (index >= 0)
        {observationTime = urlData.substring(index + 17, Endindex -1);}
       
        return observationTime;
    }
       
    public static String parseWindDirectionSpeed(String urlData){

    String windDirectionSpeed = "";
    int index = urlData.indexOf("wind_string");
    int Endindex = urlData.indexOf("/wind_string");

    if (index >= 0)
    {windDirectionSpeed = urlData.substring(index + 12, Endindex -1);}

    return windDirectionSpeed;
    }
    
    public static String parseVisibility(String urlData){

    String visibility = "";
    int index = urlData.indexOf("visibility_mi");
    int Endindex = urlData.indexOf("/visibility_mi");

    if (index >= 0)
    {visibility = urlData.substring(index + 14, Endindex -1);}

    return visibility;
    }
    
    public static String parseStation(String urlData){

    String station = "";
    int index = urlData.indexOf("station_id");
    int Endindex = urlData.indexOf("/station_id");

    if (index >= 0)
    {station = urlData.substring(index + 11, Endindex -1);}

    return station;
    }
    
    public static String parseSky(String urlData){

    String skyType = "";
    int index = urlData.indexOf("<weather>");
    int Endindex = urlData.indexOf("</weather>");

    if (index >= 0)
    {skyType = urlData.substring(index + 9, Endindex);}

    return skyType.toLowerCase();
    }
    
    public static String parseHumidity(String urlData){

    String humidity = "";
    int index = urlData.indexOf("relative_humidity");
    int Endindex = urlData.indexOf("/relative_humidity");

    if (index >= 0)
    {humidity = urlData.substring(index + 18, Endindex -1);}

    return humidity;
    }
}