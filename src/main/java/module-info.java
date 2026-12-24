/** The harbor simulation application. */
@SuppressWarnings("module") // the name follows the GitHub account
module com.github.sxone64.harbor {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.jspecify;

    exports com.github.sxone64.harbor to javafx.graphics;
}
