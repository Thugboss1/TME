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
import org.lwjgl.opengl.GL11;
import net.minecraft.inventory.Container;
import com.brandon3055.draconicevolution.inventory.ContainerGenerator;
import com.brandon3055.draconicevolution.blocks.tileentity.TileGenerator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiGenerator extends GuiContainer
{
    public EntityPlayer player;
    private TileGenerator tile;
    private int guiUpdateTick;
    
    public GuiGenerator(final EntityPlayer player, final TileGenerator tile) {
        super((Container)new ContainerGenerator(player, tile));
        this.field_146999_f = 176;
        this.field_147000_g = 162;
        this.tile = tile;
        this.player = player;
    }
    
    protected void func_146976_a(final float f, final int X, final int Y) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        ResourceHelperDE.bindTexture("textures/gui/generator.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        this.func_73729_b(this.field_147003_i + 63, this.field_147009_r + 34, 0, this.field_147000_g, 18, 18);
        this.func_73729_b(this.field_147003_i + 97, this.field_147009_r + 34, 18, this.field_147000_g, 18, 18);
        if (this.tile.func_70301_a(0).func_190926_b()) {
            this.func_73729_b(this.field_147003_i + 63, this.field_147009_r + 34, 36, this.field_147000_g, 18, 18);
        }
        final float power = this.tile.energySync.value / (float)this.tile.getMaxEnergyStored(EnumFacing.DOWN) * -1.0f + 1.0f;
        final float fuel = this.tile.burnTimeRemaining.value / (float)this.tile.burnTime.value * -1.0f + 1.0f;
        this.func_73729_b(this.field_147003_i + 83, this.field_147009_r + 11 + (int)(power * 40.0f), this.field_146999_f, (int)(power * 40.0f), 12, 40 - (int)(power * 40.0f));
        this.func_73729_b(this.field_147003_i + 100, this.field_147009_r + 37 + (int)(fuel * 13.0f), this.field_146999_f, 40 + (int)(fuel * 13.0f), 18, 18 - (int)(fuel * 13.0f));
        this.field_146289_q.func_175063_a(I18n.func_135052_a(DEFeatures.generator.func_149739_a() + ".name", new Object[0]), (float)(this.field_147003_i + 64), (float)this.field_147009_r, 65535);
        final int x = X - this.field_147003_i;
        final int y = Y - this.field_147009_r;
        if (GuiHelper.isInRect(83, 10, 12, 40, x, y)) {
            final ArrayList<String> internal = new ArrayList<String>();
            internal.add(I18n.func_135052_a("info.de.energyBuffer.txt", new Object[0]));
            internal.add("" + TextFormatting.DARK_BLUE + this.tile.energySync.value + "/" + this.tile.getMaxEnergyStored(EnumFacing.UP));
            this.drawHoveringText((List)internal, x + this.field_147003_i, y + this.field_147009_r, this.field_146289_q);
        }
    }
    
    public void func_73876_c() {
        ++this.guiUpdateTick;
        if (this.guiUpdateTick >= 10) {
            this.func_73866_w_();
            this.guiUpdateTick = 0;
        }
        super.func_73876_c();
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
}
