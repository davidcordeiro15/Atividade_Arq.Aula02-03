package service;

import domain.Player;

public class ScoreService {

    public void addScore(Player player, int num){
        player.setScore(num);
        System.out.println("Score atualizado!\nValor adicionado: " + num);
    }
}
