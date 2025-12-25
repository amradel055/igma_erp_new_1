/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

import java.util.List;


public class AdditionsGroupDTO extends BaseEntityDTO {

    private String name;
    private List<AddtionsDTO>addtionsDTOList ;


    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AdditionsGroupDTO)) {
            return false;
        }
        AdditionsGroupDTO other = (AdditionsGroupDTO) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return name + " " + name;
    }

    /**
     * @return the addtionsDTOList
     */
    public List<AddtionsDTO> getAddtionsDTOList() {
        return addtionsDTOList;
    }

    /**
     * @param addtionsDTOList the addtionsDTOList to set
     */
    public void setAddtionsDTOList(List<AddtionsDTO> addtionsDTOList) {
        this.addtionsDTOList = addtionsDTOList;
    }



}
