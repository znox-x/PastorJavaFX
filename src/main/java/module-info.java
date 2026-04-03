module com.example.pastorjavafx.pastor_javafxgui {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens com.example.pastorjavafx.pastor_javafxgui to javafx.fxml;
    exports com.example.pastorjavafx.pastor_javafxgui;
    exports GeographyQuiz;
    opens GeographyQuiz to javafx.fxml;
    exports NumberCounter;
    opens NumberCounter to javafx.fxml;
    exports PizzaOrderSystem;
    opens PizzaOrderSystem to javafx.fxml;
}