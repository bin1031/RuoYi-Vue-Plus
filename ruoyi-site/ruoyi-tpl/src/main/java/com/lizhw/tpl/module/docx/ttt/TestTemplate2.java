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
        Map<String, Object> map1 = new HashMap<>();
        map1.put("ys", "10");
        map1.put("ks", "20");
        map1.put("yllx", "宣纸");
        map1.put("zl", "30");
        map1.put("ss", "40");
        map1.put("yf", "50");
        map1.put("sfl", "60.00");
        map1.put("fl", "70");
        map1.put("hl", "80");
        books.add(map1);
        Map<String, Object> map2 = new HashMap<>();
        map2.put("ys", "11");
        map2.put("ks", "21");
        map2.put("yllx", "宣");
        map2.put("zl", "31");
        map2.put("ss", "41");
        map2.put("yf", "51");
        map2.put("sfl", "61.00");
        map2.put("fl", "71");
        map2.put("hl", "81");
        books.add(map2);

        List<Map<String, Object>> books2 = new ArrayList<>();
        Map<String, Object> map12 = new HashMap<>();
        map12.put("ys", "101");
        map12.put("ks", "201");
        map12.put("yllx", "宣纸1");
        map12.put("zl", "301");
        map12.put("ss", "401");
        map12.put("yf", "501");
        map12.put("sfl", "60.001");
        map12.put("fl", "701");
        map12.put("hl", "801");
        books2.add(map12);
        Map<String, Object> map22 = new HashMap<>();
        map22.put("ys", "111");
        map22.put("ks", "211");
        map22.put("yllx", "宣1");
        map22.put("zl", "311");
        map22.put("ss", "411");
        map22.put("yf", "511");
        map22.put("sfl", "61.001");
        map22.put("fl", "711");
        map22.put("hl", "811");
        books2.add(map22);

        //测试示例模板生成word
        try (NiceDoc docx = new NiceDoc(path + "发印单-FYD202510000014-模板.docx")){
            docx.pushLabels(labels);
            docx.pushTable("books", books);
            docx.pushTable("books2", books2);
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
