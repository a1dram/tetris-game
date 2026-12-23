package ui;

import figures.*;

import java.awt.Color;
import java.util.Map;

public final class FigureColors {
    private static final Map<Integer, Color> COLORS = Map.of (
            IFigure.ID, new Color(0x63D9F5),
            OFigure.ID, new Color(0xFFD166),
            TFigure.ID, new Color(0xB794F6),
            SFigure.ID, new Color(0x6EE7B7),
            ZFigure.ID, new Color(0xFF7676),
            JFigure.ID, new Color(0x809CFF),
            LFigure.ID, new Color(0xFFB467)
    );

    private FigureColors() {}

    public static Color getColor(int id) {
        Color color = COLORS.get(id);

        if (color == null) {
            throw new IllegalArgumentException(
                    "Неизвестный ID фигуры: " + id
            );
        }
        return color;
    }
}
