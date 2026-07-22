public class Main {
    public static void main(String[] args) {
        double tempC = 32;
        double tempF = 90;

        double celsius = ConversaoDeTemperatura.CelsiusPFahrenheit(tempC);
        System.out.println(celsius);
        double fahrenheit = ConversaoDeTemperatura.FahrenheitPCelsius(tempF);
        System.out.println(fahrenheit);
    }
}