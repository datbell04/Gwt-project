package com.hello.client.activities.upload;

import com.google.gwt.event.shared.EventBus;
import com.google.gwt.place.shared.Place;
import com.google.gwt.user.client.ui.AcceptsOneWidget;
import com.hello.client.activities.ClientFactory;
import com.hello.shared.model.Subject;
import com.google.gwt.user.client.ui.RootPanel;
import com.google.gwt.user.client.ui.FileUpload;
import org.gwtbootstrap3.client.ui.Button;
import com.google.gwt.event.dom.client.ClickHandler;
import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.event.dom.client.ChangeHandler;
import com.google.gwt.event.dom.client.ChangeEvent;
import com.google.gwt.core.client.GWT;
import com.google.gwt.core.client.JavaScriptObject;
import com.google.gwt.core.client.JsArrayMixed;
import com.google.gwt.user.client.ui.FlexTable;
import com.hello.client.activities.basic.BasicActivity;
import com.google.gwt.dom.client.Element;
//import com.google.gwt.user.client.Window;
//import java.text.NumberFormat;
//import java.util.Locale;

public class UploadActivity extends BasicActivity {

    private UploadView view;
    private FileUpload fileUpload;
    private JavaScriptObject excelData;

    public UploadActivity(ClientFactory clientFactory, Place place) {
        super(clientFactory, place);
    }

    @Override
    public void start(AcceptsOneWidget panel, EventBus eventBus) {
        view = clientFactory.getUploadView();
        panel.setWidget(view.asWidget());
        super.start(panel, eventBus);

        // Đọc dữ liệu excel từ LocalStorage nếu có
        loadExcelDataFromLocalStorage();

        // Tạo FileUpload ẩn nếu chưa có
        if (fileUpload == null) {
            fileUpload = new FileUpload();
            fileUpload.getElement().setAttribute("accept", ".xlsx,.xls");
            fileUpload.getElement().getStyle().setProperty("display", "none");
            RootPanel.get().add(fileUpload);

            fileUpload.addChangeHandler(new ChangeHandler() {
                @Override
                public void onChange(ChangeEvent event) {
                    handleFileSelected(fileUpload.getElement());
                }
            });
        }

        Button uploadBtn = view.getUploadExcelButton();
        uploadBtn.addClickHandler(new ClickHandler() {
            @Override
            public void onClick(ClickEvent event) {
                clickFileUpload(fileUpload.getElement());
            }
        });
    }

    private void handleFileSelected(Element input) {
        readExcelFile(input, this);
    }

    // JSNI để truyền dữ liệu về Activity
    private native void readExcelFile(Element input, UploadActivity activity) /*-{
        var file = input.files[0];
        if (!file) return;
        var reader = new FileReader();
        reader.onload = function(e) {
            var data = e.target.result;
            if ($wnd.XLSX && $wnd.XLSX.read) {
                var workbook = $wnd.XLSX.read(data, {type: 'binary'});
                var firstSheet = workbook.SheetNames[0];
                var worksheet = workbook.Sheets[firstSheet];
                var json = $wnd.XLSX.utils.sheet_to_json(worksheet, {header:1});
                activity.@com.hello.client.activities.upload.UploadActivity::onExcelDataLoaded(Lcom/google/gwt/core/client/JavaScriptObject;)(json);
            } else {
                alert("SheetJS chưa được nạp!");
            }
        };
        reader.readAsBinaryString(file);
    }-*/;

    // Nhận dữ liệu từ JSNI
    public void onExcelDataLoaded(JavaScriptObject jsData) {
        this.excelData = jsData;
        FlexTable table = buildExcelTable(jsData);
        view.showExcelTable(table);
        saveExcelDataToLocalStorage(jsData);
    }

    // Lưu dữ liệu vào LocalStorage
    private native void saveExcelDataToLocalStorage(JavaScriptObject jsData) /*-{
        $wnd.localStorage.setItem("excelData", JSON.stringify(jsData));
    }-*/;

    // Đọc dữ liệu từ LocalStorage
    private void loadExcelDataFromLocalStorage() {
        String json = getExcelDataFromLocalStorage();
        if (json != null && !json.isEmpty()) {
            JavaScriptObject jsData = parseJsonToJsObject(json);
            if (jsData != null) {
                this.excelData = jsData;
                FlexTable table = buildExcelTable(jsData);
                view.showExcelTable(table);
            }
        }
    }

    private native String getExcelDataFromLocalStorage() /*-{
        return $wnd.localStorage.getItem("excelData") || "";
    }-*/;

    private native JavaScriptObject parseJsonToJsObject(String json) /*-{
        try {
            return JSON.parse(json);
        } catch (e) {
            return null;
        }
    }-*/;

    // Tạo bảng và nút chi tiết
    private FlexTable buildExcelTable(JavaScriptObject jsData) {
        GWT.log(jsData.toString());
        FlexTable table = new FlexTable();
        JsArrayMixed rows = jsData.cast();
        int rowIndex = 0;

        for (int i = 5; i < rows.length(); i++) {
            JsArrayMixed row = rows.getObject(i).cast();

            for (int j = 0; j < row.length(); j++) {
                Object cell = row.getObject(j);
                String text = cell != null ? cell.toString() : "";
                table.setText(rowIndex, j, text);


           
            }

            if (rowIndex >= 1 && row.length() > 1 && row.getObject(1) != null && !row.getObject(1).toString().isEmpty()) {
                Button detailBtn = createDetailButton(row);
                table.setWidget(rowIndex, row.length(), detailBtn);
            }
            rowIndex++;
        }
        return table;
    }

    // Tạo nút chi tiết mail
    private Button createDetailButton(JsArrayMixed row) {
        Button detailBtn = new Button("Chi tiết mail");
        detailBtn.addClickHandler(event -> {
            String html = buildMailHtmlTable(row);
            view.showSalaryDetailHtml(html);
        });
        return detailBtn;
    }
    private String safeCell(JsArrayMixed row, int index) {
        String val = getCell(row, index);
        return (val == null || val.trim().isEmpty()) ? "0" : val;
    }
    private String formatMoney(String value) {
        try {
            long money = Long.parseLong(value.replaceAll("[^\\d]", ""));
            StringBuilder sb = new StringBuilder();
            String str = String.valueOf(money);
            int len = str.length();
            int count = 0;
            for (int i = len - 1; i >= 0; i--) {
                sb.insert(0, str.charAt(i));
                count++;
                if (count == 3 && i != 0) {
                    sb.insert(0, '.');
                    count = 0;
                }
            }
            return sb.toString();
        } catch (Exception e) {
            return value;
        }
    }


    // Tạo HTML chi tiết lương
    private String buildMailHtmlTable(JsArrayMixed row) {
        String[] headers = {
            "LHD", "LTN", "Lương tháng", "Ngày công trong tháng", "Ngày công thực tế",
            "Lương thực tế", "Thưởng KPI", "Phụ cấp ăn trưa", "Phụ cấp gửi xe", "Phụ cấp khác",
            "Ngoài giờ OT", "Khoản khác", "Tổng lương", "Lương đóng BHXH", "Trích BHXH",
            "Thuế TNCN", "Khoản trừ khác", "Lương thực nhận", "Ghi chú"
        };
        String[] formulas = {
            "(4)", "(5)", "(6)=(4)+(5)", "(7)", "(8)", "(9)=(6)/(7)*(8)", "(10)", "(11)", "(12)", "(13)",
            "(14)", "(15)", "(16)=sum(10-15)", "(17)", "(18)", "(19)", "(20)", "(21)=(16)-(18)-(19)-(20)", "(26)"
        };
        String[] values = {
                safeCell(row, 3), safeCell(row, 4), safeCell(row, 5), safeCell(row, 6), safeCell(row, 7),
                safeCell(row, 8), safeCell(row, 10), safeCell(row, 11), safeCell(row, 12), safeCell(row, 13),
                safeCell(row, 14), safeCell(row, 15), safeCell(row, 16), safeCell(row, 17), safeCell(row, 18),
                safeCell(row, 19), safeCell(row, 20), safeCell(row, 21), getCell(row, 25)
            };

        StringBuilder sb = new StringBuilder();
        sb.append("<div style='font-family:Arial,sans-serif;max-width:1100px;margin:40px auto;'>")
          .append("<h2 style='color:#333;text-align:center;'>Chi tiết bảng lương tháng</h2>")
          .append("<table style='width:100%;border-collapse:collapse;border:1px solid #bbb;font-size:14px;'>")
          .append("<thead><tr style='background:#f2f2f2;'>");
        for (int i = 0; i < headers.length; i++) {
            String color = (headers[i].contains("Lương")) ? "#b8860b" : "#333";
            sb.append("<th style='border:1px solid #bbb;padding:8px;color:").append(color).append(";font-weight:bold;'>")
              .append(headers[i]).append("</th>");
        }
        sb.append("</tr></thead>");

        // Hàng công thức
        sb.append("<tr style='background:#fffbe6;'>");
        for (String f : formulas) {
            sb.append("<td style='border:1px solid #bbb;padding:6px;text-align:center;color:#666;font-size:13px;'>")
              .append(f).append("</td>");
        }
        sb.append("</tr>");

        // Hàng giá trị
        sb.append("<tr style='text-align:center;'>");
       
        for (int i = 0; i < values.length; i++) {
            String style = "border:1px solid #bbb;padding:8px;";
            if (i == 2 || i == 5 || i == 12 || i == 13 || i == 17) style += "background:#fff8dc;font-weight:bold;";
            if (i == 17) style += "color:green;";
            String value = values[i];
            if (i != 3 && i != 4 && i != 18) {
            	value = formatMoney(value) + "đ";
            }
            sb.append("<td style='").append(style).append("'>").append(value).append("</td>");
        }
        sb.append("</tr>");

        sb.append("</table></div>");
        return sb.toString();
    }

    private String getCell(JsArrayMixed row, int idx) {
        Object cell = row.getObject(idx);
        return cell != null ? cell.toString() : "";
    }

    // JSNI để click vào input file
    private native void clickFileUpload(com.google.gwt.dom.client.Element elem) /*-{
        elem.click();
    }-*/;

    @Override
    protected void onSubjectSelected(Subject subject) {
        // Không cần xử lý ở đây
    }
    
}