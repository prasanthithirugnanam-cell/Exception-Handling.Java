class Shopping {
    public static void main(String[] args) {

        int balance = 3000;
        int price = 4000;

        try {
            if (price > balance) {
                throw new Exception("Insufficient balance");
            }
            balance = balance - price;
            System.out.println("Payment successful");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Thank you for shopping");
    }
}
