/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemacondominio;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author isa
 */
public class Condominio {
    List<Imovel> habitacoes = new ArrayList<>();
    
    public Condominio(List<Imovel> habitacoes){
        this.habitacoes = habitacoes;
    }
}
