package com.physicsmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class PhysicsMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        PhysicsConfig.load();

        // кнопка «Физика» в меню настроек игры
        ScreenEvents.AFTER_INIT.register((client, screen, w, h) -> {
            if (screen instanceof OptionsScreen) {
                Screens.getButtons(screen).add(ButtonWidget.builder(Text.literal("Физика"),
                        b -> client.setScreen(new PhysicsScreen(screen))).dimensions(6, 6, 80, 20).build());
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(SandPhysics::tick);
    }
}
