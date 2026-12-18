package me.bewf.mint.render;

import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

//? if >= 26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?} else {
/*import net.minecraft.client.gui.GuiGraphics;
*///?}

final class Gfx {
    //? if >= 26.1 {
    private final GuiGraphicsExtractor g;

    Gfx(GuiGraphicsExtractor g) {
        this.g = g;
    }
    //?} else {
    /*private final GuiGraphics g;

    Gfx(GuiGraphics g) {
        this.g = g;
    }
    *///?}

    void push() {
        //? if >= 1.21.6 {
        g.pose().pushMatrix();
        //?} else {
        /*g.pose().pushPose();
        *///?}
    }

    void pop() {
        //? if >= 1.21.6 {
        g.pose().popMatrix();
        //?} else {
        /*g.pose().popPose();
        *///?}
    }

    void translate(float x, float y) {
        //? if >= 1.21.6 {
        g.pose().translate(x, y);
        //?} else {
        /*g.pose().translate(x, y, 0f);
        *///?}
    }

    void scale(float x, float y) {
        //? if >= 1.21.6 {
        g.pose().scale(x, y);
        //?} else {
        /*g.pose().scale(x, y, 1f);
        *///?}
    }

    void text(Font font, Component text, int x, int y, int color, boolean shadow) {
        //? if >= 26.1 {
        g.text(font, text, x, y, color, shadow);
        //?} else {
        /*g.drawString(font, text, x, y, color, shadow);
        *///?}
    }

    void item(ItemStack stack, int x, int y) {
        //? if >= 26.1 {
        g.item(stack, x, y);
        //?} else {
        /*g.renderItem(stack, x, y);
        *///?}
    }
}
