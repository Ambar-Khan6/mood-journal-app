module ca.ucalgary.lsandhu.projectgui {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.testng;


    opens ca.ucalgary.lsandhu.projectgui to javafx.fxml;
    exports ca.ucalgary.lsandhu.projectgui;
}