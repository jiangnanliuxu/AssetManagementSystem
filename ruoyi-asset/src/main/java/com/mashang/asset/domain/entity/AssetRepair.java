package com.mashang.asset.domain.entity;


import java.util.Date;

public class AssetRepair {

  private Long repairId;
  private Long assetId;
  private String assetName;
  private String assetCategory;
  private String assetWarehouse;
  private Long repairUserId;
  private String repairUser;
  private Date createTime;
  private String createBy;
  private Date updateTime;
  private String updateBy;


  public Long getRepairId() {
    return repairId;
  }

  public void setRepairId(Long repairId) {
    this.repairId = repairId;
  }


  public Long getAssetId() {
    return assetId;
  }

  public void setAssetId(Long assetId) {
    this.assetId = assetId;
  }


  public String getAssetName() {
    return assetName;
  }

  public void setAssetName(String assetName) {
    this.assetName = assetName;
  }


  public String getAssetCategory() {
    return assetCategory;
  }

  public void setAssetCategory(String assetCategory) {
    this.assetCategory = assetCategory;
  }


  public String getAssetWarehouse() {
    return assetWarehouse;
  }

  public void setAssetWarehouse(String assetWarehouse) {
    this.assetWarehouse = assetWarehouse;
  }


  public Long getRepairUserId() {
    return repairUserId;
  }

  public void setRepairUserId(Long repairUserId) {
    this.repairUserId = repairUserId;
  }


  public String getRepairUser() {
    return repairUser;
  }

  public void setRepairUser(String repairUser) {
    this.repairUser = repairUser;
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

}
