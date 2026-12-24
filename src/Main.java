
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            GradeTracker dashboard = new GradeTracker();

            dashboard.setVisible(true);

        });
    }
}

