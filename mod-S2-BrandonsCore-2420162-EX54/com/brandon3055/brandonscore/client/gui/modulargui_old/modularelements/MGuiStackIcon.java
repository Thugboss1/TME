// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import java.util.HashMap;
import java.util.ArrayList;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.lib.StackReference;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.Map;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiStackIcon extends MGuiElementBase
{
    public static Map<Integer, ItemStack> stackCache;
    public boolean drawCount;
    public boolean drawToolTip;
    public boolean drawHoverHighlight;
    private MGuiElementBase background;
    protected List<String> toolTipOverride;
    private StackReference stackReference;
    public int xOffset;
    public int yOffset;
    
    public MGuiStackIcon(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize, final StackReference stackReference) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.drawCount = true;
        this.drawToolTip = true;
        this.drawHoverHighlight = false;
        this.background = null;
        this.toolTipOverride = null;
        this.xOffset = 0;
        this.yOffset = 0;
        this.stackReference = stackReference;
    }
    
    public MGuiStackIcon(final IModularGui modularGui, final int xPos, final int yPos, final StackReference stackReference) {
        super(modularGui, xPos, yPos);
        this.drawCount = true;
        this.drawToolTip = true;
        this.drawHoverHighlight = false;
        this.background = null;
        this.toolTipOverride = null;
        this.xOffset = 0;
        this.yOffset = 0;
        this.stackReference = stackReference;
        final int n = 18;
        this.ySize = n;
        this.xSize = n;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
        if (this.drawHoverHighlight && this.isMouseOver(mouseX, mouseY)) {
            this.drawColouredRect(this.xPos, this.yPos, this.xSize, this.ySize, -2130706433);
        }
        GlStateManager.func_179094_E();
        RenderHelper.func_74520_c();
        final double scaledWidth = this.xSize / 18.0;
        final double scaledHeight = this.ySize / 18.0;
        GlStateManager.func_179137_b(this.xPos + scaledWidth + this.xOffset, this.yPos + scaledHeight + this.yOffset, this.getRenderZLevel() - 80.0);
        GlStateManager.func_179139_a(scaledWidth, scaledHeight, 1.0);
        minecraft.func_175599_af().func_175042_a(this.getStack(), 0, 0);
        if (this.drawCount && this.getStack().func_190916_E() > 1) {
            final String s = this.getStack().func_190916_E() + "";
            GlStateManager.func_179137_b(0.0, 0.0, -(this.getRenderZLevel() - 80.0));
            this.zOffset = 45.0;
            this.drawString(minecraft.field_71466_p, s, (float)(this.xSize - minecraft.field_71466_p.func_78256_a(s) - 1), (float)minecraft.field_71466_p.field_78288_b, 16777215, true);
            this.zOffset = 0.0;
        }
        RenderHelper.func_74518_a();
        GlStateManager.func_179121_F();
    }
    
    @Override
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.isMouseOver(mouseX - this.xOffset, mouseY - this.yOffset) && (this.drawToolTip || this.toolTipOverride != null)) {
            final List<String> list = (this.toolTipOverride != null) ? this.toolTipOverride : this.getStack().func_82840_a((EntityPlayer)minecraft.field_71439_g, (ITooltipFlag)(minecraft.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
            this.drawHoveringText(list, mouseX, mouseY, minecraft.field_71466_p, this.modularGui.screenWidth(), this.modularGui.screenHeight());
            return true;
        }
        return super.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public MGuiStackIcon setStack(final StackReference stackReference) {
        this.stackReference = stackReference;
        return this;
    }
    
    public MGuiStackIcon setBackground(final MGuiElementBase background) {
        if (background == null) {
            if (this.background != null) {
                this.removeChild(this.background);
                this.background = null;
            }
        }
        else {
            if (this.background != null) {
                this.removeChild(this.background);
            }
            this.background = background;
            background.xPos = this.xPos;
            background.yPos = this.yPos;
            background.xSize = this.xSize;
            background.ySize = this.ySize;
            this.addChild(background);
        }
        return this;
    }
    
    public MGuiStackIcon setToolTip(final boolean drawToolTip) {
        this.drawToolTip = drawToolTip;
        return this;
    }
    
    public ItemStack getStack() {
        final int hash = this.stackReference.hashCode();
        if (!MGuiStackIcon.stackCache.containsKey(hash)) {
            ItemStack stack = this.stackReference.createStack();
            if (stack.func_190926_b()) {
                stack = new ItemStack(Blocks.field_180401_cv);
                (this.toolTipOverride = new ArrayList<String>()).add("Failed to load Item Stack");
                this.toolTipOverride.add("This may mean the mod the stack belongs to is not installed");
                this.toolTipOverride.add("Or its just broken...");
            }
            MGuiStackIcon.stackCache.put(hash, stack);
        }
        ItemStack stack = MGuiStackIcon.stackCache.get(hash);
        if (stack.func_190926_b()) {
            stack = new ItemStack(Blocks.field_180401_cv);
            MGuiStackIcon.stackCache.remove(hash);
        }
        return stack;
    }
    
    public MGuiStackIcon setDrawHoverHighlight(final boolean drawHoverHighlight) {
        this.drawHoverHighlight = drawHoverHighlight;
        return this;
    }
    
    static {
        MGuiStackIcon.stackCache = new HashMap<Integer, ItemStack>();
    }
}
