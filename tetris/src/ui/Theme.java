package ui;

import java.awt.Color;
import java.awt.Font;

public final class Theme {
   public static final Color BACKGROUND =
           new Color(10, 17, 35);
   public static final Color CARD_BACKGROUND =
           new Color(20, 30, 52);

   public static final Color TEXT =
           new Color(245, 247, 255);
   public static final Color SECONDARY_TEXT =
           new Color(155, 169, 195);

   public static final Color ACCENT =
           new Color(126, 245, 192);
   public static final Color PROGRESS_BACKGROUND =
           new Color(52, 65, 92);

   private static final String FONT_NAME = "Segoe UI";

   public static final Font TITLE_FONT =
           new Font(FONT_NAME, Font.BOLD, 20);
   public static final Font VALUE_FONT =
           new Font(FONT_NAME, Font.BOLD, 32);
   public static final Font TEXT_FONT =
           new Font(FONT_NAME, Font.PLAIN, 16);
   public static final Font SMALL_FONT =
           new Font(FONT_NAME, Font.PLAIN, 14);

   public static final int PANEL_WIDTH = 210;
   public static final int GAP = 20;
   public static final int PADDING = 18;
   public static final int CORNER_ARC = 20;

   private Theme() {
   }



}
