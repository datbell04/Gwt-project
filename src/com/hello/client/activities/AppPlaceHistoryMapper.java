package com.hello.client.activities;

import com.google.gwt.place.shared.Place;
import com.google.gwt.place.shared.PlaceHistoryMapper;
import com.google.gwt.place.shared.WithTokenizers;
import com.hello.client.ClientUtils;
import com.hello.client.activities.contact.ContactPlace;
import com.hello.client.activities.home.HomePlace;
import com.hello.client.activities.literature.LiteraturePlace;
import com.hello.client.activities.subject.SubjectPlace;
import com.hello.client.activities.course.CoursePlace;
import com.hello.client.activities.upload.UploadPlace;


@WithTokenizers({HomePlace.Tokenizer.class, ContactPlace.Tokenizer.class })

public class AppPlaceHistoryMapper implements PlaceHistoryMapper {
	public static final String DELIMITER = "/";
	public static final String COLON = "=";
	
	private PlaceHistoryMapper placeHistoryMapper;
	
    public AppPlaceHistoryMapper() {
		super();
	}
    public AppPlaceHistoryMapper(PlaceHistoryMapper placeHistoryMapper) {
    	super();
    	this.placeHistoryMapper = placeHistoryMapper;
    }
    

	@Override
	public Place getPlace(final String token) {
	    String[] tokens = token.split(DELIMITER);
	    if(tokens.length == 0) {
	        return getDefaultPlace();
	    }
	    String tokenPlace = tokens[0].trim();
	    Place nextPlace = null;
	    if (tokenPlace.equals(PlaceToken.CONTACT)) {
	        nextPlace = new ContactPlace();
	    } else if (tokenPlace.equals("literature")) {
	        nextPlace = new LiteraturePlace();
	    }else if (tokenPlace.equals("dshs")) { 
            nextPlace = new UploadPlace(tokenPlace); 
	    }else if (tokens.length == 1) {

	        nextPlace = new SubjectPlace(tokenPlace);
	    } else if (tokens.length == 2) {

	        nextPlace = new CoursePlace(tokens[0], tokens[1]);
	    } else {
	        nextPlace = new HomePlace();
	    }
	    return nextPlace;
	}
	
	public long getValue(String str){
		String itemIdValue = "";
		if (str.contains(COLON)) {
			String [] tokens = str.split(COLON);
			itemIdValue = tokens[1];
		}
		else {
			itemIdValue = str;
		}
		try{
			return Long.valueOf(itemIdValue);
		} catch(Exception e){
			return -1;
		}
	}
	
	private Place getDefaultPlace() {
		return new HomePlace();
	}
	
	@Override
	public String getToken(Place place) {
	    if (place instanceof ContactPlace) {
	        return ((ContactPlace)place).getToken();
	    }
	    if (place instanceof LiteraturePlace) {
	        return ((LiteraturePlace)place).getToken();
	    }
	    if (place instanceof SubjectPlace) {
	        return ((SubjectPlace)place).getSubjectToken();
	    }
	    if (place instanceof CoursePlace) {
	        CoursePlace cp = (CoursePlace) place;
	        return cp.getSubjectToken() + DELIMITER + cp.getCourseToken();
	    }
	    if (place instanceof HomePlace) {
	        return ((HomePlace)place).getToken();
	    }
	       if (place instanceof UploadPlace) { // Thêm dòng này
	            return ((UploadPlace)place).getToken();
	        }
	        return "";
	}
}