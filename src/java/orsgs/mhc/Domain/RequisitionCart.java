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
public class RequisitionCart {

    @Id
    private String requisitionNum;
    private Date requisitionDate;
    private String departmentApproval;
    private String deptComment;
    private String appliComment;
//    private String logisticApproval;
    private String dafApproval;
    private String seoApproval;
    private String deptApprovalName;
    private String dafApprovalName;
    private String seoApprovalName;
    private String requisitionLastDecision;
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date deptconfDate;
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date dafconfDate;
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date seoconfDate;
    @ManyToOne
    @JoinColumn(name = "appliID")
    private Employee employee;

    public String getRequisitionNum() {
        return requisitionNum;
    }

    public void setRequisitionNum(String requisitionNum) {
        this.requisitionNum = requisitionNum;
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

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public String getRequisitionLastDecision() {
        return requisitionLastDecision;
    }

    public void setRequisitionLastDecision(String requisitionLastDecision) {
        this.requisitionLastDecision = requisitionLastDecision;
    }

    public String getDeptComment() {
        return deptComment;
    }

    public void setDeptComment(String deptComment) {
        this.deptComment = deptComment;
    }

    public String getAppliComment() {
        return appliComment;
    }

    public void setAppliComment(String appliComment) {
        this.appliComment = appliComment;
    }

    public String getDeptApprovalName() {
        return deptApprovalName;
    }

    public void setDeptApprovalName(String deptApprovalName) {
        this.deptApprovalName = deptApprovalName;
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

    public Date getDeptconfDate() {
        return deptconfDate;
    }

    public void setDeptconfDate(Date deptconfDate) {
        this.deptconfDate = deptconfDate;
    }

    public Date getDafconfDate() {
        return dafconfDate;
    }

    public void setDafconfDate(Date dafconfDate) {
        this.dafconfDate = dafconfDate;
    }

    public Date getSeoconfDate() {
        return seoconfDate;
    }

    public void setSeoconfDate(Date seoconfDate) {
        this.seoconfDate = seoconfDate;
    }

}
