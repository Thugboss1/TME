// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.util;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.gui.Gui;
import java.awt.Color;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import thaumcraft.api.aspects.AspectList;

public class AspectUtils
{
    public static void renderAspectList(final AspectList ingredient, final int xPosition, final int yPosition, final Minecraft minecraft) {
        GL11.glPushMatrix();
        minecraft.field_71446_o.func_110577_a(ingredient.getAspects()[0].getImage());
        GL11.glEnable(3042);
        final Color c = new Color(ingredient.getAspects()[0].getColor());
        GL11.glColor4f(c.getRed() / 255.0f, c.getGreen() / 255.0f, c.getBlue() / 255.0f, 1.0f);
        Gui.func_146110_a(xPosition, yPosition, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glScaled(0.5, 0.5, 0.5);
        if (ingredient.getAmount(ingredient.getAspects()[0]) > 1) {
            minecraft.field_71462_r.func_73732_a(minecraft.field_71466_p, TextFormatting.WHITE + "" + ingredient.getAmount(ingredient.getAspects()[0]), (xPosition + 16) * 2, (yPosition + 12) * 2, 0);
        }
        GL11.glPopMatrix();
    }
}
