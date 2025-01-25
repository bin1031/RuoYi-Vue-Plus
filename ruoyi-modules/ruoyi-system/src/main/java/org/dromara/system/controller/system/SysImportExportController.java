package org.dromara.system.controller.system;

import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.vo.SysExportColumnVo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 导入导出
 *
 * @author Toired
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/importExport")
public class SysImportExportController extends BaseController {

    /**
     * 查询导出列
     * @param className 全限定类名
     */
    @GetMapping("/columns")
    public R<List<SysExportColumnVo>> columns(@NotBlank(message = "全限定类名不能为空") String className) {
        return R.ok(SysExportColumnVo.parseExcelColumns(className));
    }

}
