
package sistemacondominio;

public class ContaEnergia implements Conta {
    private int mesAtual;
    private int mesAnterior = 0;
    private int consumoKwh;

    public ContaEnergia(int mesAtual, int mesAnterior) {
        this.mesAtual = mesAtual;
        this.mesAnterior = mesAnterior;
    }

    public int getMesAtual() {
        return mesAtual;
    }

    public void setMesAtual(int mesAtual) {
        this.mesAtual = mesAtual;
    }

    public int getMesAnterior() {
        return mesAnterior;
    }

    public void setMesAnterior(int mesAnterior) {
        this.mesAnterior = mesAnterior;
    }

    public float getConsumoKwh() {
        return consumoKwh;
    }
    
    public float consumoKwh(){
        int consumo = getMesAtual() - getMesAnterior();
        return consumo;
    }
                
    @Override
    public float valorTotal(){ 
       float valorTotal;
       if(consumoKwh() <90){
           valorTotal = consumoKwh()*0.92f;
       }else{
           float valorConsumo = consumoKwh()*0.92f;
           valorTotal = valorConsumo*1.025f;
           valorTotal = valorTotal*1.22f;
       }
        return valorTotal;
    }    
}
