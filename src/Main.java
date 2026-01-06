import Item.Item;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import Data.*;
import Member.*;
import Rental.*;

public class Main extends Application {

    private final Member member                         = new Member();
    private final Inventory inventory                   = new Inventory();
    private final MemberRegistry memberReg              = new MemberRegistry();
    private final MembershipService membershipService   = new MembershipService(memberReg);
    private final RentalService rentalService           = new RentalService(inventory, memberReg);

    private Label label1;
    private Label label2;

    @Override
    public void start(Stage stage) {
        label1 = new Label("Uthyrning");
        label2 = new Label("Medlemmar");

        Button buttonStartrent      = new Button("Starta uthyrning");
        Button buttonStoprent       = new Button("Avsluta uthyrning");
        Button buttonCurrentrent    = new Button("Visa uthyrningar");
        Button buttonRevenue        = new Button("Visa intäkter");
        Button buttonAddmember      = new Button("Lägg till medlemmar");
        Button buttonChangemember   = new Button("Ändra medlem via id");
        Button buttonRenthistory    = new Button("Uthyrningshistorik");

        Tab tab1 = new Tab("Lager");
        Tab tab2 = new Tab("Medlemmar");



        VBox vBoxInv = new VBox(10.0,label1, buttonStartrent, buttonStoprent, buttonCurrentrent, buttonRevenue);
        vBoxInv.setAlignment(Pos.TOP_CENTER);
        vBoxInv.setPrefWidth(200);

        inventory.loadDatabase();
        memberReg.loadMemberData();

        ObservableList<Item> items = FXCollections.observableArrayList(inventory.getList());

        TableView<Item> tableViewItem = new TableView<>();
        TableColumn titleColumnRent = new TableColumn<>("Lagerstatus");
        titleColumnRent.impl_setReorderable(false);
        TableColumn<Item, Number> idColumnItem = new TableColumn<>("ID");
        idColumnItem.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getId());
        });
        TableColumn<Item, Number> wheelColumnItem = new TableColumn<>("Hjul");
        wheelColumnItem.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getWheels());
        });
        TableColumn<Item, String> titleColumnItem = new TableColumn<>("Modell");
        titleColumnItem.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getModel());
        });
        TableColumn<Item, Boolean> availableColumnItem = new TableColumn<>("Tillgänglig");
        availableColumnItem.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().isAvailable());
        });
        TableColumn<Item, String> nameColumnItem = new TableColumn<>("Märke");
        nameColumnItem.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getName());
        });
        TableColumn<Item, Number> priceColumnItem = new TableColumn<>("Pris");
        priceColumnItem.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getPrice());
        });
        titleColumnRent.getColumns().addAll(idColumnItem, wheelColumnItem, titleColumnItem, nameColumnItem, priceColumnItem, availableColumnItem);
        idColumnItem.setMinWidth(20);
        idColumnItem.impl_setReorderable(false);
        wheelColumnItem.setMinWidth(60);
        wheelColumnItem.impl_setReorderable(false);
        titleColumnItem.setMinWidth(70);
        titleColumnItem.impl_setReorderable(false);
        nameColumnItem.setMinWidth(70);
        nameColumnItem.impl_setReorderable(false);
        priceColumnItem.setMinWidth(70);
        priceColumnItem.impl_setReorderable(false);
        availableColumnItem.setMinWidth(100);
        availableColumnItem.impl_setReorderable(false);

        tableViewItem.getColumns().addAll(titleColumnRent);
        tableViewItem.setItems(items);
        tableViewItem.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableViewItem.setMinHeight(600);

        GridPane itemLayout = new GridPane();
        itemLayout.add(vBoxInv,0,0);
        itemLayout.add(tableViewItem, 1,0);
        itemLayout.setStyle("-fx-font-size: 18");
        itemLayout.setPadding(new Insets(15));



        ObservableList<Rental> rentList = FXCollections.observableArrayList(rentalService.getRentalList());

        TableView<Rental> tableViewRent = new TableView<>();
        TableColumn titleColumn = new TableColumn<>("Uthyrda fordon");
        titleColumn.impl_setReorderable(false);
        TableColumn<Rental, Number> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getItem().getId());
        });
        TableColumn<Rental, String> modelColumn = new TableColumn<>("Modell");
        modelColumn.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getItem().getModel());
        });
        TableColumn<Rental, String> nameColumn = new TableColumn<>("Märke");
        nameColumn.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getItem().getName());
        });
        TableColumn<Rental, Number> priceColumn = new TableColumn<>("Pris");
        priceColumn.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getItem().getPrice());
        });
        TableColumn<Rental, Boolean> availableColumn = new TableColumn<>("Tillgänglig");
        availableColumn.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getItem().isAvailable());
        });
        TableColumn<Rental, String> memberColumn = new TableColumn<>("Medlem");
        memberColumn.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getMember().getName());
        });
        TableColumn<Rental, Number> daysColumn = new TableColumn<>("Dagar");
        daysColumn.setCellValueFactory(cellData -> {
            return new  javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getDays());
        });
        titleColumn.getColumns().addAll(idColumn, modelColumn, nameColumn, priceColumn, availableColumn, memberColumn, daysColumn);
        idColumn.setMinWidth(20);
        idColumn.impl_setReorderable(false);
        modelColumn.setMinWidth(70);
        modelColumn.impl_setReorderable(false);
        nameColumn.setMinWidth(70);
        nameColumn.impl_setReorderable(false);
        priceColumn.setMinWidth(50);
        priceColumn.impl_setReorderable(false);
        availableColumn.setMinWidth(90);
        availableColumn.impl_setReorderable(false);
        memberColumn.setMinWidth(60);
        memberColumn.impl_setReorderable(false);
        daysColumn.setMinWidth(40);
        daysColumn.impl_setReorderable(false);

        tableViewRent.getColumns().addAll(titleColumn);
        tableViewRent.setItems(rentList);
        tableViewRent.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);



        VBox vBoxMember = new VBox(10, label2, buttonAddmember, buttonChangemember, buttonRenthistory);
        vBoxMember.setAlignment(Pos.TOP_CENTER);
        vBoxMember.setMinWidth(200);

        ObservableList<Member> memberList = FXCollections.observableArrayList(memberReg.getMemberreg());

        TableView<Member> tableViewMember = new TableView<>();
        TableColumn titleColumnMember = new TableColumn<>("Medlemmar");
        titleColumnMember.impl_setReorderable(false);
        TableColumn<Member, Number> idColumnMember = new TableColumn<>("ID");
        idColumnMember.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getId());
        });
        TableColumn<Member, String> nameColumnMember = new TableColumn<>("Namn");
        nameColumnMember.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getName());
        });
        TableColumn<Member, String> levelColumn = new TableColumn<>("Nivå");
        levelColumn.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getLevel());
        });
        titleColumnMember.getColumns().addAll(idColumnMember, nameColumnMember, levelColumn);
        idColumnMember.setMinWidth(30);
        idColumnMember.setMaxWidth(30);
        idColumnMember.impl_setReorderable(false);
        nameColumnMember.impl_setReorderable(false);
        levelColumn.impl_setReorderable(false);

        tableViewMember.getColumns().addAll(titleColumnMember);
        tableViewMember.setItems(memberList);
        tableViewMember.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        GridPane memberLayout = new GridPane();
        memberLayout.add(vBoxMember,0,0);
        memberLayout.add(tableViewMember,1,0);
        memberLayout.setStyle("-fx-font-size: 18");
        memberLayout.setPadding(new Insets(15));



        ObservableList<Rental> historyList = FXCollections.observableArrayList(member.getRentalHistory());

        TableView<Rental> tableViewHistory = new TableView<>();
        TableColumn titleColumnHistory = new TableColumn<>("Historik");
        titleColumnHistory.impl_setReorderable(false);
        TableColumn<Rental, Number> idColumnHistory = new TableColumn<>("ID");
        idColumnHistory.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getItem().getId());
        });
        TableColumn<Rental, String> modelColumnHistory = new TableColumn<>("Modell");
        modelColumnHistory.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getItem().getModel());
        });
        TableColumn<Rental, String> nameColumnHistory = new TableColumn<>("Märke");
        nameColumnHistory.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getItem().getName());
        });
        TableColumn<Rental, Number> priceColumnHistory = new TableColumn<>("Kostnad");
        priceColumnHistory.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getCost());
        });
        TableColumn<Rental, String> memberColumnHistory = new TableColumn<>("Medlem");
        memberColumnHistory.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getMember().getName());
        });
        TableColumn<Rental, Number> daysColumnHistory = new TableColumn<>("Dagar");
        daysColumnHistory.setCellValueFactory(cellData -> {
            return new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getDays());
        });
        titleColumnHistory.getColumns().addAll(idColumnHistory, modelColumnHistory, nameColumnHistory, priceColumnHistory, memberColumnHistory,daysColumnHistory);
        idColumnHistory.setMinWidth(30);
        idColumnHistory.setMaxWidth(30);
        idColumnHistory.impl_setReorderable(false);
        modelColumnHistory.impl_setReorderable(false);
        nameColumnHistory.impl_setReorderable(false);
        priceColumnHistory.impl_setReorderable(false);
        memberColumnHistory.impl_setReorderable(false);
        daysColumnHistory.impl_setReorderable(false);

        tableViewHistory.getColumns().addAll(titleColumnHistory);
        tableViewHistory.setItems(historyList);
        tableViewHistory.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);




        buttonStartrent.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                Label labelStartrent = new Label("Starta uthyrning");
                labelStartrent.setStyle("-fx-font-size: 24");

                Button buttonRent = new Button("Starta uthyrning");

                TextField textFieldstart1 = new TextField();
                textFieldstart1.setPromptText("Medlems ID");
                textFieldstart1.setMaxWidth(200);

                TextField textFieldstart2 = new TextField();
                textFieldstart2.setPromptText("Fordons ID");
                textFieldstart2.setMaxWidth(200);

                TextField textFieldstart3 = new TextField();
                textFieldstart3.setPromptText("Antal dagar");
                textFieldstart3.setMaxWidth(200);

                Label labelResultstart = new Label();

                buttonRent.setOnAction(actionEventRent -> {
                    int val1 = Integer.valueOf(textFieldstart1.getText());
                    int val2 = Integer.valueOf(textFieldstart2.getText());
                    int val3 = Integer.valueOf(textFieldstart3.getText());
                    boolean check = rentalService.startRental(val1, val2, val3);
                    if (check) {
                        labelResultstart.setText("Startade uthyrningen");
                    } else {
                        labelResultstart.setText("Kunde inte starta uthyrningen");
                    }
                });

                VBox vBoxStartrent = new VBox(10, labelStartrent, textFieldstart1, textFieldstart2, textFieldstart3, buttonRent, labelResultstart);
                vBoxStartrent.setAlignment(Pos.TOP_CENTER);
                vBoxStartrent.setStyle("-fx-font-size: 20");

                StackPane layoutStartrent = new StackPane();
                layoutStartrent.getChildren().add(vBoxStartrent);
                layoutStartrent.setPadding(new Insets(15));

                Scene sceneStartrent = new Scene(layoutStartrent, 400, 350);

                Stage stageStartrent = new Stage();
                stageStartrent.setTitle("Starta uthyrning");
                stageStartrent.setScene(sceneStartrent);

                stageStartrent.setX(stage.getX() + 100);
                stageStartrent.setY(stage.getY() + 100);

                stageStartrent.setResizable(false);
                stageStartrent.show();
            }
        });

        buttonStoprent.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                Label labelStoprent = new Label("Avsluta uthyrning");
                labelStoprent.setStyle("-fx-font-size: 24");

                Button buttonStop = new Button("Avsluta uthyrning");

                TextField textFieldstop = new TextField();
                textFieldstop.setPromptText("Medlems ID");
                textFieldstop.setMaxWidth(200);

                Label labelResultstop = new Label();

                buttonStop.setOnAction(actionEventStop -> {
                    int valstop = Integer.valueOf(textFieldstop.getText());
                    boolean check1 = rentalService.endRental(valstop);
                    if (check1) {
                        labelResultstop.setText("Uthyrningen har blivit avslutad");
                    } else {
                        labelResultstop.setText("Kunde inte avsluta uthyrningen");
                    }
                });

                VBox vBoxStoprent = new VBox(10, labelStoprent, textFieldstop, buttonStop, labelResultstop);
                vBoxStoprent.setAlignment(Pos.TOP_CENTER);
                vBoxStoprent.setStyle("-fx-font-size: 20");

                StackPane layoutStoprent = new StackPane();
                layoutStoprent.getChildren().add(vBoxStoprent);
                layoutStoprent.setPadding(new Insets(15));

                Scene sceneStoprent = new Scene(layoutStoprent, 400,200);

                Stage stageStoprent = new Stage();
                stageStoprent.setTitle("Avsluta uthyrning");
                stageStoprent.setScene(sceneStoprent);

                stageStoprent.setX(stage.getX() + 100);
                stageStoprent.setY(stage.getY() + 100);

                stageStoprent.setResizable(false);
                stageStoprent.show();
            }
        });

        buttonRevenue.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                Label labelRevenue = new Label("Totala summerade intäkter");
                labelRevenue.setStyle("-fx-font-size: 24");
                Label labelSummary = new Label(String.valueOf(rentalService.getSum()));
                labelSummary.setStyle("-fx-font-size: 20");

                VBox vBoxRevenue = new VBox(10, labelRevenue, labelSummary);
                vBoxRevenue.setAlignment(Pos.TOP_CENTER);
                vBoxRevenue.setStyle("-fx-font-size: 18");

                StackPane layoutRevenue = new StackPane();
                layoutRevenue.getChildren().add(vBoxRevenue);
                layoutRevenue.setPadding(new Insets(15));

                Scene sceneRevenue = new Scene(layoutRevenue,400,200);

                Stage stageRevenue = new Stage();
                stageRevenue.setTitle("Intäkts Summering");
                stageRevenue.setScene(sceneRevenue);

                stageRevenue.setX(stage.getX() + 100);
                stageRevenue.setY(stage.getY() + 100);

                stageRevenue.setResizable(false);
                stageRevenue.show();
            }
        });

        buttonCurrentrent.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                rentList.setAll(rentalService.getRentalList());
                Label labelrent = new Label("Aktiva Uthyrningar");
                labelrent.setStyle("-fx-font-size: 24");

                VBox vboxRent = new VBox(10, labelrent,tableViewRent);
                vboxRent.setAlignment(Pos.TOP_CENTER);
                vboxRent.setStyle("-fx-font-size: 18");

                StackPane currentRentLayout = new StackPane();
                currentRentLayout.getChildren().add(vboxRent);
                currentRentLayout.setPadding(new Insets(15));

                Scene sceneCurrentrent = new Scene(currentRentLayout,600,450);

                Stage stageCurrentrent = new Stage();
                stageCurrentrent.setTitle("Uthyrda fordon");
                stageCurrentrent.setScene(sceneCurrentrent);

                stageCurrentrent.setX(stage.getX() + 50);
                stageCurrentrent.setY(stage.getY() + 100);

                stageCurrentrent.setResizable(false);
                stageCurrentrent.show();
            }
        });

        buttonAddmember.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                Label labelAddMember = new Label("Lägg till ny medlem");
                labelAddMember.setStyle("-fx-font-size: 24");

                TextField textFieldAdd1 = new TextField();
                textFieldAdd1.setPromptText("Skriv in namn");
                textFieldAdd1.setMaxWidth(200);

                TextField textFieldAdd2 = new TextField();
                textFieldAdd2.setPromptText("Skriv in prisnivå");
                textFieldAdd2.setMaxWidth(200);

                Button buttonAddmember = new Button("Lägg till medlem");

                Label labelAddresult = new Label();

                buttonAddmember.setOnAction(actionEventAdd -> {
                    String namn = textFieldAdd1.getText();
                    String level = textFieldAdd2.getText();
                    membershipService.addMember(namn, level);
                    labelAddresult.setText("Medlem lades till");
                    memberList.setAll(memberReg.getMemberreg());
                });

                VBox vBoxAddmember = new VBox(10, labelAddMember, textFieldAdd1, textFieldAdd2, buttonAddmember, labelAddresult);
                vBoxAddmember.setAlignment(Pos.TOP_CENTER);
                vBoxAddmember.setStyle("-fx-font-size: 18");

                StackPane layoutAddmember = new StackPane();
                layoutAddmember.getChildren().add(vBoxAddmember);
                layoutAddmember.setPadding(new Insets(15));

                Scene sceneAddmember = new Scene(layoutAddmember,400,300);

                Stage stageAddmember = new Stage();
                stageAddmember.setTitle("Lägg till medlemmar");
                stageAddmember.setScene(sceneAddmember);

                stageAddmember.setX(stage.getX() + 50);
                stageAddmember.setY(stage.getY() + 100);

                stageAddmember.setResizable(false);
                stageAddmember.show();
            }
        });

        buttonChangemember.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                Label labelChange = new Label("Ändra medlem vid ID");
                labelChange.setStyle("-fx-font-size: 24");

                TextField textFieldByid = new TextField();
                textFieldByid.setPromptText("Skriv in ID");
                textFieldByid.setMaxWidth(200);

                Button buttonSearch = new Button("Sök medlem");

                Label labelSum = new Label();

                buttonSearch.setOnAction(new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent actionEvent) {
                        int valSearch = Integer.valueOf(textFieldByid.getText());
                        Member m = membershipService.findById(valSearch);
                        if (m == null) {
                            labelSum.setText("Ingen medlem med det ID");
                            return;
                        }
                        Label labelChanging = new Label("Ändra medlem");
                        labelChanging.setStyle("-fx-font-size: 24");

                        TextField textFieldNewname = new TextField();
                        textFieldNewname.setPromptText("Skriv in nytt namn");
                        textFieldNewname.setMaxWidth(200);

                        TextField textFieldNewlevel = new TextField();
                        textFieldNewlevel.setPromptText("Skriv in ny prisnivå");
                        textFieldNewlevel.setMaxWidth(200);

                        Button buttonChange = new Button("Lägg till medlemmen");

                        Label labelChangeResult = new Label();

                        buttonChange.setOnAction(actionEventChange -> {
                            String valNamn = textFieldNewname.getText();
                            String valLevel = textFieldNewlevel.getText();
                            Member updatedMember = membershipService.changeMember(valSearch, valNamn, valLevel);
                            labelChangeResult.setText("Ändrad till " + updatedMember.getName() + " " + updatedMember.getLevel());
                            memberList.setAll(memberReg.getMemberreg());
                        });

                        VBox vBoxChange = new VBox(10, labelChanging, textFieldNewname, textFieldNewlevel, buttonChange, labelChangeResult);
                        vBoxChange.setAlignment(Pos.TOP_CENTER);
                        vBoxChange.setStyle("-fx-font-size: 18");

                        StackPane layoutChange = new StackPane();
                        layoutChange.getChildren().add(vBoxChange);
                        layoutChange.setPadding(new Insets(15));

                        Scene sceneChange = new Scene(layoutChange, 400, 300);

                        Stage stageChange = new Stage();
                        stageChange.setTitle("Ändra medlem");
                        stageChange.setScene(sceneChange);

                        stageChange.setX(stage.getX() + 70);
                        stageChange.setY(stage.getY() + 120);

                        stageChange.setResizable(false);
                        stageChange.show();
                    }
                });

                VBox vBoxSearch = new VBox(10, labelChange, textFieldByid, buttonSearch, labelSum);
                vBoxSearch.setAlignment(Pos.TOP_CENTER);
                vBoxSearch.setStyle("-fx-font-size: 18");

                StackPane layoutSearch = new StackPane();
                layoutSearch.getChildren().add(vBoxSearch);
                layoutSearch.setPadding(new Insets(15));

                Scene scenesearch = new Scene(layoutSearch,400,200);

                Stage stageSearch = new Stage();
                stageSearch.setTitle("Sök medlem");
                stageSearch.setScene(scenesearch);

                stageSearch.setX(stage.getX() + 50);
                stageSearch.setY(stage.getY() + 100);

                stageSearch.setResizable(false);
                stageSearch.show();
            }
        });

        buttonRenthistory.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                Label labelHistory = new Label("Historik");
                labelHistory.setStyle("-fx-font-size: 24");

                TextField textFieldHistory = new TextField();
                textFieldHistory.setPromptText("Medlems ID");
                textFieldHistory.setMinWidth(200);

                Button buttonHistory = new Button("Sök historik");

                buttonHistory.setOnAction(actionEventHistory -> {
                    int valHistory = Integer.valueOf(textFieldHistory.getText());
                    Member m2 = membershipService.findById(valHistory);
                    historyList.setAll(m2.getRentalHistory());
                });

                VBox vBoxHistory = new VBox(10,labelHistory, textFieldHistory, buttonHistory);
                vBoxHistory.setAlignment(Pos.TOP_CENTER);
                vBoxHistory.setStyle("-fx-font-size: 18");

                GridPane layoutHistory = new GridPane();
                layoutHistory.add(vBoxHistory,0,0);
                layoutHistory.add(tableViewHistory,1,0);
                layoutHistory.setPadding(new Insets(15));
                layoutHistory.setStyle("-fx-font-size: 18");

                Scene newScene = new Scene(layoutHistory,700,500);

                Stage newWindow = new Stage();
                newWindow.setTitle("Test fönster");
                newWindow.setScene(newScene);

                newWindow.setX(stage.getX());
                newWindow.setY(stage.getY() + 100);

                newWindow.setResizable(false);
                newWindow.show();
            }
        });



        tab1.setContent(itemLayout);
        tab2.setContent(memberLayout);

        TabPane flikar = new TabPane();
        flikar.getTabs().addAll(tab1, tab2);
        flikar.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        flikar.setStyle("-fx-font-size: 20");

        stage.setScene(new Scene(flikar, 700,700));
        stage.setTitle("Wigells Uthyrning");
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}