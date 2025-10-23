/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankapp;

/**
 *
 * @author shaun
 */
public abstract class Savings extends Account{
    private double interest;

    public Savings(){
        super();
        interest = 0;
    }
    
    public Savings(double interest, String name, String acNumber, double balance) {
        super(name, acNumber, balance);
        this.interest = interest;
    }
    public double getInterest() {
        return interest;
    }

    public void setInterest(double interest) {
        this.interest = interest;
    }
  
    @Override
    public void withdraw(){
        balance = balance - witAmt;
    }
    
    @Override
    public void deposit(){
        balance = balance + depAmt+(depAmt*interest);
    }
    
}
