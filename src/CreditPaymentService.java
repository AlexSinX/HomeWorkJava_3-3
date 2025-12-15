public class CreditPaymentService {
    public int calculate(int credit, int years, double annualRate) {
        // Конвертация годовой ставки в месячную
        double monthlyRate = annualRate / 12 / 100;

        // Количество месяцев
        int months = years * 12;

        double coefficient = (monthlyRate * Math.pow(1 + monthlyRate, months))
                / (Math.pow(1 + monthlyRate, months) - 1);

        double payment = credit * coefficient;

        // Округляем до целых рублей
        return (int) Math.round(payment);
    }
}