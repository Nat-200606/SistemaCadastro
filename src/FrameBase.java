import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

public class FrameBase extends JFrame implements ActionListener, MouseListener {

    PanelBase primeiro;
    ButtonBase cadastrar;
    ButtonBase folhapagamento;
    TextfieldBase numero;
    TextfieldBase nome;
    JComboBox tipo;

    public static int[] numeroDef = new int[5];
    public static String[] nomeDef = new String[5];
    public static int[] tipoDef = new int[5];
    int quantF = 0;
    int salarioBase = 2000;


    Font font = Font.createFont(Font.TRUETYPE_FONT, new File("Minecraft.ttf")).deriveFont(35f);
    Font fontMenor = Font.createFont(Font.TRUETYPE_FONT, new File("Minecraft.ttf")).deriveFont(20f);
    FrameBase() throws IOException, FontFormatException {
        String[] tipos = {"Padrao","Comissionado","Producao"};

        ImageIcon icon = new ImageIcon("money.png");


        this.setLayout(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setIconImage(icon.getImage());
        this.getContentPane().setBackground(Color.DARK_GRAY);
        this.setResizable(false);
        this.setTitle("Cadastro");
        this.setLocation(360,80);
        this.setSize(640,640);

        primeiro = new PanelBase();

        cadastrar = new ButtonBase("Cadastrar");
        cadastrar.setFont(font);
        cadastrar.addActionListener(this);
        cadastrar.setLocation(190, 330);

        folhapagamento = new ButtonBase("Folha de pagamento");
        folhapagamento.setFont(fontMenor);
        folhapagamento.addActionListener(this);
        folhapagamento.setLocation(190, 450);

        numero = new TextfieldBase("Numero de registro");
        numero.setFont(font);
        numero.setLocation(120,50);
        numero.addMouseListener(this);

        nome = new TextfieldBase("Nome do Funcionario");
        nome.setFont(font);
        nome.setLocation(120,140);
        nome.addMouseListener(this);

        tipo = new JComboBox<>(tipos);
        tipo.setFont(font);
        tipo.setBounds(180,240,270,70);
        tipo.setBackground(Color.GRAY);
        tipo.setForeground(Color.BLACK);

        primeiro.add(cadastrar);
        primeiro.add(numero);
        primeiro.add(nome);
        primeiro.add(tipo);
        primeiro.add(folhapagamento);


        this.add(primeiro);
        this.setVisible(true);
    }

    public Boolean check(){
        if (!Objects.equals(nome.getText(), "") && !Objects.equals(nome.getText(), "Nome do Funcionario") && !numero.getText().contains("[a-zA-Z]+")
                && !Objects.equals(numero.getText(), "") && !Objects.equals(numero.getText(), "Numero de registro")){
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cadastrar){
            if (check()){
            tipoDef[quantF] = tipo.getSelectedIndex();
            numeroDef[quantF] = Integer.parseInt(numero.getText());
            nomeDef[quantF] = nome.getText();
            quantF++;
            JOptionPane.showMessageDialog(null,"Funcionario registrado com sucesso");
        }else {
                JOptionPane.showMessageDialog(null, "Preenchimento inadequado");
            }
        }

        if (e.getSource() == folhapagamento){
            String message = "";
            int salario = 0;
            int comissao;
            for (int x = 0; x < quantF; x++){
                switch (tipoDef[x]){
                    case 0:
                        salario = salarioBase;
                        break;

                    case 1:
                        int vendido = Integer.parseInt(JOptionPane.showInputDialog("Insira o total vendido por "+nomeDef[x]));
                        double percentual = Integer.parseInt(JOptionPane.showInputDialog("Insira o percentual de comissao de "+nomeDef[x]));
                        comissao = (int) (vendido * (percentual /100));
                        salario = salarioBase + comissao;
                        break;

                    case 2:
                        comissao = Integer.parseInt(JOptionPane.showInputDialog("Insira o total produzido por "+nomeDef[x]))
                                * Integer.parseInt(JOptionPane.showInputDialog("Insira o valor por peca de "+nomeDef[x]));
                        salario = salarioBase + comissao;
                        break;
                }
                    message += "Funcionario: " + nomeDef[x] + " ,numero: " + numeroDef[x] + " ,valor a ser pago: " + salario+"\n";
            }
            if (quantF > 0) {
                JOptionPane.showMessageDialog(null, message);
            }else {
                JOptionPane.showMessageDialog(null,"nenhum funcionairo registrado");
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == numero){
            numero.setText("");
            numero.setForeground(Color.BLACK);
        }

        if (e.getSource() == nome){
            nome.setText("");
            nome.setForeground(Color.BLACK);
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
