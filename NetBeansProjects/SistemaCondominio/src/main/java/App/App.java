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
        List<ContaEnergia> conta = new ArrayList<>();
        ContaEnergia [] contas = new ContaEnergia[12];
        
        // dados para consulta
        contas[0]  = new ContaEnergia(452,0, "Janeiro");
        contas[1]  = new ContaEnergia(1085, contas[0].getMesAtual(), "Fevereiro");
        contas[2]  = new ContaEnergia(1180, contas[1].getMesAtual(), "Março");
        contas[3]  = new ContaEnergia(1290, contas[2].getMesAtual(), "Abril");
        contas[4]  = new ContaEnergia(1375, contas[3].getMesAtual(), "Maio");
        contas[5]  = new ContaEnergia(1460, contas[4].getMesAtual(), "Junho");
        contas[6]  = new ContaEnergia(1550, contas[5].getMesAtual(), "Julho");
        contas[7]  = new ContaEnergia(1630, contas[6].getMesAtual(), "Agosto");
        contas[8]  = new ContaEnergia(1740, contas[7].getMesAtual(),"Setembro");
        contas[9]  = new ContaEnergia(1860, contas[8].getMesAtual(),"Outubro");
        contas[10] = new ContaEnergia(1980, contas[9].getMesAtual(),"Novembro");
        contas[11] = new ContaEnergia(2095, contas[10].getMesAtual(),"Dezembro");
        
        for(ContaEnergia c: contas){
            conta.add(c);
        }
        
        condominio.add(new Imovel(1,conta));
        
        
        System.out.println("Gestão - Conta de Energia");
        int cod;
        int num; 
        int posicao = -1;
            
        while(posicao == -1){
            System.out.println("Digite o código do seu imovel: ");
            cod = entrada.nextInt();
            for(Imovel cd: condominio){
                if(cd.getCodigo() == cod){
                    System.out.println("Seja bem-vindo(a)!");
                    posicao= condominio.indexOf(cd);
                    break;
                    }
                }
            }
            
            if(posicao ==-1){
                System.out.println("Código inexistente. Tente novamente!");
            }
            
       do{
            System.out.println("-------------------------");
            System.out.println("Menu");
            System.out.println("-------------------------");
            System.out.println("1 - Resumo Anual");
            System.out.println("2 - Resumo de um mês espercífico");
            System.out.println("3 - Valor médio dos últimos 12 meses");
            System.out.println("4 - Comparar contas");
            System.out.println("5 - Resumo das contas acima do valor médio");
            System.out.println("6 - Conta mais cara");
            System.out.println("7 - Sair");
            System.out.println("Digite o número da opção desejada: ");
            num = entrada.nextInt();
            
            switch(num){
                case 1:
                    condominio.get(posicao).resumoAnual();
                    break;
                case 2:
                    System.out.println("Digite o mês para ser consultado: ");
                    String mesRef = entrada.next();
                    condominio.get(posicao).resumo(mesRef);
                    break;
                case 3:
                    System.out.println("valor medio dos último 12 meses R$: "
                    +condominio.get(posicao).calculoValorMedio());
                    break;
                case 4:
                    System.out.println("Digite o 1° mês para ser comparado: ");
                    String mes1 = entrada.next();
                    System.out.println("Digite o 2° mês para ser consultado: ");
                    String mes2 = entrada.next();
                    
                    condominio.get(posicao).comparaContas(mes1, mes2);
                    
                    break;
                case 5:
                    condominio.get(posicao).valorAcimaMedia();
                    break;
                case 6:
                    System.out.println("Conta mais cara: ");
                    System.out.println("R$ "+ condominio.get(posicao).contaMaisCara());
                    break;
                case 7:
                    System.out.println("Saindo do sistema... ");
                    break;
                default:
                    System.out.println("Digite um número válido.");
                    break;
            }
            
        }while(num != 7);

    }
}
