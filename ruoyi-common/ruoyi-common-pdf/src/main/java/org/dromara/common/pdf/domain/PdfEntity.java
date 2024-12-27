package org.dromara.common.pdf.domain;


import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * Pdf基类
 *
 * @author AprilWind
 */
@Data
public class PdfEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * PDF模板路径
     */
    @JsonIgnore
    private String templatePath;

}
