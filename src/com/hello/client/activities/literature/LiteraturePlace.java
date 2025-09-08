package com.hello.client.activities.literature;

import com.google.gwt.place.shared.PlaceTokenizer;
import com.hello.client.activities.PlaceToken;
import com.hello.client.activities.basic.BasicPlace;
import com.hello.client.activities.literature.LiteraturePlace;

public class LiteraturePlace extends BasicPlace {
	
	
	public LiteraturePlace() {
		super();
	}
	@Override
	public String getToken() {
		return PlaceToken.LITERATURE;
	}
	public static class Tokenizer implements PlaceTokenizer<LiteraturePlace> {
        @Override
        public String getToken(LiteraturePlace place) {
            return place.getToken();
        }

        @Override
        public LiteraturePlace getPlace(String token) {
            return new LiteraturePlace();
        }
    }

}
