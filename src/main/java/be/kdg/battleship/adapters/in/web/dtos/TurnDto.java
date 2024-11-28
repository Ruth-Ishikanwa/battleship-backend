package be.kdg.battleship.adapters.in.web.dtos;

public class TurnDto {
    private int attackX;
    private int attackY;

    public TurnDto() {
    }

    public TurnDto(int attackX, int attackY) {
        this.attackX = attackX;
        this.attackY = attackY;
    }

    public int getAttackX() {
        return attackX;
    }

    public void setAttackX(int attackX) {
        this.attackX = attackX;
    }

    public int getAttackY() {
        return attackY;
    }

    public void setAttackY(int attackY) {
        this.attackY = attackY;
    }
}
