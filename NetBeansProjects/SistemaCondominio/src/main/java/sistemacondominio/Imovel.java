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
   
   public float calculoValorMedio(List<ContaEnergia> EnergiaConta){
       float valorMedio;
       float soma=0;
       while(it.hasNext()){
        // fazer condicao para calcular somente dos ultimos 12 meses
        soma += EnergiaConta.get(codigo).valorTotal();
       }
       valorMedio = soma/EnergiaConta.size();//conferir o que fazer se o size for < 12
       return valorMedio;
   }
   
   public float contaMaisCara(List<ContaEnergia> EnergiaConta){ // incompleto
       float maisCara = EnergiaConta.getFirst().valorTotal();
       while(it.hasNext()){
           if(maisCara<EnergiaConta.get(codigo +1).valorTotal()) // logica ta errada
               maisCara = EnergiaConta.get(codigo +1).valorTotal();
       }
       return maisCara;
   }
}
