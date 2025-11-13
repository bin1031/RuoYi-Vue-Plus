package com.luban.api.mongo.dao;

import com.luban.api.mongo.entity.H5ProjectContent;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * H5项目内容 Repository
 *
 * @author your-name
 */
public interface H5ProjectContentRepository extends MongoRepository<H5ProjectContent, String> {
}
