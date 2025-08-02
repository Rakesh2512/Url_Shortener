package com.Url.Shortner.UrlService;

import org.springframework.stereotype.Service;

@Service
public class Base62Service {
	
	 private static final String BASE62 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
	 private static final int BASE = 62;
	 
	 
	 public String encode(Long id) {
	        StringBuilder shortUrl = new StringBuilder();
	        while (id > 0) {
	            shortUrl.append(BASE62.charAt((int) (id % BASE)));
	            id /= BASE;
	        }
	        return shortUrl.reverse().toString();
	    }
	 
	 public Long decode(String shortUrl) {
	        long id = 0;
	        for (char c : shortUrl.toCharArray()) {
	            id = id * BASE + BASE62.indexOf(c);
	        }
	        return id;
	    }

}
