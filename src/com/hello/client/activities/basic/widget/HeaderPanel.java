package com.hello.client.activities.basic.widget;

import org.gwtbootstrap3.client.ui.Button;
import org.gwtbootstrap3.client.ui.TextBox;

import com.google.gwt.core.client.GWT;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.Composite;
import com.google.gwt.user.client.ui.Widget;

public class HeaderPanel extends Composite {

    private static HeaderPanelUiBinder uiBinder = GWT.create(HeaderPanelUiBinder.class);

    interface HeaderPanelUiBinder extends UiBinder<Widget, HeaderPanel> {
    }

    @UiField Button khoaHocBtn;
    @UiField Button hotComboBtn;
    @UiField Button taiLieuBtn;
    @UiField Button traTuBtn;
    @UiField Button storyBtn;
    @UiField Button themeBtn;
    @UiField Button cartBtn;
    @UiField Button loginBtn;
    @UiField Button registerBtn;
    @UiField TextBox searchBox;
//    @UiField Button hamburgerBtn;
    
    public HeaderPanel() {
        initWidget(uiBinder.createAndBindUi(this));
        themeBtn.addStyleName("rightBtn");
        cartBtn.addStyleName("rightBtn");
        loginBtn.addStyleName("rightBtn");
        registerBtn.addStyleName("rightBtn");
    }

    public Button getKhoaHocBtn() { return khoaHocBtn; }
    public Button getHotComboBtn() { return hotComboBtn; }
    public Button getTaiLieuBtn() { return taiLieuBtn; }
    public Button getTraTuBtn() { return traTuBtn; }
    public Button getStoryBtn() { return storyBtn; }
    public Button getThemeBtn() { return themeBtn; }
    public Button getCartBtn() { return cartBtn; }
    public Button getLoginBtn() { return loginBtn; }
    public Button getRegisterBtn() { return registerBtn; }
    public TextBox getSearchBox() { return searchBox;}
//    public Button getHamburgerBtn() { return hamburgerBtn; }
}