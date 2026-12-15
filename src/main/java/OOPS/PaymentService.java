package OOPS;

import java.util.HashMap;

public class PaymentService {
    HashMap<String , PaymentMethod> map;

    PaymentService(){
        map = new HashMap<>();
    }

    public void addPaymentMethod(String name, PaymentMethod pm){
        map.put(name , pm);
    }
    public void makePayment(String name){
        PaymentMethod pm = map.get(name);
        pm.pay();
    }
}
