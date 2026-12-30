package com.javrock.minimalarmoroutline.gui;

import com.javrock.minimalarmoroutline.config.OutlineConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class OutlineConfigScreen extends Screen {
    private final Screen parent;
    private TextFieldWidget hexField;

    public OutlineConfigScreen(Screen parent) {
        super(Text.literal("Minimal Armor Outline Settings"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int y = this.height / 4;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Mod: " + (OutlineConfig.enabled ? "§aON" : "§cOFF")),
                button -> {
                    OutlineConfig.toggle();
                    button.setMessage(Text.literal("Mod: " + (OutlineConfig.enabled ? "§aON" : "§cOFF")));
                }
        ).dimensions(centerX - 100, y, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Trim Glow (Fullbright): " + (OutlineConfig.fullbrightTrim ? "§aON" : "§cOFF")),
                button -> {
                    OutlineConfig.fullbrightTrim = !OutlineConfig.fullbrightTrim;
                    button.setMessage(Text.literal("Trim Glow (Fullbright): " + (OutlineConfig.fullbrightTrim ? "§aON" : "§cOFF")));
                }
        ).dimensions(centerX - 100, y + 26, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Armor Outline: " + (OutlineConfig.outlineEnabled ? "§aON" : "§cOFF")),
                button -> {
                    OutlineConfig.outlineEnabled = !OutlineConfig.outlineEnabled;
                    button.setMessage(Text.literal("Armor Outline: " + (OutlineConfig.outlineEnabled ? "§aON" : "§cOFF")));
                }
        ).dimensions(centerX - 100, y + 52, 200, 20).build());

        this.hexField = new TextFieldWidget(this.textRenderer, centerX - 100, y + 90, 200, 20, Text.literal("Outline Hex"));
        this.hexField.setMaxLength(7);
        this.hexField.setText(String.format("#%06X", OutlineConfig.outlineColor));
        this.addDrawableChild(this.hexField);

        this.addDrawableChild(ButtonWidget.builder(Text.literal("§bCyan"), b -> setHex("#00D2FF"))
                .dimensions(centerX - 100, y + 117, 48, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("§cRed"), b -> setHex("#FF1E1E"))
                .dimensions(centerX - 49, y + 117, 48, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("§aLime"), b -> setHex("#39FF14"))
                .dimensions(centerX + 2, y + 117, 48, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("§fWhite"), b -> setHex("#FFFFFF"))
                .dimensions(centerX + 52, y + 117, 48, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Simpan & Tutup"), button -> {
            applyHex();
            this.close();
        }).dimensions(centerX - 100, y + 148, 200, 20).build());
    }

    private void setHex(String hex) {
        this.hexField.setText(hex);
        applyHex();
    }

    private void applyHex() {
        try {
            String clean = this.hexField.getText().replace("#", "").trim();
            if (clean.length() == 6) {
                OutlineConfig.outlineColor = Integer.parseInt(clean, 16);
            }
        } catch (NumberFormatException ignored) {
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 4 - 22, 0xFFFFFF);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Warna Outline (Hex):"), this.width / 2, this.height / 4 + 77, 0xAAAAAA);
    }

    @Override
    public void close() {
        if (this.client != null) {
            this.client.setScreen(this.parent);
        }
    }
}
