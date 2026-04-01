package org.dromara.md.h5.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.md.h5.mapper.entity.Font;
import org.dromara.md.h5.api.dto.FontDTO;
// Removed MongoDB import

import java.util.List;

/**
 * <p>
 * 字体 服务类
 * </p>
 *
 * @author your-name
 */
public interface FontService extends IService<Font> {

    /**
     * 批量上传字体
     *
     * @param fontJsonList 字体内容列表（JSON字符串）
     * @return 是否保存成功
     */
    boolean batchSaveFonts(List<FontDTO> fontJsonList);

    /**
     * 分页查询字体
     *
     * @param type 字体类型：zh-中文，en-英文
     * @param name 字体名称（模糊查询）
     * @param pageNum 页码
     * @param pageSize 每页大小
     * @return 字体分页数据
     */
    IPage<Font> pageFonts(String type, String name, Integer pageNum, Integer pageSize);

    /**
     * 根据字体族名称批量查询字体
     *
     * @param fontNameList 字体族名称列表
     * @return 字体列表
     */
    List<Font> listFontsByNames(List<String> fontNameList);

    /**
     * 根据ID获取字体详情
     *
     * @param id 字体ID
     * @return 字体详情
     */
    String getFontDetail(Long id);
}
