package game;

import figures.*;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

public class FigureGeneration {
    private final Queue<Figure> figures = new ArrayDeque<>();

    public Figure nextFigure() {
        if (figures.isEmpty()) {
            refill();
        }

        return figures.remove();
    }

    private void refill() {
        List<Figure> bag = new ArrayList<>();

        bag.add(new IFigure());
        bag.add(new OFigure());
        bag.add(new TFigure());
        bag.add(new SFigure());
        bag.add(new ZFigure());
        bag.add(new JFigure());
        bag.add(new LFigure());

        Collections.shuffle(bag);

        figures.addAll(bag);
    }
}
