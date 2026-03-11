public class tax {
    public static void main(String[] args) {

        double net = 9.99;
        double vatRate = 1.23;

        double gross = net * vatRate;
        double totalGross = gross * 10000;
        double totalNetAgain = totalGross / vatRate;

        System.out.println("=== Using double ===");
        System.out.println("Net price: " + net);
        System.out.println("Gross price: " + gross);
        System.out.println("Total gross for 10,000 pcs: " + totalGross);
        System.out.println("Net again after removing VAT: " + totalNetAgain);
    }


}
