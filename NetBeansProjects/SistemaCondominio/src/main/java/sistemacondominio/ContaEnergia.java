
package sistemacondominio;

public class ContaEnergia implements Conta {
    private String mesReferencia;
    private int mesAtual;
    private int mesAnterior;
    private int consumoKwh;
    
    public ContaEnergia(){
    }
    public ContaEnergia(int mesAtual, int mesAnterior,String mesReferencia) {
        this.mesAtual = mesAtual;
        this.mesAnterior = mesAnterior;
        this.consumoKwh = consumoKwh();
        this.mesReferencia = mesReferencia;
    }

    public int getMesAtual() {
        return mesAtual;
    }

    public void setMesAtual(int mesAtual) {
        if(mesAtual < getMesAnterior()){
            throw new IllegalArgumentException("A leitura do mês atual não pode ser menor que do mês anterior.");
        }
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
    
    public int consumoKwh(){
        // calcula o consumo por mês
        int consumo = getMesAtual() - getMesAnterior();
        return consumo;
    }

    public String getMesReferencia() {
        return mesReferencia;
    }

    public void setMesReferencia(String mesReferencia) {
        this.mesReferencia = mesReferencia;
    }
    
    
    @Override
    public float valorTotal(){ 
       float valorTotal;
       if(consumoKwh() <90){
           valorTotal = consumoKwh()*0.92f;// valor da conta se o consumo < 90 kwh
       }else{
           float valorConsumo = consumoKwh()*0.92f;
           valorTotal = valorConsumo*1.025f;
           valorTotal = valorTotal*1.22f; // valor com cobrança de impostos
       }
        return valorTotal;
    }

    @Override
    public String toString() {
        return "[" + "Mês de Referência = " + mesReferencia + "\n"
                +"Consumo = " + consumoKwh +" KWH"+ "\n"+
                "Valor = R$ "+valorTotal()+"]"+"\n"+
                "--------------------------------------------";
    }
    
}
