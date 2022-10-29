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
public class ReturnCart {
    @Id
    private String returnCode;
    private Date returnDate;
    private String returnDecision;
    private String departmentApproval;
    private String logisticApproval;
    private String seoApproval;
    private String deptComment;
    @ManyToOne
    @JoinColumn(name = "empID")
    private Employee employee;

    public String getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(String returnCode) {
        this.returnCode = returnCode;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public String getReturnDecision() {
        return returnDecision;
    }

    public void setReturnDecision(String returnDecision) {
        this.returnDecision = returnDecision;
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

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    
    
    
    

}
