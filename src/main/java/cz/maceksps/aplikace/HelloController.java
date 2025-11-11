package cz.maceksps.aplikace;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private Button Btn;

    @FXML
    private TextField txtIP1;

    @FXML
    private TextField txtIP2;

    @FXML
    private TextField txtIP3;

    @FXML
    private TextField txtIP4;

    @FXML
    private Label txtLabel1;

    @FXML
    private Label txtLabel2;

    @FXML
    private Label txtLabel3;

    @FXML
    private Label txtLabel4;

    @FXML
    private TextField txtM1;

    @FXML
    private TextField txtM2;

    @FXML
    private TextField txtM3;

    @FXML
    private TextField txtM4;

    @FXML
    void onButtonClick(ActionEvent event) {


        int ip, maska, sit;
        ip = Integer.parseInt(txtIP1.getText());
        maska = Integer.parseInt(txtM1.getText());
        sit = ip & maska;
        txtLabel1.setText(String.valueOf(sit));


        int ip1, maska1, sit1;
        ip1 = Integer.parseInt(txtIP2.getText());
        maska1 = Integer.parseInt(txtM2.getText());
        sit1 = ip1 & maska1;
        txtLabel2.setText(String.valueOf(sit1));


        int ip2, maska2, sit2;
        ip2 = Integer.parseInt(txtIP3.getText());
        maska2 = Integer.parseInt(txtM3.getText());
        sit2 = ip2 & maska2;
        txtLabel3.setText(String.valueOf(sit2));


        int ip3, maska3, sit3;
        ip3 = Integer.parseInt(txtIP4.getText());
        maska3 = Integer.parseInt(txtM4.getText());
        sit3 = ip3 & maska3;
        txtLabel4.setText(String.valueOf(sit3));


    }

}
