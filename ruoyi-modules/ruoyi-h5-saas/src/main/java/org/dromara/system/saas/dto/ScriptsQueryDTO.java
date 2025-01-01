package org.dromara.system.saas.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode
@Accessors(chain = true)
@Schema(title = "WorkQueryDTO")
public class ScriptsQueryDTO {
    private Integer _limit;
}
