package gui.admin;

import java.awt.BorderLayout;

import javax.swing.JFrame;

import gui.admin.tab.AdminScene;
import gui.admin.tab.AdminTabPane;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;

public class AdminGui extends JFrame {
    JFrame mainGUI;

    public AdminGui(JFrame jFrame){
        mainGUI = jFrame;
        setTitle("카페 키오스크 - 관리자 화면");
		setSize(400, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
		setLayout(new BorderLayout());
        JFXPanel jfxPanel = new JFXPanel();
        add(jfxPanel);
        Platform.runLater(() -> {
            initFX(jfxPanel);
        });
        setVisible(true);
    }

    private void initFX(JFXPanel jfxPanel){
        AdminTabPane tabPane = new AdminTabPane(mainGUI, this);
        AdminScene scene = new AdminScene(tabPane);
        jfxPanel.setScene(scene);
    }
}