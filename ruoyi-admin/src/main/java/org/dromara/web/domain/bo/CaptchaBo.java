package org.dromara.web.domain.bo;

import cloud.tianai.captcha.validator.common.model.dto.ImageCaptchaTrack;
import lombok.Data;

@Data
public class CaptchaBo {

    private String id;

    private ImageCaptchaTrack data;

}
