package com.mashang.asset.domain.entity;


import java.util.Date;

public class AssetCategory {

  private Long categoryId;
  private String categoryName;
  private String categoryCode;
  private String specification;
  private String model;
  private String size;
  private String quality;
  private String usableRange;
  private String defaultRepository;
  private Double purchasePrice;
  private Double salesPrice;
  private String materialImags;
  private Long supplierId;
  private Date createTime;
  private String createBy;
  private Date updateTime;
  private String updateBy;
  private String materialDiagram;
  private Long status;


  public Long getCategoryId() {
    return categoryId;
  }

  public void setCategoryId(Long categoryId) {
    this.categoryId = categoryId;
  }


  public String getCategoryName() {
    return categoryName;
  }

  public void setCategoryName(String categoryName) {
    this.categoryName = categoryName;
  }


  public String getCategoryCode() {
    return categoryCode;
  }

  public void setCategoryCode(String categoryCode) {
    this.categoryCode = categoryCode;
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


  public Double getPurchasePrice() {
    return purchasePrice;
  }

  public void setPurchasePrice(Double purchasePrice) {
    this.purchasePrice = purchasePrice;
  }


  public Double getSalesPrice() {
    return salesPrice;
  }

  public void setSalesPrice(Double salesPrice) {
    this.salesPrice = salesPrice;
  }


  public String getMaterialImags() {
    return materialImags;
  }

  public void setMaterialImags(String materialImags) {
    this.materialImags = materialImags;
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


  public String getMaterialDiagram() {
    return materialDiagram;
  }

  public void setMaterialDiagram(String materialDiagram) {
    this.materialDiagram = materialDiagram;
  }


  public Long getStatus() {
    return status;
  }

  public void setStatus(Long status) {
    this.status = status;
  }

}
