public static class Host {
    private final int gridSize;
    private final int[][] memoryGrid;

    public Host(int gridSize) {
        this.gridSize = gridSize;
        this.memoryGrid = new int[gridSize][gridSize];
        resetGrid();
    }

    public int getGridSize() {
        return gridSize;
    }

    public int[][] getMemoryGrid() {
        return memoryGrid;
    }

    public void resetGrid() {
        for (int i = 0; i < gridSize; i++) {
            for (int j = 0; j < gridSize; j++) {
                memoryGrid[i][j] = 0;
            }
        }
    }

    public void setMemoryGrid(int[][] memoryGrid) {
        this.memoryGrid = memoryGrid;
    }
}
