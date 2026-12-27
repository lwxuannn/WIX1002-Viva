package viva3_Set_A;

public class MagicShield {
    // Default constants
    private static final double DEFAULT_RADIUS = 1.0;
    private static final double DEFAULT_THICKNESS = 5.0;
    private static final String DEFAULT_ELEMENT = "Neutral";

    // Shared by all objects
    private static int shieldCount = 0;

    // Encapsulated fields
    private double radius;
    private double thickness;
    private String elementType;

    public MagicShield() {
        this(DEFAULT_RADIUS, DEFAULT_THICKNESS, DEFAULT_ELEMENT);
    }

    public MagicShield(double radius, double thickness, String elementType) {
        setRadius(radius);
        setThickness(thickness);
        setElementType(elementType);
        shieldCount++; // only reached if the values are valid
    }

    public double getRadius() {
        return radius;
    }

    public double getThickness() {
        return thickness;
    }

    public String getElementType() {
        return elementType;
    }

    public void setRadius(double radius) {
        if (!isValidSize(radius)) {
            throw new IllegalArgumentException("Radius cannot be negative.");
        }
        this.radius = radius;
    }

    public void setThickness(double thickness) {
        if (!isValidSize(thickness)) {
            throw new IllegalArgumentException("Thickness cannot be negative.");
        }
        this.thickness = thickness;
    }

    public void setElementType(String elementType) {
        if (elementType == null || elementType.trim().isEmpty()) {
            this.elementType = DEFAULT_ELEMENT;
        } else {
            this.elementType = elementType.trim();
        }
    }

    // Instance methods use this object's values
    public double calculateDefensePower() {
        return calculateDefensePower(radius, thickness, elementType);
    }

    public double calculateManaCost() {
        return calculateManaCost(radius, thickness);
    }

    // Static methods
    public static int getShieldCount() {
        return shieldCount;
    }

    public static boolean isValidSize(double size) {
        return size >= 0;
    }

    public static double calculateDefensePower(double radius, double thickness, String elementType) {
        return radius * thickness * getCoefficient(elementType);
    }

    public static double calculateManaCost(double radius, double thickness) {
        return radius * 10 + thickness * 2;
    }

    private static double getCoefficient(String elementType) {
        if (elementType == null) {
            return 1.0;
        }
        switch (elementType.trim().toLowerCase()) {
            case "fire":
                return 1.1;
            case "ice":
                return 1.2;
            case "light":
                return 1.3;
            case "dark":
                return 1.4;
            default:
                return 1.0;
        }
    }

    @Override
    public String toString() {
        return String.format("MagicShield [radius=%.2f, thickness=%.2f, element=%s, defense=%.2f, mana=%.2f]",
                radius, thickness, elementType, calculateDefensePower(), calculateManaCost());
    }
}
