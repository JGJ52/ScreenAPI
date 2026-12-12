package dev.jgj52.screenapi.version;

public class VWidget {
    public static boolean isVisible(net.minecraft.client.gui.components.AbstractWidget widget) {
        return widget.
            //? if >= 26.4 {
                isVisible()
             //? } else {
                /*visible
            *///? }
        ;
    }

    public static void setVisible(net.minecraft.client.gui.components.AbstractWidget widget, boolean visible) {
        widget.
            //? if >= 26.4 {
                setVisible(visible);
            //? } else {
                /*visible = visible;
            *///? }
    }
}
