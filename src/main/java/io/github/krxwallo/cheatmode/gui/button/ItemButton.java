package io.github.krxwallo.cheatmode.gui.button;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;

public class ItemButton extends Button {
    public ItemButton(int xIn, int yIn, OnPress action) {
        super(xIn, yIn, 16, 16, Component.empty(), action, DEFAULT_NARRATION);
    }

    // Minecraft 26.2 and 26.3 pass mouse coordinates and partial ticks separately.
    protected void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTicks) {
        extractContents(graphics);
    }

    protected void extractContents(GuiGraphicsExtractor graphics) {
        this.alpha = 200.0F;
        graphics.item(new ItemStack(Blocks.GRASS_BLOCK), getX(), getY());
        this.alpha = 1.0F;
    }
}
