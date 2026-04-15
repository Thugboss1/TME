// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import de.teamlapen.vampirism.tileentity.TileAltarInfusion;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiAltarInfusion extends GuiContainer
{
    private static final ResourceLocation altarGuiTextures;
    private TileAltarInfusion tileAltar;
    
    public GuiAltarInfusion(final InventoryPlayer inv, final TileAltarInfusion tile) {
        super(tile.getNewInventoryContainer(inv));
        this.tileAltar = tile;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float var1, final int var2, final int var3) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiAltarInfusion.altarGuiTextures);
        final int k = (this.field_146294_l - this.field_146999_f) / 2;
        final int l = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(k, l, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    protected void func_146979_b(final int par1, final int par2) {
        final String string = this.tileAltar.func_145818_k_() ? this.tileAltar.func_70005_c_() : I18n.func_135052_a(this.tileAltar.func_70005_c_(), new Object[0]);
        this.field_146289_q.func_78276_b(string, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(string) / 2 + 6, 6, 4210752);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("container.inventory", new Object[0]), 8, this.field_147000_g - 94, 4210752);
    }
    
    static {
        altarGuiTextures = new ResourceLocation("vampirism", "textures/gui/altar4.png");
    }
}
