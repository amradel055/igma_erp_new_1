/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author AhmedEssam
 */
@Entity
@Table(name = "rsc_tender_rsc_accrual_deduction")
@XmlRootElement
public class RscTenderRscAccrualDeduction extends BaseEntity {

    @JoinColumn(name = "rsc_accrual_deduction_id", referencedColumnName = "id")
    @ManyToOne
    private RscAccrualDeduction rscAccrualDeductionId;
    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;
    @JoinColumn(name = "rsc_tender_id", referencedColumnName = "id")
    @ManyToOne
    private RscTender rscTenderId;
    @Column(name = "percentage")
    private BigDecimal percentage;

    public RscTenderRscAccrualDeduction() {
    }

    public RscTenderRscAccrualDeduction(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public RscAccrualDeduction getRscAccrualDeductionId() {
        return rscAccrualDeductionId;
    }

    public void setRscAccrualDeductionId(RscAccrualDeduction rscAccrualDeductionId) {
        this.rscAccrualDeductionId = rscAccrualDeductionId;
    }

    public Branch getBranchId() {
        return branchId;
    }

    public void setBranchId(Branch branchId) {
        this.branchId = branchId;
    }

    public RscTender getRscTenderId() {
        return rscTenderId;
    }

    public void setRscTenderId(RscTender rscTenderId) {
        this.rscTenderId = rscTenderId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RscTenderRscAccrualDeduction)) {
            return false;
        }
        RscTenderRscAccrualDeduction other = (RscTenderRscAccrualDeduction) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.entity.RscTenderRscAccrualDeduction[ id=" + id + " ]";
    }

    /**
     * @return the percentage
     */
    public BigDecimal getPercentage() {
        return percentage;
    }

    /**
     * @param percentage the percentage to set
     */
    public void setPercentage(BigDecimal percentage) {
        this.percentage = percentage;
    }
    
}
