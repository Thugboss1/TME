// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.client.gui;

import org.lwjgl.opengl.GL11;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import com.jaquadro.minecraft.storagedrawers.inventory.ContainerFramingTable;
import net.minecraft.entity.player.InventoryPlayer;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityFramingTable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiFraming extends GuiContainer
{
    private static final ResourceLocation guiTextires;
    private TileEntityFramingTable tileFramingTable;
    
    public GuiFraming(final InventoryPlayer inventory, final TileEntityFramingTable tileEntity) {
        super((Container)new ContainerFramingTable(inventory, tileEntity));
        this.tileFramingTable = tileEntity;
        this.field_146999_f = 176;
        this.field_147000_g = 166;
    }
    
    public void func_73863_a(final int p_73863_1_, final int p_73863_2_, final float p_73863_3_) {
        super.func_73863_a(p_73863_1_, p_73863_2_, p_73863_3_);
        this.func_191948_b(p_73863_1_, p_73863_2_);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final String name = this.tileFramingTable.func_145818_k_() ? this.tileFramingTable.func_70005_c_() : I18n.func_135052_a(this.tileFramingTable.func_70005_c_(), new Object[0]);
        this.field_146289_q.func_78276_b(name, 8, 6, 4210752);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("container.inventory", new Object[0]), 8, this.field_147000_g - 96 + 2, 4210752);
    }
    
    protected void func_146976_a(final float dt, final int mouseX, final int mouseY) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiFraming.guiTextires);
        final int guiX = (this.field_146294_l - this.field_146999_f) / 2;
        final int guiY = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(guiX, guiY, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    static {
        guiTextires = new ResourceLocation("storagedrawers".toLowerCase(), "textures/gui/framing.png");
    }
}
