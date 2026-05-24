package org.example.works.converter.model;

public class ConverterModel {

    public double convert(double value, String fromUnit, String toUnit) {

        double valueInMeters = convertToMeters(value, fromUnit);
        return convertFromMeters(valueInMeters, toUnit);
    }

    private double convertToMeters(double value, String unit) {
        switch (unit) {
            case "scale":
                return value * 1000 / 100;
            case "distance":
                return value * 1000;
            case "pixel":
                double cmOnScreen = value / 96 * 2.54;
                return cmOnScreen * 1000 / 100;
            default:
                throw new IllegalArgumentException("Неизвестная единица: " + unit);
        }
    }

    private double convertFromMeters(double meters, String unit) {
        switch (unit) {
            case "scale":
                return meters * 100 / 1000;
            case "distance":
                return meters / 1000;
            case "pixel":
                double cmOnSite = meters * 100;
                double cmOnMap = cmOnSite / 1000;
                return cmOnMap / 2.54 * 96;
            default:
                throw new IllegalArgumentException("Неизвестная единица: " + unit);
        }
    }

    public static void main(String[] args) {
        ConverterModel model = new ConverterModel();

        double result1 = model.convert(1, "scale", "distance");
        System.out.println("1 см на карте = " + result1 + " км на местности");

        double result2 = model.convert(1, "distance", "scale");
        System.out.println("1 км на местности = " + result2 + " см на карте");

        double result3 = model.convert(100, "pixel", "distance");
        System.out.printf("100 пикселей = %.3f км на местности%n", result3);
    }
}