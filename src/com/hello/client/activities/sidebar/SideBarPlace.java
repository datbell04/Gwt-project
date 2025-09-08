package com.hello.client.activities.sidebar;

import com.google.gwt.place.shared.PlaceTokenizer;
import com.hello.client.activities.PlaceToken;
import com.hello.client.activities.basic.BasicPlace;

public class SideBarPlace extends BasicPlace {
	
	public SideBarPlace() {
		super();
	}
	
	@Override
	public String getToken() {
		return PlaceToken.HOME;
	}
	
	public static class Tokenizer implements PlaceTokenizer<SideBarPlace> {
        @Override
        public String getToken(SideBarPlace place) {
            return place.getToken();
        }

        @Override
        public SideBarPlace getPlace(String token) {
            return new SideBarPlace();
        }
    }
}
