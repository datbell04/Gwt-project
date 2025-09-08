package com.hello.client.activities.subject;

import com.google.gwt.place.shared.Place;
import com.google.gwt.place.shared.PlaceTokenizer;

public class SubjectPlace extends Place {
    private String subjectToken;

    public SubjectPlace(String subjectToken) {
        this.subjectToken = subjectToken;
    }

    public String getSubjectToken() {
        return subjectToken;
    }

    public static class Tokenizer implements PlaceTokenizer<SubjectPlace> {
        @Override
        public String getToken(SubjectPlace place) {
            return place.getSubjectToken();
        }

        @Override
        public SubjectPlace getPlace(String token) {
            return new SubjectPlace(token);
        }
    }
}