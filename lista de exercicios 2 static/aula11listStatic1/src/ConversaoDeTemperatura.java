public class ConversaoDeTemperatura {
    public static double CelsiusPFahrenheit(double temp){
        double F;
        F = (temp*1.8) + 32;
        return F;
    }
    public static double FahrenheitPCelsius(double temp){
        double C;
        C = (temp - 32) / 1.8;
        return C;
    }
}
