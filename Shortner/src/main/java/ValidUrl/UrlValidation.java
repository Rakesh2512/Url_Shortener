package ValidUrl;

import org.apache.commons.validator.routines.UrlValidator;

public class UrlValidation {
	
	public boolean isValid(String url) {
		
		UrlValidator validator = new UrlValidator();
		
		return validator.isValid(url);
	}

}
