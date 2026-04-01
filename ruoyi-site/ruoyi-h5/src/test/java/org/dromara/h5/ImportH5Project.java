package org.dromara.h5;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import org.dromara.md.h5.api.dto.H5ProjectContentDTO;
import org.dromara.md.h5.mapper.entity.H5Project;
import org.dromara.md.h5.service.H5ProjectService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import java.util.*;

@SpringBootTest
@Slf4j
public class ImportH5Project {

    @Autowired
    private H5ProjectService h5ProjectService;

    private static Set<String> types = new HashSet<>();

    @Test
    public void batchImportH5Projects() {
        // 创建测试项目列表
        List<H5Project> projects = new ArrayList<>();

        // 添加测试项目数据
        for (int i = 1; i <= 10; i++) {
            H5Project project = new H5Project();
            project.setType("type" + i);
            project.setTitle("测试项目" + i);
            project.setDescription("这是测试项目" + i + "的描述");
            project.setStatus(1);
            project.setContent("");
            projects.add(project);
        }

        // 批量保存项目
        boolean result = h5ProjectService.saveBatchH5ProjectsWithContent(projects);

        System.out.println("批量导入结果: " + result);
    }

    @Test
    public void migrateTaobaoZhihuGaodingData() throws JsonProcessingException {
        // 配置源数据源
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3307/dian_shang?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8&autoReconnect=true&rewriteBatchedStatements=true&allowPublicKeyRetrieval=true");
        dataSource.setUsername("root");
        dataSource.setPassword("123456"); // 根据实际情况修改密码

        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

        // 查询源数据
        String sql1 = """
            SELECT id, 链接, page, 作者姓名, 点赞数, 答案, html, create_time
            FROM taobao_zhihu_gaoding
            where 链接 = 'https://www.gaoding.com/api/v3/cp/recommend-contents/general'
            order by page
            """;
        List<Map<String, Object>> dataList = jdbcTemplate.queryForList(sql1);

        System.out.println("从源数据表查询到 " + dataList.size() + " 条记录");
        ObjectMapper objectMapper = new ObjectMapper();

        // 转换并保存数据到目标表
        List<H5Project> projects = new ArrayList<>();
        for (Map<String, Object> data : dataList) {
            String htmlContent = (String) data.get("html");
            if ("[]".equals(htmlContent)) {
                continue;
            }
            List<JSONObject> list1 = JSONUtil.toList(htmlContent, JSONObject.class);

            for (JSONObject obj1 : list1) {
                obj1.get("id");
                obj1.get("payment_tag");
                obj1.get("content_updated_at");//1747668808
                obj1.get("type");//h5_bargraph
                obj1.get("title");//H5长页简约可爱点击打开盲盒拆盲盒产品促销
                obj1.get("group_ids");

                if (h5ProjectService.exists(new LambdaQueryWrapper<H5Project>()
                    .eq(H5Project::getId, obj1.getLong("id")))) {
                    log.info("已存在 {}", obj1.getLong("id"));
                    continue;
                }

                if ("101097300".equals(obj1.getStr("id"))) {
                    continue;
                }

                // 查询源数据
                String sql12 = """
                    SELECT id, 链接, page, 作者姓名, 点赞数, 答案, html, create_time
                    FROM taobao_zhihu_gaoding
                    where 链接 = 'https://www.gaoding.com/api/v3/cp/contents/{id}/distribution-infos?with_content=true'
                    order by id
                    """.replace("{id}", obj1.getStr("id"));
                Map<String, Object> db2 = jdbcTemplate.queryForMap(sql12);
                String html2 = (String) db2.get("html");
                JSONObject obj2 = JSONUtil.parseObj(html2);


                //正式开始保存
                H5Project project = new H5Project();
                project.setId(obj2.getLong("id"));
                project.setTitle(obj2.getStr("title"));
                project.setType(obj1.getStr("type")); // 设置类型为知乎相关


                getType(obj2.getJSONObject("content").getBeanList("layouts", JSONObject.class));

                H5ProjectContentDTO ddd = null;
                try {
                    ddd = objectMapper.readValue(obj2.getStr("content"), H5ProjectContentDTO.class);
                } catch (MismatchedInputException e) {
                    throw e;
                }
                project.setContent(objectMapper.writeValueAsString(ddd));
                project.setContentUpdatedAt(obj2.getLong("content_updated_at"));
                project.setDescription(obj2.getStr("description"));
                project.setPreviewUrl(obj2.getByPath("preview.url", String.class)); // 可以根据需要设置预览图URL
                project.setPreviewUrlWatermark(obj2.getByPath("preview.url_watermark", String.class)); // 可以根据需要设置水印预览图URL
                project.setPreviewWidth(obj2.getByPath("preview.width", Integer.class)); // 默认预览图宽度
                project.setPreviewHeight(obj2.getByPath("preview.height", Integer.class)); // 默认预览图高度
                project.setStatus(1); // 设置为启用状态
                log.info("开始保存 {}", project.getId());
                try {
                    h5ProjectService.saveOrUpdate(project);
                } catch (Exception e) {
                    log.error(e.getMessage());
                }

            }
        }
        log.info("打印所有" +
            "types : {}", types);

        // 保存项目
        boolean result = h5ProjectService.saveBatchH5ProjectsWithContent(projects);
        System.out.println("数据迁移结果: " + result + "，共迁移 " + projects.size() + " 条数据");
    }


    /**
     * 便利全部的元素：typeToLowerCase(content.getBeanList("layouts", JSONObject.class));
     *
     * @param layouts
     */
    private void getType(List<JSONObject> layouts) {
        if (layouts == null) {
            return;
        }
        for (JSONObject layout : layouts) {
            deep(layout.getBeanList("elements", JSONObject.class));
        }
    }

    private void deep(List<JSONObject> elements) {
        elements.forEach(item -> {
            types.add(item.getStr("type"));
            if (H5ProjectContentDTO.ElementType.fromValue(item.getStr("type")) == null) {
                log.info("item : {}", item);
            }
            if (item.getStr("type").equals("group")) {
                deep(item.getBeanList("elements", JSONObject.class));
            }
        });
    }
}
