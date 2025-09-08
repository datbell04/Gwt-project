package com.hello.client.activities.upload;

import com.google.gwt.user.client.ui.FlexTable;
import org.gwtbootstrap3.client.ui.Button;
import com.hello.client.activities.basic.BasicView;

public interface UploadView extends BasicView {
    Button getUploadExcelButton();
    void showExcelTable(FlexTable table);
    void showSalaryDetailHtml(String html);
}