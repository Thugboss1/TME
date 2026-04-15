// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.gui;

import com.buuz135.thaumicjei.util.AspectUtils;
import org.lwjgl.opengl.GL11;
import net.minecraft.item.ItemStack;
import org.lwjgl.input.Mouse;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.MathHelper;
import thaumcraft.common.lib.crafting.ThaumcraftCraftingManager;
import thaumcraft.common.config.ModConfig;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraftforge.fml.client.FMLClientHandler;
import com.buuz135.thaumicjei.config.ThaumicConfig;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicjei", value = { Side.CLIENT })
public class AspectTooltipHandler
{
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void tooltipEvent(final ItemTooltipEvent event) {
        if (!ThaumicConfig.forceAspectTooltipInAllGUI) {
            return;
        }
        final Minecraft mc = FMLClientHandler.instance().getClient();
        final GuiScreen gui = mc.field_71462_r;
        if (!(gui instanceof GuiContainer) && GuiScreen.func_146272_n() != ModConfig.CONFIG_GRAPHICS.showTags) {
            final AspectList tags = ThaumcraftCraftingManager.getObjectTags(event.getItemStack());
            if (tags == null) {
                return;
            }
            int index = 0;
            if (tags.size() > 0) {
                for (final Aspect aspect : tags.getAspects()) {
                    if (aspect != null) {
                        ++index;
                    }
                }
            }
            final int width = index * 18;
            if (width > 0) {
                final double spaceWidth = mc.field_71466_p.func_78256_a(" ");
                final int spaceAmount = MathHelper.func_76143_f(width / spaceWidth);
                for (int heightAmount = MathHelper.func_76143_f(18.0 / mc.field_71466_p.field_78288_b), a = 0; a < heightAmount; ++a) {
                    event.getToolTip().add("                                                                                                                                            ".substring(0, Math.min(120, spaceAmount)));
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void tooltipEvent(final RenderTooltipEvent.PostBackground event) {
        if (!ThaumicConfig.forceAspectTooltipInAllGUI) {
            return;
        }
        final Minecraft mc = FMLClientHandler.instance().getClient();
        final GuiScreen gui = mc.field_71462_r;
        if (!(gui instanceof GuiContainer) && GuiScreen.func_146272_n() != ModConfig.CONFIG_GRAPHICS.showTags && !Mouse.isGrabbed()) {
            int bot = event.getHeight();
            if (!event.getLines().isEmpty()) {
                for (int a = event.getLines().size() - 1; a >= 0; --a) {
                    if (event.getLines().get(a) != null && !event.getLines().get(a).contains("    ")) {
                        bot -= 10;
                    }
                    else if (a > 0 && event.getLines().get(a - 1) != null && event.getLines().get(a - 1).contains("    ")) {
                        renderAspectsInGui(event.getStack(), bot, event.getX(), event.getY());
                        break;
                    }
                }
            }
        }
    }
    
    public static void renderAspectsInGui(final ItemStack stack, final int botY, final int posX, final int posY) {
        final AspectList tags = ThaumcraftCraftingManager.getObjectTags(stack);
        if (tags != null) {
            GL11.glPushMatrix();
            int pos = 0;
            if (tags.size() > 0) {
                final Aspect[] aspectsSortedByAmount;
                final Aspect[] sortedTags = aspectsSortedByAmount = tags.getAspectsSortedByAmount();
                for (final Aspect sortedTag : aspectsSortedByAmount) {
                    AspectUtils.renderAspectList(new AspectList().add(sortedTag, tags.getAmount(sortedTag)), posX + pos * 19, posY + botY - 16, Minecraft.func_71410_x());
                    ++pos;
                }
            }
            GL11.glPopMatrix();
        }
    }
}
