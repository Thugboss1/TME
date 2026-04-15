// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.client.gui;

import java.util.List;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.foxmcloud.draconicadditions.utils.DATextures;
import org.lwjgl.opengl.GL11;
import net.minecraft.inventory.Container;
import net.foxmcloud.draconicadditions.inventory.ContainerItemDrainer;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileItemDrainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GUIItemDrainer extends GuiContainer
{
    public EntityPlayer player;
    private TileItemDrainer tile;
    private int guiUpdateTick;
    
    public GUIItemDrainer(final EntityPlayer player, final TileItemDrainer tile) {
        super((Container)new ContainerItemDrainer(player, tile));
        this.field_146999_f = 176;
        this.field_147000_g = 162;
        this.tile = tile;
        this.player = player;
    }
    
    protected void func_146976_a(final float f, final int X, final int Y) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        ResourceHelperDE.bindTexture(DATextures.GUI_ITEM_DRAINER);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        this.func_73729_b(this.field_147003_i + 63, this.field_147009_r + 34, 0, this.field_147000_g, 18, 18);
        this.func_73729_b(this.field_147003_i + 97, this.field_147009_r + 34, 18, this.field_147000_g, 18, 18);
        if (this.tile.func_70301_a(0).func_190926_b()) {
            this.func_73729_b(this.field_147003_i + 63, this.field_147009_r + 34, 36, this.field_147000_g, 18, 18);
        }
        float power = 1.0f;
        if (this.tile.fakeCapacity.value > 0) {
            power = this.tile.energySync.value / (float)this.tile.fakeCapacity.value * -1.0f + 1.0f;
        }
        float fuel = 1.0f;
        if (this.tile.cooldownTimeRemaining.value > 0) {
            fuel = this.tile.cooldownTimeRemaining.value / (float)this.tile.cooldownTime.value * -1.0f + 1.0f;
        }
        this.func_73729_b(this.field_147003_i + 83, this.field_147009_r + 11 + (int)(power * 40.0f), this.field_146999_f, (int)(power * 40.0f), 12, 40 - (int)(power * 40.0f));
        this.func_73729_b(this.field_147003_i + 100, this.field_147009_r + 37 + (int)(fuel * 13.0f), this.field_146999_f, 40 + (int)(fuel * 13.0f), 18, 18 - (int)(fuel * 13.0f));
        final int x = X - this.field_147003_i;
        final int y = Y - this.field_147009_r;
        if (GuiHelper.isInRect(83, 10, 12, 40, x, y)) {
            final ArrayList<String> internal = new ArrayList<String>();
            internal.add(I18n.func_135052_a("info.de.energyBuffer.txt", new Object[0]));
            internal.add("" + TextFormatting.BLUE + this.tile.energySync.value + "/" + this.tile.fakeCapacity.value);
            this.drawHoveringText((List)internal, x + this.field_147003_i, y + this.field_147009_r, this.field_146289_q);
        }
        if (GuiHelper.isInRect(100, 36, 18, 18, x, y)) {
            final ArrayList<String> internal = new ArrayList<String>();
            internal.add(I18n.func_135052_a("info.da.cooldown.txt", new Object[0]));
            internal.add("" + TextFormatting.BLUE + this.tile.cooldownTimeRemaining.value / 20 + "/" + this.tile.cooldownTime.value / 20);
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
