package org.dromara.md.h5.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 分页基类
 *
 * @author admin
 */
@Getter
@Setter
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
    protected Integer page = 1;


    public void setSize(Integer size) {
        if (size != null) {
            this.size = size;
        }
    }

    public void setPage(Integer page) {
        if (page != null) {
            this.page = page;
        }
    }
}
