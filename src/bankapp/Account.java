/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankapp;

/**
 *
 * @author shaun
 */
public abstract class Account {
    protected String name;
    protected String acNumber;
    protected double balance;
    protected double witAmt;
    protected double depAmt;
    
    
    
    public Account(){
        name = " ";
        acNumber = " ";
        balance = 0;
        witAmt = 0;
        depAmt = 0;
    }

    public Account(String name, String acNumber, double balance) {
        this.name = name;
        this.acNumber = acNumber;
        this.balance = balance;
        this.witAmt = witAmt;
        this.depAmt = depAmt;
    }
    
    

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getDepAmt() {
        return depAmt;
    }

    public String getAcNumber() {
        return acNumber;
    }

    public void setAcNumber(String acNumber) {
        this.acNumber = acNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    
    public abstract void withdraw();
    
    public abstract void deposit();


    public void setWitAmt(double witAmt) {
        this.witAmt = witAmt;
    }
    
}
