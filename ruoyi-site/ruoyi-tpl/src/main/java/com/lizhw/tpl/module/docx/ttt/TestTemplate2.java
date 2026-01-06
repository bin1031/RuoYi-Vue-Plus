package com.lizhw.tpl.module.docx.ttt;

import java.io.IOException;
import java.util.*;

/**
 * @author： lee
 * @email：miracleren@gmail.com
 * @date：2023/6/5
 */
public class TestTemplate2 {
    static String path =  "C:\\Users\\PC\\Documents\\WXWork\\1688855053808853\\Cache\\File\\2026-01\\muban\\";

    /**
     * 测试示例模板生成word
     */
    public static void buildTestDocx() {

        Map<String, Object> labels = new HashMap<>();
        //值标签
        labels.put("tysh", "统一书号test1");
        labels.put("sm", "书名test1");
        labels.put("hhwb", "第一行\n第二行");

        //表格
        List<Map<String, Object>> books = new ArrayList<>();
        Map<String, Object> book1 = new HashMap<>();
        book1.put("ys", "10");
        book1.put("ks", "20");
        book1.put("yllx", "宣纸");
        book1.put("zl", "30");
        book1.put("ss", "40");
        book1.put("yf", "50");
        book1.put("sfl", "60.00");
        book1.put("fl", "70");
        book1.put("hl", "80");
        books.add(book1);
        Map<String, Object> book2 = new HashMap<>();
        book2.put("ys", "11");
        book2.put("ks", "21");
        book2.put("yllx", "宣");
        book2.put("zl", "31");
        book2.put("ss", "41");
        book2.put("yf", "51");
        book2.put("sfl", "61.00");
        book2.put("fl", "71");
        book2.put("hl", "81");
        books.add(book2);
        //测试示例模板生成word
        try (NiceDoc docx = new NiceDoc(path + "发印单-FYD202510000014-模板.docx")){
            docx.pushLabels(labels);
            docx.pushTable("books", books);
            //生成文档
            docx.save(path, UUID.randomUUID() + ".docx");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 测试示例模板生成xlsx
     */
    public static void buildTestXlsx() {
        //测试示例模板生成word
        NiceExcel excel = new NiceExcel(path + "test.xlsx");

        Map<String, Object> labels = new HashMap<>();
        //值标签
        labels.put("date", "2023年1月1日");
        labels.put("title", "精选作品统计");
        //枚举标签
        labels.put("likeBook", 2);
        //多选二进制值
        labels.put("lookType", 3);
        //if语句
        labels.put("showBanner", 1);
        //日期格式标签
        labels.put("printDate", new Date());

        excel.pushLabels(labels);


        //表格
        List<Map<String, Object>> books = new ArrayList<>();
        for (int i = 0; i <= 10; i++) {
            Map<String, Object> book = new HashMap<>();
            book.put("name", "汉文学史纲要" + i);
            book.put("time", 1900 + i + "年");
            book.put("intro", "简明扼要的介绍，本书是一本好书，推荐" + i + "星");
            book.put("byName", "作者" + i + "号");
            book.put("pages", i * 100);
            books.add(book);
        }
        excel.pushTable("books", books);


        //生成文档
        excel.save(path, UUID.randomUUID() + ".xlsx");
    }
}
