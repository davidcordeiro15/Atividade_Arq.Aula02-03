package application;

import domain.Mission;
import domain.Player;
import service.BasicMissionValidatorService;
import service.ScoreService;

public class GameEngine {

    private BasicMissionValidatorService validator;
    private ScoreService scoreService;

    public GameEngine() {
        this.validator = new BasicMissionValidatorService();
    }

    public boolean executeMission(Player player, Mission mission) {
        boolean sucess = validator.validate(mission);

        if (sucess) {
            scoreService.addScore(player, mission.getDifficuty() * 10);

        } else {
            scoreService.addScore(player, -5);
        }
        return sucess;
    }
    public boolean executeAdvancedMission(Player player, Mission mission) {
        if (mission.getDifficuty() % 2 == 0) {
            boolean sucess = validator.validate(mission);

            if (sucess) {
                scoreService.addScore(player, mission.getDifficuty() * 10);

            } else {
                scoreService.addScore(player, -5);
            }
            return sucess;
        } else {
            return false;
        }

    }

}
