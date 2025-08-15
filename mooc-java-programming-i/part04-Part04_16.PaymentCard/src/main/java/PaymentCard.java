/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mahmoud
 */
public class PaymentCard {

    private double balance;

    public PaymentCard(double openingBalance) {
//        balance = (openingBalance < 150) ? openingBalance : 150;
        balance = openingBalance;
    }

    public void addMoney(double amount) {
        if (amount < 0) {
            return;
        }
        balance = (amount + balance < 150 ? amount + balance : 150);
    }

    public void eatAffordably() {
        if (balance >= 2.6) {
            balance -= 2.6;
        }
    }

    public void eatHeartily() {
        if (balance >= 4.6) {
            balance -= 4.6;
        }

    }

    public String toString() {
        return "The card has a balance of " + balance + " euros";
    }
}
