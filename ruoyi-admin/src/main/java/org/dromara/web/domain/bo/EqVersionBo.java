package org.dromara.web.domain.bo;

import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName : EqVersionBo
 * @Author : ZZC
 * @Date : 2024/10/28 18:52
 * @Discription : 版本信息
 **/
@Data
public class EqVersionBo implements Serializable {
    /**
     * 是否需要更新
     */
    private boolean isNeedUpdate;
    /**
     * 当前版本
     */
    private String currentVersion;
    /**
     * 最新版本
     */
    private String latestVersion;
    /**
     * 当前版本id
     */
    private String currentVersionId;
    /**
     * 最新版本id
     */
    private String latestVersionId;
}
