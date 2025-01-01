package org.dromara.system.saas.controller;

import cn.hutool.core.util.IdUtil;
import com.luban.api.exception.UnifiedException;
import com.luban.api.vo.FileVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * @author WeiHongBin
 */
@RestController
@RequestMapping("/upload")
@Tag(name = "上传文件")
@Slf4j
public class UploadController {

//    @Value("${upload-path}") todo 改成公共文件上传下载

    public String uploadPath = "data";

    @Operation(summary = "文件上传")
    @PostMapping
    public List<FileVO> upload(@Validated MultipartFile files) {
        String originalFilename = files.getOriginalFilename();
        assert originalFilename != null;
        String suffix = originalFilename.substring(originalFilename.lastIndexOf(".") + 1);
        String key = IdUtil.fastSimpleUUID() + "." + suffix;
        try {
            files.transferTo(new File(uploadPath + key));
        } catch (IOException e) {
            throw new UnifiedException("文件上传失败");
        }
        return new ArrayList<FileVO>() {{
            add(new FileVO() {{
                setUrl(key);
            }});
        }};
    }
}
