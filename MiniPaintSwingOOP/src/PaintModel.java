import java.awt.Color;

public class PaintModel {
    private static final int MIN_BRUSH_SIZE = 1;
    private static final int MAX_BRUSH_SIZE = 50;

    private Color currentColor;
    private int brushSize;
    private ToolType currentTool;

    public PaintModel() {
        this.currentColor = Color.BLACK;
        this.brushSize = 3;
        this.currentTool = ToolType.PENCIL;
    }

    public Color getCurrentColor() {
        return currentColor;
    }

    public void setCurrentColor(Color currentColor) {
        if (currentColor != null) {
            this.currentColor = currentColor;
        }
    }

    public int getBrushSize() {
        return brushSize;
    }

    public void increaseBrushSize() {
        if (brushSize < MAX_BRUSH_SIZE) {
            brushSize++;
        }
    }

    public void decreaseBrushSize() {
        if (brushSize > MIN_BRUSH_SIZE) {
            brushSize--;
        }
    }

    public ToolType getCurrentTool() {
        return currentTool;
    }

    public void setCurrentTool(ToolType currentTool) {
        if (currentTool != null) {
            this.currentTool = currentTool;
        }
    }
}
