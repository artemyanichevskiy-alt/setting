package com.physicsmod;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.CyclingButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

import java.util.function.Consumer;
import java.util.function.DoubleFunction;

public class PhysicsScreen extends Screen {
    private final Screen parent;

    public PhysicsScreen(Screen parent) {
        super(Text.literal("Настройка физики"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        PhysicsConfig c = PhysicsConfig.I;
        int x = width / 2 - 100;
        int y = height / 4 - 10;

        addDrawableChild(CyclingButtonWidget.onOffBuilder(c.waves)
                .build(x, y, 200, 20, Text.literal("Реалистичные волны"), (b, v) -> c.waves = v));
        addDrawableChild(new ValueSlider(x, y + 26, 200, 20, "Высота волн", 0.0, 2.0, c.waveHeight,
                v -> Math.round(v * 100) + "%", v -> c.waveHeight = v.floatValue()));
        addDrawableChild(new ValueSlider(x, y + 52, 200, 20, "Скорость волн", 0.0, 3.0, c.waveSpeed,
                v -> Math.round(v * 100) + "%", v -> c.waveSpeed = v.floatValue()));

        addDrawableChild(CyclingButtonWidget.onOffBuilder(c.sand)
                .build(x, y + 90, 200, 20, Text.literal("Реалистичный песок"), (b, v) -> c.sand = v));
        addDrawableChild(new ValueSlider(x, y + 116, 200, 20, "Песчинок", 1.0, 15.0, c.sandAmount,
                v -> String.valueOf(Math.round(v)), v -> c.sandAmount = (int) Math.round(v)));

        addDrawableChild(ButtonWidget.builder(Text.literal("Готово"), b -> close())
                .dimensions(x, y + 156, 200, 20).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx);
        ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, 20, 0xFFFFFF);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public void removed() {
        PhysicsConfig.save();
    }

    @Override
    public void close() {
        PhysicsConfig.save();
        client.setScreen(parent);
    }

    private static class ValueSlider extends SliderWidget {
        private final String label;
        private final double min, max;
        private final DoubleFunction<String> fmt;
        private final Consumer<Double> cb;

        ValueSlider(int x, int y, int w, int h, String label, double min, double max, double cur,
                    DoubleFunction<String> fmt, Consumer<Double> cb) {
            super(x, y, w, h, Text.empty(), (cur - min) / (max - min));
            this.label = label;
            this.min = min;
            this.max = max;
            this.fmt = fmt;
            this.cb = cb;
            updateMessage();
        }

        private double current() {
            return min + value * (max - min);
        }

        @Override
        protected void updateMessage() {
            setMessage(Text.literal(label + ": " + fmt.apply(current())));
        }

        @Override
        protected void applyValue() {
            cb.accept(current());
        }
    }
}
