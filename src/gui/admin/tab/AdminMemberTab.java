package gui.admin.tab;

import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import dto.GuestDTO;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TableView.TableViewSelectionModel;
import javafx.scene.layout.*;
import service.MemberService;

public class AdminMemberTab extends VBox {
    Label label;
    JFrame mainGUI;
    JFrame adminGUI;

    MemberService service;
    String phoneNum;
    int point;
    TableView<GuestDTO> tableView;
    TableViewSelectionModel<GuestDTO> selectionModel;
    ObservableList<GuestDTO> list;

    Button loginButton;
    Button searchButton;
    Button updateButton;
    Button deleteButton;
    Button backButton;

    AdminMemberTab(JFrame jFrame, JFrame adminFrame) {
        setAlignment(Pos.CENTER);
        setSpacing(10);

        service = new MemberService();
        mainGUI = jFrame;
        adminGUI = adminFrame;
        label = new Label("전체보기");
        getChildren().add(label);
        addTableView();
        addInputBox();
        addActionButton();
    }

    private void addTableView() {
        tableView = new TableView<>();
        selectionModel = tableView.getSelectionModel();
        selectionModel.setSelectionMode(SelectionMode.SINGLE);
        list = FXCollections.observableArrayList();

        ArrayList<GuestDTO> guestDTOs = service.selectAllMember();
        list.addAll(guestDTOs);
        TableColumn<GuestDTO, String> numColumn = new TableColumn<>("전화번호");
        numColumn.setCellValueFactory(p -> p.getValue().getPhoneNumProperty());
        TableColumn<GuestDTO, Number> nameColumn = new TableColumn<>("포인트");
        nameColumn.setCellValueFactory(p -> p.getValue().getPointProperty());

        tableView.getColumns().addAll(numColumn, nameColumn);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableView.setItems(list);
        label = new Label("Menu");
        getChildren().add(tableView);

    }

    private void addInputBox() {

        HBox menuBox = new HBox();
        HBox priceBox = new HBox();
        menuBox.setAlignment(Pos.CENTER);
        priceBox.setAlignment(Pos.CENTER);
        getChildren().addAll(menuBox, priceBox);
        TextField memberField = new TextField();
        TextField pointField = new TextField();
        menuBox.getChildren().addAll(
                new Label("전화번호"), memberField);
        priceBox.getChildren().addAll(
                new Label("포인트"), pointField);

        memberField.setOnKeyReleased(e -> {
            phoneNum = memberField.getText();
            System.out.println(memberField.getText());
            if (memberField.getText().equals("") || pointField.getText().equals("")) {
                loginButton.setDisable(true);
            } else {
                loginButton.setDisable(false);
            }
            if (memberField.getText().equals("")) {
                searchButton.setDisable(true);
                updateButton.setDisable(true);
                deleteButton.setDisable(true);
            } else {
                searchButton.setDisable(false);
                updateButton.setDisable(false);
                deleteButton.setDisable(false);
            }
        });
        pointField.setOnKeyReleased(e -> {
            String p = pointField.getText();
            if (memberField.getText().equals("") || pointField.getText().equals("")) {
                loginButton.setDisable(true);
            } else {
                loginButton.setDisable(false);
            }
            try {
                point = Integer.parseInt(p);
            } catch (NumberFormatException err) {
                if (err != null) {
                    loginButton.setDisable(true);
                }
            }
        });

        selectionModel.getSelectedItems().addListener(new ListChangeListener<GuestDTO>() {
            @Override
            public void onChanged(Change<? extends GuestDTO> c) {
                GuestDTO g = selectionModel.getSelectedItem();
                memberField.setText(g.getTelNo());
                phoneNum = g.getTelNo();
                pointField.setText(Integer.toString(g.getPoint()));
                point = g.getPoint();
                if (memberField.getText().equals("") || pointField.getText().equals("")) {
                    loginButton.setDisable(true);
                } else {
                    loginButton.setDisable(false);
                }
                if (memberField.getText().equals("")) {
                    searchButton.setDisable(true);
                    updateButton.setDisable(true);
                    deleteButton.setDisable(true);
                } else {
                    searchButton.setDisable(false);
                    updateButton.setDisable(false);
                    deleteButton.setDisable(false);
                }
            }
        });
    }

    private void addActionButton() {
        HBox actionbuttonBox = new HBox();
        actionbuttonBox.setAlignment(Pos.CENTER);
        actionbuttonBox.setSpacing(20);
        loginButton = new Button("등록");
        searchButton = new Button("검색");
        updateButton = new Button("수정");
        deleteButton = new Button("삭제");
        backButton = new Button("돌아가기");
        loginButton.setDisable(true);
        searchButton.setDisable(true);
        updateButton.setDisable(true);
        deleteButton.setDisable(true);
        getChildren().add(actionbuttonBox);
        actionbuttonBox.getChildren().addAll(loginButton, searchButton, updateButton, deleteButton, backButton);

        loginButton.setOnAction(e -> {
            GuestDTO guset = new GuestDTO();
            guset.setTelNo(phoneNum);
            guset.setPoint(point);
            service.addOneMember(guset);
            for (GuestDTO m : list) {
                if (m.getTelNo().equals(guset.getTelNo())) {
                    Alert alert = new Alert(AlertType.ERROR);
                    alert.setContentText("회원이미존재");
                    alert.showAndWait();
                    return;
                }
            }

            list.add(guset);
            System.out.println("등록");
        });

        searchButton.setOnAction(e -> {
            GuestDTO guest = new GuestDTO();
            guest.setTelNo(phoneNum);
            for (GuestDTO g : list) {
                if (g.getTelNo().equals(guest.getTelNo())) {
                    Alert alert = new Alert(AlertType.INFORMATION);
                    alert.setHeaderText("검색결과");
                    alert.setContentText("전화번호:" + g.getTelNo() + "\n포인트:" + g.getPoint());
                    alert.showAndWait();
                    return;
                }
            }
            Alert alert = new Alert(AlertType.ERROR);
            alert.setContentText("멤버없음");
            alert.showAndWait();
        });

        updateButton.setOnAction(e -> {
            GuestDTO guset = new GuestDTO();
            String beforeTelNo = selectionModel.getSelectedItem().getTelNo();
            guset.setTelNo(phoneNum);
            guset.setPoint(point);
            selectionModel.getSelectedItem().setTelNo(guset.getTelNo());
            selectionModel.getSelectedItem().setPoint(guset.getPoint());
            service.updateOneMember(guset, beforeTelNo);
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setHeaderText("업데이트결과");
            alert.setContentText("전화번호:" + phoneNum + "\n포인트:" + point);
            alert.showAndWait();
        });

        deleteButton.setOnAction(e -> {
            GuestDTO guset = new GuestDTO();
            guset.setTelNo(phoneNum);
            guset.setPoint(point);
            for (int i = 0; i < list.size(); i++) {
                GuestDTO g = list.get(i);
                if (g.getTelNo().equals(guset.getTelNo())) {
                    service.deleteOneMember(guset);
                    list.remove(i);
                    Alert alert = new Alert(AlertType.INFORMATION);
                    alert.setHeaderText("삭제결과");
                    alert.setContentText("전화번호:" + phoneNum + "\n포인트:" + point);
                    alert.showAndWait();
                    return;
                }
            }
            Alert alert = new Alert(AlertType.ERROR);
            alert.setContentText("멤버없음");
            alert.showAndWait();
        });

        backButton.setOnAction(e -> {
            SwingUtilities.invokeLater(() -> {
                mainGUI.setVisible(true);
                adminGUI.setVisible(false);
            });
        });
    }
}
