package service;

import org.junit.jupiter.api.Test;
import serviceCom.PaymentService;
import serviceCom.studentService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class StudentServiceTest {

    @Test
    void testPaymentSuccess(){

        PaymentService paymentService=mock(PaymentService.class);

        when(paymentService.payFees(5000)).thenReturn(true);

        // Inject mock
        studentService studentService = new studentService(paymentService);

        // Call method
        String result = studentService.payStudentFees(5000);

        // Assert
        assertEquals("payment successful!", result);

        // Verify method call
        verify(paymentService).payFees(5000);
    }
}

