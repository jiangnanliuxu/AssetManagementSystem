package com.mashang.asset.service;


import com.mashang.asset.domain.vo.ProvinceVo;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IMsAreaService {
    // 查询区域模块
    List<ProvinceVo> searchArea();
}
