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

/**
 *
 * @author ElitBook
 */
@Entity
public class RequisitionServiceCart {
    @Id
     private String requiServNum;
    private Date requisitionDate;
    private String departmentApproval;
    private String deptComment;
    private String logisticApproval;
    private String dafApproval;
    private String seoApproval;
    private String requisitionLastDecision;
    private Date deliveryDate;
    private String deptApprovalName;
    private String logisticApprovalName;
    private String dafApprovalName;
    private String seoApprovalName;
    private String appliComment;
    
    @ManyToOne
    @JoinColumn(name = "appliID")
    private Employee employee;

    public String getRequiServNum() {
        return requiServNum;
    }

    public void setRequiServNum(String RequiServNum) {
        this.requiServNum = RequiServNum;
    }

    public Date getRequisitionDate() {
        return requisitionDate;
    }

    public void setRequisitionDate(Date requisitionDate) {
        this.requisitionDate = requisitionDate;
    }

    public String getDepartmentApproval() {
        return departmentApproval;
    }

    public void setDepartmentApproval(String departmentApproval) {
        this.departmentApproval = departmentApproval;
    }

    public String getDeptComment() {
        return deptComment;
    }

    public void setDeptComment(String deptComment) {
        this.deptComment = deptComment;
    }

    public String getLogisticApproval() {
        return logisticApproval;
    }

    public void setLogisticApproval(String logisticApproval) {
        this.logisticApproval = logisticApproval;
    }

    public String getDafApproval() {
        return dafApproval;
    }

    public void setDafApproval(String dafApproval) {
        this.dafApproval = dafApproval;
    }

    public String getSeoApproval() {
        return seoApproval;
    }

    public void setSeoApproval(String seoApproval) {
        this.seoApproval = seoApproval;
    }

    public String getRequisitionLastDecision() {
        return requisitionLastDecision;
    }

    public void setRequisitionLastDecision(String requisitionLastDecision) {
        this.requisitionLastDecision = requisitionLastDecision;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getDeptApprovalName() {
        return deptApprovalName;
    }

    public void setDeptApprovalName(String deptApprovalName) {
        this.deptApprovalName = deptApprovalName;
    }

    public String getLogisticApprovalName() {
        return logisticApprovalName;
    }

    public void setLogisticApprovalName(String logisticApprovalName) {
        this.logisticApprovalName = logisticApprovalName;
    }

    public String getDafApprovalName() {
        return dafApprovalName;
    }

    public void setDafApprovalName(String dafApprovalName) {
        this.dafApprovalName = dafApprovalName;
    }

    public String getSeoApprovalName() {
        return seoApprovalName;
    }

    public void setSeoApprovalName(String seoApprovalName) {
        this.seoApprovalName = seoApprovalName;
    }

    public String getAppliComment() {
        return appliComment;
    }

    public void setAppliComment(String appliComment) {
        this.appliComment = appliComment;
    }
    
    
    
    
    
}
