package atividade1uc9;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class Atividade1UC9 {

    public static void main(String[] args) {
        
        // config da tela
        JFrame frame = new JFrame();
        frame.setSize(300, 300);
        frame.setLayout(new FlowLayout());
        frame.setTitle("Atividade 1");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // texto informativo
        JLabel text = new JLabel();
        text.setText("Digite o valor de venda aqui");
        frame.add(text);

        // Campo de entrada de dados
        JTextField input = new JTextField(10);
        frame.add(input);

        // Button do sistema
        JButton button = new JButton();
        button.setText("Clique Aqui");
        frame.add(button);
        
        frame.setVisible(true);
        
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String text = input.getText();
                
                 if(text.isEmpty()) {
                     JOptionPane.showMessageDialog(frame, "O valor está vazio");
                 }
                
                double valor1;
                try {
                    valor1 = Double.parseDouble(input.getText());                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "O valor está vazio");
                    return;
                }
                
                if(valor1 > 500) {
                    
                    JFrame frame2 = new JFrame();
                    frame2.setSize(300, 300);
                    frame2.setLayout(new FlowLayout());
                    frame2.setTitle("Atividade 1");
                    frame2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                    // texto informativo
                    JLabel text2 = new JLabel();
                    text2.setText("Digite o valor de desconto");
                    frame2.add(text2);

                    // Campo de entrada de dados
                    JTextField input2 = new JTextField(10);
                    frame2.add(input2);

                    // Button do sistema
                    JButton button2 = new JButton();
                    button2.setText("Aplicar o desconto na compla");
                    frame2.add(button2);
                    
                    frame2.setVisible(true);
                    
                    button2.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            
                            String desconto = input2.getText();
                            
                            if(desconto.isEmpty()) {
                                JOptionPane.showMessageDialog(frame, "O valor está vazio");
                            }
                            
                            double valor2;
                            
                            valor2 = Double.parseDouble(desconto);
                            
                            double porcentagem = valor2/100;
                    
                            double valor3 = valor1 - (valor1 * porcentagem);
                            
                            JFrame frame3 = new JFrame();
                            
                            if(valor1 > 500) {
                                JOptionPane.showMessageDialog(frame3, "O valor com desconto é " + valor3);
                            }
                            
                            frame.setVisible(true);
                            
                        }
                        
                    });
                } else {
                    
                    JFrame frame4 = new JFrame();
                    
                    JOptionPane.showMessageDialog(frame4, "O valor da compra é " + valor1);
                    
                    frame4.setVisible(true);
                }
            }
        });
        
        
    }
    
}
