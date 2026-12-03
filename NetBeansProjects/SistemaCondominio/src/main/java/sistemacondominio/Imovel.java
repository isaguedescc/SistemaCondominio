package sistemacondominio;

import java.util.ArrayList;
import java.util.List;


public class Imovel {
   protected int codigo;
   List<ContaEnergia> EnergiaConta = new ArrayList<>();
   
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
   
   public float calculoValorMedio(){
       float valorMedio;
       float soma=0;
       
       for (ContaEnergia i : EnergiaConta) {
           soma += i.valorTotal();
       }
       valorMedio = soma/EnergiaConta.size();
       
       return valorMedio;
    }
   
   public void valorAcimaMedia(){
      float valorMedio = calculoValorMedio();
      for (ContaEnergia i : EnergiaConta){
          if(i.valorTotal()>valorMedio){ // tem qu exibir o resumo de todas que estão acima da média
              System.out.println(i);
          }
      }
   }
   
   public float contaMaisCara(){ 
       float maisCara = EnergiaConta.get(0).valorTotal(); //supondo inicialmente que a mais cara é a primeira conta
       
       for(ContaEnergia i: EnergiaConta){
           if(i.valorTotal()> maisCara){
               maisCara = i.valorTotal();
           }
        }
       return maisCara;   
   }
  
   public void resumo(String mesRef){ // resumo de 1 mes espercifico
       for(int i =0; i< EnergiaConta.size();i++){
           if(EnergiaConta.get(i).getMesReferencia().equals(mesRef))
               System.out.println(EnergiaConta.get(i));
       }
   }
   
   public void resumoAnual(){
       System.out.println("RESUMO ANUAL - ENERGIA");
       for(ContaEnergia i:EnergiaConta){
           System.out.println(i);
       }
   }
   
   public ContaEnergia mesProcurado(String mes){ // fiz pra ajudar o método comparaContas
        ContaEnergia  mesProcurado =null;
        for(int i =0; i< EnergiaConta.size();i++){
           if(EnergiaConta.get(i).getMesReferencia().equalsIgnoreCase(mes))
                mesProcurado = EnergiaConta.get(i);
       }
        return mesProcurado;
    }
   
   public void comparaContas(String mes1, String mes2){ 
        if(mesProcurado(mes1).valorTotal()>mesProcurado(mes2).valorTotal()){
            System.out.println("O mes de "+ mes1+" possui  o valor mais caro.");
        }else if(mesProcurado(mes1).valorTotal()<mesProcurado(mes2).valorTotal()){
            System.out.println("O mes de "+ mes2+" possui  o valor mais caro.");  
           }else{
            System.out.println("Os meses consultados possuem valores iguais.");
           }
   }
}
