module org.example.assignment7_3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;
    requires java.sql;

    opens org.example.assignment7_3 to javafx.fxml;
    opens org.example.assignment7_3.entity to org.hibernate.orm.core;

    exports org.example.assignment7_3;
    exports org.example.assignment7_3.entity;
}
