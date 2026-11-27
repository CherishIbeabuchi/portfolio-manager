package com.pluralsight;

import com.pluralsight.finance.*;
import com.pluralsight.finance.Portfolio;

import java.math.BigDecimal;

public class FinanceApplication {
    public static void main(String[] args) {

        //? Create my portfolio
        Portfolio myPortfolio = new Portfolio("My Portfolio", "Cherish");

        //? Create different assets
        House myHouse = new House(240000, "Salem House", 2023, 6500, 3);
        Jewelry myJewelry = new Jewelry(10500,"Gold necklace",24);
        Gold myGold = new Gold(14000, "Gold Watch", 5);
        BankAccount myCheckingAccount = new BankAccount(12453, BigDecimal.valueOf(250000),"My checking Account");
        CreditCard myVisa = new CreditCard("894567", BigDecimal.valueOf(12598),"Visa Card");

        //? ( Deposit and Withdraw money from my checking account )
        myCheckingAccount.deposit(5000);
        myCheckingAccount.withdraw(1000);

        //! Add a purchase to the credit card
        myVisa.charge(500);

        //? Make a payment on my credit card
        myVisa.pay(300);

        //* Add all valuables to the portfolio
        myPortfolio.add(myHouse);
        myPortfolio.add(myJewelry);
        myPortfolio.add(myCheckingAccount);
        myPortfolio.add(myGold);
        myPortfolio.add(myVisa);

        //? A header for my portfolio summary
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("          PORTFOLIO SUMMARY             ");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("\nPortfolio Name: " + myPortfolio.getName());
        System.out.println("Portfolio Owner: " + myPortfolio.getOwner());

        // Display on my account info
        System.out.println("\nACCOUNT INFORMATION           ");
        System.out.println("----------------------------------------");
        System.out.println("Checking Account Value: $" + myCheckingAccount.getValue());
        System.out.println("Credit Card balance: $" + myVisa.getValue());

        // Display portfolio stats
        System.out.println("----------------------------------------");
        System.out.println("\nPORTFOLIO STATISTICS            ");
        System.out.println("---------------------------------------");
        System.out.println("Total Portfolio Value: $" + myPortfolio.getValue());
        System.out.println("Most Valuable Item: $" + myPortfolio.getMostValuable().getValue());
        System.out.println("Least Valuable Item: $" + myPortfolio.getLeastValuable().getValue());
        System.out.println("----------------------------------------");


    }
}
