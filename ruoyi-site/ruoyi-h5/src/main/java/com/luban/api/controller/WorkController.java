package com.luban.api.controller;


import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dromara.md.form.api.constant.BaseConstant;
import com.dromara.md.form.utils.TenantHelper;
import com.luban.api.convert.WorkConvert;
import com.luban.api.dto.WorkCreateDTO;
import com.luban.api.dto.WorkQueryDTO;
import com.luban.api.dto.WorkUpdateDTO;
import com.luban.api.dto.query.H5ProjectQueryDTO;
import com.luban.api.entity.H5Project;
import com.luban.api.entity.Work;
import com.luban.api.service.H5ProjectService;
import com.luban.api.service.WorkService;
import com.luban.api.vo.WorkVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 前端控制器
 * </p>
 * <p>
 * 由于业务都非常简单，并没有把业务代码下沉到 service 层
 *
 * @author WeiHongBin
 */
@RestController
@RequestMapping("/works")
@Tag(name = "作品管理", description = "作品管理")
@Slf4j
public class WorkController {

    @Autowired
    private H5ProjectService h5ProjectService;

    @Autowired
    private WorkService workService;

    @Operation(summary = "分页查询works")
    @GetMapping("/page")
    public IPage<H5Project> listWorks(@Valid H5ProjectQueryDTO dto) {
        if (dto.getIsTemplate()) {
            return TenantHelper.dynamic(BaseConstant.TplTenantId, () -> h5ProjectService.pageH5Projects(dto));
        } else {
            return h5ProjectService.pageH5Projects(dto);
        }
    }

}

