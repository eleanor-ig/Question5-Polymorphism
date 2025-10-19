public class MainApp {
    public static void main(String[] args) {
       
        CarLoan carLoan1 = new CarLoan();

      
        carLoan1.setLoanId("CL1001");
        carLoan1.setCustName("Eleanor N.");
        carLoan1.setAmount(25000.00);

        
        carLoan1.setCarLien("Lien on Toyota Corolla");

        
        System.out.println("=== Car Loan Details ===");
        System.out.println("Loan ID      : " + carLoan1.getLoanId());
        System.out.println("Customer Name: " + carLoan1.getCustName());
        System.out.println("Loan Amount  : $" + carLoan1.getAmount());
        System.out.println("Loan Type    : " + carLoan1.getLoanType());
        System.out.println("Car Lien     : " + carLoan1.getCarLien());
    }
}
