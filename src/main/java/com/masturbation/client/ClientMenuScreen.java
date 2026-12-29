package com.masturbation.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public final class ClientMenuScreen extends Screen {
    private static final int BG = 0xF20B0D14;
    private static final int PANEL = 0xFF121622;
    private static final int PANEL_2 = 0xFF191F2D;
    private static final int TEXT = 0xFFF0F2F7;
    private static final int MUTED = 0xFF8992A5;
    private static final String[] INDICATORS = {
            "Totem Counter", "Armor Status", "Potion Effects", "Coordinates",
            "Keystrokes", "CPS Display", "FPS Counter", "Ping Display",
            "Direction HUD", "Target Info", "Clock", "Durability"
    };
    private static final int[] PALETTE = {
            0xFFFFD83D, 0xFF9D72FF, 0xFF39D9C5, 0xFFFF6B83,
            0xFF66A8FF, 0xFFB7E36A, 0xFFFFA64D, 0xFFE8EAF0
    };

    private final List<Boolean> enabled = new ArrayList<>();
    private int tab = 0;
    private int accent = PALETTE[0];
    private int selectedIndicator = 0;
    private int pixelSize = 12;
    private final boolean[][] pixels = new boolean[12][12];

    public ClientMenuScreen() {
        super(Component.literal("Masturbation Client"));
        for (int i = 0; i < INDICATORS.length; i++) enabled.add(i < 4);
        // A small starter pixel-art emblem for the editor.
        for (int y = 2; y < 10; y++) for (int x = 2; x < 10; x++) {
            if (x == 2 || x == 9 || y == 2 || y == 9 || x == y || x + y == 11) pixels[y][x] = true;
        }
    }

    @Override
    public boolean isPauseScreen() { return false; }

    private int left() { return (width - 620) / 2; }
    private int top() { return (height - 390) / 2; }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        g.fill(0, 0, width, height, 0x99000000);
        int x = left(), y = top();
        g.fill(x, y, x + 620, y + 390, BG);
        g.fill(x, y, x + 150, y + 390, PANEL);
        g.fill(x + 150, y, x + 620, y + 54, 0xFF10141E);
        g.fill(x + 150, y + 53, x + 620, y + 54, 0xFF2A3040);

        g.drawString(font, "M", x + 18, y + 18, accent);
        g.drawString(font, "MASTURBATION", x + 36, y + 18, TEXT);
        g.drawString(font, "CLIENT  /  1.0", x + 18, y + 38, MUTED);

        String[] nav = {"Indicators", "Pixel Editor", "Settings"};
        for (int i = 0; i < nav.length; i++) {
            int ny = y + 82 + i * 38;
            boolean active = tab == i;
            if (active) g.fill(x + 10, ny - 7, x + 140, ny + 22, 0xFF292536);
            g.fill(x + 10, ny - 7, x + 13, ny + 22, active ? accent : 0x00000000);
            g.drawString(font, nav[i], x + 24, ny, active ? TEXT : MUTED);
        }
        g.drawString(font, "RIGHT SHIFT  •  CLOSE", x + 16, y + 366, MUTED);

        g.drawString(font, tab == 0 ? "Indicator Collection" : tab == 1 ? "Pixel Art Editor" : "Client Settings", x + 172, y + 18, TEXT);
        g.drawString(font, "CUSTOMIZE YOUR HUD", x + 172, y + 34, MUTED);

        if (tab == 0) renderIndicators(g, x, y, mouseX, mouseY);
        else if (tab == 1) renderEditor(g, x, y);
        else renderSettings(g, x, y);
        super.render(g, mouseX, mouseY, delta);
    }

    private void renderIndicators(GuiGraphics g, int x, int y, int mx, int my) {
        g.drawString(font, "Choose modules and enable the ones you need.", x + 172, y + 70, MUTED);
        int startX = x + 172, startY = y + 100, cardW = 136, cardH = 72, gap = 10;
        for (int i = 0; i < INDICATORS.length; i++) {
            int col = i % 3, row = i / 3;
            int cx = startX + col * (cardW + gap), cy = startY + row * (cardH + 10);
            boolean on = enabled.get(i);
            g.fill(cx, cy, cx + cardW, cy + cardH, i == selectedIndicator ? 0xFF282638 : PANEL_2);
            g.fill(cx, cy, cx + cardW, cy + 2, i == selectedIndicator ? accent : 0xFF30384A);
            g.drawString(font, "✦", cx + 10, cy + 12, accent);
            g.drawString(font, INDICATORS[i], cx + 10, cy + 31, TEXT);
            g.drawString(font, on ? "ENABLED" : "DISABLED", cx + 10, cy + 51, on ? accent : MUTED);
            g.fill(cx + 105, cy + 12, cx + 125, cy + 23, on ? accent : 0xFF444B5A);
            if (on) g.fill(cx + 116, cy + 14, cx + 123, cy + 21, 0xFF171923);
            else g.fill(cx + 107, cy + 14, cx + 114, cy + 21, 0xFF171923);
        }
        int infoY = y + 354;
        g.drawString(font, "Selected: " + INDICATORS[selectedIndicator], x + 172, infoY, TEXT);
        g.drawString(font, "Click a card to select • click its switch area to toggle", x + 172, infoY + 14, MUTED);
    }

    private void renderEditor(GuiGraphics g, int x, int y) {
        g.drawString(font, "Draw a simple 12 × 12 icon and choose its color.", x + 172, y + 70, MUTED);
        int gx = x + 190, gy = y + 112, cell = pixelSize;
        g.fill(gx - 5, gy - 5, gx + 12 * cell + 5, gy + 12 * cell + 5, 0xFF080B11);
        for (int py = 0; py < 12; py++) for (int px = 0; px < 12; px++) {
            int color = pixels[py][px] ? accent : 0xFF202635;
            g.fill(gx + px * cell, gy + py * cell, gx + (px + 1) * cell - 1, gy + (py + 1) * cell - 1, color);
        }
        g.drawString(font, "COLOR PALETTE", x + 390, y + 112, TEXT);
        for (int i = 0; i < PALETTE.length; i++) {
            int px = x + 390 + (i % 4) * 34, py = y + 136 + (i / 4) * 34;
            g.fill(px, py, px + 24, py + 24, PALETTE[i]);
            if (accent == PALETTE[i]) g.fill(px - 2, py - 2, px + 26, py, TEXT);
        }
        g.drawString(font, "Click the grid to paint / erase.", x + 390, y + 220, MUTED);
        g.drawString(font, "Your preview updates instantly.", x + 390, y + 235, MUTED);
    }

    private void renderSettings(GuiGraphics g, int x, int y) {
        g.drawString(font, "General", x + 172, y + 78, TEXT);
        g.drawString(font, "Menu key: RIGHT SHIFT", x + 172, y + 108, MUTED);
        g.drawString(font, "Client-side interface; no server installation required.", x + 172, y + 132, MUTED);
        g.drawString(font, "Accent color", x + 172, y + 178, TEXT);
        for (int i = 0; i < PALETTE.length; i++) {
            int px = x + 172 + i * 34, py = y + 204;
            g.fill(px, py, px + 24, py + 24, PALETTE[i]);
            if (accent == PALETTE[i]) g.fill(px - 2, py - 2, px + 26, py, TEXT);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int x = left(), y = top();
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        if (mouseX >= x + 10 && mouseX <= x + 145 && mouseY >= y + 75 && mouseY <= y + 211) {
            tab = Math.max(0, Math.min(2, (int) ((mouseY - (y + 75)) / 38)));
            return true;
        }
        if (tab == 0) {
            int sx = x + 172, sy = y + 100, cardW = 136, cardH = 72, gap = 10;
            for (int i = 0; i < INDICATORS.length; i++) {
                int cx = sx + (i % 3) * (cardW + gap), cy = sy + (i / 3) * (cardH + 10);
                if (mouseX >= cx && mouseX <= cx + cardW && mouseY >= cy && mouseY <= cy + cardH) {
                    selectedIndicator = i;
                    if (mouseX >= cx + 98 && mouseY <= cy + 28) enabled.set(i, !enabled.get(i));
                    return true;
                }
            }
        } else if (tab == 1) {
            int gx = x + 190, gy = y + 112, cell = pixelSize;
            if (mouseX >= gx && mouseX < gx + 12 * cell && mouseY >= gy && mouseY < gy + 12 * cell) {
                int px = (int) ((mouseX - gx) / cell), py = (int) ((mouseY - gy) / cell);
                pixels[py][px] = !pixels[py][px];
                return true;
            }
            for (int i = 0; i < PALETTE.length; i++) {
                int px = x + 390 + (i % 4) * 34, py = y + 136 + (i / 4) * 34;
                if (mouseX >= px && mouseX <= px + 24 && mouseY >= py && mouseY <= py + 24) { accent = PALETTE[i]; return true; }
            }
        } else if (tab == 2) {
            for (int i = 0; i < PALETTE.length; i++) {
                int px = x + 172 + i * 34, py = y + 204;
                if (mouseX >= px && mouseX <= px + 24 && mouseY >= py && mouseY <= py + 24) { accent = PALETTE[i]; return true; }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
