import java.awt.*;
import javax.swing.*;

public class AboutPanel extends JPanel {
    public AboutPanel() {
		setLayout(new BorderLayout());
		 
		JLabel aboutLabel=new JLabel("<html><body>Java 计算器<br/>作者 Carmen<br/>详情请阅读README.md</body></html>");

		aboutLabel.setFont(new Font("黑体", Font.PLAIN, 25));
		aboutLabel.setHorizontalAlignment(SwingConstants.CENTER);

		add(aboutLabel,BorderLayout.CENTER);
    }
}
