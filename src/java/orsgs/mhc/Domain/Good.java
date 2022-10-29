/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Temporal;

/**
 *
 * @author ElitBook
 */
@Entity
public class Good{
 @Id
    private String goodcode;
    private String goodName;
    private Double pricePerUnit;
    private Double quantity;
    private Double totalPrice;
    private String stateGood;
    private String supplierName;
    private String supplierTel;
    private Double damagedquantity;
    
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date expirationDate;
    @ManyToOne
    @JoinColumn(name = "requiNumber")
    private RequisitionCart requisitioncart;
 

    public String getGoodcode() {
        return goodcode;
    }

    public void setGoodcode(String goodcode) {
        this.goodcode = goodcode;
    }



    public String getGoodName() {
        return goodName;
    }

    public void setGoodName(String goodName) {
        this.goodName = goodName;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public Double getPricePerUnit() {
        return pricePerUnit;
    }

    public void setPricePerUnit(Double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }

   

    public Date getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(Date expirationDate) {
        this.expirationDate = expirationDate;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

   
    public String getStateGood() {
        return stateGood;
    }

    public void setStateGood(String stateGood) {
        this.stateGood = stateGood;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getSupplierTel() {
        return supplierTel;
    }

    public void setSupplierTel(String supplierTel) {
        this.supplierTel = supplierTel;
    }

    public RequisitionCart getRequisitioncart() {
        return requisitioncart;
    }

    public void setRequisitioncart(RequisitionCart requisitioncart) {
        this.requisitioncart = requisitioncart;
    }

    public Double getDamagedquantity() {
        return damagedquantity;
    }

    public void setDamagedquantity(Double damagedquantity) {
        this.damagedquantity = damagedquantity;
    }
    
    
}
