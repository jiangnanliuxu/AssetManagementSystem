package com.sample;


import java.util.Date;



public class AssetAudit {

  private Long auditId;
  private Long assetPurchaseId;
  private String assetName;
  private Long submitStatus;
  private Long auditStatus;
  private Long storageStatus;
  private Double price;
  private Long quantity;
  private String model;
  private String specification;
  private Date createTime;
  private String createBy;
  private Date updateTime;
  private String updateBy;
  private String opinion;
  private String delFlag;


  public Long getAuditId() {
    return auditId;
  }

  public void setAuditId(Long auditId) {
    this.auditId = auditId;
  }


  public Long getAssetPurchaseId() {
    return assetPurchaseId;
  }

  public void setAssetPurchaseId(Long assetPurchaseId) {
    this.assetPurchaseId = assetPurchaseId;
  }


  public String getAssetName() {
    return assetName;
  }

  public void setAssetName(String assetName) {
    this.assetName = assetName;
  }


  public Long getSubmitStatus() {
    return submitStatus;
  }

  public void setSubmitStatus(Long submitStatus) {
    this.submitStatus = submitStatus;
  }


  public Long getAuditStatus() {
    return auditStatus;
  }

  public void setAuditStatus(Long auditStatus) {
    this.auditStatus = auditStatus;
  }


  public Long getStorageStatus() {
    return storageStatus;
  }

  public void setStorageStatus(Long storageStatus) {
    this.storageStatus = storageStatus;
  }


  public Double getPrice() {
    return price;
  }

  public void setPrice(Double price) {
    this.price = price;
  }


  public Long getQuantity() {
    return quantity;
  }

  public void setQuantity(Long quantity) {
    this.quantity = quantity;
  }


  public String getModel() {
    return model;
  }

  public void setModel(String model) {
    this.model = model;
  }


  public String getSpecification() {
    return specification;
  }

  public void setSpecification(String specification) {
    this.specification = specification;
  }


  public Date getCreateTime() {
    return createTime;
  }

  public void setCreateTime(Date createTime) {
    this.createTime = createTime;
  }


  public String getCreateBy() {
    return createBy;
  }

  public void setCreateBy(String createBy) {
    this.createBy = createBy;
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


  public String getOpinion() {
    return opinion;
  }

  public void setOpinion(String opinion) {
    this.opinion = opinion;
  }


  public String getDelFlag() {
    return delFlag;
  }

  public void setDelFlag(String delFlag) {
    this.delFlag = delFlag;
  }

}
