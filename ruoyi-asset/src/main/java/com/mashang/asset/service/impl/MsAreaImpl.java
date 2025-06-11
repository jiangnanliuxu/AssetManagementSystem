package com.mashang.asset.service.impl;



import com.mashang.asset.domain.vo.ProvinceVo;
import com.mashang.asset.mapper.AreaMapper;
import com.mashang.asset.service.IMsAreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MsAreaImpl implements IMsAreaService {

    @Autowired
    private AreaMapper areaMapper;

    @Override
    public List<ProvinceVo> searchArea() {
        return areaMapper.searchArea();
    }
}
