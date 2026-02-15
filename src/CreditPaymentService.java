public class CreditPaymentService {
    public double calculate(double loanAmount, double annualRate, int termInMonths) {

        double monthlyRate = annualRate / 100 / 12;

        double monthlyPayment = loanAmount * (monthlyRate * Math.pow(1 + monthlyRate, termInMonths))
                / (Math.pow(1 + monthlyRate, termInMonths) - 1);

        return monthlyPayment;
    }
}