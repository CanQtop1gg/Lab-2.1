public class BikeStation {
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;

    // Геттеры для статических полей
    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    // Метод фиксации оплаты
    public static void registerPayment(double amount) {
        if (amount > 0) {
            totalOrdersCount++;
            totalRevenue += amount;
        }
    }

    // Отчёт о состоянии системы
    public static void printGlobalStats() {
        System.out.println("------------------------------------------");
        System.out.println("            Системный отчёт");
        System.out.println("------------------------------------------");
        System.out.printf("Всего заказов:  %d%n", totalOrdersCount);
        System.out.printf("Суммарная выручка: %.2f руб.%n", totalRevenue);
        System.out.println("------------------------------------------");
    }

    public static void main(String[] args) {
        // 1. Создаём дополнение
        ChildSeat seat = new ChildSeat("LittleRider", 300.0);

        // 2. Создаём 3 велосипеда разными конструкторами
        Bike bike1 = new Bike("City-01", 500.0);                  // доп. конструктор (тариф City)
        Bike bike2 = new Bike("Mountain-02", 800.0, "Mountain");  // основной конструктор
        Bike bike3 = new Bike("Electro-03", 1200.0, "Electro");   // основной конструктор

        // 3. Показ всех 3 перегруженных методов

        // Вариант 1: calculateFinalPrice()
        double price1 = bike1.calculateFinalPrice();
        System.out.printf("%s -> базовая цена с тарифом: %.2f руб.%n", bike1.getName(), price1);
        registerPayment(price1);

        // Вариант 2: calculateFinalPrice(ChildSeat)
        double price2 = bike2.calculateFinalPrice(seat);
        System.out.printf("%s + кресло: %.2f руб.%n", bike2.getName(), price2);
        registerPayment(price2);

        // Вариант 3: calculateFinalPrice(ChildSeat, int age)
        // с бесплатным креслом для ребенка
        double price3a = bike3.calculateFinalPrice(seat, 2);
        System.out.printf("%s + кресло (возраст 2): %.2f руб. (кресло бесплатно)%n",
                bike3.getName(), price3a);
        registerPayment(price3a);

        // Тому же велосипеду — ребёнок 5 лет -> кресло платное
        double price3b = bike3.calculateFinalPrice(seat, 5);
        System.out.printf("%s + кресло (возраст 5): %.2f руб.%n",
                bike3.getName(), price3b);
        registerPayment(price3b);

        // итог
        printGlobalStats();
    }
}