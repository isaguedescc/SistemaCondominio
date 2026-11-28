/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package App;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import sistemacondominio.Imovel;
import sistemacondominio.ContaEnergia;

/**
 *
 * @author isa
 */

public class App {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        List<Imovel> condominio = new ArrayList<>();
        Imovel casa1 =null;
        List<ContaEnergia> conta = new ArrayList<>();
        ContaEnergia [] contas = null;
        // dados para consulta
        
        contas[0]  = new ContaEnergia(1000, 1085, "Janeiro");
        contas[1]  = new ContaEnergia(1085, 1180, "Fevereiro");
        contas[2]  = new ContaEnergia(1180, 1290, "Março");
        contas[3]  = new ContaEnergia(1290, 1375, "Abril");
        contas[4]  = new ContaEnergia(1375, 1460, "Maio");
        contas[5]  = new ContaEnergia(1460, 1550, "Junho");
        contas[6]  = new ContaEnergia(1550, 1630, "Julho");
        contas[7]  = new ContaEnergia(1630, 1740, "Agosto");
        contas[8]  = new ContaEnergia(1740, 1860, "Setembro");
        contas[9]  = new ContaEnergia(1860, 1980, "Outubro");
        contas[10] = new ContaEnergia(1980, 2095, "Novembro");
        contas[11] = new ContaEnergia(2095, 2210, "Dezembro");
        
        for(ContaEnergia c: contas){
            conta.add(c);
        }
        
        condominio.add(casa1);
        
        
        System.out.println("Gestão - Conta de Energia");
        int cod;
        int num;  
       do{
            System.out.println("Digite o código do seu imovel: ");
            cod = entrada.nextInt();
            for(Imovel cd: condominio){
                if(cd.getCodigo() == cod){
                    System.out.println("Seja bem-vindo(a)!");
                    break;
                }else{
                    System.out.println("Código inexistente. Tente novamente!");
                }   
            }
            
            System.out.println("Menu (Digite o número da opção desejada)");
            System.out.println("1 - Resumo Anual");
            System.out.println("2 - Resumo de um mês espercífico");
            System.out.println("3 - Valor médio dos últimos 12 meses");
            System.out.println("4 - Comparar contas");
            System.out.println("5 - Resumo das contas acima do valor médio");
            System.out.println("6 - Conta mais cara");
            System.out.println("7 - Resumo Anual");
            System.out.println("8 - Sair");
            num = entrada.nextInt();
            
            switch(num){
                case 1:
                    break;
            
            }
            
        }while(num != 0);

    }
}
