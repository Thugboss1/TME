// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements;

import com.brandon3055.brandonscore.integration.PIHelper;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import com.brandon3055.brandonscore.integration.JeiHelper;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.renderer.RenderHelper;
import com.brandon3055.brandonscore.client.BCClientEventHandler;
import com.brandon3055.brandonscore.client.BCTextures;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.LayoutHelper;
import java.util.Iterator;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import com.brandon3055.brandonscore.lib.StackReference;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;

public class StackElement extends MDElementBase<StackElement>
{
    private ItemStack[] stacks;
    public boolean drawSlot;
    
    public StackElement(final String stackString) {
        this.drawSlot = false;
        this.enableTooltip = true;
        this.size = 16;
        final boolean isOre = OreDictionary.doesOreNameExist(stackString);
        final List<ItemStack> baseStacks = new ArrayList<ItemStack>();
        if (isOre) {
            baseStacks.addAll((Collection<? extends ItemStack>)OreDictionary.getOres(stackString));
        }
        else {
            final StackReference stackRef = StackReference.fromString(stackString);
            final ItemStack stack;
            if (stackRef == null || (stack = stackRef.createStack()).func_190926_b()) {
                this.error("[Broken Stack. Specified Item or Block could not be found!]");
                return;
            }
            baseStacks.add(stack);
        }
        final NonNullList<ItemStack> finalStacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final ItemStack stack2 : baseStacks) {
            if (stack2.func_77960_j() == 32767 && stack2.func_77981_g()) {
                stack2.func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)finalStacks);
            }
            else {
                finalStacks.add((Object)stack2);
            }
        }
        this.stacks = (ItemStack[])finalStacks.toArray((Object[])new ItemStack[finalStacks.size()]);
    }
    
    @Override
    public void layoutElement(final LayoutHelper layout, final List<MDElementBase> lineElement) {
        this.setSize(this.size, this.size);
        super.layoutElement(layout, (List<MDElementBase<StackElement>>)lineElement);
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.stacks.length == 0) {
            return;
        }
        GlStateManager.func_179094_E();
        if (this.drawSlot) {
            this.bindTexture(BCTextures.MODULAR_GUI);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.drawScaledCustomSizeModalRect(this.xPos(), this.yPos(), 0.0, 0.0, 18.0, 18.0, this.xSize(), this.ySize(), 255.0, 255.0);
        }
        final double scale = this.size / 18.0;
        final ItemStack stack = this.stacks[BCClientEventHandler.elapsedTicks / 40 % this.stacks.length];
        RenderHelper.func_74520_c();
        GlStateManager.func_179137_b(this.xPos() + scale, this.yPos() + scale, this.getRenderZLevel() - 80.0);
        GlStateManager.func_179139_a(scale, scale, 1.0);
        minecraft.func_175599_af().func_175042_a(stack, 0, 0);
        if (stack.func_190916_E() > 1) {
            final String s = "§f" + stack.func_190916_E() + "" + "§" + "f";
            GlStateManager.func_179137_b(0.0, 0.0, -(this.getRenderZLevel() - 80.0));
            this.zOffset += 45.0;
            this.drawString(this.fontRenderer, s, (float)(18 - this.fontRenderer.func_78256_a(s) - 1), (float)this.fontRenderer.field_78288_b, 16777215, true);
            this.zOffset -= 45.0;
        }
        GlStateManager.func_179131_c(this.fontRenderer.field_78291_n, this.fontRenderer.field_78292_o, this.fontRenderer.field_78306_p, 1.0f);
        RenderHelper.func_74518_a();
        GlStateManager.func_179121_F();
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.enableTooltip && this.isMouseOver(mouseX, mouseY)) {
            if (this.tooltip.isEmpty()) {
                final ItemStack stack = this.stacks[BCClientEventHandler.elapsedTicks / 40 % this.stacks.length];
                final List<String> list = stack.func_82840_a((EntityPlayer)this.mc.field_71439_g, (ITooltipFlag)(this.mc.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
                for (int i = 0; i < list.size(); ++i) {
                    if (i == 0) {
                        list.set(i, stack.func_77953_t().field_77937_e + list.get(i));
                    }
                    else {
                        list.set(i, TextFormatting.GRAY + list.get(i));
                    }
                }
                GuiUtils.preItemToolTip(stack);
                this.drawHoveringText(stack, list, mouseX, mouseY, this.screenWidth, this.screenHeight, -1, this.fontRenderer);
                GuiUtils.postItemToolTip();
            }
            else {
                this.drawHoveringText(this.tooltip, mouseX, mouseY, this.fontRenderer, this.screenWidth, this.screenHeight);
            }
            return true;
        }
        return super.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.isMouseOver(mouseX, mouseY) && (mouseButton == 0 || mouseButton == 1)) {
            final ItemStack stack = this.stacks[BCClientEventHandler.elapsedTicks / 40 % this.stacks.length];
            JeiHelper.openJEIRecipe(stack, mouseButton == 1);
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    @Override
    protected boolean keyTyped(final char typedChar, final int keyCode) throws IOException {
        final int mouseX = Mouse.getX() * this.screenWidth / this.mc.field_71443_c;
        final int mouseY = this.screenHeight - Mouse.getY() * this.screenHeight / this.mc.field_71440_d - 1;
        if (this.isMouseOver(mouseX, mouseY)) {
            final ItemStack stack = this.stacks[BCClientEventHandler.elapsedTicks / 40 % this.stacks.length];
            if (keyCode == JeiHelper.getRecipeKey(false)) {
                JeiHelper.openJEIRecipe(stack, false);
                return true;
            }
            if (keyCode == JeiHelper.getRecipeKey(true)) {
                JeiHelper.openJEIRecipe(stack, true);
                return true;
            }
            if (PIHelper.isInstalled() && keyCode == PIHelper.getETGuiKey().func_151463_i()) {
                final List<String> pages = PIHelper.getRelatedPages(stack);
                if (!pages.isEmpty()) {
                    PIHelper.openGui(this.modularGui.getScreen(), pages);
                    return true;
                }
            }
        }
        return super.keyTyped(typedChar, keyCode);
    }
}
