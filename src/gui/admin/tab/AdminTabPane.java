package gui.admin.tab;

import javax.swing.JFrame;

import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

public class AdminTabPane extends TabPane {
    Tab member;
    Tab menu;
    JFrame mainGUI;

    public AdminTabPane(JFrame jFrame, JFrame adminFrame) {
        mainGUI = jFrame;
        member = new Tab("Member");
        member.setClosable(false);
        menu = new Tab("Menu");
        menu.setClosable(false);
        getTabs().addAll(member, menu);
        menu.setContent(new AdminMenuTab(mainGUI, adminFrame));
        member.setContent(new AdminMemberTab(mainGUI, adminFrame));
        
    }
}