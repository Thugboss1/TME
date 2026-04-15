// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import java.util.HashMap;
import java.util.ArrayList;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.lib.StackReference;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.Map;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class GuiStackIcon extends MGuiElementBase<GuiStackIcon>
{
    public static Map<Integer, ItemStack> stackCache;
    public boolean drawCount;
    public boolean drawToolTip;
    public boolean drawHoverHighlight;
    private MGuiElementBase background;
    protected List<String> toolTipOverride;
    private StackReference stackReference;
    
    public GuiStackIcon(final StackReference stackReference) {
        this.drawCount = true;
        this.drawToolTip = true;
        this.drawHoverHighlight = false;
        this.background = null;
        this.toolTipOverride = null;
        this.stackReference = stackReference;
        this.setSize(18, 18);
    }
    
    public GuiStackIcon(final int xPos, final int yPos, final StackReference stackReference) {
        super(xPos, yPos);
        this.drawCount = true;
        this.drawToolTip = true;
        this.drawHoverHighlight = false;
        this.background = null;
        this.toolTipOverride = null;
        this.stackReference = stackReference;
        this.setSize(18, 18);
    }
    
    public GuiStackIcon(final int xPos, final int yPos, final int xSize, final int ySize, final StackReference stackReference) {
        super(xPos, yPos, xSize, ySize);
        this.drawCount = true;
        this.drawToolTip = true;
        this.drawHoverHighlight = false;
        this.background = null;
        this.toolTipOverride = null;
        this.stackReference = stackReference;
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
        if (this.drawHoverHighlight && this.isMouseOver(mouseX, mouseY)) {
            this.drawColouredRect(this.xPos(), this.yPos(), this.xSize(), this.ySize(), -2130706433);
        }
        GlStateManager.func_179094_E();
        this.renderStack(minecraft);
        GlStateManager.func_179121_F();
    }
    
    private void renderStack(final Minecraft minecraft) {
        RenderHelper.func_74520_c();
        final double scaledWidth = this.xSize() / 18.0;
        final double scaledHeight = this.ySize() / 18.0;
        GlStateManager.func_179137_b(this.xPos() + scaledWidth + this.getInsets().left, this.yPos() + scaledHeight + this.getInsets().top, this.getRenderZLevel() - 80.0);
        GlStateManager.func_179139_a(scaledWidth, scaledHeight, 1.0);
        minecraft.func_175599_af().func_175042_a(this.getStack(), 0, 0);
        if (this.getStack().func_77973_b().showDurabilityBar(this.getStack())) {
            final double health = this.getStack().func_77973_b().getDurabilityForDisplay(this.getStack());
            final int rgbfordisplay = this.getStack().func_77973_b().getRGBDurabilityForDisplay(this.getStack());
            final int i = Math.round(13.0f - (float)health * 13.0f);
            GlStateManager.func_179137_b(0.0, 0.0, -(this.getRenderZLevel() - 80.0));
            this.zOffset += 45.0;
            this.drawColouredRect(2.0, 13.0, 13.0, 2.0, -16777216);
            this.drawColouredRect(2.0, 13.0, i, 1.0, rgbfordisplay | 0xFF000000);
            this.zOffset -= 45.0;
            GlStateManager.func_179137_b(0.0, 0.0, this.getRenderZLevel() - 80.0);
        }
        if (this.drawCount && this.getStack().func_190916_E() > 1) {
            final String s = this.getStack().func_190916_E() + "";
            GlStateManager.func_179137_b(0.0, 0.0, -(this.getRenderZLevel() - 80.0));
            this.zOffset += 45.0;
            this.drawString(this.fontRenderer, s, (float)(this.xSize() / scaledWidth) - this.fontRenderer.func_78256_a(s) - 1.0f, (float)this.fontRenderer.field_78288_b, 16777215, true);
            this.zOffset -= 45.0;
        }
        RenderHelper.func_74518_a();
    }
    
    @Override
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.getInsetRect().contains(mouseX, mouseY) && (this.drawToolTip || this.toolTipOverride != null)) {
            final List<String> list = (this.toolTipOverride != null) ? this.toolTipOverride : this.getStack().func_82840_a((EntityPlayer)minecraft.field_71439_g, (ITooltipFlag)(minecraft.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
            this.drawHoveringText(list, mouseX, mouseY, this.fontRenderer, this.screenWidth, this.screenHeight);
            return true;
        }
        return super.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public GuiStackIcon setStack(final StackReference stackReference) {
        this.stackReference = stackReference;
        return this;
    }
    
    public GuiStackIcon setBackground(final MGuiElementBase background) {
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
            (this.background = background).setPos(this);
            background.setSize(this);
            this.addChild(background);
        }
        return this;
    }
    
    public GuiStackIcon setToolTip(final boolean drawToolTip) {
        this.drawToolTip = drawToolTip;
        return this;
    }
    
    public ItemStack getStack() {
        final int hash = this.stackReference.hashCode();
        if (!GuiStackIcon.stackCache.containsKey(hash)) {
            ItemStack stack = this.stackReference.createStack();
            if (stack.func_190926_b()) {
                stack = new ItemStack(Blocks.field_180401_cv);
                (this.toolTipOverride = new ArrayList<String>()).add("Failed to load Item Stack");
                this.toolTipOverride.add("This may mean the mod the stack belongs to is not installed");
                this.toolTipOverride.add("Or its just broken...");
            }
            GuiStackIcon.stackCache.put(hash, stack);
        }
        ItemStack stack = GuiStackIcon.stackCache.get(hash);
        if (stack.func_190926_b()) {
            stack = new ItemStack(Blocks.field_180401_cv);
            GuiStackIcon.stackCache.remove(hash);
        }
        return stack;
    }
    
    public GuiStackIcon setToolTipOverride(final List<String> toolTipOverride) {
        this.toolTipOverride = toolTipOverride;
        return this;
    }
    
    public GuiStackIcon setDrawHoverHighlight(final boolean drawHoverHighlight) {
        this.drawHoverHighlight = drawHoverHighlight;
        return this;
    }
    
    public GuiStackIcon addSlotBackground() {
        this.setBackground(null);
        this.addChild((GuiSlotRender)(this.background = new GuiSlotRender().setPos((MGuiElementBase<GuiSlotRender>)this).setSizeModifiers((guiSlotRender, integer) -> this.xSize(), (guiSlotRender, integer) -> this.ySize())));
        return this;
    }
    
    public MGuiElementBase getBackground() {
        return this.background;
    }
    
    static {
        GuiStackIcon.stackCache = new HashMap<Integer, ItemStack>();
    }
}
