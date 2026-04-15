// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import net.minecraft.client.resources.I18n;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiBloodGrinder extends GuiContainer
{
    private static final ResourceLocation background;
    private final Container grinderContainer;
    
    public GuiBloodGrinder(final Container inventorySlotsIn) {
        super(inventorySlotsIn);
        this.grinderContainer = inventorySlotsIn;
    }
    
    protected void func_146976_a(final float var1, final int var2, final int var3) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiBloodGrinder.background);
        final int k = (this.field_146294_l - this.field_146999_f) / 2;
        final int l = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(k, l, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(ModBlocks.blood_grinder.func_149732_F(), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("container.inventory", new Object[0]), 8, this.field_147000_g - 94, 4210752);
    }
    
    static {
        background = new ResourceLocation("vampirism", "textures/gui/grinder.png");
    }
}
