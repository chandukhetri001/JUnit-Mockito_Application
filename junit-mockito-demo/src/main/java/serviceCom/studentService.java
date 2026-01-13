package serviceCom;

public class studentService {

    private PaymentService paymentService;

    public studentService(PaymentService paymentService){
        this.paymentService=paymentService;
    }
    public String payStudentFees(double amount){
        if (paymentService.payFees(amount)){
            return "payment successful!";
        }
        return "payment failed";
    }
}
