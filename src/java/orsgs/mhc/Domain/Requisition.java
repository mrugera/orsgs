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
public class Requisition {

    @Id
    private String requisitionCode;
    private String requisitionNumber;
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date deliveryDate;
    private Date requisitionDate;
    private Double quantity;
    private Double pricePerUNit;
    private String requisitionStatus;
    private String supplierName;
    private String supplierTelephone;
    private String departmentApproval;
    private String logisticApproval;
    @ManyToOne
    @JoinColumn(name = "empID")
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "goodCode")
    private Good good;

    @ManyToOne
    @JoinColumn(name = "serviceId")
    private Services services;

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public Double getPricePerUNit() {
        return pricePerUNit;
    }

    public void setPricePerUNit(Double pricePerUNit) {
        this.pricePerUNit = pricePerUNit;
    }

    public String getRequisitionNumber() {
        return requisitionNumber;
    }

    public void setRequisitionNumber(String requisitionNumber) {
        this.requisitionNumber = requisitionNumber;
    }

    public String getDepartmentApproval() {
        return departmentApproval;
    }

    public void setDepartmentApproval(String departmentApproval) {
        this.departmentApproval = departmentApproval;
    }

    public String getLogisticApproval() {
        return logisticApproval;
    }

    public void setLogisticApproval(String logisticApproval) {
        this.logisticApproval = logisticApproval;
    }

    public Good getGood() {
        return good;
    }

    public void setGood(Good good) {
        this.good = good;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public String getRequisitionCode() {
        return requisitionCode;
    }

    public void setRequisitionCode(String requisitionCode) {
        this.requisitionCode = requisitionCode;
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

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getRequisitionStatus() {
        return requisitionStatus;
    }

    public void setRequisitionStatus(String requisitionStatus) {
        this.requisitionStatus = requisitionStatus;
    }

    public Services getService() {
        return services;
    }

    public void setService(Services services) {
        this.services = services;
    }

}
