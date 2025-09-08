package com.hello.shared.rpc;

import com.google.gwt.user.client.rpc.AsyncCallback;
import com.hello.shared.model.Subject;
import java.util.List;

public interface SubjectServiceAsync {
    void getAllSubjects(AsyncCallback<List<Subject>> callback);
}