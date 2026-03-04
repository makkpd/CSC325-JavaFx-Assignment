import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        // ===== MENU BAR =====
        MenuBar menuBar = new MenuBar();

        Menu fileMenu = new Menu("File");
        Menu editMenu = new Menu("Edit");
        Menu themeMenu = new Menu("Theme");
        Menu helpMenu = new Menu("Help");

        fileMenu.getItems().addAll(
                new MenuItem("New"),
                new MenuItem("Open"),
                new MenuItem("Exit")
        );

        menuBar.getMenus().addAll(fileMenu, editMenu, themeMenu, helpMenu);
        root.setTop(menuBar);

        // ===== LEFT PANEL =====
        VBox leftPanel = new VBox();
        leftPanel.getStyleClass().add("left-panel");
        leftPanel.setAlignment(Pos.TOP_CENTER);
        leftPanel.setPadding(new Insets(20));

        ImageView profileImage = new ImageView(
                new Image("https://cdn-icons-png.flaticon.com/512/149/149071.png")
        );
        profileImage.setFitWidth(120);
        profileImage.setFitHeight(120);

        leftPanel.getChildren().add(profileImage);
        root.setLeft(leftPanel);

        // ===== CENTER TABLE =====
        TableView<Person> tableView = new TableView<>();

        TableColumn<Person, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Person, String> firstNameCol = new TableColumn<>("First Name");
        firstNameCol.setCellValueFactory(new PropertyValueFactory<>("firstName"));

        TableColumn<Person, String> lastNameCol = new TableColumn<>("Last Name");
        lastNameCol.setCellValueFactory(new PropertyValueFactory<>("lastName"));

        TableColumn<Person, String> deptCol = new TableColumn<>("Department");
        deptCol.setCellValueFactory(new PropertyValueFactory<>("department"));

        TableColumn<Person, String> majorCol = new TableColumn<>("Major");
        majorCol.setCellValueFactory(new PropertyValueFactory<>("major"));

        TableColumn<Person, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        tableView.getColumns().addAll(idCol, firstNameCol, lastNameCol, deptCol, majorCol, emailCol);
        root.setCenter(tableView);

        // ===== RIGHT PANEL =====
        VBox rightPanel = new VBox(15);
        rightPanel.getStyleClass().add("right-panel");
        rightPanel.setPadding(new Insets(20));

        TextField firstNameField = new TextField();
        firstNameField.setPromptText("First Name");

        TextField lastNameField = new TextField();
        lastNameField.setPromptText("Last Name");

        TextField deptField = new TextField();
        deptField.setPromptText("Department");

        TextField majorField = new TextField();
        majorField.setPromptText("Major");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField imageField = new TextField();
        imageField.setPromptText("imageURL");

        Button clearBtn = new Button("Clear");
        Button addBtn = new Button("Add");
        Button deleteBtn = new Button("Delete");
        Button editBtn = new Button("Edit");

        clearBtn.getStyleClass().add("action-button");
        addBtn.getStyleClass().add("action-button");
        deleteBtn.getStyleClass().add("action-button");
        editBtn.getStyleClass().add("action-button");

        rightPanel.getChildren().addAll(
                firstNameField,
                lastNameField,
                deptField,
                majorField,
                emailField,
                imageField,
                clearBtn,
                addBtn,
                deleteBtn,
                editBtn
        );

        root.setRight(rightPanel);

        // ===== FOOTER =====
        HBox footer = new HBox();
        footer.getStyleClass().add("footer");
        footer.setPrefHeight(30);
        root.setBottom(footer);

        Scene scene = new Scene(root, 1100, 650);
        scene.getStylesheets().add("style.css");

        stage.setTitle("FSC CSC325 - Full Stack Project");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}