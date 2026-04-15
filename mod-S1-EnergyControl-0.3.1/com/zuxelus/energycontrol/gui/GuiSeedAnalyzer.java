// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import com.zuxelus.energycontrol.tileentities.TileEntitySeedAnalyzer;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import com.zuxelus.energycontrol.containers.ContainerSeedAnalyzer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiSeedAnalyzer extends GuiContainer
{
    private static final ResourceLocation TEXTURE;
    private String name;
    private ContainerSeedAnalyzer container;
    
    public GuiSeedAnalyzer(final ContainerSeedAnalyzer container) {
        super((Container)container);
        this.container = container;
        this.name = I18n.func_135052_a("tile.seed_analyzer.name", new Object[0]);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.name, (this.field_146999_f - this.field_146289_q.func_78256_a(this.name)) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b("Inventory", 8, this.field_147000_g - 96 + 2, 4210752);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiSeedAnalyzer.TEXTURE);
        final int left = (this.field_146294_l - this.field_146999_f) / 2;
        final int top = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(left, top, 0, 0, this.field_146999_f, this.field_147000_g);
        final int energyHeight = ((TileEntitySeedAnalyzer)this.container.te).getEnergyFactor();
        if (energyHeight > 0) {
            this.func_73729_b(left + 56, top + 36 + 14 - energyHeight, 176, 14 - energyHeight, 14, energyHeight);
        }
        final int productionWidth = ((TileEntitySeedAnalyzer)this.container.te).getProductionFactor();
        if (energyHeight > 0) {
            this.func_73729_b(left + 79, top + 35, 176, 15, productionWidth, 17);
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol", "textures/gui/gui_seed_analyzer.png");
    }
}
