package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import lombok.Data;
import org.dromara.common.pdf.domain.PdfEntity;

/**
 * 示例PDF
 *
 * @author AprilWind
 */
@Data
@ExcelIgnoreUnannotated
public class AhhrfsPdfSampleVo extends PdfEntity {

    /**
     * 监管账户
     */
    private String svsActNo;

    /**
     * 子账户
     */
    private String chdActNo;

    /**
     * 子账户名称
     */
    private String chdActNme;

    @Override
    public String getTemplatePath() {
        return "templates/sample_template.pdf";
    }

}
