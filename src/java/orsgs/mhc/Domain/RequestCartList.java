/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Domain;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

/**
 *
 * @author ElitBook
 */
@Entity
public class RequestCartList {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private Integer cartID;
    private Double quantityrequested;
    private Double quantityreceived;
    private String sta;
    private boolean stateRequestcartLi = false;
    @OneToOne
    @JoinColumn(name = "goodID")
    private Good good;
    @ManyToOne
    @JoinColumn(name = "requestcartID")
    private RequestCart requestcart;

    public Integer getCartID() {
        return cartID;
    }

    public void setCartID(Integer cartID) {
        this.cartID = cartID;
    }

    public Double getQuantityrequested() {
        return quantityrequested;
    }

    public void setQuantityrequested(Double quantityrequested) {
        this.quantityrequested = quantityrequested;
    }

    public Good getGood() {
        return good;
    }

    public void setGood(Good good) {
        this.good = good;
    }

    public RequestCart getRequestcart() {
        return requestcart;
    }

    public void setRequestcart(RequestCart requestcart) {
        this.requestcart = requestcart;
    }

    public boolean isStateRequestcartLi() {
        return stateRequestcartLi;
    }

    public void setStateRequestcartLi(boolean stateRequestcartLi) {
        this.stateRequestcartLi = stateRequestcartLi;
    }

    public Double getQuantityreceived() {
        return quantityreceived;
    }

    public void setQuantityreceived(Double quantityreceived) {
        this.quantityreceived = quantityreceived;
    }

    public String getSta() {
        return sta;
    }

    public void setSta(String sta) {
        this.sta = sta;
    }

}
