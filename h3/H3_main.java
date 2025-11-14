package h3;

public class H3_main {

    public static void main(String[] args) {

        float celsiusFloat = 14.2f;
        double celsiusDouble = 14.2;

        float fahrenheitFloat;
        double fahrenheitDouble;

  
        fahrenheitFloat = celsiusFloat * 9 / 5 + 32;
        fahrenheitDouble = celsiusDouble * 9 / 5 + 32;

        
        System.out.println("Celsius Wert: " + 14.2);
        System.out.println("Ergebnis mit float:  " + fahrenheitFloat);
        System.out.println("Ergebnis mit double: " + fahrenheitDouble);
    }
}