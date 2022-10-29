/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Domain;

import java.util.Date;
import java.util.List;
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
public class RequestCart {
    @Id
    private String requestCode;
    private String requestDate;
    private String requestStatus;
    private String departmentApproval;
    private String logisticApproval;
    private String seoApproval;
    private String deptComment;
    private String appliComment;
    private String deptApprovalName;
    private String logisticApprovalName;
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date requestDateMade;
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date deptConfirDate;
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date logisticConfirmDate;
//    @OneToMany(mappedBy = "requestcartlist")
//    private List<RequestCartList> requestcartlist;
    @ManyToOne
    @JoinColumn(name = "applicantID")
    private Employee employee;

    public String getRequestCode() {
        return requestCode;
    }

    public void setRequestCode(String requestCode) {
        this.requestCode = requestCode;
    }

    public String getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(String requestDate) {
        this.requestDate = requestDate;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(String requestStatus) {
        this.requestStatus = requestStatus;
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

    public String getSeoApproval() {
        return seoApproval;
    }

    public void setSeoApproval(String seoApproval) {
        this.seoApproval = seoApproval;
    }

    public String getDeptComment() {
        return deptComment;
    }

    public void setDeptComment(String deptComment) {
        this.deptComment = deptComment;
    }

//    public List<RequestCartList> getRequestcartlist() {
//        return requestcartlist;
//    }
//
//    public void setRequestcartlist(List<RequestCartList> requestcartlist) {
//        this.requestcartlist = requestcartlist;
//    }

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

    public String getAppliComment() {
        return appliComment;
    }

    public void setAppliComment(String appliComment) {
        this.appliComment = appliComment;
    }

    public Date getRequestDateMade() {
        return requestDateMade;
    }

    public void setRequestDateMade(Date requestDateMade) {
        this.requestDateMade = requestDateMade;
    }

    public Date getDeptConfirDate() {
        return deptConfirDate;
    }

    public void setDeptConfirDate(Date deptConfirDate) {
        this.deptConfirDate = deptConfirDate;
    }

    public Date getLogisticConfirmDate() {
        return logisticConfirmDate;
    }

    public void setLogisticConfirmDate(Date logisticConfirmDate) {
        this.logisticConfirmDate = logisticConfirmDate;
    }
   
 
    
    
    
}
