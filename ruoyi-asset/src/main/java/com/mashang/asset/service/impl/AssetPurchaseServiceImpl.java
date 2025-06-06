package com.mashang.asset.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.mashang.asset.domain.entity.AssetPurchase;
import com.mashang.asset.domain.parameter.AssetPurchaseAddParameter;
import com.mashang.asset.domain.parameter.AssetPurchaseSupplierListParameter;
import com.mashang.asset.mapper.AssetPurchaseMapper;
import com.mashang.asset.service.IAssetPurchaseService;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetPurchaseServiceImpl extends ServiceImpl<AssetPurchaseMapper, AssetPurchase>
        implements IAssetPurchaseService {

    @Autowired
    private AssetPurchaseMapper assetPurchaseMapper;

    // 新增资产采购
    @Override
    public int addAssetPurchase(AssetPurchaseAddParameter addParameter) {
        LambdaQueryWrapper<AssetPurchase> qw = new LambdaQueryWrapper<>();
        qw.eq(AssetPurchase::getAssetName,addParameter.getAssetName());
        if(assetPurchaseMapper.exists(qw)){
            throw new SecurityException("采购名称已存在");
        }
        AssetPurchase assetPurchase = new AssetPurchase();
        BeanUtils.copyProperties(addParameter,assetPurchase);
        return assetPurchaseMapper.insert(assetPurchase);
    }

    @Override
    public Page<AssetPurchaseSupplierListParameter> page(Long supplierId, Integer pageNum, Integer pageSize) {

        PageHelper.startPage(pageNum,pageSize);
        List<AssetPurchaseSupplierListParameter> list =assetPurchaseMapper.page(supplierId);
        Page<AssetPurchaseSupplierListParameter> pageVo = new Page<>();
        PageInfo<AssetPurchaseSupplierListParameter> pageInfo = new PageInfo<>();
        pageVo.setTotal(pageInfo.getTotal());
        pageVo.setRecords(list);
        return pageVo;

    }



}
