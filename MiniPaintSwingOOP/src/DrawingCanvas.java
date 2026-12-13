import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

public class DrawingCanvas extends JPanel {
    private final PaintModel model;
    private BufferedImage canvasImage;
    private Graphics2D g2d;

    private int startX, startY;
    private int currentX, currentY;
    private boolean isDragging;

    public DrawingCanvas(PaintModel model) {
        this.model = model;
        this.isDragging = false;
        setBackground(Color.WHITE);
        setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));

        MouseAdapter mouseHandler = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                ensureCanvasInitialized();
                startX = e.getX();
                startY = e.getY();
                currentX = startX;
                currentY = startY;
                isDragging = true;

                ToolType tool = model.getCurrentTool();
                if (tool == ToolType.PENCIL || tool == ToolType.ERASER) {
                    drawFreehandSegment(startX, startY, currentX, currentY);
                    repaint();
                }
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (!isDragging) return;
                currentX = e.getX();
                currentY = e.getY();

                ToolType tool = model.getCurrentTool();
                if (tool == ToolType.PENCIL || tool == ToolType.ERASER) {
                    drawFreehandSegment(startX, startY, currentX, currentY);
                    startX = currentX;
                    startY = currentY;
                }
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (!isDragging) return;
                currentX = e.getX();
                currentY = e.getY();

                ToolType tool = model.getCurrentTool();
                if (tool == ToolType.RECTANGLE || tool == ToolType.OVAL) {
                    configureGraphics(g2d);
                    drawShape(g2d, tool, startX, startY, currentX, currentY);
                }
                isDragging = false;
                repaint();
            }
        };

        addMouseListener(mouseHandler);
        addMouseMotionListener(mouseHandler);
    }

    private void ensureCanvasInitialized() {
        int w = Math.max(getWidth(), 1);
        int h = Math.max(getHeight(), 1);

        if (canvasImage == null) {
            canvasImage = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            g2d = canvasImage.createGraphics();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(Color.WHITE);
            g2d.fillRect(0, 0, w, h);
        } else if (canvasImage.getWidth() < w || canvasImage.getHeight() < h) {
            int newW = Math.max(canvasImage.getWidth(), w);
            int newH = Math.max(canvasImage.getHeight(), h);
            BufferedImage newImage = new BufferedImage(newW, newH, BufferedImage.TYPE_INT_ARGB);
            Graphics2D newG2 = newImage.createGraphics();
            newG2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            newG2.setColor(Color.WHITE);
            newG2.fillRect(0, 0, newW, newH);
            newG2.drawImage(canvasImage, 0, 0, null);
            g2d.dispose();
            canvasImage = newImage;
            g2d = newG2;
        }
    }

    private void configureGraphics(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if (model.getCurrentTool() == ToolType.ERASER) {
            g.setColor(Color.WHITE);
        } else {
            g.setColor(model.getCurrentColor());
        }
        g.setStroke(new BasicStroke(
                model.getBrushSize(),
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));
    }

    private void drawFreehandSegment(int x1, int y1, int x2, int y2) {
        configureGraphics(g2d);
        g2d.drawLine(x1, y1, x2, y2);
    }

    private void drawShape(Graphics2D g, ToolType tool, int x1, int y1, int x2, int y2) {
        int x = Math.min(x1, x2);
        int y = Math.min(y1, y2);
        int width = Math.abs(x2 - x1);
        int height = Math.abs(y2 - y1);

        if (tool == ToolType.RECTANGLE) {
            g.drawRect(x, y, width, height);
        } else if (tool == ToolType.OVAL) {
            g.drawOval(x, y, width, height);
        }
    }

    public void clearCanvas() {
        ensureCanvasInitialized();
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, canvasImage.getWidth(), canvasImage.getHeight());
        isDragging = false;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ensureCanvasInitialized();
        g.drawImage(canvasImage, 0, 0, null);

        // Резиновый предпросмотр для прямоугольника и овала во время перетаскивания
        if (isDragging) {
            ToolType tool = model.getCurrentTool();
            if (tool == ToolType.RECTANGLE || tool == ToolType.OVAL) {
                Graphics2D gPreview = (Graphics2D) g.create();
                configureGraphics(gPreview);
                drawShape(gPreview, tool, startX, startY, currentX, currentY);
                gPreview.dispose();
            }
        }
    }
}
