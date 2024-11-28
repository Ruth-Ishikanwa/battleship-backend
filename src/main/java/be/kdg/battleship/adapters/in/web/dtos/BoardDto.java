package be.kdg.battleship.adapters.in.web.dtos;

import java.util.List;

public class BoardDto {
    private boolean isDefeated;
    private List<CellDto> cells;
    private int length;

    public BoardDto(boolean isDefeated, List<CellDto> cells, int length) {
        this.isDefeated = isDefeated;
        this.cells = cells;
        this.length = length;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public boolean isDefeated() {
        return isDefeated;
    }

    public void setDefeated(boolean defeated) {
        isDefeated = defeated;
    }

    public List<CellDto> getCells() {
        return cells;
    }

    public void setCells(List<CellDto> cells) {
        this.cells = cells;
    }
}
