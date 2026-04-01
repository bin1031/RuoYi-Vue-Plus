package org.dromara.md.h5.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.liuxp.minioplus.api.StorageService;
import org.liuxp.minioplus.api.model.vo.FileMetadataInfoVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * @author WeiHongBin
 */
@RestController
@RequestMapping("/upload")
@Tag(name = "上传文件")
@Slf4j
public class UploadController {

    @Autowired
    private StorageService storageService;

    @Operation(summary = "文件上传")
    @PostMapping
    public FileMetadataInfoVo upload(@Validated MultipartFile files) throws IOException {
        return storageService.createFile(files.getOriginalFilename(), true, "1", files.getInputStream());
    }
}
