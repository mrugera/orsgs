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
import javax.persistence.OneToOne;

/**
 *
 * @author ElitBook
 */
@Entity
public class ReturnCartList {

    @Id
    private String returnUUID;
    private String reasonforreturn;
    private Double quantityreturned;
    private String returnedState;

    @ManyToOne
    @JoinColumn(name = "returncartID")
    private ReturnCart returncart;

    @ManyToOne
    @JoinColumn(name = "itemNo")
    private RequestCartList requestcartlist;

    public String getReturnUUID() {
        return returnUUID;
    }

    public void setReturnUUID(String returnUUID) {
        this.returnUUID = returnUUID;
    }

    public String getReasonforreturn() {
        return reasonforreturn;
    }

    public void setReasonforreturn(String reasonforreturn) {
        this.reasonforreturn = reasonforreturn;
    }

    public Double getQuantityreturned() {
        return quantityreturned;
    }

    public void setQuantityreturned(Double quantityreturned) {
        this.quantityreturned = quantityreturned;
    }

    public String getReturnedState() {
        return returnedState;
    }

    public void setReturnedState(String returnedState) {
        this.returnedState = returnedState;
    }

    public ReturnCart getReturncart() {
        return returncart;
    }

    public void setReturncart(ReturnCart returncart) {
        this.returncart = returncart;
    }

    public RequestCartList getRequestcartlist() {
        return requestcartlist;
    }

    public void setRequestcartlist(RequestCartList requestcartlist) {
        this.requestcartlist = requestcartlist;
    }

}
