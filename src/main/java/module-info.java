module cz.maceksps.aplikace {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.maceksps.aplikace to javafx.fxml;
    exports cz.maceksps.aplikace;
}