import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CalFrame extends JFrame implements ActionListener {
    public CalFrame() {
        setTitle("计算器");
        setSize(1200,900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        scientificItem=new JMenuItem("科学计算器");    
        angleItem=new JMenuItem("角度转换");

        selectMenu.add(scientificItem);
        selectMenu.add(angleItem);

        aboutItem=new JMenuItem("关于");

        helpMenu.add(aboutItem);

        menuBar.add(selectMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);

        setContentPane(new ScientificCalculatorPanel());

        try {
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsClassicLookAndFeel");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (InstantiationException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }

        scientificItem.addActionListener(this);
        angleItem.addActionListener(this);
        aboutItem.addActionListener(this);

        getContentPane().requestFocus();

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source=e.getSource();
        if (source.equals(scientificItem)) {
            showSpecifiedPanel(new ScientificCalculatorPanel());
        } else if (source.equals(angleItem)) {
            showSpecifiedPanel(new AngleTransformationPanel());
        } else if (source.equals(aboutItem)) {
            About.getAbout();
        }
    
    }
    private void showSpecifiedPanel(JPanel contentPanel) {
        setContentPane(contentPanel);
        revalidate();
    }
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new CalFrame();
            }
        });
    }

    private JMenuBar menuBar=new JMenuBar();
    private JMenu selectMenu=new JMenu("选项");
    private JMenu helpMenu=new JMenu("帮助");
    private JMenuItem scientificItem,angleItem,aboutItem;
}
