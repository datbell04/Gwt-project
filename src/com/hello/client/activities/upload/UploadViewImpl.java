package com.hello.client.activities.upload;

import com.hello.client.activities.basic.BasicViewImpl;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.Widget;
import org.gwtbootstrap3.client.ui.Button;
import com.google.gwt.core.client.GWT;
import com.google.gwt.user.client.ui.FlexTable;
//import com.google.gwt.user.client.ui.HTML;


public class UploadViewImpl extends BasicViewImpl implements UploadView {

    interface Binder extends UiBinder<Widget, UploadViewImpl> {}
    private static Binder uiBinder = GWT.create(Binder.class);

    @UiField Button uploadExcelButton;
    @UiField FlexTable excelTable;
    private Widget widget;

    public UploadViewImpl() {
        super();
        widget = uiBinder.createAndBindUi(this);		
    }

    @Override
    public Widget asWidget() {
        return widget;
    }

    @Override
    public Button getUploadExcelButton() {
        return uploadExcelButton;
    }

    @Override
    public void showExcelTable(FlexTable table) {
        excelTable.removeAllRows(); // chỉ xóa nội dung, header/title đã cố định ở HTML
        for (int i = 0; i < table.getRowCount(); i++) {
            for (int j = 0; j < table.getCellCount(i); j++) {
                if (table.getWidget(i, j) != null) {
                    excelTable.setWidget(i, j, table.getWidget(i, j));
                } else {
                    excelTable.setText(i, j, table.getText(i, j));
                }
            }
        }
    }

    @Override
    public void showSalaryDetailHtml(String html) {
        showHtmlPopup(html);
    }

    private native void showHtmlPopup(String html) /*-{
        var win = $wnd.open("", "Chi tiết lương", "width=600,height=600");
        win.document.write(html);
        win.document.close();
    }-*/;
}