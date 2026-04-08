module ca.ucalgary.lsandhu.projectgui {
    requires javafx.controls;
    requires javafx.fxml;


    opens ca.ucalgary.lsandhu.projectgui to javafx.fxml;
    exports ca.ucalgary.lsandhu.projectgui;
}