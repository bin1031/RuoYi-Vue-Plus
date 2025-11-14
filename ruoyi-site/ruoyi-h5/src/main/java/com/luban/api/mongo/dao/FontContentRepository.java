package com.luban.api.mongo.dao;

import com.luban.api.mongo.entity.FontContent;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * 字体内容 Repository
 *
 * @author your-name
 */
public interface FontContentRepository extends MongoRepository<FontContent, Long> {
}