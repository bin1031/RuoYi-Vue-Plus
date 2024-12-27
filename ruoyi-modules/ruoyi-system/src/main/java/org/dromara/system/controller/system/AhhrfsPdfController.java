package org.dromara.system.controller.system;

import cn.hutool.core.io.IoUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.utils.file.FileUtils;
import org.dromara.common.pdf.utils.PdfUtils;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.vo.AhhrfsPdfSampleVo;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.InputStream;

/**
 * 下载PDF
 *
 * @author AprilWind
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ahhrfs/pdf")
public class AhhrfsPdfController extends BaseController {

    /**
     * 下载PDF对象
     */
    @GetMapping("/download/{id}")
    public void download(@PathVariable Long id, HttpServletResponse response) {
        AhhrfsPdfSampleVo sampleVo = new AhhrfsPdfSampleVo();
        sampleVo.setChdActNme("测试数据123");
        sampleVo.setChdActNo("123213123123");
        sampleVo.setSvsActNo("42131231231231");
        try (InputStream inputStream = PdfUtils.fillPdfTemplateByAlias(sampleVo)) {
            int available = inputStream.available();
            IoUtil.copy(inputStream, response.getOutputStream(), available);
            response.setContentLength(available);
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
    }

    /**
     * 前端 multipart/form-data 请求
     */
    @PostMapping("/download")
    public void download(AhhrfsPdfSampleVo sampleVo, HttpServletResponse response) {
//        AhhrfsPdfSampleVo sampleVo = new AhhrfsPdfSampleVo();
//        sampleVo.setChdActNme("测试数据123");
//        sampleVo.setChdActNo("123213123123");
//        sampleVo.setSvsActNo("42131231231231");
        String fileName = StringUtils.isBlank(sampleVo.getChdActNme()) ? "default.pdf" : sampleVo.getChdActNme();
        try (InputStream inputStream = PdfUtils.fillPdfTemplateByAlias(sampleVo)) {
            // 设置响应头
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=\"" + FileUtils.percentEncode(fileName) + "\"");
            // 将 PDF 数据写入响应流
            IoUtil.copy(inputStream, response.getOutputStream(), inputStream.available());
            response.flushBuffer();
        } catch (Exception e) {
            throw new ServiceException("PDF 下载失败: " + e.getMessage());
        }
    }

    /**
     * 前端 application/json 请求
     */
    @PostMapping("/download2")
    public void download2(@RequestBody AhhrfsPdfSampleVo sampleVo, HttpServletResponse response) {
//        AhhrfsPdfSampleVo sampleVo = new AhhrfsPdfSampleVo();
//        sampleVo.setChdActNme("测试数据123");
//        sampleVo.setChdActNo("123213123123");
//        sampleVo.setSvsActNo("42131231231231");
        String fileName = StringUtils.isBlank(sampleVo.getChdActNme()) ? "default.pdf" : sampleVo.getChdActNme();
        try (InputStream inputStream = PdfUtils.fillPdfTemplateByAlias(sampleVo)) {
            // 设置响应头
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=\"" + FileUtils.percentEncode(fileName) + "\"");
            // 将 PDF 数据写入响应流
            IoUtil.copy(inputStream, response.getOutputStream(), inputStream.available());
            response.flushBuffer();
        } catch (Exception e) {
            throw new ServiceException("PDF 下载失败: " + e.getMessage());
        }
    }

}
