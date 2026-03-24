package entities;

public class Account {

    protected Integer number;
    protected String holder;
    protected Double balance;

    public Account(){
    }

    public Account(Integer number, String holder, Double balance){
        this.number  = number;
        this.holder = holder;
        this.balance = balance;
    }

    public Integer getNumber(){
        return number;
    }

    public void setNumber(Integer number){
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    public void withdraw(Double amout){
        balance -= amout;
    }

    public void deposit(Double amount){
        balance += amount;
    }

    public String toString(){
        return "Holder: "+holder+", number : "+number+", balance $ "+String.format("%.2f",balance);
    }
}

