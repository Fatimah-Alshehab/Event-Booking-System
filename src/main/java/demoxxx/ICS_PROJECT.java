package demoxxx;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ICS_PROJECT extends Application {
    private Stage primaryStage;
    private VBox loginLayout;
    private VBox adminLayout;
    private VBox userLayout;
    private String loggedInUser;
    private List<Event> events;
    private RadioButton adminButton;
    private RadioButton userButton;
    private Map<Event, Integer> bookedTickets;
    private Label dateLabel;
    private Label timeLabel;
    private Label clockLabel;

    private Map<String, Map<Event, Integer>> userBookedTickets;

    public ICS_PROJECT() {
        userBookedTickets = new HashMap<>();
        loginLayout = new VBox();

    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        clockLabel = new Label();

        this.primaryStage = primaryStage;
        bookedTickets = new HashMap<>();
        // Sample events
        events = new ArrayList<>();
        events.add(new Event("ICS108 CONFERENCE", "Conference", "Annual tech conference", LocalDateTime.of(2024, 5, 15, 10, 0), "Building 22", 100));
        events.add(new Event("Rally Event", "Discussion event", "Live Rally", LocalDateTime.of(2024, 6, 20, 19, 0), "Building 70", 200));
        // Set up login scene
        setupLoginScene();
        // Show login scene
        primaryStage.setScene(new Scene(loginLayout, 600, 500));
        primaryStage.setTitle("Event Booking System - Login");
        primaryStage.show();
        // Start clock
        startClock(dateLabel, timeLabel);
    }

    private void startClock(Label dateLabel, Label timeLabel) {
        Timeline clock = new Timeline(new KeyFrame(Duration.ZERO, e -> {
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            LocalDateTime now = LocalDateTime.now();
            dateLabel.setText(dateFormatter.format(now));
            timeLabel.setText(timeFormatter.format(now));
        }), new KeyFrame(Duration.seconds(1)));
        clock.setCycleCount(Animation.INDEFINITE);
        clock.play();
    }


    private void setupLoginScene() {
        // Header
        Label headerLabel = new Label("BOOKING SYSTEM");
        headerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        headerLabel.setTextFill(Color.rgb(3,68,27));
        // Buttons
        ToggleGroup userGroup = new ToggleGroup();
        adminButton = new RadioButton("Admin");
        userButton = new RadioButton("User");
        adminButton.setToggleGroup(userGroup);
        userButton.setToggleGroup(userGroup);
        adminButton.setAlignment(Pos.CENTER);
        userButton.setAlignment(Pos.CENTER);
        HBox buttonBox = new HBox(adminButton, userButton);
        buttonBox.setSpacing(20);
        buttonBox.setAlignment(Pos.CENTER);

        // Image
        Image kfupm = new Image("file:C:\\Users//fatay\\Pictures\\kfupm.png");
        ImageView kfupmView = new ImageView(kfupm);
        kfupmView.setFitHeight(100);
        kfupmView.setFitWidth(100);
        kfupmView.setPreserveRatio(true);
        VBox image = new VBox(kfupmView);
        image.setAlignment(Pos.TOP_CENTER);

        // Username
        Label usernameLabel = new Label("Username:");
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter your username");
        // Password
        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        // Log in button
        Button loginButton = new Button("Log in");
        loginButton.setOnAction(e -> handleLogin(usernameField.getText(), passwordField.getText(), userGroup.getSelectedToggle()));
        // Sign in info
        Label infoLabel = new Label("New here? Sign in");
        infoLabel.setTextFill(Color.BLUE);
        // Date and Time labels
        dateLabel = new Label();
        timeLabel = new Label();


        // Layout setup
        loginLayout.setBackground(new Background(new BackgroundFill(Color.rgb(210,213,203), CornerRadii.EMPTY, Insets.EMPTY)));
        loginLayout.setPadding(new Insets(20));
        loginLayout.setAlignment(Pos.CENTER);
        loginLayout.getChildren().addAll(image,headerLabel, buttonBox, usernameLabel, usernameField, passwordLabel, passwordField, loginButton, infoLabel, dateLabel, timeLabel);
        loginLayout.setSpacing(10);

        // Start clock
        startClock(dateLabel, timeLabel);
    }


    private void handleLogin(String username, String password, Toggle selectedToggle) {
        if (selectedToggle == adminButton) {
            if (username.equals("Teacher") && password.equals("Teacher123")) {
                loggedInUser = username;
                setupAdminScene();
                primaryStage.setScene(new Scene(adminLayout, 800, 600));
            } else {
                showAlert("Invalid Login", "Invalid admin username or password. Please try again.");
            }
        } else if (selectedToggle == userButton) {
            if ((username.equals("Reema") && password.equals("Reema123")) ||
                    (username.equals("Fatimah") && password.equals("Fatimah123"))) {
                loggedInUser = username;
                setupUserScene();
                primaryStage.setScene(new Scene(userLayout, 800, 600));
            } else {
                showAlert("Invalid Login", "Invalid user username or password. Please try again.");
            }
        }
    }


    private void setupAdminScene() {

        // image
        Image kfupm = new Image("file:C:\\Users//fatay\\Pictures\\kfupm.png");
        ImageView kfupmView = new ImageView(kfupm);
        kfupmView.setFitHeight(100);
        kfupmView.setFitWidth(100);
        kfupmView.setPreserveRatio(true);
        VBox image = new VBox(kfupmView);
        image.setAlignment(Pos.TOP_CENTER);


        // Header
        Label headerLabel = new Label("Hello, " + loggedInUser);
        headerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        headerLabel.setTextFill(Color.rgb(3,68,27));
        VBox back = new VBox(10);
        back.setAlignment(Pos.CENTER);
        Button backbutton = new Button("Back to log-in");
        back.getChildren().add(backbutton);
        backbutton.setOnAction(e -> primaryStage.setScene(loginLayout.getScene()));

        // Date and Time labels
        Label dateLabel = new Label();
        Label timeLabel = new Label();
        startClock(dateLabel, timeLabel);
        // Clock
        Label clockLabel = new Label();
        clockLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        clockLabel.setTextFill(Color.rgb(3,68,27));

        // Upcoming events
        VBox eventsBox = new VBox(10);
        eventsBox.setAlignment(Pos.CENTER);
        Label eventsLabel = new Label("Upcoming Events:");
        eventsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        eventsLabel.setTextFill(Color.rgb(22,37,1));
        eventsBox.getChildren().add(eventsLabel);


        // Previous events
        VBox previousEventsBox = new VBox(10);
        previousEventsBox.setAlignment(Pos.CENTER);
        Label previousEventsLabel = new Label("Previous Events:");
        previousEventsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        previousEventsLabel.setTextFill(Color.rgb(22,37,1));
        previousEventsBox.getChildren().add(previousEventsLabel);

        for (Event event : events) {
            if (event.getDate().isBefore(LocalDateTime.now())) {
                HBox eventBox = new HBox(10);
                eventBox.setAlignment(Pos.CENTER_LEFT);
                Label titleLabel = new Label(event.getTitle());
                titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                Label detailsLabel = new Label(event.getDetails());
                Button editButton = new Button("Edit");
                editButton.setOnAction(e -> handleEditEvent(event));
                Button deleteButton = new Button("Delete");
                deleteButton.setOnAction(e -> handleDeleteEvent(event));
                eventBox.getChildren().addAll(titleLabel, detailsLabel, editButton, deleteButton);
                previousEventsBox.getChildren().add(eventBox);
            } else {
                HBox eventBox = new HBox(10);
                eventBox.setAlignment(Pos.CENTER_LEFT);
                Label titleLabel = new Label(event.getTitle());
                titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                titleLabel.setTextFill(Color.rgb(3,68,27));
                Label detailsLabel = new Label(event.getDetails());
                Button editButton = new Button("Edit");
                editButton.setOnAction(e -> handleEditEvent(event));
                Button deleteButton = new Button("Delete");
                deleteButton.setOnAction(e -> handleDeleteEvent(event));
                eventBox.getChildren().addAll(titleLabel, detailsLabel, editButton, deleteButton);
                eventsBox.getChildren().add(eventBox);
            }
        }

        // Add button
        Button addButton = new Button("Add Event");
        addButton.setOnAction(e -> handleAddEvent());

        // Layout setup
        adminLayout = new VBox(20);
        adminLayout.setBackground(new Background(new BackgroundFill(Color.rgb(210,213,203), CornerRadii.EMPTY, Insets.EMPTY)));
        adminLayout.setPadding(new Insets(20));
        adminLayout.setAlignment(Pos.CENTER);
        adminLayout.getChildren().addAll(image, headerLabel, eventsBox, previousEventsLabel, previousEventsBox, addButton, clockLabel, dateLabel, timeLabel, back);

        // Start clock
        startClock(dateLabel, timeLabel);
    }


    private void handleEditEvent(Event event) {
        // Open a window for editing the event
        Stage editEventStage = new Stage();
        editEventStage.setHeight(700);
        editEventStage.initModality(Modality.APPLICATION_MODAL);
        editEventStage.setTitle("Edit Event");

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        // Add event form components (title, category, description, date, time, location, capacity)
        Label titleLabel = new Label("Title:");
        TextField titleField = new TextField(event.getTitle());
        Label categoryLabel = new Label("Category:");
        TextField categoryField = new TextField(event.getCategory());
        Label descriptionLabel = new Label("Description:");
        TextField descriptionField = new TextField(event.getDescription());
        Label dateLabel = new Label("Date:");
        DatePicker datePicker = new DatePicker(event.getDate().toLocalDate());
        Label timeLabel = new Label("Time:");
        TextField timeField = new TextField(event.getTime());
        Label locationLabel = new Label("Location:");
        TextField locationField = new TextField(event.getLocation());
        Label capacityLabel = new Label("Capacity:");
        TextField capacityField = new TextField(String.valueOf(event.getCapacity()));

        // Save Changes button
        Button saveButton = new Button("Save Changes");
        saveButton.setOnAction(e -> {
            // Update the event details
            event.setTitle(titleField.getText());
            event.setCategory(categoryField.getText());
            event.setDescription(descriptionField.getText());
            event.setDate(LocalDateTime.of(datePicker.getValue(), event.getTimeAsLocalTime()));
            event.setTime(timeField.getText());
            event.setLocation(locationField.getText());
            event.setCapacity(Integer.parseInt(capacityField.getText()));

            // Update the event in the events list
            events.set(events.indexOf(event), event);

            // Update the admin and user scenes to reflect changes
            setupAdminScene();
            primaryStage.setScene(new Scene(adminLayout, 800, 600)); // Refresh the admin scene
            setupUserScene();

            // Close the edit window
            editEventStage.close();
        });

        layout.getChildren().addAll(titleLabel, titleField, categoryLabel, categoryField, descriptionLabel, descriptionField,
                dateLabel, datePicker, timeLabel, timeField, locationLabel, locationField, capacityLabel, capacityField, saveButton);

        Scene scene = new Scene(layout, 400, 400);
        editEventStage.setScene(scene);
        editEventStage.show();
    }

    private void handleDeleteEvent(Event event) {
        // Implement logic to delete the event
        ButtonType yesButton = new ButtonType("Yes");
        ButtonType cancelButton = new ButtonType("cancel");
        Alert deleteAlert = new Alert(Alert.AlertType.CONFIRMATION, "Proceed with the action?", yesButton, cancelButton);
        deleteAlert.setTitle("Confirmation Required");
        deleteAlert.setHeaderText("Confirm Your delete");
        deleteAlert.setContentText("Are you sure you want to delete this event?");


        Optional<ButtonType> result = deleteAlert.showAndWait();
        if (result.isPresent() && result.get() == yesButton) {
            events.remove(event);
        }

        setupAdminScene();
        primaryStage.setScene(new Scene(adminLayout, 800, 600)); // Refresh the admin scene
    }

    private void handleAddEvent() {
        Stage addEventStage = new Stage();
        addEventStage.setHeight(700);
        addEventStage.initModality(Modality.APPLICATION_MODAL);
        addEventStage.setTitle("Add Event");

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        // Add event form components (title, category, description, date, time, location, capacity)
        Label titleLabel = new Label("Title:");
        TextField titleField = new TextField();
        Label categoryLabel = new Label("Category:");
        TextField categoryField = new TextField();
        Label descriptionLabel = new Label("Description:");
        TextField descriptionField = new TextField();
        Label dateLabel = new Label("Date:");
        DatePicker datePicker = new DatePicker();
        Label timeLabel = new Label("Time:");
        TextField timeField = new TextField();
        Label locationLabel = new Label("Location:");
        TextField locationField = new TextField();
        Label capacityLabel = new Label("Capacity:");
        TextField capacityField = new TextField();

        // Add button
        Button addButton = new Button("Add");
        addButton.setOnAction(e -> {
            // Dummy implementation, replace with actual event addition logic
            events.add(new Event(titleField.getText(), categoryField.getText(), descriptionField.getText(),
                    LocalDateTime.of(datePicker.getValue(), LocalTime.parse(timeField.getText())), locationField.getText(), Integer.parseInt(capacityField.getText())));
            setupAdminScene();
            primaryStage.setScene(new Scene(adminLayout, 800, 600)); // Refresh the admin scene

            addEventStage.close();
        });

        layout.getChildren().addAll(titleLabel, titleField, categoryLabel, categoryField, descriptionLabel, descriptionField,
                dateLabel, datePicker, timeLabel, timeField, locationLabel, locationField, capacityLabel, capacityField, addButton);

        Scene scene = new Scene(layout, 400, 400);
        addEventStage.setScene(scene);
        addEventStage.show();
    }

    private void setupUserScene() {

        // Image
        Image kfupm = new Image("file:C:\\Users//fatay\\Pictures\\kfupm.png");
        ImageView kfupmView = new ImageView(kfupm);
        kfupmView.setFitHeight(100);
        kfupmView.setFitWidth(100);
        kfupmView.setPreserveRatio(true);
        VBox image = new VBox(kfupmView);
        image.setAlignment(Pos.TOP_CENTER);


        // Header
        Label headerLabel = new Label("Hello, " + loggedInUser);
        headerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        headerLabel.setTextFill(Color.rgb(3,68,27));


        // Date and Time labels
        Label dateLabel = new Label();
        Label timeLabel = new Label();

        // Clock
        Label clockLabel = new Label();
        clockLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        clockLabel.setTextFill(Color.BLACK);

        VBox back = new VBox(10);
        back.setAlignment(Pos.CENTER);
        Button backbutton = new Button("Back to log-in");
        back.getChildren().add(backbutton);
        backbutton.setOnAction(e -> primaryStage.setScene(loginLayout.getScene()));

        // Upcoming events
        VBox eventsBox = new VBox(10);
        eventsBox.setAlignment(Pos.CENTER_LEFT);
        Label eventsLabel = new Label("Upcoming Events:");
        eventsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        eventsLabel.setTextFill(Color.rgb(22,37,1));
        eventsBox.getChildren().add(eventsLabel);

        for (Event event : events) {
            if (event.getDate().isAfter(LocalDateTime.now())) {
                HBox eventBox = new HBox(10);
                eventBox.setAlignment(Pos.CENTER_LEFT);
                Label titleLabel = new Label(event.getTitle());
                titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
                titleLabel.setTextFill(Color.rgb(3,68,27));
                Label detailsLabel = new Label(event.getDetails());
                Button bookButton = new Button("Book");
                bookButton.setOnAction(e -> handleBookTickets(event, loggedInUser));
                eventBox.getChildren().addAll(titleLabel, detailsLabel, bookButton, image);
                eventsBox.getChildren().add(eventBox);
            }
        }

        // Tickets button
        Button ticketsButton = new Button("Tickets");
        ticketsButton.setOnAction(e -> handleShowTickets(loggedInUser));

        // Layout setup
        userLayout = new VBox(20);
        userLayout.setBackground(new Background(new BackgroundFill(Color.rgb(210,213,203), CornerRadii.EMPTY, Insets.EMPTY)));
        userLayout.setPadding(new Insets(20));
        userLayout.setAlignment(Pos.CENTER);
        userLayout.getChildren().addAll(image, headerLabel, eventsBox, ticketsButton, clockLabel, dateLabel, timeLabel, back);

        // Start clock
        startClock(dateLabel, timeLabel);
    }


    private void handleBookTickets(Event event, String username) {
        Stage bookTicketsStage = new Stage();
        bookTicketsStage.setWidth(400);
        bookTicketsStage.setHeight(300);
        bookTicketsStage.initModality(Modality.APPLICATION_MODAL);
        bookTicketsStage.setTitle("Book Tickets");

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        Label titleLabel = new Label("Event: " + event.getTitle());
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        TextField quantityField = new TextField();
        quantityField.setPromptText("Enter quantity");

        Button bookButton = new Button("Book");
        bookButton.setOnAction(e -> {
            int quantity = Integer.parseInt(quantityField.getText());
            if (event.getCapacity() < quantity) {
                showAlert("Capacity Exceeded", "Only " + event.getCapacity() + " tickets are available.");
                return;
            }

            Map<Event, Integer> userTickets = userBookedTickets.getOrDefault(username, new HashMap<>());
            int currentQuantity = userTickets.getOrDefault(event, 0);
            int totalQuantity = currentQuantity + quantity;

            if (totalQuantity > event.getCapacity()) {
                showAlert("Capacity Exceeded", "You can't book more than " + event.getCapacity() + " tickets.");
                return;
            }

            event.setCapacity(event.getCapacity() - quantity);
            event.setBookedBy(username);
            userTickets.put(event, totalQuantity);
            userBookedTickets.put(username, userTickets);

            setupUserScene();
            primaryStage.setScene(new Scene(userLayout, 800, 600));
            bookTicketsStage.close();
        });

        layout.getChildren().addAll(titleLabel, quantityField, bookButton);

        Scene scene = new Scene(layout, 300, 200);
        bookTicketsStage.setScene(scene);
        bookTicketsStage.show();
    }


    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void handleShowTickets(String username) {
        Map<Event, Integer> userTickets = userBookedTickets.getOrDefault(username, new HashMap<>());

        Stage ticketsStage = new Stage();
        ticketsStage.setWidth(400);
        ticketsStage.setHeight(300);
        ticketsStage.initModality(Modality.APPLICATION_MODAL);
        ticketsStage.setTitle("Tickets");

        // Display booked tickets
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        int totalTickets = 0; // Initialize totalTickets counter
        for (int quantity : userTickets.values()) {
            totalTickets += quantity; // Accumulate total tickets
        }

        Label titleLabel = new Label("Tickets Booked: " + totalTickets);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        if (userTickets.isEmpty()) {
            showAlert("No Tickets", "You have not booked any tickets.");
        } else {
            VBox ticketsContainer = new VBox(10);
            ticketsContainer.setAlignment(Pos.CENTER_LEFT);
            for (Map.Entry<Event, Integer> entry : userTickets.entrySet()) {
                Event event = entry.getKey();
                int quantity = entry.getValue();
                Label eventLabel = new Label("Event: " + event.getTitle() + " | Quantity: " + quantity);
                eventLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
                ticketsContainer.getChildren().add(eventLabel);
            }
            layout.getChildren().addAll(titleLabel, ticketsContainer);
        }

        Scene scene = new Scene(layout, 300, 200);
        ticketsStage.setScene(scene);
        ticketsStage.show();
    }



}
