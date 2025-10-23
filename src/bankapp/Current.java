/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankapp;

/**
 *
 * @author shaun
 */
public abstract class Current extends Account{
    private double tFee;

    public Current(){
        super();
        tFee = 0;
    }
    
    public Current(double tFee, String name, String acNumber, double balance) {
        super(name, acNumber, balance);
        this.tFee = tFee;
    }
   
    
    public double gettFee() {
        return tFee;
    }

    public void settFee(double tFee) {
        this.tFee = tFee;
    }
    
    @Override
    public void withdraw(){
        balance = (balance-witAmt)-tFee;

    }
    @Override
    public void deposit(){
        balance = balance + depAmt;
    }
    
}
