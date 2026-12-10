public class Bike {
    private final String name;
    private final double basePrice;
    private String tariff;
    private ChildSeat appliedSeat = null;

    // Коэффициенты тарифов
    private static final double CITY_MULTIPLIER    = 1.00; // 0%
    private static final double MOUNTAIN_MULTIPLIER = 1.30; // +30%
    private static final double ELECTRO_MULTIPLIER  = 1.80; // +80%

    // Основной конструктор
    public Bike(String name, double basePrice, String tariff) {
        this.name = name;
        if (basePrice < 0) {
            throw new IllegalArgumentException("Базовая цена не может быть отрицательной");
        }
        this.basePrice = basePrice;
        setTariff(tariff);
    }

    // Дополнительный конструктор
    public Bike(String name, double basePrice) {
        this(name, basePrice, "City"); // тариф по умолчанию
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getTariff() {
        return tariff;
    }

    public void setTariff(String tariff) {
        double multiplier = switch (tariff) {
            case "City"     -> CITY_MULTIPLIER;
            case "Mountain" -> MOUNTAIN_MULTIPLIER;
            case "Electro"  -> ELECTRO_MULTIPLIER;
            default -> throw new IllegalArgumentException("Неизвестный тариф: " + tariff);
        };
        this.tariff = tariff;
    }

    public ChildSeat getAppliedSeat() {
        return appliedSeat;
    }

    // 3 перегруженных метода расчёта стоимости

    // 1) Базовый расчёт с учётом тарифа
    public double calculateFinalPrice() {
        double multiplier = switch (tariff) {
            case "City"     -> CITY_MULTIPLIER;
            case "Mountain" -> MOUNTAIN_MULTIPLIER;
            case "Electro"  -> ELECTRO_MULTIPLIER;
            default -> 1.0;
        };
        return basePrice * multiplier;
    }

    // 2) Расчёт с привязкой кресла
    public double calculateFinalPrice(ChildSeat seat) {
        this.appliedSeat = seat;
        return calculateFinalPrice() + seat.getBasePrice();
    }

    // 3) Расчёт с креслом и учётом возраста ребёнка
    //    Если возраст < 3 лет — кресло бесплатно
    public double calculateFinalPrice(ChildSeat seat, int childAge) {
        if (childAge < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным");
        }
        this.appliedSeat = seat;
        double seatPrice = (childAge < 3) ? 0.0 : seat.getBasePrice();
        return calculateFinalPrice() + seatPrice;
    }

    @Override
    public String toString() {
        return "Bike{name='" + name + "', tariff='" + tariff +
                "', basePrice=" + basePrice + ", seat=" + appliedSeat + "}";
    }
}