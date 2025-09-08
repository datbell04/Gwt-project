package com.hello.client.activities.upload;

import com.google.gwt.place.shared.Place;
import com.google.gwt.place.shared.PlaceTokenizer;

public class UploadPlace extends Place {
    private String token;

    public UploadPlace(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public static class Tokenizer implements PlaceTokenizer<UploadPlace> {
        @Override
        public UploadPlace getPlace(String token) {
            return new UploadPlace(token);
        }

        @Override
        public String getToken(UploadPlace place) {
            return place.getToken();
        }
    }
}