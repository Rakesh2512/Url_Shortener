package com.Url.Shortner.UrlShortner;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Url.Shortner.UrlService.UrlService;


@RestController
@RequestMapping("/url")
public class UrlShortnerController {
	
	@Autowired
	private UrlService urlService;
	
	private boolean isValidUrl(String url) {
	    try {
	        URI uri = new URI(url);
	        return uri.getScheme() != null && uri.getHost() != null;
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	@PostMapping("/shorten")
    public ResponseEntity<String> shortenUrl(@RequestBody String longUrl) {
		longUrl = longUrl.trim();

	    if (!isValidUrl(longUrl)) {
	        return ResponseEntity.badRequest().body("Invalid URL: " + longUrl);
	    }
        String shortUrl = urlService.shortenUrl(longUrl);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(shortUrl);
    }
	
	@GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirect(@PathVariable String shortUrl) {
        String longUrl = urlService.getLongUrl(shortUrl);
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(longUrl));
        return new ResponseEntity<>(headers, HttpStatus.MOVED_PERMANENTLY);
    }
	
	
	
}
