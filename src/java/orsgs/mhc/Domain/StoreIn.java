/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Domain;

import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;

/**
 *
 * @author ElitBook
 */
@Entity
public class StoreIn {
  @Id
    private String stockInCode;
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date operationDate;
    
    @ManyToOne
    @JoinColumn(name = "empId")
    private Employee employee;
    @ManyToOne
    @JoinColumn(name = "goodId")
    private Good good;
    @ManyToOne
    @JoinColumn(name = "requisNumber")
    private Requisition requisition;
    
   
    @ManyToOne
    @JoinColumn(name = "serviceID")
    private Services services;

    public String getStockInCode() {
        return stockInCode;
    }

    public void setStockInCode(String stockInCode) {
        this.stockInCode = stockInCode;
    }

    public Date getOperationDate() {
        return operationDate;
    }

    public void setOperationDate(Date operationDate) {
        this.operationDate = operationDate;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Good getGood() {
        return good;
    }

    public void setGood(Good good) {
        this.good = good;
    }

    public Requisition getRequisition() {
        return requisition;
    }

    public void setRequisition(Requisition requisition) {
        this.requisition = requisition;
    }

   

 

    public Services getServices() {
        return services;
    }

    public void setServices(Services services) {
        this.services = services;
    }

    
    
    
    
    
}
