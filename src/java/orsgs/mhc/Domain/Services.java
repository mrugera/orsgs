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
public class Services {
@Id
    private String serviceId;
    private String serviceName;
    private Double Price;
    private String supplierName;
    private String suppTel;
    private Double quantity;
    
//    @ManyToOne
//    @JoinColumn(name = "requiservcode")
//    private RequisitionServiceCartList requiservicecartlist;

    public String getServiceId() {
        return serviceId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public Double getPrice() {
        return Price;
    }

    public void setPrice(Double Price) {
        this.Price = Price;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getSuppTel() {
        return suppTel;
    }

    public void setSuppTel(String suppTel) {
        this.suppTel = suppTel;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

//    public RequisitionServiceCartList getRequiservicecartlist() {
//        return requiservicecartlist;
//    }
//
//    public void setRequiservicecartlist(RequisitionServiceCartList requiservicecartlist) {
//        this.requiservicecartlist = requiservicecartlist;
//    }

 
    
    
    
    
}
