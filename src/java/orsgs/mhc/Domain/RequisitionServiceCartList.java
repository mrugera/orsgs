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
public class RequisitionServiceCartList {
    @Id
     private String requisitionItemNO;
    private String servicereName;
    private Double quantity;
    private Double unitPrice;
    private String supplierName;
    private String supplierTelephone;
    private Double TotalPrice;
    private String purchaseStatus;
    private boolean bl;
    @ManyToOne
    @JoinColumn(name = "servicecartid")
    private RequisitionServiceCart requiservicecart;
  

    public String getRequisitionItemNO() {
        return requisitionItemNO;
    }

    public void setRequisitionItemNO(String requisitionItemNO) {
        this.requisitionItemNO = requisitionItemNO;
    }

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

    public RequisitionServiceCart getRequiservicecart() {
        return requiservicecart;
    }

    public void setRequiservicecart(RequisitionServiceCart requiservicecart) {
        this.requiservicecart = requiservicecart;
    }

    public String getServicereName() {
        return servicereName;
    }

    public void setServicereName(String servicereName) {
        this.servicereName = servicereName;
    }

    public Double getTotalPrice() {
        return TotalPrice;
    }

    public void setTotalPrice(Double TotalPrice) {
        this.TotalPrice = TotalPrice;
    }

    public boolean isBl() {
        return bl;
    }

    public void setBl(boolean bl) {
        this.bl = bl;
    }

    public String getPurchaseStatus() {
        return purchaseStatus;
    }

    public void setPurchaseStatus(String purchaseStatus) {
        this.purchaseStatus = purchaseStatus;
    }



    
    
}
