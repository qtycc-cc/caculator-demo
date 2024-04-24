import java.awt.*;
import javax.swing.*;
import javax.swing.plaf.*;

public class About {
    public static void getAbout() {
		UIManager.put("OptionPane.buttonFont", new FontUIResource(new Font("黑体", Font.PLAIN, 20)));
		UIManager.put("OptionPane.messageFont", new FontUIResource(new Font(Font.SERIF, Font.PLAIN, 20)));
		UIManager.put("Button.focus", new Color(0, 0, 0, 0));
		JOptionPane.showMessageDialog(null, "<html><body>Java计算器<br/>作者Carmen<br/>详情请阅读README.md</body></html>");
    }
}
