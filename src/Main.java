public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();

        // Тестовые данные из задания
        int credit1 = 1_000_000;
        int time1 = 1; // 1 год
        double procent1 = 9.99;

        int credit2 = 1_000_000;
        int time2 = 2; // 2 года
        double procent2 = 9.99;

        int credit3 = 1_000_000;
        int time3 = 3; // 3 года
        double procent3 = 9.99;

        // Расчеты для разных сроков кредита
        int monthlyPayment1 = service.calculate(credit1, time1, procent1);
        System.out.println("Ежемесячный платёж на 1 год: " + monthlyPayment1 + " руб.");

        int monthlyPayment2 = service.calculate(credit2, time2, procent2);
        System.out.println("Ежемесячный платёж на 2 года: " + monthlyPayment2 + " руб.");

        int monthlyPayment3 = service.calculate(credit3, time3, procent3);
        System.out.println("Ежемесячный платёж на 3 года: " + monthlyPayment3 + " руб.");
    }
}