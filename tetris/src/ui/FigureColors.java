package ui;

import figures.*;

import java.awt.Color;
import java.util.Map;

public final class FigureColors {
    private static final Map<Integer, Color> COLORS = Map.of (
            IFigure.ID, new Color(0x5BC8E1),
            OFigure.ID, new Color(0xEBC05E),
            TFigure.ID, new Color(0xA888E2),
            SFigure.ID, new Color(0x65D5A8),
            ZFigure.ID, new Color(0xEB6D6D),
            JFigure.ID, new Color(0x7690EB),
            LFigure.ID, new Color(0xEBA65F)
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
