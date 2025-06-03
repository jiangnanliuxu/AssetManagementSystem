package com.mashang.asset.domain.entity;


import java.util.Date;

public class AssetPurchase {

  private Long purchaseId;
  private String assetName;
  private Long submitStatus;
  private Long auditStatus;
  private Long storageStatus;
  private Double purchasePrice;
  private Double salePrice;
  private Long purchaseQuantity;
  private Long storageQuantity;
  private String classification;
  private String specification;
  private String model;
  private String size;
  private String quality;
  private String usableRange;
  private String defaultRepository;
  private Long supplierId;
  private Date createTime;
  private String createBy;
  private Date updateTime;
  private String updateBy;
  private String measuringUnit;
  private String packingUnit;
  private String purchaseReason;


  public Long getPurchaseId() {
    return purchaseId;
  }

  public void setPurchaseId(Long purchaseId) {
    this.purchaseId = purchaseId;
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


  public Double getPurchasePrice() {
    return purchasePrice;
  }

  public void setPurchasePrice(Double purchasePrice) {
    this.purchasePrice = purchasePrice;
  }


  public Double getSalePrice() {
    return salePrice;
  }

  public void setSalePrice(Double salePrice) {
    this.salePrice = salePrice;
  }


  public Long getPurchaseQuantity() {
    return purchaseQuantity;
  }

  public void setPurchaseQuantity(Long purchaseQuantity) {
    this.purchaseQuantity = purchaseQuantity;
  }


  public Long getStorageQuantity() {
    return storageQuantity;
  }

  public void setStorageQuantity(Long storageQuantity) {
    this.storageQuantity = storageQuantity;
  }


  public String getClassification() {
    return classification;
  }

  public void setClassification(String classification) {
    this.classification = classification;
  }


  public String getSpecification() {
    return specification;
  }

  public void setSpecification(String specification) {
    this.specification = specification;
  }


  public String getModel() {
    return model;
  }

  public void setModel(String model) {
    this.model = model;
  }


  public String getSize() {
    return size;
  }

  public void setSize(String size) {
    this.size = size;
  }


  public String getQuality() {
    return quality;
  }

  public void setQuality(String quality) {
    this.quality = quality;
  }


  public String getUsableRange() {
    return usableRange;
  }

  public void setUsableRange(String usableRange) {
    this.usableRange = usableRange;
  }


  public String getDefaultRepository() {
    return defaultRepository;
  }

  public void setDefaultRepository(String defaultRepository) {
    this.defaultRepository = defaultRepository;
  }


  public Long getSupplierId() {
    return supplierId;
  }

  public void setSupplierId(Long supplierId) {
    this.supplierId = supplierId;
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


  public String getMeasuringUnit() {
    return measuringUnit;
  }

  public void setMeasuringUnit(String measuringUnit) {
    this.measuringUnit = measuringUnit;
  }


  public String getPackingUnit() {
    return packingUnit;
  }

  public void setPackingUnit(String packingUnit) {
    this.packingUnit = packingUnit;
  }


  public String getPurchaseReason() {
    return purchaseReason;
  }

  public void setPurchaseReason(String purchaseReason) {
    this.purchaseReason = purchaseReason;
  }

}
