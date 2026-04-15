// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.client.gui;

import java.util.List;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileChaoticArmorGenerator;
import net.minecraft.util.EnumFacing;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.foxmcloud.draconicadditions.utils.DATextures;
import org.lwjgl.opengl.GL11;
import net.minecraft.inventory.Container;
import net.foxmcloud.draconicadditions.inventory.ContainerArmorGenerator;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileArmorGenerator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GUIArmorGenerator extends GuiContainer
{
    public EntityPlayer player;
    private TileArmorGenerator tile;
    private int guiUpdateTick;
    
    public GUIArmorGenerator(final EntityPlayer player, final TileArmorGenerator tile) {
        super((Container)new ContainerArmorGenerator(player, tile));
        this.field_146999_f = 176;
        this.field_147000_g = 162;
        this.tile = tile;
        this.player = player;
    }
    
    protected void func_146976_a(final float f, final int X, final int Y) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        ResourceHelperDE.bindTexture(DATextures.GUI_ARMOR_GENERATOR);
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
        if (this.tile instanceof TileChaoticArmorGenerator) {
            this.field_146289_q.func_175063_a("Chaos: " + this.tile.chaos.value + " B", (float)(this.field_147003_i + 60), (float)(this.field_147009_r - 8), 65535);
        }
        final int x = X - this.field_147003_i;
        final int y = Y - this.field_147009_r;
        if (GuiHelper.isInRect(83, 10, 12, 40, x, y)) {
            final ArrayList<String> internal = new ArrayList<String>();
            internal.add(I18n.func_135052_a("info.de.energyBuffer.txt", new Object[0]));
            internal.add("" + TextFormatting.BLUE + this.tile.energySync.value + "/" + this.tile.getMaxEnergyStored(EnumFacing.UP));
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
