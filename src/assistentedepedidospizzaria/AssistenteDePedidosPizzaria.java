/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package assistentedepedidospizzaria;

import javax.swing.JOptionPane;


/**
 *
 * @author Usuário
 */
public class AssistenteDePedidosPizzaria {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        
        JOptionPane.showMessageDialog(null, "Bem-vindo a Pizzaria",
               "Assistente de atendimento da Pizzaria",
               JOptionPane.INFORMATION_MESSAGE );
        
        String nome = JOptionPane.showInputDialog(null, "Qual seu nome?",
               "Assistente de atendimento da Pizzaria",
               JOptionPane.QUESTION_MESSAGE);
        
        if(nome ==  null || nome.equals("")){
            JOptionPane.showMessageDialog(null,nome + ", obrigado e volte sempre",
               "Assistente de atendimento da Pizzaria",
               JOptionPane.WARNING_MESSAGE);
            System.exit(0);
        }
        
        String [] sabor = {"Mussarela", "Calabresa", "Frango"};
        int opcaosabor = JOptionPane.showOptionDialog(null, nome + ", qual sabor voce deseja escolher?", 
               "Assistente de atendimento da Pizzaria", JOptionPane.DEFAULT_OPTION,//--> 2º OPÇAO 
               JOptionPane.WARNING_MESSAGE,// ÍCONE DE AVIDO
               null,//o segundo null tem haver com o icone padrão
               sabor,
              sabor[0] );
        
        if(opcaosabor == -1){
            JOptionPane.showMessageDialog(null,"Pedido cancelado"+  "\n\n" + nome + ", obrigado e volte sempre!",
               "Assistente de atendimento da Pizzaria",
               JOptionPane.WARNING_MESSAGE);
            System.exit(0);
        }
        
        String [] tamanho = {"Pequena", "Media", "Grande"};
        int opcaotamanho = JOptionPane.showOptionDialog(null, nome + ", qual sabor voce deseja escolher?", 
               "Assistente de atendimento da Pizzaria", JOptionPane.DEFAULT_OPTION,//--> 2º OPÇAO 
               JOptionPane.WARNING_MESSAGE,// ÍCONE DE AVIDO
               null,//o segundo null tem haver com o icone padrão
               tamanho,
              tamanho[0] );
        
        if(opcaotamanho == -1){
            JOptionPane.showMessageDialog(null,"Pedido cancelado"+  "\n\n" + nome + ", obrigado e volte sempre!",
               "Assistente de atendimento da Pizzaria",
               JOptionPane.WARNING_MESSAGE);
            System.exit(0);
        }
        
        int escolha = JOptionPane.showConfirmDialog(null, nome + ", você confirma seu pedido?" + 
                "\n\nSabor: " + sabor[opcaosabor] + "\nTamanho: " + tamanho[opcaotamanho], 
               "Assistente de atendimento da Pizzaria", JOptionPane.YES_NO_OPTION,
               JOptionPane.QUESTION_MESSAGE);
        
        if(escolha == -1){
            JOptionPane.showMessageDialog(null, "Pedido cancelado"+  "\n\n" + nome + ", obrigado e volte sempre!",
               "Assistente de atendimento da Pizzaria",
               JOptionPane.WARNING_MESSAGE);
            System.exit(0);
        }
        
        if(escolha == JOptionPane.YES_OPTION){
            JOptionPane.showMessageDialog(null, nome + ", pedido confirmado!" +
                "\n\nSabor: " + sabor[opcaosabor] + "\nTamanho: " + tamanho[opcaotamanho] + 
                "\n\nSua pizza esta a caminho!",
                "Assistente de atendimento da Pizzaria",//cabeçalho do pop-up
                JOptionPane.INFORMATION_MESSAGE );
        }else{
            JOptionPane.showMessageDialog(null, nome + "Pedido cancelado." +
            "\nPor favor, comece novamente.",
                "Assistente de atendimento da Pizzaria",//cabeçalho do pop-up
                JOptionPane.INFORMATION_MESSAGE );
        }       
        System.exit(0);
    }
    
}
