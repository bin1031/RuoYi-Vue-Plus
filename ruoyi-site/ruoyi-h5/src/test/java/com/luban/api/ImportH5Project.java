package com.luban.api;

import com.luban.api.entity.H5Project;
import com.luban.api.service.H5ProjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class ImportH5Project {

    @Autowired
    private H5ProjectService h5ProjectService;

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
}
