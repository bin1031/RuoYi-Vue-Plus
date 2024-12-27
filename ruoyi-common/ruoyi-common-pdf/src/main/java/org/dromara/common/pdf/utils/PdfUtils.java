package org.dromara.common.pdf.utils;


import com.itextpdf.text.pdf.AcroFields;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.common.pdf.domain.PdfEntity;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Map;

/**
 * PDF操作工具类
 *
 * @author AprilWind
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Slf4j
public class PdfUtils {

    /**
     * 根据继承自 PdfEntity 的实体对象，填充 PDF 模板
     *
     * @param <T>    继承自 PdfEntity 的实体类型
     * @param person 传入的实体对象，必须是 PdfEntity 或其子类的实例
     * @return 填充后的 PDF 输入流
     * @throws IllegalArgumentException 如果实体类中的模板路径为空或无效
     */
    public static <T extends PdfEntity> InputStream fillPdfTemplateByAlias(T person) {
        String templatePath = person.getTemplatePath();
        if (StringUtils.isBlank(templatePath)) {
            throw new IllegalArgumentException("模板路径未指定或无效");
        }
        Map<String, String> fieldValues = JsonUtils.parseObject(JsonUtils.toJsonString(person), Map.class);
        return fillPdfTemplate(templatePath, fieldValues);
    }

    /**
     * 填充 PDF 模板
     *
     * @param templatePath 模板文件路径
     * @param fieldValues  表单字段及其值的映射
     * @return 填充后的 PDF 输入流
     */
    private static InputStream fillPdfTemplate(String templatePath, Map<String, String> fieldValues) {
        try (
            InputStream templateStream = PdfUtils.class.getClassLoader().getResourceAsStream(templatePath);
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream()
        ) {
            if (templateStream == null) {
                throw new FileNotFoundException("PDF 模板文件未找到：" + templatePath);
            }

            // 读取 PDF 模板
            PdfReader reader = new PdfReader(templateStream);
            PdfStamper stamper = new PdfStamper(reader, outputStream);

            try {
                // 获取表单字段
                AcroFields form = stamper.getAcroFields();

                // 添加中文字体支持（可选）
                BaseFont bf = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED);
                form.addSubstitutionFont(bf);

                // 填充表单字段
                for (Map.Entry<String, String> entry : fieldValues.entrySet()) {
                    String fieldName = entry.getKey();
                    String fieldValue = entry.getValue();
                    if (form.getField(fieldName) != null) {
                        form.setField(fieldName, fieldValue);
                    } else {
                        System.err.printf("PDF模板填充失败：未找到字段 [%s]，对应值为 [%s]%n", fieldName, fieldValue);
                    }
                }

                // 设置表单为不可编辑
                stamper.setFormFlattening(true);
            } finally {
                // 确保 PDF 相关资源关闭
                stamper.close();
                reader.close();
            }

            // 返回填充后的 PDF 文件流
            return new ByteArrayInputStream(outputStream.toByteArray());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
