package ui;

import figures.*;

import java.awt.Color;
import java.util.Map;

public final class FigureColors {
    private static final Map<Integer, Color> COLORS = Map.of (
            IFigure.ID, new Color(0x5DCCE6),
            OFigure.ID, new Color(0xF0C460),
            TFigure.ID, new Color(0xAC8BE7),
            SFigure.ID, new Color(0x67D9AC),
            ZFigure.ID, new Color(0xF06F6F),
            JFigure.ID, new Color(0x7893F0),
            LFigure.ID, new Color(0xF0A961)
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
