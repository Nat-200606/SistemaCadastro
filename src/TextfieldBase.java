import javax.swing.*;
import java.awt.*;

public class TextfieldBase extends JTextField {
    TextfieldBase(String tooltip){
        this.setSize(400,70);
        this.setBackground(Color.GRAY);
        this.setToolTipText(tooltip);
        this.setText(tooltip);
        this.setHorizontalAlignment(CENTER);
    }
}
