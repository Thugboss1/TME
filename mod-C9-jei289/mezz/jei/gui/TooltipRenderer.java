// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui;

import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import net.minecraft.client.Minecraft;

public final class TooltipRenderer
{
    private TooltipRenderer() {
    }
    
    public static void drawHoveringText(final Minecraft minecraft, final String textLine, final int x, final int y) {
        drawHoveringText(ItemStack.field_190927_a, minecraft, Collections.singletonList(textLine), x, y, -1, minecraft.field_71466_p);
    }
    
    public static void drawHoveringText(final Minecraft minecraft, final List<String> textLines, final int x, final int y) {
        drawHoveringText(ItemStack.field_190927_a, minecraft, textLines, x, y, -1, minecraft.field_71466_p);
    }
    
    public static void drawHoveringText(final Minecraft minecraft, final List<String> textLines, final int x, final int y, final int maxWidth) {
        drawHoveringText(ItemStack.field_190927_a, minecraft, textLines, x, y, maxWidth, minecraft.field_71466_p);
    }
    
    public static void drawHoveringText(final Minecraft minecraft, final List<String> textLines, final int x, final int y, final FontRenderer font) {
        drawHoveringText(ItemStack.field_190927_a, minecraft, textLines, x, y, -1, font);
    }
    
    public static void drawHoveringText(final Minecraft minecraft, final List<String> textLines, final int x, final int y, final int maxWidth, final FontRenderer font) {
        drawHoveringText(ItemStack.field_190927_a, minecraft, textLines, x, y, maxWidth, font);
    }
    
    public static void drawHoveringText(final ItemStack itemStack, final Minecraft minecraft, final List<String> textLines, final int x, final int y, final FontRenderer font) {
        drawHoveringText(itemStack, minecraft, textLines, x, y, -1, font);
    }
    
    public static void drawHoveringText(final ItemStack itemStack, final Minecraft minecraft, final List<String> textLines, final int x, final int y, final int maxWidth, final FontRenderer font) {
        final ScaledResolution scaledresolution = new ScaledResolution(minecraft);
        GuiUtils.drawHoveringText(itemStack, (List)textLines, x, y, scaledresolution.func_78326_a(), scaledresolution.func_78328_b(), maxWidth, font);
    }
}
