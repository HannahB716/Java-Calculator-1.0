
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class swingCalculator implements ActionListener {

    //all componenets used
    JFrame frame;
    JTextField textfield;
    JButton[] numberButton = new JButton [10];
    JButton[] functionButton = new JButton[9];
    JButton addButton, subButton, mulButton, divButton, decButton, eqlButton, delButton, clrButton, negButton;
    JPanel panel;

    //the font used
    Font myFont = new Font("Times New Roman", Font.BOLD, 30);

    //variables used
    double num1 = 0, num2 = 0, result =0;
    char operation;

    //constructor
    swingCalculator(){
        //frame
        frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 550);
        frame.setLayout(null);

        //window
        textfield = new JTextField();
        textfield.setBounds(50, 25, 300, 50);
        textfield.setFont(myFont);
        textfield.setEditable(false);

        //buttons 
        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        decButton = new JButton(".");
        eqlButton = new JButton("=");
        delButton = new JButton("Del");
        clrButton = new JButton("Clr");
        negButton = new JButton("(-)");
        
        
        functionButton[0] = addButton;
        functionButton[1] = subButton;
        functionButton[2] = mulButton;
        functionButton[3] = divButton;
        functionButton[4] = decButton;
        functionButton[5] = eqlButton;
        functionButton[6] = delButton;
        functionButton[7] = clrButton;
        functionButton[8] = negButton;

        for(int i = 0; i<9; i++){
            functionButton[i].addActionListener(this);
            functionButton[i].setFont(myFont);
            functionButton[i].setFocusable(false);
        }

        for (int i = 0; i < 10; i++) {
            numberButton[i] = new JButton(String.valueOf(i));
            numberButton[i].addActionListener(this);
            numberButton[i].setFont(myFont);
            numberButton[i].setFocusable(false);
        }

        negButton.setBounds(50, 430, 100, 50);
        delButton.setBounds(150, 430, 100, 50);
        clrButton.setBounds(250, 430, 100, 50);

        panel = new JPanel();
        panel.setBounds(50, 100, 300, 300);
        panel.setLayout(new GridLayout(4,4, 10, 10));

        panel.add(numberButton[1]);
        panel.add(numberButton[2]);
        panel.add(numberButton[3]);
        panel.add(addButton);

        panel.add(numberButton[4]);
        panel.add(numberButton[5]);
        panel.add(numberButton[6]);
        panel.add(subButton);

        panel.add(numberButton[7]);
        panel.add(numberButton[8]);
        panel.add(numberButton[9]);
        panel.add(mulButton);
        
        panel.add(decButton);
        panel.add(numberButton[0]);
        panel.add(eqlButton);
        panel.add(divButton);

        frame.add(panel);
        frame.add(negButton);
        frame.add(delButton);
        frame.add(clrButton);
        frame.add(textfield);
        frame.setVisible(true);
    }    

    public static void main(String [] args){
        new swingCalculator();
    }

    @Override
    public void actionPerformed(ActionEvent e){
        for (int i = 0; i < 10; i++) {
          if(e.getSource() == numberButton[i]){
            textfield.setText(textfield.getText().concat(String.valueOf(i)));
          }  
        }
        if(e.getSource() == decButton){
            textfield.setText(textfield.getText().concat("."));
        }
        if(e.getSource()== addButton){
            num1 = Double.parseDouble(textfield.getText());
            operation = '+';
            textfield.setText("");
        }
        if(e.getSource()== subButton){
            num1 = Double.parseDouble(textfield.getText());
            operation = '-';
            textfield.setText("");
        }
        if(e.getSource()== addButton){
            num1 = Double.parseDouble(textfield.getText());
            operation = '*';
            textfield.setText("");
        }
        if(e.getSource() == divButton){
            num1 = Double.parseDouble(textfield.getText());
            operation = '/';
            textfield.setText("");
        }
        if(e.getSource() == eqlButton){
            num2 = Double.parseDouble(textfield.getText());
            switch(operation){
                case '+' -> result = num1 + num2;

                case '-' -> result = num1 - num2;

                case '*' -> result = num1 * num2;

                case '/' -> result = num1 / num2;  
            }
            textfield.setText(String.valueOf(result));
            num1 = result;
        }

        if(e.getSource() == clrButton){
            textfield.setText("");
        }
        if(e.getSource() == delButton){
            String string = textfield.getText();
            textfield.setText(" ");

            for(int i =0; i<string.length(); i++){
                textfield.setText(textfield.getText() + string.charAt(i));
            }
        }
        if(e.getSource() == negButton){
            double temp = Double.parseDouble(textfield.getText());
            temp *= -1;
            textfield.setText(String.valueOf(temp));
        }
    }


}