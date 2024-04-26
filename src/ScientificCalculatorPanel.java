import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class ScientificCalculatorPanel extends JPanel implements ActionListener {
    public ScientificCalculatorPanel() {

        setLayout(new BorderLayout());

        setPreferredSize(new Dimension(1200,800));

        leftPanel.setPreferredSize(new Dimension(850,800));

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

        processText.setEditable(false);
        processText.setFont(new Font("黑体", Font.PLAIN, 25));
        processText.setHorizontalAlignment(JTextField.RIGHT);
        processText.setBorder(BorderFactory.createMatteBorder(25, 3, 0, 3, new Color(181, 181, 181)));
        processText.setBackground(new Color(181, 181, 181));
        processText.setPreferredSize(new Dimension(850,50));

        processText.addMouseListener(new MouseListener() {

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

        resultText.setEditable(false);
        resultText.setFont(new Font("黑体", Font.BOLD, 55));
        resultText.setHorizontalAlignment(JTextField.RIGHT);
        resultText.setBorder(BorderFactory.createMatteBorder(0, 3, 5, 3, new Color(181, 181, 181)));
        resultText.setBackground(new Color(181, 181, 181));
        resultText.setPreferredSize(new Dimension(850,50));

        resultText.addMouseListener(new MouseListener() {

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
            if (!CalculatorUtil.isNumber(buttonExpr[i])&&!buttonExpr[i].equals(".")&&!buttonExpr[i].equals("+/-")) {
                button[i].setBackground(new Color(232, 232, 232));
                button[i].setForeground(Color.black);
                button[i].setFont(new Font(Font.SERIF, Font.PLAIN, 30));
            } else {
                button[i].setBackground(Color.white);
                button[i].setFont(new Font("黑体", Font.BOLD, 40));
            }
            if (buttonExpr[i].equals("=")) {
                button[i].setBackground(new Color(126, 192, 238));
            }
            button[i].setBorderPainted(false);

            buttonPanel.add(button[i]);
        }

        for (int i=0;i<buttonExpr.length;++i) {
            button[i].addActionListener(this);
            button[i].addMouseListener(new ButtonMouseListener());
        }

        buttonPanel.setPreferredSize(new Dimension(850,600));
        buttonPanel.setBorder(BorderFactory.createMatteBorder(5, 3, 5, 3, new Color(181, 181, 181)));

        buttonPanel.addMouseListener(new MouseListener() {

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

        leftPanel.add(processText,BorderLayout.NORTH);
        leftPanel.add(resultText,BorderLayout.CENTER);
        leftPanel.add(buttonPanel,BorderLayout.SOUTH);

        rightPanel.setPreferredSize(new Dimension(350,800));
        rightPanel.setBorder(null);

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

        logRecord.setEditable(false);
        logRecord.setBackground(new Color(181, 181, 181));
        logRecord.setFont(new Font("黑体", Font.BOLD, 25));
        logRecord.setBorder(null);

        logRecord.addMouseListener(new MouseListener() {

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

        logDelButton.setBackground(new Color(181, 181, 181));
        logDelButton.setFont(new Font("黑体", Font.PLAIN, 25));
        logDelButton.setHorizontalAlignment(SwingConstants.RIGHT);
        logDelButton.setBorder(null);
        logDelButton.addActionListener(this);

        logDelButton.addMouseListener(new MouseListener() {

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

        rhtPanel.setViewportView(logRecord);
        rhtPanel.setBorder(null);

        rightPanel.add(rhtPanel,BorderLayout.CENTER);
        rightPanel.add(logDelButton,BorderLayout.SOUTH);

        add(leftPanel,BorderLayout.CENTER);
        add(rightPanel,BorderLayout.EAST);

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
        command=e.getActionCommand();
        
        if (lastCommand.equals("=")) {
            processText.setText("");
        }
        if (command.equals("C")) {
            serveForC();
        } else if (command.equals("CE")) {
            serveForCE();
        } else if (command.equals("π")) {
            if (isInException) {
                processText.setText("");
                isInException=false;
                for (int i=0;i<buttonExpr.length;++i) {
                    if (!CalculatorUtil.isNumber(buttonExpr[i])&&!buttonExpr[i].equals(".")&&!buttonExpr[i].equals("+/-")) {
                        button[i].setBackground(new Color(232, 232, 232));
                    } else {
                        button[i].setBackground(Color.white);
                    }
                    if (buttonExpr[i].equals("=")) {
                        button[i].setBackground(new Color(126, 192, 238));
                    }
                }
            }
            number=String.valueOf(Math.PI);
            resultText.setText(number);
            isFirstNumber=true;
        } else if (command.equals("e")) {
            if (isInException) {
                processText.setText("");
                isInException=false;
                for (int i=0;i<buttonExpr.length;++i) {
                    if (!CalculatorUtil.isNumber(buttonExpr[i])&&!buttonExpr[i].equals(".")&&!buttonExpr[i].equals("+/-")) {
                        button[i].setBackground(new Color(232, 232, 232));
                    } else {
                        button[i].setBackground(Color.white);
                    }
                    if (buttonExpr[i].equals("=")) {
                        button[i].setBackground(new Color(126, 192, 238));
                    }
                }
            }
            number=String.valueOf(Math.E);
            resultText.setText(number);
            isFirstNumber=true;
        } else if (CalculatorUtil.isNumber(command)||command.equals(".")) {
            serveForNumber(command);
        } else if (command.equals("=")) {
            serveForEqualSignal();
        } else if (command.equals("←")) {
            serveForBackSpace();
        } else if (CalculatorUtil.isDoubleOperation(command)) {
            if (!isInException) {
                serveForDoubleOperation(command);
            }
        } else if (command.equals("清空")) {
            logRecord.setText("尚无历史记录");
        } else if (command.equals("(")) {
            if (!isInException) {
                serveForLeftBracket();
            }
        } else if (command.equals(")")) {
            if (!isInException) {
                serveForRightBracket();
            }
        } else {
            if (!isInException) {
                serveForSinglrOperation(command);
            }
        }
        lastCommand=command;
    }

    private void serveForSinglrOperation(String command) {
        if (number.equals("除数不能为零")||number.equals("无效输入")) {
            handleException();
            return;
        }
        if (command.equals("+/-")) {
            if (!number.equals("0")&&!number.equals("0.")) {
                if (number.contains("-")) {
                    number=number.substring(1);
                } else {
                    number="-"+number;
                }
                if (lastCommand.equals(")")||CalculatorUtil.isSingleOperation(lastCommand)) {
                    if (lastCommand.equals(")")) {
                        processText.setText(processText.getText().substring(0,processText.getText().indexOf("("))
                        +"-"+processText.getText().substring(processText.getText().indexOf("(")));
                    } else {
                        processText.setText(processText.getText().substring(0,processText.getText().indexOf(lastCommand))
                        +"-"+processText.getText().substring(processText.getText().indexOf(lastCommand)));
                    }
                } else if (lastCommand.equals("+/-")) {
                    if (lastOperation.equals(")")||CalculatorUtil.isSingleOperation(lastOperation)) {
                        if (lastOperation.equals(")")) {
                            if (processText.getText().substring(0,1).equals("-")) {
                                processText.setText(processText.getText().substring(1));
                            } else {
                                processText.setText(processText.getText().substring(0,processText.getText().indexOf("("))
                                +"-"+processText.getText().substring(processText.getText().indexOf("(")));
                            }
                        } else {
                            if (processText.getText().substring(0,1).equals("-")) {
                                processText.setText(processText.getText().substring(1));
                            } else {
                                processText.setText(processText.getText().substring(0,processText.getText().indexOf(lastOperation))
                                +"-"+processText.getText().substring(processText.getText().indexOf(lastOperation)));
                            }
                        }
                    }
                }
            }
            resultText.setText(number);
        } else {
            if (lastCommand.equals(")")||CalculatorUtil.isSingleOperation(lastCommand)) {
                if (lastCommand.equals(")")) {
                    processText.setText(processText.getText().substring(0,processText.getText().indexOf("("))
                    +command+processText.getText().substring(processText.getText().indexOf("(")));
                } else {
                    processText.setText(processText.getText().substring(0,processText.getText().indexOf(lastCommand))
                    +command+"("+processText.getText().substring(processText.getText().indexOf(lastCommand))+")");
                }
            } else if (CalculatorUtil.isDoubleOperation(lastCommand)||CalculatorUtil.isNumber(lastCommand)
            ||lastCommand.equals(".")||lastCommand.equals("π")
            ||lastCommand.equals("e")||lastOperation.equals("=")||lastCommand.equals("(")) {
                processText.setText(processText.getText()+command+"("+number+")");
            } else if (lastCommand.equals("+/-")) {
                if (lastOperation.equals(")")||CalculatorUtil.isSingleOperation(lastOperation)) {
                    if (!processText.getText().substring(0,1).equals("-")) {
                        if (lastOperation.equals(")")) {
                            processText.setText(processText.getText().substring(0,processText.getText().indexOf("("))
                            +command+processText.getText().substring(processText.getText().indexOf("(")));
                        } else {
                            processText.setText(processText.getText().substring(0,processText.getText().indexOf(lastOperation))
                            +command+"("+processText.getText().substring(processText.getText().indexOf(lastOperation))+")");
                        }
                    } else {
                        if (lastOperation.equals(")")||CalculatorUtil.isSingleOperation(lastOperation)) {
                            processText.setText(processText.getText().substring(0,processText.getText().indexOf("-"))
                            +command+"("+processText.getText().substring(processText.getText().indexOf("-"))+")");
                        }
                    }
                } else if (CalculatorUtil.isDoubleOperation(lastOperation)||lastOperation.equals("(")) {
                    processText.setText(processText.getText()+command+"("+number+")");
                } 
            }
            resultText.setText(number);
            number=CalculatorUtil.forScientificCal(new ArrayList<String>() {{
                add(command);
                add(number);
            }});
            if (number.equals("除数不能为零")||number.equals("无效输入")) {
                handleException();
                return;
            }
            isFirstNumber=true;
            lastOperation=command;
        }
    }

    private void serveForDoubleOperation(String command) {
        if (number.equals("除数不能为零")||number.equals("无效输入")) {
            handleException();
            return;
        }
        if (!CalculatorUtil.isDoubleOperation(lastCommand)) {
            expr.add(number);
            if (CalculatorUtil.isNumber(lastCommand)||lastCommand.equals(".")||lastCommand.equals("π")
            ||lastCommand.equals("e")||lastCommand.equals("(")||lastOperation.equals("=")) {
                processText.setText(processText.getText()+number+command);
            } else if (CalculatorUtil.isSingleOperation(lastCommand)||lastCommand.equals(")")) {
                processText.setText(processText.getText()+command);
            } else if (lastCommand.equals("+/-")) {
                if (lastOperation.equals("(")||lastOperation.equals("=")||CalculatorUtil.isDoubleOperation(lastOperation)) {
                    processText.setText(processText.getText()+number+command);
                } else if (CalculatorUtil.isSingleOperation(lastOperation)||lastOperation.equals(")")) {
                    processText.setText(processText.getText()+command);
                }
            }

            if (CalculatorUtil.getPriority(lastOperation)>=CalculatorUtil.getPriority(command)) {
                int lastIndexOfLeftBracket=expr.lastIndexOf("(");
                if (lastIndexOfLeftBracket!=-1) {
                    number=CalculatorUtil.forScientificCal(new ArrayList<String>(){{
                        for (int i=lastIndexOfLeftBracket+1;i<expr.size();++i) {
                            add(expr.get(i));
                        }
                    }});
                    resultText.setText(number);
                    if (number.equals("除数不能为零")||number.equals("无效输入")) {
                        handleException();
                        return;
                    }
                    expr.subList(lastIndexOfLeftBracket+1, expr.size()).clear();
                    expr.add(number);
                } else {
                    number=CalculatorUtil.forScientificCal(expr);
                    resultText.setText(number);
                    if (number.equals("除数不能为零")||number.equals("无效输入")) {
                        handleException();
                        return;
                    }
                    expr.clear();
                    expr.add(number);
                }
            }
            expr.add(command);
        } else {
            expr.remove(expr.size()-1);
            
            if (!check()&&(command.equals("×")||command.equals("÷")||command.equals("%")||command.equals("^"))) {
                processText.setText("("+processText.getText().substring(0,processText.getText().length()-1)+")"+command);
                expr.add(")");
                expr.add(0,"(");
                int indexOfProperLeftBracket=expr.lastIndexOf("(");
                number=CalculatorUtil.forScientificCal(new ArrayList<String>(){{
                    for (int i=indexOfProperLeftBracket;i<expr.size();++i) {
                        add(expr.get(i));
                    }
                }});
                resultText.setText(number);
                if (number.equals("除数不能为零")||number.equals("无效输入")) {
                    handleException();
                    return;
                }
                expr.subList(indexOfProperLeftBracket, expr.size()).clear();
                expr.add(number);
                resultText.setText(number);
            } else {
                processText.setText(processText.getText().substring(0,processText.getText().length()-1)+command);
            }
            expr.add(command);
        }

        lastOperation=command;
        isFirstNumber=true;
    }

    private void serveForEqualSignal() {
        if (isInException) {
            isInException=false;
            number="0";
            processText.setText("");
            resultText.setText(number);
            for (int i=0;i<buttonExpr.length;++i) {
                if (!CalculatorUtil.isNumber(buttonExpr[i])&&!buttonExpr[i].equals(".")&&!buttonExpr[i].equals("+/-")) {
                    button[i].setBackground(new Color(232, 232, 232));
                } else {
                    button[i].setBackground(Color.white);
                }
                if (buttonExpr[i].equals("=")) {
                    button[i].setBackground(new Color(126, 192, 238));
                }
            }
            return;
        }
        expr.add(number);

        if (countOfLeftBracket>countOfRightBracket) {
            if (lastCommand.equals(".")||CalculatorUtil.isNumber(lastCommand)||lastCommand.equals("π")
            ||lastCommand.equals("e")||CalculatorUtil.isDoubleOperation(lastCommand)||lastCommand.equals("(")) {
                processText.setText(processText.getText()+number);
            } else if (lastCommand.equals("+/-")) {
                if (lastOperation.equals("=")||lastOperation.equals("(")
                ||CalculatorUtil.isDoubleOperation(lastOperation)) {
                    processText.setText(processText.getText()+number);
                }
            }
        }

        while (countOfLeftBracket>countOfRightBracket) {
            expr.add(")");
            processText.setText(processText.getText()+")");
            lastCommand=")";
            ++countOfRightBracket;
        }

        if (CalculatorUtil.isNumber(lastCommand)||lastCommand.equals(".")||lastCommand.equals("π")
        ||lastCommand.equals("e")||CalculatorUtil.isDoubleOperation(lastCommand)||lastOperation.equals("=")) {
            processText.setText(processText.getText()+number+"=");
        } else if (CalculatorUtil.isSingleOperation(lastCommand)||lastCommand.equals(")")) {
            processText.setText(processText.getText()+"=");
        } else if (lastCommand.equals("+/-")) {
            if (CalculatorUtil.isSingleOperation(lastOperation)||lastOperation.equals(")")) {
                processText.setText(processText.getText()+"=");
            } else if (CalculatorUtil.isDoubleOperation(lastOperation)||lastOperation.equals("=")) {
                processText.setText(processText.getText()+number+"=");
            }
        }

        resultText.setText(CalculatorUtil.forScientificCal(expr));

        number=CalculatorUtil.forScientificCal(expr);
        if (number.equals("除数不能为零")||number.equals("无效输入")) {
            handleException();
            return;
        }

        if (logRecord.getText().equals("尚无历史记录")) {
            logRecord.setText("");
        }
        logRecord.append(processText.getText()+'\n'+resultText.getText()+"\n\n");

        expr.clear();
        isFirstNumber=true;
        lastOperation="=";
        countOfLeftBracket=countOfRightBracket=0;

    }

    private void serveForNumber(String command) {
        if (isInException) {
            processText.setText("");
            isInException=false;
            for (int i=0;i<buttonExpr.length;++i) {
                if (!CalculatorUtil.isNumber(buttonExpr[i])&&!buttonExpr[i].equals(".")&&!buttonExpr[i].equals("+/-")) {
                    button[i].setBackground(new Color(232, 232, 232));
                } else {
                    button[i].setBackground(Color.white);
                }
                if (buttonExpr[i].equals("=")) {
                    button[i].setBackground(new Color(126, 192, 238));
                }
            }
        }
        if (CalculatorUtil.isSingleOperation(lastCommand)) {
            processText.setText(processText.getText().substring(0,processText.getText().indexOf(lastCommand)));
            if (processText.getText().length()>0) {
                lastOperation=processText.getText().substring(processText.getText().length()-1);
            } else {
                lastOperation="=";
            }
        } else if (lastCommand.equals(")")) {
            processText.setText(processText.getText().substring(0,processText.getText().lastIndexOf("(")));
        }
        if (isFirstNumber) {
            if (command.equals(".")) {
                number="0.";
            } else {
                number=command;
            }
        } else {
            if (command.equals(".")) {
                if (resultText.getText().indexOf(".")<0) {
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
        resultText.setText(number);
        isFirstNumber=false;
    }

    private void serveForC() {
        if (isInException) {
            isInException=false;
            for (int i=0;i<buttonExpr.length;++i) {
                if (!CalculatorUtil.isNumber(buttonExpr[i])&&!buttonExpr[i].equals(".")&&!buttonExpr[i].equals("+/-")) {
                    button[i].setBackground(new Color(232, 232, 232));
                } else {
                    button[i].setBackground(Color.white);
                }
                if (buttonExpr[i].equals("=")) {
                    button[i].setBackground(new Color(126, 192, 238));
                }
            }
        }
        processText.setText("");
        resultText.setText("0");
        number="0";
        expr.clear();
        isFirstNumber=true;
        lastOperation="=";
        countOfLeftBracket=countOfRightBracket=0;
    }

    private void serveForCE() {
        if (isInException) {
            processText.setText("");
            isInException=false;
            for (int i=0;i<buttonExpr.length;++i) {
                if (!CalculatorUtil.isNumber(buttonExpr[i])&&!buttonExpr[i].equals(".")&&!buttonExpr[i].equals("+/-")) {
                    button[i].setBackground(new Color(232, 232, 232));
                } else {
                    button[i].setBackground(Color.white);
                }
                if (buttonExpr[i].equals("=")) {
                    button[i].setBackground(new Color(126, 192, 238));
                }
            }
        }
        number="0";
        resultText.setText(number);
        isFirstNumber=true;
    }

    private void serveForBackSpace() {
        if (isInException) {
            isInException=false;
            number="0";
            processText.setText("");
            resultText.setText("0");
            for (int i=0;i<buttonExpr.length;++i) {
                if (!CalculatorUtil.isNumber(buttonExpr[i])&&!buttonExpr[i].equals(".")&&!buttonExpr[i].equals("+/-")) {
                    button[i].setBackground(new Color(232, 232, 232));
                } else {
                    button[i].setBackground(Color.white);
                }
                if (buttonExpr[i].equals("=")) {
                    button[i].setBackground(new Color(126, 192, 238));
                }
            }
            return;
        }
        if (number.length()>1) {
            number=number.substring(0, number.length()-1); 
        } else {
            number="0";
            isFirstNumber=true;
        }
        resultText.setText(number);
    }

    private void serveForLeftBracket() {
        if (number.equals("除数不能为零")||number.equals("无效输入")) {
            handleException();
            return;
        }
        if (CalculatorUtil.isNumber(lastCommand)||lastCommand.equals("π")||lastCommand.equals(".")
        ||lastCommand.equals("e")||lastCommand.equals("+/-")||lastCommand.equals(")")
        ||CalculatorUtil.isSingleOperation(lastCommand)) {
            expr.add(number);
            expr.add("×");
        }
        if (CalculatorUtil.isNumber(lastCommand)||lastCommand.equals("π")
        ||lastCommand.equals("e")||lastCommand.equals(".")) {
            processText.setText(processText.getText()+number+"×");
        } else if (lastCommand.equals("+/-")) {
            if (lastOperation.equals(")")||CalculatorUtil.isSingleOperation(lastOperation)) {
                processText.setText(processText.getText()+"×");
            } else if (lastOperation.equals("=")||lastOperation.equals("(")||CalculatorUtil.isDoubleOperation(lastOperation)) {
                processText.setText(processText.getText()+number+"×");
            }
        } else if (CalculatorUtil.isSingleOperation(lastCommand)) {
            processText.setText(processText.getText()+"×");
        } else if (lastCommand.equals(")")) {
            if (processText.getText().contains(")"))  {
                processText.setText(processText.getText()+"×");
            } else {
                processText.setText(processText.getText()+number+"×");
            }
        }
        processText.setText(processText.getText()+"(");
        expr.add("(");

        ++countOfLeftBracket;
        isFirstNumber=true;
        lastOperation="(";
    }
    
    private void serveForRightBracket() {
        if (number.equals("除数不能为零")||number.equals("无效输入")) {
            handleException();
            return;
        }
        if (countOfLeftBracket>countOfRightBracket) {
            expr.add(number);
            expr.add(")");

            if (CalculatorUtil.isNumber(lastCommand)||lastCommand.equals(".")||lastCommand.equals("π")
            ||lastCommand.equals("e")||CalculatorUtil.isDoubleOperation(lastCommand)||lastCommand.equals("(")) {
                processText.setText(processText.getText()+number+")");
            } else if (lastCommand.equals("+/-")) {
                if (lastOperation.equals(")")||CalculatorUtil.isSingleOperation(lastOperation)) {
                    processText.setText(processText.getText()+")");
                } else if (lastOperation.equals("(")||CalculatorUtil.isDoubleOperation(lastOperation)) {
                    processText.setText(processText.getText()+number+")");
                }
            } else if (CalculatorUtil.isSingleOperation(lastCommand)||lastCommand.equals(")")) {
                processText.setText(processText.getText()+")");
            }
            int indexOfProperLeftBracket=expr.lastIndexOf("(");
            number=CalculatorUtil.forScientificCal(new ArrayList<String>(){{
                for (int i=indexOfProperLeftBracket;i<expr.size();++i) {
                    add(expr.get(i));
                }
            }});
            resultText.setText(number);
            if (number.equals("除数不能为零")||number.equals("无效输入")) {
                handleException();
                return;
            }
            expr.subList(indexOfProperLeftBracket, expr.size()).clear();
            
            ++countOfRightBracket;
            isFirstNumber=true;
            lastOperation=")";
        }
    }

    private void handleException() {
        isInException=true;
        expr.clear();
        isFirstNumber=true;
        lastCommand="=";
        lastOperation="=";
        countOfLeftBracket=countOfRightBracket=0;

        for (int i=0;i<buttonExpr.length;++i) {
            if (CalculatorUtil.isDoubleOperation(buttonExpr[i])||CalculatorUtil.isSingleOperation(buttonExpr[i])||buttonExpr[i].equals("+/-")
            ||buttonExpr[i].equals("(")||buttonExpr[i].equals(")")) {
                button[i].setBackground(new Color(192,192,192));
            }
        }
    }

    private boolean check() {
        String process=processText.getText();
        List<Integer> allLeftBracketIndex=new ArrayList<>(){{
            for (int i=0;i<process.length();++i) {
                if (process.charAt(i)=='(') {
                    add(i);
                }
            }
        }};

        List<Integer> allRightBracketIndex=new ArrayList<>(){{
            for (int i=0;i<process.length();++i) {
                if (process.charAt(i)==')') {
                    add(i);
                }
            }
        }};

        List<Integer> allLowDoubleOperationIndex=new ArrayList<>(){{
            for (int i=0;i<process.length();++i) {
                if (process.charAt(i)=='+'||process.charAt(i)=='－') {
                    add(i);
                }
            }
        }};

        List<Integer> lowDoubleOperationInBracketIndex=new ArrayList<>(){{
            for (int i=0;i<Math.min(allLeftBracketIndex.size(), allRightBracketIndex.size());++i) {
                for (int j=allLeftBracketIndex.get(allLeftBracketIndex.size()-allRightBracketIndex.size()+i);
                j<allRightBracketIndex.get(i);++j) {
                    if (process.charAt(j)=='+'||process.charAt(j)=='－') {
                        add(j);
                    }
                }
            }
        }};

        return lowDoubleOperationInBracketIndex.size()>=allLowDoubleOperationIndex.size();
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
                    if (isInException&&(CalculatorUtil.isDoubleOperation(btn.getText())||CalculatorUtil.isSingleOperation(btn.getText())||btn.getText().equals("+/-")
                    ||btn.getText().equals("(")||btn.getText().equals(")"))) {
                        break;
                    }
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
                    if (isInException&&(CalculatorUtil.isDoubleOperation(btn.getText())||CalculatorUtil.isSingleOperation(btn.getText())||btn.getText().equals("+/-")
                    ||btn.getText().equals("(")||btn.getText().equals(")"))) {
                        break;
                    }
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
            if (lastOperation.equals("=")) {
                processText.setText("");
            }
            if (number.equals("除数不能为零")||number.equals("无效输入")) {
                handleException();
            }
            if (!e.isShiftDown()) {
                if (e.getKeyCode()!=8) {
                    if (e.getKeyChar()=='-') {
                        command="－";
                    } else if (e.getKeyChar()=='*') {
                        command="×";
                    } else if (e.getKeyChar()=='/') {
                        command="÷";
                    } else {
                        command=""+e.getKeyChar();
                    }
                } else {
                    command="←";
                }
            } else {
                if (e.getKeyCode()==61) {
                    command="+";
                } else if (e.getKeyCode()==56) {
                    command="×";
                } else if (e.getKeyCode()==53) {
                    command="%";
                } else if (e.getKeyCode()==57) {
                    command="(";
                } else if (e.getKeyCode()==48) {
                    command=")";
                } else if (e.getKeyCode()==54) {
                    command="^";
                } else if (e.getKeyCode()==16) {
                    return;
                }
            }
            if (CalculatorUtil.isNumber(command)||command.equals(".")) {
                serveForNumber(command);
            } else if (command.equals("=")) {
                if (!isInException) {
                    serveForEqualSignal();
                }
            } else if (command.equals("←")) {
                if (!isInException) {
                    serveForBackSpace();
                }
            } else if (CalculatorUtil.isDoubleOperation(command)) {
                if (!isInException) {
                    serveForDoubleOperation(command);
                }
            } else if (command.equals("(")) {
                if (!isInException) {
                    serveForLeftBracket();
                }
            } else if (command.equals(")")) {
                if (!isInException) {
                    serveForRightBracket();
                }
            }
            for (JButton btn:button) {
                if (btn.getText().equals(command)) {
                    if (isInException&&(CalculatorUtil.isDoubleOperation(btn.getText())||CalculatorUtil.isSingleOperation(btn.getText())||btn.getText().equals("+/-")
                    ||btn.getText().equals("(")||btn.getText().equals(")"))) {
                        break;
                    }
                    btn.setBackground(new Color(192,192,192));
                    usedButton.add(btn.getText());
                }
            }
            lastCommand=command;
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
    
    private JPanel leftPanel=new JPanel(new BorderLayout());
    private JTextField processText=new JTextField();
    private JTextField resultText=new JTextField("0");
    private JPanel buttonPanel=new JPanel(new GridLayout(8,4,4,4));
    private String[] buttonExpr = {"%","CE","C","←","π","sin","cos","tan","e","log","ln","^","√","(",")","÷","7", "8", "9"
            ,"×","4","5","6","－","1","2","3","+","+/-","0",".","="};
    private JButton button[]=new JButton[buttonExpr.length];

    private JScrollPane rhtPanel=new JScrollPane();
    private JPanel rightPanel=new JPanel(new BorderLayout());
    private JButton logDelButton=new JButton("清空");
    private JTextArea logRecord=new JTextArea("尚无历史记录");

    private String command="";
    private List<String> expr=new ArrayList<>();
    private String number="0";
    private boolean isFirstNumber=true;
    private String lastOperation="=";
    private String lastCommand="=";
    private boolean isInException;
    private int countOfLeftBracket;
    private int countOfRightBracket;
}