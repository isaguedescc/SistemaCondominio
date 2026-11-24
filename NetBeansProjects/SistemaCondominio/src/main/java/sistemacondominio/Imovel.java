package sistemacondominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator; //pra conseguir percorrer a lista


public class Imovel {
   private int codigo;
   List<ContaEnergia> EnergiaConta = new ArrayList<>();
   Iterator<ContaEnergia> it = EnergiaConta.iterator();
   
   public Imovel(int codigo, List<ContaEnergia> EnergiaConta){
       this.codigo = codigo;
       this.EnergiaConta = EnergiaConta;
   }
   
   public void calculoValorMedio(List<ContaEnergia> EnergiaConta){
       float valorMedio;
       float soma=0;
       
       while(it.hasNext()){
        soma += EnergiaConta.get(codigo).valorTotal();
       }
       
       valorMedio = soma/EnergiaConta.size();
       
       if(EnergiaConta.size()<12){// caso não tenha os 12 meses completos
           System.out.println("Valor médio: R$ "+valorMedio);
           System.out.println("Observação: Não há registro completo dos últimos 12 meses!");
       }else{
         System.out.println("Valor médio: R$ "+valorMedio);
       }
    }
   
   public float contaMaisCara(List<ContaEnergia> EnergiaConta){ // incompleto
       float maisCara = EnergiaConta.getFirst().valorTotal();
       while(it.hasNext()){// tem um erro aqui só não sei qual ainda...
            float aux = EnergiaConta.get(codigo +1).valorTotal();// +1 pq os codigos são em ordem sequencial 
            if(maisCara<aux){
                maisCara = aux;
            }
       }
       return maisCara;
   }
   
   public void resumo(List<ContaEnergia> EnergiaConta,String mesRef){ // resumo de 1 mes espercifico
       for(int i =0; i< EnergiaConta.size();i++){
           if(EnergiaConta.get(i).getMesReferencia().equals(mesRef))
               System.out.println(EnergiaConta.get(i));
       }
   }
   
   public void resumoAnual(List<ContaEnergia> EnergiaConta){
       System.out.println("RESUMO ANUAL - ENERGIA");
       for(ContaEnergia i:EnergiaConta){
           System.out.println(i);
       }
   }
}
