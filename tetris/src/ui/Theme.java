package ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public final class Theme {
   public static final Color BACKGROUND =
           new Color(0x14171C);

   public static final Color TEXT =
           new Color(0xF1F4F7);
   public static final Color SECONDARY_TEXT =
           new Color(0xA7B2C0);

   public static final Color ACCENT =
           new Color(0x2AA6E7);
   public static final Color DIVIDER =
           new Color(0x39424D);
   public static final Color PROGRESS_BACKGROUND =
           new Color(0x46515C);

   private static final String FONT_NAME = "Segoe UI";

   public static final Font TITLE_FONT =
           new Font(FONT_NAME, Font.BOLD, 16);
   public static final Font SCORE_FONT =
           new Font(FONT_NAME, Font.BOLD, 34);
   public static final Font VALUE_FONT =
           new Font(FONT_NAME, Font.BOLD, 30);
   public static final Font RECORD_FONT =
           new Font(FONT_NAME, Font.BOLD, 21);
   public static final Font TEXT_FONT =
           new Font(FONT_NAME, Font.PLAIN, 16);

   public static final int PANEL_WIDTH = 230;
   public static final int PADDING = 28;
   public static final int TITLE_Y = 46;

   private Theme() {
   }

   static void smoothText(Graphics2D g) {
       g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
               RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
   }

   static void drawCentered(Graphics2D g, String text, int width, int y) {
       int textWidth = g.getFontMetrics().stringWidth(text);
       g.drawString(text, (width - textWidth) / 2, y);
   }
}
