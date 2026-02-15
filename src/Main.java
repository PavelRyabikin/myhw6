public class Main {
    public static void main(String[] args) {

        double loanAmount = 1_000_000;  // Сумма кредита
        double annualRate = 9.99;     // Годовая процентная ставка

        CreditPaymentService service = new CreditPaymentService();

        System.out.println("Платёж на 1 год (12 месяцев): " + service.calculate(loanAmount, annualRate, 12));
        System.out.println("Платёж на 2 года (24 месяца): " + service.calculate(loanAmount, annualRate, 24));
        System.out.println("Платёж на 3 года (36 месяцев): " + service.calculate(loanAmount, annualRate, 36));
    }
}