package com.Url.Shortner.UrlRepository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.Url.Shortner.UrlMapping.UrlMapping;

@Repository
public interface UrlMappingRepository extends MongoRepository<UrlMapping, String> {

	
}
