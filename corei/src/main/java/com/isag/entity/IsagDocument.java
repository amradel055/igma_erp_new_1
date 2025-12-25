/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.entity;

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
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author AhmedEssam
 */
@Entity
@Table(name = "isag_document")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "IsagDocument.findAll", query = "SELECT i FROM IsagDocument i")
    , @NamedQuery(name = "IsagDocument.findById", query = "SELECT i FROM IsagDocument i WHERE i.id = :id")
    , @NamedQuery(name = "IsagDocument.findByCreationDate", query = "SELECT i FROM IsagDocument i WHERE i.creationDate = :creationDate")
    , @NamedQuery(name = "IsagDocument.findByModificationDate", query = "SELECT i FROM IsagDocument i WHERE i.modificationDate = :modificationDate")
    , @NamedQuery(name = "IsagDocument.findByType", query = "SELECT i FROM IsagDocument i WHERE i.type = :type")
    , @NamedQuery(name = "IsagDocument.findByDocumentName", query = "SELECT i FROM IsagDocument i WHERE i.documentName = :documentName")
    , @NamedQuery(name = "IsagDocument.findByIdentityId", query = "SELECT i FROM IsagDocument i WHERE i.identityId = :identityId")})
public class IsagDocument extends BaseEntity {

    @Column(name = "type")
    private Integer type;
    @Size(max = 450)
    @Column(name = "document_name")
    private String documentName;
    @Column(name = "identity id")
    private Integer identityId;
    @JoinColumn(name = "branch_id", referencedColumnName = "id")
    @ManyToOne
    private Branch branchId;

    public IsagDocument() {
    }

    public IsagDocument(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public Integer getIdentityId() {
        return identityId;
    }

    public void setIdentityId(Integer identityId) {
        this.identityId = identityId;
    }

    public Branch getBranchId() {
        return branchId;
    }

    public void setBranchId(Branch branchId) {
        this.branchId = branchId;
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
        if (!(object instanceof IsagDocument)) {
            return false;
        }
        IsagDocument other = (IsagDocument) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.entity.IsagDocument[ id=" + id + " ]";
    }
    
}
