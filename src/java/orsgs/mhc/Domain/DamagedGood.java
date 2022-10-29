/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Domain;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

/**
 *
 * @author ElitBook
 */
@Entity
public class DamagedGood {
    @Id
    private String damIdentN;
    private Double quantity;
    @ManyToOne
    @JoinColumn(name = "gdcode")
    private Good good;

    public String getDamIdentN() {
        return damIdentN;
    }

    public void setDamIdentN(String damIdentN) {
        this.damIdentN = damIdentN;
    }

    public Good getGood() {
        return good;
    }

    public void setGood(Good good) {
        this.good = good;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }
    
    
   
    
    
}
