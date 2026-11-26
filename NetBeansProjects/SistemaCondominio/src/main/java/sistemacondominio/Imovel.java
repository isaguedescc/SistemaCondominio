package sistemacondominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator; //pra conseguir percorrer a lista


public class Imovel {
   protected int codigo;
   List<ContaEnergia> EnergiaConta = new ArrayList<>();
   Iterator<ContaEnergia> it = EnergiaConta.iterator();
   
   public Imovel(int codigo, List<ContaEnergia> EnergiaConta){
       this.codigo = codigo;
       this.EnergiaConta = EnergiaConta;
   }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
   
   public int getCodigo(){
       return codigo;
   }
   
   public float calculoValorMedio(List<ContaEnergia> EnergiaConta){
       float valorMedio;
       float soma=0;
       
       for (ContaEnergia i : EnergiaConta) {
           soma += i.valorTotal();
       }
       valorMedio = soma/EnergiaConta.size();
       
       return valorMedio;
    }
   
   public void valorAcimaMedia(List<ContaEnergia> EnergiaConta){
      float valorMedio = calculoValorMedio(EnergiaConta);
      for (ContaEnergia i : EnergiaConta){
          if(i.valorTotal()>valorMedio){
              System.out.println(i);
          }
      }
   }
   
   public float contaMaisCara(List<ContaEnergia> EnergiaConta){ 
       float maisCara = EnergiaConta.getFirst().valorTotal();
       while(it.hasNext()){
           ContaEnergia aux = it.next();
            if(maisCara<aux.valorTotal()){
                maisCara = aux.valorTotal();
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
   
   public String comparaContas(List<ContaEnergia> EnergiaConta, int mes1, int mes2){       
       String maisCara;
       if(EnergiaConta.get(mes1).valorTotal()>EnergiaConta.get(mes2).valorTotal()){
           maisCara = EnergiaConta.get(mes1).getMesReferencia();
       }else{
           maisCara = EnergiaConta.get(mes2).getMesReferencia();
       }
       
       return maisCara;
   }
}
