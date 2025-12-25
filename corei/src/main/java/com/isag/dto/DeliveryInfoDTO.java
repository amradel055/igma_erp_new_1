/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.dto;

/**
 *
 */
public class DeliveryInfoDTO extends BaseEntityDTO {

    private String name;
    private String mobile;
    private Integer age;
    private String address;
    private String nationalNum;
    private String carNum;
    private String remark;

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (getIndex() != null ? getIndex().hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DeliveryInfoDTO)) {
            return false;
        }
        DeliveryInfoDTO other = (DeliveryInfoDTO) object;
        if ((this.getIndex() == null && other.getIndex() != null) || (this.getIndex() != null && !this.getIndex().equals(other.getIndex()))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return name + " " + nationalNum + " " + mobile + " " + carNum + "" + remark + "" + address;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the mobile
     */
    public String getMobile() {
        return mobile;
    }

    /**
     * @param mobile the mobile to set
     */
    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    /**
     * @return the age
     */
    public Integer getAge() {
        return age;
    }

    /**
     * @param age the age to set
     */
    public void setAge(Integer age) {
        this.age = age;
    }

    /**
     * @return the address
     */
    public String getAddress() {
        return address;
    }

    /**
     * @param address the address to set
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * @return the nationalNum
     */
    public String getNationalNum() {
        return nationalNum;
    }

    /**
     * @param nationalNum the nationalNum to set
     */
    public void setNationalNum(String nationalNum) {
        this.nationalNum = nationalNum;
    }

    /**
     * @return the carNum
     */
    public String getCarNum() {
        return carNum;
    }

    /**
     * @param carNum the carNum to set
     */
    public void setCarNum(String carNum) {
        this.carNum = carNum;
    }

    /**
     * @return the remark
     */
    public String getRemark() {
        return remark;
    }

    /**
     * @param remark the remark to set
     */
    public void setRemark(String remark) {
        this.remark = remark;
    }

}
