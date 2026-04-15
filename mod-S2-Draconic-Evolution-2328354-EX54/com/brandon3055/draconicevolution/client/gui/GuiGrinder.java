// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui;

import java.util.List;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.resources.I18n;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.util.EnumFacing;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.Container;
import com.brandon3055.draconicevolution.inventory.ContainerGrinder;
import net.minecraft.entity.player.InventoryPlayer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileGrinder;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiGrinder extends GuiContainer
{
    public EntityPlayer player;
    private TileGrinder tile;
    
    public GuiGrinder(final InventoryPlayer invPlayer, final TileGrinder tile) {
        super((Container)new ContainerGrinder(invPlayer, tile));
        this.field_146999_f = 176;
        this.field_147000_g = 162;
        this.tile = tile;
        this.player = invPlayer.field_70458_d;
    }
    
    protected void func_146976_a(final float f, final int X, final int Y) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ResourceHelperDE.bindTexture("textures/gui/grinder.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        final float power = this.tile.energySync.value / (float)this.tile.getMaxEnergyStored(EnumFacing.DOWN) * -1.0f + 1.0f;
        this.func_73729_b(this.field_147003_i + 68, this.field_147009_r + 12 + (int)(power * 40.0f), this.field_146999_f, (int)(power * 40.0f), 12, 40 - (int)(power * 40.0f));
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a(DEFeatures.grinder.func_149739_a() + ".name", new Object[0]), this.field_147003_i + this.field_146999_f / 2 + 2, this.field_147009_r, 65535);
        final int x = X - this.field_147003_i;
        final int y = Y - this.field_147009_r;
        if (GuiHelper.isInRect(68, 10, 12, 40, x, y)) {
            final ArrayList<String> internal = new ArrayList<String>();
            internal.add(I18n.func_135052_a("info.de.energyBuffer.txt", new Object[0]));
            internal.add("" + TextFormatting.DARK_BLUE + this.tile.energySync.value + "/" + this.tile.getMaxEnergyStored(EnumFacing.UP));
            this.drawHoveringText((List)internal, x + this.field_147003_i, y + this.field_147009_r, this.field_146289_q);
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
}
