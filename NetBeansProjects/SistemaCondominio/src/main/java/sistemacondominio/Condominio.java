package sistemacondominio;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author isa
 */
public class Condominio {
    private List<Imovel> habitacoes = new ArrayList<>();
    
    
    public Condominio(List<Imovel> habitacoes){
        this.habitacoes = habitacoes;
    }
}
