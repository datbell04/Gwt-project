package com.hello.shared.rpc;

import com.google.gwt.user.client.rpc.RemoteService;
import com.google.gwt.user.client.rpc.RemoteServiceRelativePath;
import com.hello.shared.model.Subject;
import java.util.List;

@RemoteServiceRelativePath("subject")
public interface SubjectService extends RemoteService {
    List<Subject> getAllSubjects();
}