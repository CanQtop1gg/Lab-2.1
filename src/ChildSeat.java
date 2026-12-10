public class ChildSeat {
    private String model;
    private double basePrice;

    public ChildSeat(String model, double basePrice) {
        this.model = model;
        setBasePrice(basePrice);
    }

    public String getModel() {
        return model;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Стоимость кресла не может быть отрицательной");
        }
        this.basePrice = basePrice;
    }

    @Override
    public String toString() {
        return "ChildSeat{model='" + model + "', price=" + basePrice + "}";
    }
}