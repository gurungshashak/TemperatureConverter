package com.pluralsight;

public class converter {
    public static void main(String[] args) {
        double celsius = 23.7;
        double fahrenheit = 98.6;
        double kelvin = 300.15;

        // coverting celsius to fahrenheit
        double conToFahrenheit = (celsius * 9/5) + 32;

        // converting fahrenheit to celsius
        double conToCelsius = (fahrenheit - 32) * 5/9;

        // converting celsius to kelvin
        double conToKelvin = celsius + 273.15;

        // converting kelvin to celsius
        double conToCelsius2 = conToKelvin - 273.15;

        // rounding fahrenheit from celsius
        double rountFathrenheit = Math.round(conToFahrenheit);
        System.out.println("Fahrenheit: " + rountFathrenheit);

        // roudning celsius from fahrenheit
        double roundCelsius = Math.round(conToCelsius);
        System.out.println("Celsius: " + roundCelsius);

        //rounding keelvin from celsius
        double roundKelvin = Math.round(conToKelvin * 10) / 10;
        System.out.println("Kelvin: " + roundKelvin);

        // rounding celsius from keelvin
        double roundCelsius2 = Math.round(conToCelsius2);
        System.out.println("Celsius2: " + roundCelsius2);

       //Perfession tem report
        String temperatureReport = "Hello, today we will be converting Fahrenheit and Kelvin to Celsius.";
        String temperatureFah = "Fahrenheit = 75.0 F, that will = to 37.0 Celsius.";
        String temperatureKel = "Kelvin = 296.0 K, that will = to 24.0 Celsius.";
        System.out.println(temperatureReport);
        System.out.println(temperatureFah);
        System.out.println(temperatureKel);

        // diffrences between scales
        // Calsius
        double celsius1 = 37.0;
        double differenceCal = Math.abs(celsius - celsius1);
        System.out.println("Celsius difference " + differenceCal +"C");

        //fahrenheit
        double fahrenheit1 = 75.0;
        double differeneceFah = Math.abs(fahrenheit - fahrenheit1);
        System.out.println("Fahrenheit difference " + differeneceFah +"F");

        //Kelvin
        double Kelvin1 = 296.00;
        double differeneceKel = Math.abs(kelvin- Kelvin1);
        System.out.println("Kelvin difference " + differeneceKel +"K");


    }
}
