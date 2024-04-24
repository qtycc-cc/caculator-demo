import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.plaf.basic.*;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;

public class AngleTransformationPanel extends JPanel implements ActionListener {
    public AngleTransformationPanel() {
		setLayout(new BorderLayout());

		leftPanel.setPreferredSize(new Dimension(500,800));

		leftPanel.addMouseListener(new MouseListener() {

			@Override
			public void mouseClicked(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mousePressed(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				requestFocus();
			}
			
		});

		upText.setEditable(false);
		upText.setFont(new Font("黑体", Font.PLAIN, 70));
		upText.setBorder(BorderFactory.createMatteBorder(25, 3, 0, 3, new Color(181, 181, 181)));
		upText.setBackground(new Color(181, 181, 181));

		upText.addMouseListener(new MouseListener() {

			@Override
			public void mouseClicked(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mousePressed(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				requestFocus();
			}
			
		});

		upComboBox.setFont(new Font("黑体", Font.PLAIN, 20));
		
		upComboBox.setUI(new BasicComboBoxUI() {
			@Override
			protected ComboPopup createPopup() {
				return new BasicComboPopup(upComboBox) {{
					setBorder(BorderFactory.createLineBorder(upText.getBackground(), 2));
				}};
			}
			@Override
			protected JButton createArrowButton() {
				JButton arrowButton = new JButton("∨");
				arrowButton.setBackground(upText.getBackground());
				arrowButton.setBorder(null);
				return arrowButton;
			}
		});
		upComboBox.setRenderer(new ListCellRenderer<>() {
			@Override
			public Component getListCellRendererComponent(JList<? extends Object> list, Object value, int index,
			boolean isSelected, boolean cellHasFocus) {
				JLabel result = new JLabel((String) value);
				result.setFont(new Font("黑体", Font.PLAIN, 20));
				result.setOpaque(true);
				result.setBackground(isSelected ? new Color(192,192,192) : upText.getBackground());
				return result;
			}
		});

		upComboBox.setBorder(BorderFactory.createLineBorder(upText.getBackground(), 2));
		upComboBox.setBackground(upText.getBackground());

		upComboBox.getMouseListeners();

		upPanel.add(upText,BorderLayout.CENTER);
		upPanel.add(upComboBox,BorderLayout.SOUTH);

		upPanel.addMouseListener(new MouseListener() {

			@Override
			public void mouseClicked(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mousePressed(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				requestFocus();
			}
			
		});

		downText.setEditable(false);
		downText.setFont(new Font("黑体", Font.PLAIN, 70));
		downText.setBorder(BorderFactory.createMatteBorder(25, 3, 0, 3, new Color(181, 181, 181)));
		downText.setBackground(new Color(181, 181, 181));

		downText.addMouseListener(new MouseListener() {

			@Override
			public void mouseClicked(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mousePressed(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				requestFocus();
			}
			
		});

		downComboBox.setFont(new Font("黑体", Font.PLAIN, 20));
		downComboBox.setUI(new BasicComboBoxUI() {
			@Override
			protected ComboPopup createPopup() {
				return new BasicComboPopup(downComboBox) {{
					this.setBorder(BorderFactory.createLineBorder(upText.getBackground(), 4));
				}};
			}
			@Override
			protected JButton createArrowButton() {
				JButton arrowButton = new JButton("∨");
				arrowButton.setBackground(upText.getBackground());
				arrowButton.setBorder(null);
				return arrowButton;
			}
		});
		downComboBox.setRenderer(new ListCellRenderer<>() {
			@Override
			public Component getListCellRendererComponent(JList<? extends Object> list, Object value, int index,
			boolean isSelected, boolean cellHasFocus) {
				JLabel result = new JLabel((String) value);
				result.setFont(new Font("黑体", Font.PLAIN, 20));
				result.setOpaque(true);
				result.setBackground(isSelected ? new Color(192,192,192) : upText.getBackground());
				return result;
			}
		});

		downComboBox.setBorder(BorderFactory.createLineBorder(upText.getBackground(), 2));
		downComboBox.setBackground(upText.getBackground());
		downComboBox.setSelectedIndex(1);

		downPanel.add(downText,BorderLayout.CENTER);
		downPanel.add(downComboBox,BorderLayout.SOUTH);

		downPanel.addMouseListener(new MouseListener() {

			@Override
			public void mouseClicked(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mousePressed(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				requestFocus();
			}
			
		});

		leftPanel.add(upPanel);
		leftPanel.add(downPanel);

		rightPanel.setPreferredSize(new Dimension(700,800));
		rightPanel.setBackground(new Color(181, 181, 181));

		rightPanel.addMouseListener(new MouseListener() {

			@Override
			public void mouseClicked(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mousePressed(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				requestFocus();
			}
			
		});

		for (int i=0;i<buttonExpr.length;++i) {
			button[i]=new JButton(buttonExpr[i]);
			button[i].setPreferredSize(new Dimension(95,50));
			button[i].setBackground(Color.white);
            button[i].setFont(new Font(Font.SERIF, Font.PLAIN, 50));
			button[i].setBorderPainted(false);
			button[i].addActionListener(this);
			button[i].addMouseListener(new ButtonMouseListener());
			rightPanel.add(button[i]);
		}
		button[0].setVisible(false);

		add(leftPanel,BorderLayout.WEST);
		add(rightPanel,BorderLayout.CENTER);

		addMouseListener(new MouseListener() {

			@Override
			public void mouseClicked(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mousePressed(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				requestFocus();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				requestFocus();
			}
			
		});

		addKeyListener(new ButtonKeyListener());
	}

	@Override
    public void actionPerformed(ActionEvent e) {
        String command=e.getActionCommand();
		if (CalculatorUtil.isNumber(command)||command.equals(".")) {
			serveForNumber(command);
		} else if (command.equals("←")) {
			serveForBackSpace();
		} else if (command.equals("CE")) {
			serveForCE();
		} else {
			serveForSignal();
		}
    }

	private void serveForNumber(String command) {
        if (isFirstNumber) {
            if (command.equals(".")) {
                number="0.";
            } else {
                number=command;
            }
        } else {
            if (command.equals(".")) {
                if (upText.getText().indexOf(".")<0) {
                    number+=".";
                }
            } else if (command.equals("0")) {
                if (!number.equals("0")) {
                    number+="0";
                }
            } else {
                if (!number.equals("0")) {
                    number+=command;
                } else {
                    number=command;
                }
            }
        }
        upText.setText(number);
        isFirstNumber=false;

		if (number.equals("0")||number.equals("0.")) {
			downText.setText("0");
		} else {
			if (upComboBox.getSelectedItem().equals(downComboBox.getSelectedItem())) {
				downText.setText(CalculatorUtil.forAngleTransformation(number, AngleMod.SIMILAR));
			} else if (upComboBox.getSelectedItem().equals("角度")&&downComboBox.getSelectedItem().equals("弧度")) {
				downText.setText(CalculatorUtil.forAngleTransformation(number, AngleMod.A_R));
			} else {
				downText.setText(CalculatorUtil.forAngleTransformation(number, AngleMod.R_A));
			}
		}
	}

	private void serveForBackSpace() {
        if (number.length()>1) {
            number=number.substring(0, number.length()-1); 
        } else {
            number="0";
            isFirstNumber=true;
        }
        upText.setText(number);
		if (number.equals("0")||number.equals("0.")) {
			downText.setText("0");
		} else {
			if (upComboBox.getSelectedItem().equals(downComboBox.getSelectedItem())) {
				downText.setText(CalculatorUtil.forAngleTransformation(number, AngleMod.SIMILAR));
			} else if (upComboBox.getSelectedItem().equals("角度")&&downComboBox.getSelectedItem().equals("弧度")) {
				downText.setText(CalculatorUtil.forAngleTransformation(number, AngleMod.A_R));
			} else {
				downText.setText(CalculatorUtil.forAngleTransformation(number, AngleMod.R_A));
			}
		}
    }

	private void serveForCE() {
        number="0";
        upText.setText(number);
		downText.setText(number);
        isFirstNumber=true;
    }

	private void serveForSignal() {
		if (!number.equals("0")&&!number.equals("0.")) {
			if (number.contains("-")) {
				number=number.substring(1);
			} else {
				number="-"+number;
			}
		}
		upText.setText(number);
		if (upComboBox.getSelectedItem().equals(downComboBox.getSelectedItem())) {
			downText.setText(CalculatorUtil.forAngleTransformation(number, AngleMod.SIMILAR));
		} else if (upComboBox.getSelectedItem().equals("角度")&&downComboBox.getSelectedItem().equals("弧度")) {
			downText.setText(CalculatorUtil.forAngleTransformation(number, AngleMod.A_R));
		} else {
			downText.setText(CalculatorUtil.forAngleTransformation(number, AngleMod.R_A));
		}
	}

	private class ButtonMouseListener implements MouseListener {
        @Override
        public void mouseClicked(MouseEvent e) {
            requestFocus();
        }

        @Override
        public void mousePressed(MouseEvent e) {
            requestFocus();
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            requestFocus();
        }

        @Override
        public void mouseEntered(MouseEvent e) {
            for (JButton btn:button) {
                if (btn.equals(e.getSource())) {
                    lastColor=btn.getBackground();
                    btn.setBackground(new Color(192,192,192));
                }
            }
            requestFocus();
        }

        @Override
        public void mouseExited(MouseEvent e) {
            for (JButton btn:button) {
                if (btn.equals(e.getSource())) {
                    btn.setBackground(lastColor);
                }
            }
            requestFocus();
        }
        
        private Color lastColor;
    }

	private class ButtonKeyListener implements KeyListener {
        @Override
        public void keyTyped(KeyEvent e) {
            
        }

        @Override
        public void keyPressed(KeyEvent e) {
			String command="";
            if (e.getKeyCode()!=8) {
				command+=e.getKeyChar();
			} else {
				command="←";
			}
            for (JButton btn:button) {
                if (btn.getText().equals(command)) {
                    btn.setBackground(new Color(192,192,192));
                    usedButton.add(btn.getText());
                }
            }
			if (CalculatorUtil.isNumber(command)||command.equals(".")) {
				serveForNumber(command);
			} else if (command.equals("←")) {
				serveForBackSpace();
			} else if (command.equals("-")) {
				serveForSignal();
			}
        }

        @Override
        public void keyReleased(KeyEvent e) {
            for (int i=0;i<usedButton.size();++i) {
                for (int j=0;j<button.length;++j) {
                    if (usedButton.get(i).equals(button[j].getText())) {
                        button[j].setBackground(buttonColorMap.get(button[j].getText()));
                    }
                }
            }
            usedButton.clear();
        }

        private Map<String,Color> buttonColorMap=new HashMap<>(){{
            for (JButton btn:button) {
                put(btn.getText(), btn.getBackground());
            }
        }};

        private List<String> usedButton=new ArrayList<>();
    }

	private JPanel leftPanel=new JPanel(new GridLayout(2,1));
	private JPanel upPanel=new JPanel(new BorderLayout());
	private JTextField upText=new JTextField("0");
	private String[] list={"角度","弧度"};
	private JComboBox<Object> upComboBox=new JComboBox<>(list);
	private JPanel downPanel=new JPanel(new BorderLayout());
	private JTextField downText=new JTextField("0");
	private JComboBox<Object> downComboBox=new JComboBox<>(list);
	private JPanel rightPanel=new JPanel(new GridLayout(5,3,4,4));
	private String[] buttonExpr={"a","CE","←","7","8","9","4","5","6","1","2","3","+/-","0","."};
	private JButton[] button=new JButton[buttonExpr.length];

	private String number="0";
	private boolean isFirstNumber;
}
