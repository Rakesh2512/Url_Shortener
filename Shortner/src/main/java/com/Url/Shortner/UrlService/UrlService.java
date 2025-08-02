package com.Url.Shortner.UrlService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.Url.Shortner.UrlMapping.UrlMapping;
import com.Url.Shortner.UrlRepository.UrlMappingRepository;

import ValidUrl.UrlValidation;

import static org.springframework.data.mongodb.core.FindAndModifyOptions.options;
import static org.springframework.data.mongodb.core.query.Criteria.where;
import static org.springframework.data.mongodb.core.query.Query.query;

import lombok.Data;

@Service
public class UrlService {
	
	 @Autowired
	    private UrlMappingRepository urlRepository;

	    @Autowired
	    private Base62Service base62Service;

	    @Autowired
	    private MongoTemplate mongoTemplate;

	    // Counter class for generating sequential IDs
	    @Data
	    public static class Counter {
	        @Id
	        private String id;
	        private long seq;
	        
			public long getSeq() {
				return seq;
			}
			public void setSeq(long seq) {
				this.seq = seq;
			}
	    }

	    private long getNextSequence(String name) {
	        Counter counter = mongoTemplate.findAndModify(
	                query(where("_id").is(name)),
	                new Update().inc("seq", 1),
	                options().returnNew(true).upsert(true),
	                Counter.class
	        );
	        return counter.getSeq();
	    }

	    public String shortenUrl(String longUrl) {
	        //Validate URL
	        UrlValidation urlValidator = new UrlValidation();
	        if (!urlValidator.isValid(longUrl)) {
	            throw new IllegalArgumentException("Invalid URL: " + longUrl);
	        }

	        // Get next sequence for Base62 encoding
	        long sequence = getNextSequence("url_sequence");

	        // Save URL to database
	        UrlMapping url = new UrlMapping();
	        url.setLongUrl(longUrl);
	        url.setCreateDate(LocalDateTime.now());
	        url.setExpiresDate(LocalDateTime.now().plusYears(1)); // Optional expiration
	        UrlMapping savedUrl = urlRepository.save(url);

	        // Generate short URL using sequence
	        return base62Service.encode(sequence);
	    }

	    public String getLongUrl(String shortUrl) {
	        long sequence = base62Service.decode(shortUrl);
	        UrlMapping url = urlRepository.findAll().stream()
	                .filter(u -> base62Service.encode(getNextSequence("url_sequence") - 1).equals(shortUrl))
	                .findFirst()
	                .orElseThrow(() -> new IllegalArgumentException("Short URL not found: " + shortUrl));

	        // Check if URL is expired
	        if (url.getExpiresDate() != null && url.getExpiresDate().isBefore(LocalDateTime.now())) {
	            throw new IllegalArgumentException("Short URL has expired: " + shortUrl);
	        }

	        return url.getLongUrl();
	    }
	    

}
