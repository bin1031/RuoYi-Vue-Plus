package org.dromara.system.saas.convert;

import com.luban.api.entity.Scripts;
import com.luban.api.vo.ScriptsVO;
import org.springframework.beans.BeanUtils;

/**
 * Scripts 转换器
 *
 * @author WeiHongBin
 */
public class ScriptsConvert {


    public static ScriptsVO toVO(Scripts entity) {
        ScriptsVO vo = new ScriptsVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }

}
