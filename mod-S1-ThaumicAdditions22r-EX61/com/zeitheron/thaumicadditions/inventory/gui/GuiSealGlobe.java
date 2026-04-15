// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.gui;

import net.minecraft.item.ItemStack;
import thaumcraft.api.aspects.Aspect;
import java.util.Collection;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import com.zeitheron.thaumicadditions.items.ItemSealSymbol;
import net.minecraft.client.resources.I18n;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraft.client.renderer.GlStateManager;
import java.util.ArrayList;
import java.util.List;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import com.zeitheron.hammercore.client.gui.GuiCentered;

public class GuiSealGlobe extends GuiCentered
{
    public final TileSeal seal;
    final List<String> tooltip;
    
    public GuiSealGlobe(final TileSeal seal) {
        this.tooltip = new ArrayList<String>();
        this.seal = seal;
        this.xSize = 192.0;
        this.ySize = 228.0;
    }
    
    protected void drawGuiContainerBackgroundLayer(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179147_l();
        UtilsFX.bindTexture("thaumadditions", "textures/gui/seal_globe.png");
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(this.guiLeft, this.guiTop + 36.0, 0.0);
        GlStateManager.func_179152_a(0.75f, 0.75f, 0.75f);
        RenderUtil.drawTexturedModalRect(0.0, 0.0, 0.0, 0.0, 256.0, 256.0);
        GlStateManager.func_179121_F();
        final float size = 32.0f;
        final int total = 3;
        final double gap = this.xSize / total;
        for (int i = 0; i < total; ++i) {
            final Aspect s = this.seal.getSymbol(i);
            UtilsFX.bindTexture("thaumadditions", "textures/gui/widgets.png");
            GlStateManager.func_179094_E();
            final float x = (float)(this.guiLeft + (this.xSize - size) / 2.0 + gap * (i - 1));
            final float y = (float)this.guiTop;
            final boolean hover = mouseX >= x && mouseY >= y && mouseX < x + size && mouseY < y + size;
            GlStateManager.func_179109_b(x, y, 0.0f);
            GlStateManager.func_179152_a(size / 16.0f, size / 16.0f, size / 16.0f);
            RenderUtil.drawTexturedModalRect(0.0, 0.0, 0.0, 16.0, 16.0, 16.0);
            if (s == null) {
                if (hover) {
                    this.tooltip.add(I18n.func_135052_a("gui.thaumadditions:null", new Object[0]));
                }
                RenderUtil.drawTexturedModalRect(0.0, 0.0, 0.0, 32.0, 16.0, 16.0);
            }
            else {
                final ItemStack is = ItemSealSymbol.createItem(s, 1);
                this.field_146297_k.func_175599_af().func_180450_b(is, 0, 0);
                if (hover) {
                    this.tooltip.addAll(is.func_82840_a((EntityPlayer)this.field_146297_k.field_71439_g, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL));
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179137_b(9.5, 9.5, 350.0);
                    GlStateManager.func_179139_a(0.3333333333333333, 0.3333333333333333, 0.3333333333333333);
                    thaumcraft.client.lib.UtilsFX.drawTag(0, 0, s, 0.0f, 0, 0.0, 771, 1.0f, false);
                    GlStateManager.func_179121_F();
                }
            }
            GlStateManager.func_179121_F();
        }
        String text;
        if (this.seal.combination == null) {
            text = I18n.func_135052_a("seal.thaumadditions:none", new Object[0]);
        }
        else {
            final String d = this.seal.combination.getDescription(this.seal);
            if (d != null) {
                text = d;
            }
            else {
                text = I18n.func_135052_a("seal.thaumadditions:unconfigured", new Object[] { this.seal.combination.getModName(), this.seal.combination.getAuthor() });
            }
        }
        final int maxLength = 150;
        final int height = this.field_146289_q.func_78267_b(text, maxLength);
        this.field_146289_q.func_78279_b(text, (int)(this.guiLeft + 26.25), (int)(this.guiTop + 36.0 + (this.ySize - 36.0 - height) / 2.0), maxLength, -1);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        if (!this.tooltip.isEmpty()) {
            this.func_146283_a((List)this.tooltip, mouseX, mouseY);
            this.tooltip.clear();
        }
    }
}
