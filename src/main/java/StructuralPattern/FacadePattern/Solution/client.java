package StructuralPattern.FacadePattern.Solution;

public class client {
    public static void main(String[] args) {
        APIGateway apiGateway = new APIGateway();
        String ans = apiGateway.getFullServiceDetails("Sandeep1234", "order1234", "payment1234");
        System.out.println(ans);
    }
}
