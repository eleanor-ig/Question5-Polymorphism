public abstract class Loan {
    
    protected String loan_id;
    protected String loan_type;
    protected double amount;
    protected String cust_name;

   
    public Loan() {
        this.amount = 0.0;
    }

    public void setLoanId(String loan_id) {
        this.loan_id = loan_id;
    }

    public void setCustName(String cust_name) {
        this.cust_name = cust_name;
    }

 
    public String getLoanId() {
        return loan_id;
    }

    public String getCustName() {
        return cust_name;
    }

  
    public void setAmount(double amount) {
        this.amount = amount;
    }

    
    public double getAmount() {
        return amount;
    }


    public abstract String getLoanType();
}
