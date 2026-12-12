package dev.jgj52.screenapi.widget;

import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractWidget extends net.minecraft.client.gui.components.AbstractWidget {
    public AbstractWidget(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    //? if >= 26.4 {
    protected boolean isHoveredOrFocused() {
        return isHovered() || isFocused();
    }
    //? }


    @Override
    protected void updateWidgetNarration(@NotNull NarrationElementOutput output) {

    }
}
