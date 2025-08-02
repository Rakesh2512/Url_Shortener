package com.Url.Shortner.UrlMapping;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "urlMappings")
public class UrlMapping {
	
	@Id
	private String id;
	private String longUrl;
	private LocalDateTime CreateDate;
	private LocalDateTime expiresDate;
	public String getId() {
		return id;
	}
	public String getLongUrl() {
		return longUrl;
	}
	public LocalDateTime getCreateDate() {
		return CreateDate;
	}
	public LocalDateTime getExpiresDate() {
		return expiresDate;
	}
	public void setId(String id) {
		this.id = id;
	}
	public void setLongUrl(String longUrl) {
		this.longUrl = longUrl;
	}
	public void setCreateDate(LocalDateTime createDate) {
		CreateDate = createDate;
	}
	public void setExpiresDate(LocalDateTime expiresDate) {
		this.expiresDate = expiresDate;
	}
	
	
	
}
