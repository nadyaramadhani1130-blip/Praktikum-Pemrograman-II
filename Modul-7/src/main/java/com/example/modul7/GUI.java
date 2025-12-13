package com.example.modul7;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class GUI extends Application{
    private CRUD<Activity> service = new ActivityService();
    private TableView<Activity> table = new TableView<>();

    TextField txtActivity = new TextField();
    TextField txtLocation = new TextField();
    TextField txtDate = new TextField();
    TextField txtLongTime = new TextField();

    Activity selected = null;

    @Override
    public void start(Stage stage) {
        Label lblActivity = new Label("Aktivitas:");
        Label lblLocation = new Label("Lokasi:");
        Label lblDate = new Label("Tanggal:");
        Label lblLongTime = new Label("Lama Aktivitas:");

        Button btnCreate = new Button("Create");
        Button btnUpdate = new Button("Update");
        Button btnDelete = new Button("Delete");
        btnUpdate.setDisable(true);
        btnDelete.setDisable(true);

        HBox buttonBox = new HBox(10, btnCreate, btnUpdate, btnDelete);
        btnCreate.setPrefWidth(80);
        btnUpdate.setPrefWidth(80);
        btnDelete.setPrefWidth(80);

        TableColumn<Activity, Integer> idCol = new TableColumn<>("NO");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(30);

        TableColumn<Activity, String> actCol = new TableColumn<>("Aktivitas");
        actCol.setCellValueFactory(new PropertyValueFactory<>("activity"));
        actCol.setPrefWidth(100);

        TableColumn<Activity, String> locCol = new TableColumn<>("Lokasi");
        locCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        locCol.setPrefWidth(100);

        TableColumn<Activity, String> dateCol = new TableColumn<>("Tanggal");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        dateCol.setPrefWidth(80);

        TableColumn<Activity, String> longTimeCol = new TableColumn<>("Lama Aktivitas");
        longTimeCol.setCellValueFactory(new PropertyValueFactory<>("longTime"));
        longTimeCol.setPrefWidth(100);

        table.getColumns().addAll(idCol, actCol, locCol, dateCol, longTimeCol);
        table.setItems(service.getAll());

        table.setOnMouseClicked(e -> {
            Activity a = table.getSelectionModel().getSelectedItem();
            if (a != null) {
                selected = a;
                loadRecordToForm(a);

                btnCreate.setDisable(true);
                btnUpdate.setDisable(false);
                btnDelete.setDisable(false);
            }
        });

        btnCreate.setOnAction(e -> {
            Activity a = new Activity(
                service.getAll().size() + 1,
                txtActivity.getText(),
                txtLocation.getText(),
                txtDate.getText(),
                txtLongTime.getText()
            );
            service.create(a);
            clearForm();
        });

        btnUpdate.setOnAction(e -> {
            if (selected != null) {
                Activity updated = new Activity(
                    selected.getId(),
                    txtActivity.getText(),
                    txtLocation.getText(),
                    txtDate.getText(),
                    txtLongTime.getText()
                );
                service.update(selected, updated);
                table.refresh();
                clearForm();
                btnUpdate.setDisable(true);
                selected = null;
            }
        });

        btnDelete.setOnAction(e -> {
            if (selected != null) {
                service.delete(selected);
                table.refresh();
                resetForm(btnCreate, btnUpdate, btnDelete);
            }
        });

        GridPane root = new GridPane();
        root.setPadding(new Insets(10));
        root.setHgap(10);
        root.setVgap(10);

        root.add(lblActivity, 0, 0);
        root.add(txtActivity, 1, 0);

        root.add(lblLocation, 0, 1);
        root.add(txtLocation, 1, 1);

        root.add(lblDate, 0, 2);
        root.add(txtDate, 1, 2);

        root.add(lblLongTime, 0, 3);
        root.add(txtLongTime, 1, 3);

        root.add(buttonBox, 0, 4, 3, 1);

        root.add(table, 0, 5, 3, 1);

        stage.setScene(new Scene(root, 430, 350));
        stage.setTitle("Outdoor Activity Record");
        stage.show();
    }

    private void loadRecordToForm(Activity a) {
        txtActivity.setText(a.getActivity());
        txtLocation.setText(a.getLocation());
        txtDate.setText(a.getDate());
        txtLongTime.setText(a.getLongTime());
    }

    private void clearForm() {
        txtActivity.clear();
        txtLocation.clear();
        txtDate.clear();
        txtLongTime.clear();
    }

    private void resetForm(Button btnCreate, Button btnUpdate, Button btnDelete) {
        clearForm();
        selected = null;

        btnCreate.setDisable(false);
        btnUpdate.setDisable(true);
        btnDelete.setDisable(true);

        table.getSelectionModel().clearSelection();
    }

    public static void main(String[] args) {
        launch();
    }
}