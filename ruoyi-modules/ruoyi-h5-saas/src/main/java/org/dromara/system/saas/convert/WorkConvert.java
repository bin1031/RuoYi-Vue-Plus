package org.dromara.system.saas.convert;

import cn.hutool.json.JSONUtil;
import com.luban.api.entity.Work;
import com.luban.api.vo.WorkVO;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Work 转换器
 *
 * @author WeiHongBin
 */
public class WorkConvert {


    public static WorkVO toVO(Work entity) {
        WorkVO vo = new WorkVO();
        BeanUtils.copyProperties(entity, vo);
        if (!StringUtils.isEmpty(entity.getPages())) {
            vo.setPages(JSONUtil.parseArray(entity.getPages()));
        }
        return vo;
    }


    public static List<WorkVO> toVO(List<Work> entitys) {
        List<WorkVO> workVOS = new ArrayList<>();
        for (Work entity : entitys) {
            workVOS.add(toVO(entity));
        }
        return workVOS;
    }

    public static Work toEntity(WorkVO vo) {
        Work work = new Work();
        BeanUtils.copyProperties(vo, work);
        if (!CollectionUtils.isEmpty(vo.getPages())) {
            work.setPages(JSONUtil.toJsonStr(vo.getPages()));
        }
        return work;
    }


}
