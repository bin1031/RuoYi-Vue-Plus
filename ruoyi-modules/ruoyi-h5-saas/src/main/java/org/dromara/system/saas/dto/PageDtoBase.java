package org.dromara.system.saas.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 分页基类
 *
 * @author admin
 */
@Data
public class PageDtoBase {
    /**
     * 每页行数
     */
    @Schema(title = "每页行数")
    protected Integer size = 10;

    /**
     * 页码
     */
    @Schema(title = "页码")
    protected Integer current = 1;


    public void setSize(Integer size) {
        if (size != null) {
            this.size = size;
        }
    }

    public void setCurrent(Integer current) {
        if (current != null) {
            this.current = current;
        }
    }
}
