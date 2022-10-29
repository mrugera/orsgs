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
public class Goodinstore {
    @Id
    private String goId;
    private String status;
    private Double quantity;
   
//    @ManyToOne
//    @JoinColumn(name = "goodlistID")
//    private GoodList goodlist;

    public String getGoId() {
        return goId;
    }

    public void setGoId(String goId) {
        this.goId = goId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

//    public GoodList getGoodlist() {
//        return goodlist;
//    }
//
//    public void setGoodlist(GoodList goodlist) {
//        this.goodlist = goodlist;
//    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }
    
}
