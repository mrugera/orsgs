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
public class ReturnTable {
    @Id
    private String returnCode;
    private Double quantityReturned;
    private String reasonforreturn;
    private String stateofreturn;
    private String returndecision;
    private String logisticApprovalName;
    @Temporal(javax.persistence.TemporalType.DATE)
    private Date approvalDate;
    @ManyToOne
    @JoinColumn(name = "goodreqid")
    private RequestCartList requestcartlist;
    
    public String getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(String returnCode) {
        this.returnCode = returnCode;
    }

    public Double getQuantityReturned() {
        return quantityReturned;
    }

    public void setQuantityReturned(Double quantityReturned) {
        this.quantityReturned = quantityReturned;
    }

    public String getReasonforreturn() {
        return reasonforreturn;
    }

    public void setReasonforreturn(String reasonforreturn) {
        this.reasonforreturn = reasonforreturn;
    }

    public String getStateofreturn() {
        return stateofreturn;
    }

    public void setStateofreturn(String stateofreturn) {
        this.stateofreturn = stateofreturn;
    }

    public String getReturndecision() {
        return returndecision;
    }

    public void setReturndecision(String returndecision) {
        this.returndecision = returndecision;
    }

    public RequestCartList getRequestcartlist() {
        return requestcartlist;
    }

    public void setRequestcartlist(RequestCartList requestcartlist) {
        this.requestcartlist = requestcartlist;
    }

    public String getLogisticApprovalName() {
        return logisticApprovalName;
    }

    public void setLogisticApprovalName(String logisticApprovalName) {
        this.logisticApprovalName = logisticApprovalName;
    }

    public Date getApprovalDate() {
        return approvalDate;
    }

    public void setApprovalDate(Date approvalDate) {
        this.approvalDate = approvalDate;
    }


    
    
}
