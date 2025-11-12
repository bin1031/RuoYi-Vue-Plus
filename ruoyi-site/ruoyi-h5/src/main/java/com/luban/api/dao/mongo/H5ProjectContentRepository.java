package com.luban.api.dao.mongo;

import com.luban.api.entity.mongo.H5ProjectContent;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * H5项目内容 Repository
 *
 * @author your-name
 */
@Repository
public interface H5ProjectContentRepository extends MongoRepository<H5ProjectContent, String> {
}