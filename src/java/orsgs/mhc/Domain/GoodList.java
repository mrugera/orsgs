/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Domain;




import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

/**
 *
 * @author ElitBook
 */
@Entity
public class GoodList implements Serializable{
    @Id
    private String goodNo;
    private String goodName;
    private Double quantity;
    private Double unitPrice;
    private String supplierName;
    private String supplierTelephone;
    private boolean sta;
    private Double totalPrice;
    private String purchaseStatus;
    @ManyToOne
    @JoinColumn(name = "requisitionCode")
    private RequisitionCart requisitioncart;
   @ManyToOne
    @JoinColumn(name = "ginstore")
    private Goodinstore goodinstore;
   @ManyToOne
   @JoinColumn(name = "gdidrequi")
   private Good good;



    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getSupplierTelephone() {
        return supplierTelephone;
    }

    public void setSupplierTelephone(String supplierTelephone) {
        this.supplierTelephone = supplierTelephone;
    }


    public RequisitionCart getRequisitioncart() {
        return requisitioncart;
    }

    public void setRequisitioncart(RequisitionCart requisitioncart) {
        this.requisitioncart = requisitioncart;
    }

   

    public boolean isSta() {
        return sta;
    }

    public void setSta(boolean sta) {
        this.sta = sta;
    }

    public String getGoodName() {
        return goodName;
    }

    public void setGoodName(String goodName) {
        this.goodName = goodName;
    }

    public String getGoodNo() {
        return goodNo;
    }

    public void setGoodNo(String goodNo) {
        this.goodNo = goodNo;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getPurchaseStatus() {
        return purchaseStatus;
    }

    public void setPurchaseStatus(String purchaseStatus) {
        this.purchaseStatus = purchaseStatus;
    }

    public Goodinstore getGoodinstore() {
        return goodinstore;
    }

    public void setGoodinstore(Goodinstore goodinstore) {
        this.goodinstore = goodinstore;
    }

    public Good getGood() {
        return good;
    }

    public void setGood(Good good) {
        this.good = good;
    }
    
    
    
    
    
}
