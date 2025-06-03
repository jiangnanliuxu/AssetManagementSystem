package com.mashang.asset.domain.entity;


import java.util.Date;

public class AssetOperation {

  private Long operationId;
  private String assetName;
  private Double purchasePrice;
  private String unit;
  private Date purchaseDate;
  private Long outboundStatus;
  private Long assetStatus;
  private String user;
  private Date createTime;
  private String creatBy;
  private Date updateTime;
  private String updateBy;


  public Long getOperationId() {
    return operationId;
  }

  public void setOperationId(Long operationId) {
    this.operationId = operationId;
  }


  public String getAssetName() {
    return assetName;
  }

  public void setAssetName(String assetName) {
    this.assetName = assetName;
  }


  public Double getPurchasePrice() {
    return purchasePrice;
  }

  public void setPurchasePrice(Double purchasePrice) {
    this.purchasePrice = purchasePrice;
  }


  public String getUnit() {
    return unit;
  }

  public void setUnit(String unit) {
    this.unit = unit;
  }


  public Date getPurchaseDate() {
    return purchaseDate;
  }

  public void setPurchaseDate(Date purchaseDate) {
    this.purchaseDate = purchaseDate;
  }


  public Long getOutboundStatus() {
    return outboundStatus;
  }

  public void setOutboundStatus(Long outboundStatus) {
    this.outboundStatus = outboundStatus;
  }


  public Long getAssetStatus() {
    return assetStatus;
  }

  public void setAssetStatus(Long assetStatus) {
    this.assetStatus = assetStatus;
  }


  public String getUser() {
    return user;
  }

  public void setUser(String user) {
    this.user = user;
  }


  public Date getCreateTime() {
    return createTime;
  }

  public void setCreateTime(Date createTime) {
    this.createTime = createTime;
  }


  public String getCreatBy() {
    return creatBy;
  }

  public void setCreatBy(String creatBy) {
    this.creatBy = creatBy;
  }


  public Date getUpdateTime() {
    return updateTime;
  }

  public void setUpdateTime(Date updateTime) {
    this.updateTime = updateTime;
  }


  public String getUpdateBy() {
    return updateBy;
  }

  public void setUpdateBy(String updateBy) {
    this.updateBy = updateBy;
  }

}
