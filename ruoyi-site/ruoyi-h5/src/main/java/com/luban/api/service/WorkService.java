package com.luban.api.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.luban.api.dto.WorkQueryDTO;
import com.luban.api.entity.Work;
import com.luban.api.vo.WorkVO;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author WeiHongBin
 * @since 2019-11-26
 */
public interface WorkService extends IService<Work> {

    /**
     * 分页查询作品列表
     *
     * @param dto 查询条件
     * @return 分页结果
     */
    IPage<WorkVO> pageWorks(WorkQueryDTO dto);

}
