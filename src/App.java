import java.io.InputStreamReader;

import java.io.BufferedReader;

import java.io.IOException;

import entities.Account;

import entities.BusinessAccount;

public class App {
    public static void main(String[] args) throws IOException {

        InputStreamReader ipsr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(ipsr);

        System.out.print("Number: ");
        Integer number = Integer.parseInt(br.readLine());

        System.out.print("Holder: ");
        String holder = br.readLine();

        System.out.print("Loan Limit: ");
        Double loanLimit = Double.parseDouble(br.readLine());

        Account account = new Account(number,holder,0.0);
        
        System.out.println("\n___Data for Account____");
        System.out.println(account.toString());

        BusinessAccount businessAccount = new BusinessAccount(number,holder,0.0,loanLimit);

        System.out.println("\n____Data for Business Accont___");

        System.out.println(businessAccount.toString());
        System.out.println("");
        
    }
}
