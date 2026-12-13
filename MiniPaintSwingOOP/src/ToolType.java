public enum ToolType {
    PENCIL("Карандаш"),
    RECTANGLE("Прямоугольник"),
    OVAL("Овал"),
    ERASER("Ластик");

    private final String title;

    ToolType(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }
}
