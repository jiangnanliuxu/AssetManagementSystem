package com.mashang.asset.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.mashang.asset.domain.entity.AssetDetail;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.parameter.*;
import com.mashang.asset.domain.query.PurchaseStatus;
import com.mashang.asset.mapper.AssetDetailMapper;
import com.mashang.asset.mapper.AssetPurchaseMapper;
import com.mashang.asset.service.IAssetPurchaseService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class AssetPurchaseServiceImpl extends ServiceImpl<AssetPurchaseMapper, AssetPurchase>
        implements IAssetPurchaseService {

    @Autowired
    private AssetPurchaseMapper assetPurchaseMapper;

    @Autowired
    private AssetDetailMapper assetDetailMapper;

    // 新增资产采购
    @Override
    public int addAssetPurchase(AssetPurchaseAddParameter addParameter) {
        LambdaQueryWrapper<AssetPurchase> qw = new LambdaQueryWrapper<>();
        qw.eq(AssetPurchase::getAssetName,addParameter.getAssetName());
        if(assetPurchaseMapper.exists(qw)){
            throw new RuntimeException("采购名称已存在");
        }
        if (addParameter.getWarehouseId() == null) {
            throw new RuntimeException("仓库ID不能为空");
        }
        if (addParameter.getUnitId() == null) {
            throw new RuntimeException("单位ID不能为空");
        }
        AssetPurchase assetPurchase = new AssetPurchase();
        BeanUtils.copyProperties(addParameter,assetPurchase);
        return assetPurchaseMapper.insert(assetPurchase);
    }

    //导入供应商
    @Override
    public List<AssetPurchaseSupplierListParameter>  page(List<String> supplierName) {

        return assetPurchaseMapper.page(supplierName);

    }

    @Override
    public List<AssetWarehouseUnitListParameter> pageName(List<String> unitName, List<String> warehouseName) {
        return assetPurchaseMapper.pageName(unitName,warehouseName);
    }

    @Override
    public Page<AssetPurchaseListParameter> toPage(String assetName, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum,pageSize);
        List<AssetPurchaseListParameter> assetPurchaseListParameters = assetPurchaseMapper.toPage(assetName);
        Page<AssetPurchaseListParameter> pageVo = new Page<>();
        PageInfo<AssetPurchaseListParameter> pageInfo = new PageInfo<>(assetPurchaseListParameters);
        pageVo.setTotal(pageInfo.getTotal());
        pageVo.setRecords(assetPurchaseListParameters);
        return pageVo;
    }


    // 5.2.3 提交审核
    @Override
    @Transactional
    public int submitForReview(List<Long> assetPurchaseIds) {
        if (assetPurchaseIds == null || assetPurchaseIds.isEmpty()) {
            throw new RuntimeException("请选择要提交的采购项");
        }

        List<Long> validIds = assetPurchaseMapper.selectValidIds(assetPurchaseIds);
        if(validIds.size() < assetPurchaseIds.size()){
            List<Long> invalidIds = new ArrayList<>(assetPurchaseIds);
            invalidIds.removeAll(validIds);
            throw new RuntimeException("ID无效: " + invalidIds);
        }

        List<AssetPurchase> purchases = assetPurchaseMapper.selectSubmitStatus(assetPurchaseIds);
        for (AssetPurchase assetPurchase : purchases){
            if(assetPurchase.getSubmitStatus() == 1){
                throw new RuntimeException("采购项【"+ assetPurchase.getAssetName() + "】已提交，不能重复提交");
            }
            if (assetPurchase.getAuditStatus() == 1 || assetPurchase.getStorageStatus() == 1){
                throw new RuntimeException("采购项【" + assetPurchase.getAssetName() + "】已审核或入库 不能提交");
            }
            if(assetPurchase.getOpinion() == 1){
                throw new RuntimeException("采购项【"+ assetPurchase.getAssetName() + "】未通过审核，不能提交");
            }
        }

        return assetPurchaseMapper.batchUpdateSubmitStatus(assetPurchaseIds, 1L);
    }

    // 5.2.4 资产入库
    @Override
    @Transactional
    public int toStorage(AssetStorageInfo storageInfo) {


        if (storageInfo.getStorageQuantity() == null || storageInfo.getStorageQuantity() <= 0) {
            throw new RuntimeException("入库数量必须大于0");
        }
        if (storageInfo.getAssetPurchaseId() == null) {
            throw new RuntimeException("采购ID不能为空");
        }


        AssetStorageInfo status = assetPurchaseMapper.selectStatusById(storageInfo.getAssetPurchaseId());

        if (!"1".equals(status.getSubmitStatus())) {
            throw new RuntimeException("资产未提交，无法入库");
        }

        if (!"1".equals(status.getAuditStatus())) {
            throw new RuntimeException("只有已审核的记录才能入库");
        }

        if (!"1".equals(status.getOpinion())) {
            throw new RuntimeException("只有审核通过的记录才能入库");
        }

        if ("1".equals(status.getStorageStatus())) {
            throw new RuntimeException("该资产已完全入库，请勿重复入库");
        }

        // 详细表单新增
        AssetDetail assetDetail = new AssetDetail();
        AssetPurchase assetPurchase = assetPurchaseMapper.selectById(storageInfo.getAssetPurchaseId());
        assetDetail.setAssetName(assetPurchase.getAssetName());
        assetDetail.setPurchasePrice(storageInfo.getPurchasePrice());
        assetDetail.setUnit(assetPurchase.getMeasuringUnit());
        assetDetail.setPurchaseDate(storageInfo.getPurchaseDate());
        assetDetail.setAssetPurchaseId(assetPurchase.getAssetPurchaseId());
        assetDetailMapper.insert(assetDetail);

        return assetPurchaseMapper.updateStorageStatus(storageInfo);
    }

    @Override
    public int submitAsset(Long assetPurchaseId) {
        if (assetPurchaseId == null) {
            throw new RuntimeException("采购ID不能为空");
        }

        // 检查是否已提交
        AssetPurchase record = assetPurchaseMapper.selectById(assetPurchaseId);
        if ("1".equals(record.getSubmitStatus())) {
            throw new RuntimeException("该资产已提交，请勿重复操作");
        }

        return assetPurchaseMapper.updateSubmitStatus(assetPurchaseId, "1");
    }

    @Override
    public int auditAsset(Long assetPurchaseId) {
        if (assetPurchaseId == null) {
            throw new RuntimeException("采购ID不能为空");
        }

        // 检查是否已提交
        AssetPurchase record = assetPurchaseMapper.selectById(assetPurchaseId);
        if (!"1".equals(record.getSubmitStatus())) {
            throw new RuntimeException("资产未提交，无法审核");
        }

        // 检查是否已审核
        if ("1".equals(record.getAuditStatus())) {
            throw new RuntimeException("该资产已审核，请勿重复操作");
        }

        return assetPurchaseMapper.updateAuditStatus(assetPurchaseId, "1");
    }


}
