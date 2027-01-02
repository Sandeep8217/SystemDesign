package StructuralPattern.FacadePattern.Solution;

public class APIGateway {

    UserService userService;
    OrderService orderService;
    PaymentService paymentService;

    public APIGateway(){
        this.userService = new UserService();
        this.orderService = new OrderService();
        this.paymentService = new PaymentService();
    }

    public String getFullServiceDetails(String userId , String orderId , String paymentId){
        String userServiceId = userService.getUserId(userId);
        String orderServiceId = orderService.getOrderId(orderId);
        String paymentServiceId = paymentService.getPaymentId(paymentId);

        return userServiceId + "\n" + orderServiceId + "\n" + paymentServiceId;

    }
}
