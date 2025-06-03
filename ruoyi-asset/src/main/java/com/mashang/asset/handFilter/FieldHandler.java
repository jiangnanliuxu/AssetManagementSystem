package com.mashang.asset.handFilter;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import static com.ruoyi.common.constant.Constants.SYSTEM_USERNAME;

@Component
public class FieldHandler implements MetaObjectHandler {
    /**
     * 插入时的填充策略
     *
     * @param metaObject
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        this.setFieldValByName("createTime", DateUtils.getNowDate(), metaObject);
        try {
            this.setFieldValByName("createBy", SecurityUtils.getLoginUser().getUsername(), metaObject);
        }catch ( Exception e){
            this.setFieldValByName("createBy",SYSTEM_USERNAME, metaObject);
        }
    }

    /**
     * 更新时的填充策略
     *
     * @param metaObject
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        this.setFieldValByName("updateTime", DateUtils.getNowDate(), metaObject);
        try {
            this.setFieldValByName("updateBy", SecurityUtils.getLoginUser().getUsername(), metaObject);
        }catch ( Exception e){
            this.setFieldValByName("updateBy",SYSTEM_USERNAME, metaObject);
        }
    }

}
