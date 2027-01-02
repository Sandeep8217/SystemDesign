package StructuralPattern.FacadePattern.Problem;

import ch.qos.logback.core.encoder.JsonEscapeUtil;

public class client {
    public static void main(String[] args) {
        UserService userService = new UserService();
        OrderService orderService = new OrderService();
        PaymentService paymentService = new PaymentService();

        System.out.println(userService.getUserId("ab123"));
        System.out.println(orderService.getOrderId(1289));
        System.out.println(paymentService.getPaymentId("8129"));
    }
}
