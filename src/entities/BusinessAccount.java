package entities;

public class BusinessAccount extends Account{

    private Double loanLimit;

    public BusinessAccount(){
        super();
    }

    public BusinessAccount(Integer number, String holder, Double balance, double loanLimit){
        super(number, holder, balance);
        this.loanLimit =  loanLimit;
    }

    public Double getLoanLimit() {
        return loanLimit;
    }

    public void setLoanLimit(Double loanLimit) {
        this.loanLimit = loanLimit;
    }

    public void loanLimit(double amount){
        balance = amount;
    }

    public String toString(){
        return "Holder: "+holder+", number: "+number+
        " balance: $"+String.format("%.2f",balance)
        + ", loan limit : "+String.format("%.2f",loanLimit);
    }
    
}
