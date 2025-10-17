package gui.admin.tab;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import dto.MenuDTO;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TableView.TableViewSelectionModel;
import javafx.scene.layout.*;
import service.MenuService;

public class AdminMenuTab extends VBox {
    Label label;
    JFrame mainGUI;
    JFrame adminGUI;

    MenuService service;
    TableView<MenuDTO> tableView;
    TableViewSelectionModel<MenuDTO> selectionModel;
    ObservableList<MenuDTO> list;
    String name;
    int price;

    Button loginButton;
    Button searchButton;
    Button updateButton;
    Button deleteButton;
    Button backButton;

    AdminMenuTab(JFrame jFrame, JFrame adminFrame) {
        setAlignment(Pos.CENTER);
        setSpacing(10);

        service = new MenuService();
        mainGUI = jFrame;
        adminGUI = adminFrame;
        label = new Label("전체보기");
        getChildren().add(label);
        addTableView();
        addInputBox();
        addActionButton();
        // list.remove(1);
    }

    private void addTableView() {
        tableView = new TableView<>();
        selectionModel = tableView.getSelectionModel();
        selectionModel.setSelectionMode(SelectionMode.SINGLE);
        list = FXCollections.observableArrayList();
        list.addAll(service.allSelect());
        TableColumn<MenuDTO, String> nameColumn = new TableColumn<>("이름");
        nameColumn.setCellValueFactory(p -> p.getValue().getNameProperty());
        TableColumn<MenuDTO, Number> priceColumn = new TableColumn<>("가격");
        priceColumn.setCellValueFactory(p -> p.getValue().getPriceProperty());
        tableView.getColumns().addAll(nameColumn, priceColumn);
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
        TextField menuField = new TextField();
        TextField priceField = new TextField();
        menuBox.getChildren().addAll(
                new Label("메뉴명"),
                menuField);
        priceBox.getChildren().addAll(
                new Label("가격"),
                priceField);
        
        menuField.setOnKeyReleased(e -> {
            name = menuField.getText();
            System.out.println(menuField.getText());
            if (menuField.getText().equals("") || priceField.getText().equals("")) {
                loginButton.setDisable(true);
            } else {
                loginButton.setDisable(false);
            }
            if (menuField.getText().equals("")) {
                searchButton.setDisable(true);
                updateButton.setDisable(true);
                deleteButton.setDisable(true);
            } else {
                searchButton.setDisable(false);
                updateButton.setDisable(false);
                deleteButton.setDisable(false);
            }
        });
        // menuField.focusedProperty().addListener((o, oldValue, newValue) -> {
        //     if (newValue) {
        //         Platform.runLater(() -> {
        //             menuField.deselect();
        //             menuField.positionCaret(menuField.getText().length());
        //         });
        //     }
        // });
        priceField.setOnKeyReleased(e -> {
            String p = priceField.getText();
            if (menuField.getText().equals("") || priceField.getText().equals("")) {
                loginButton.setDisable(true);
            } else {
                loginButton.setDisable(false);
            }
            try {
                price = Integer.parseInt(p);
            } catch (NumberFormatException err) {
                if (err != null) {
                    loginButton.setDisable(true);
                }
            }
        });

        selectionModel.getSelectedItems().addListener(new ListChangeListener<MenuDTO>() {
            @Override
            public void onChanged(Change<? extends MenuDTO> c) {
                MenuDTO m = selectionModel.getSelectedItem();
                menuField.setText(m.getName());
                name = m.getName();
                priceField.setText(Integer.toString(m.getPrice()));
                price = m.getPrice();
                if (menuField.getText().equals("") || priceField.getText().equals("")) {
                    loginButton.setDisable(true);
                } else {
                    loginButton.setDisable(false);
                }
                if (menuField.getText().equals("")) {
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
            MenuDTO menu = new MenuDTO();
            menu.setName(name);
            menu.setPrice(price);
            for (MenuDTO m : list) {
                if (m.getName().equals(menu.getName())) {
                    Alert alert = new Alert(AlertType.ERROR);
                    alert.setContentText("메뉴이미존재");
                    alert.showAndWait();
                    return;
                }
            }
            list.add(menu);
            service.add(menu);

            System.out.println("등록");

        });

        searchButton.setOnAction(e -> {
            MenuDTO menu = new MenuDTO();
            menu.setName(name);
            menu.setPrice(price);
            for (MenuDTO m : list) {
                if (m.getName().equals(menu.getName())) {
                    Alert alert = new Alert(AlertType.INFORMATION);
                    alert.setHeaderText("검색결과");
                    alert.setContentText("이름:" + m.getName() + "\n가격:" + m.getPrice());
                    alert.showAndWait();
                    return;
                }
            }
            Alert alert = new Alert(AlertType.ERROR);
            alert.setContentText("에뉴없음");
            alert.showAndWait();
        });

        updateButton.setOnAction(e -> {
            MenuDTO menu = new MenuDTO();
            String beforeName = selectionModel.getSelectedItem().getName();
            menu.setName(name);
            menu.setPrice(price);
            selectionModel.getSelectedItem().setName(menu.getName());
            selectionModel.getSelectedItem().setPrice(menu.getPrice());
            service.update(beforeName, menu);
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setHeaderText("업데이트결과");
            alert.setContentText("메뉴명:" + name + "\n가격:" + price);
            alert.showAndWait();
        });

        deleteButton.setOnAction(e -> {
            MenuDTO menu = new MenuDTO();
            menu.setName(name);
            menu.setPrice(price);
            for (int i = 0; i < list.size(); i++) {
                MenuDTO m = list.get(i);
                if (m.getName().equals(menu.getName())) {
                    service.delete(menu.getName());
                    list.remove(i);
                    Alert alert = new Alert(AlertType.INFORMATION);
                    alert.setHeaderText("삭제결과");
                    alert.setContentText("이름:" + name + "\n가격:" + price);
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
