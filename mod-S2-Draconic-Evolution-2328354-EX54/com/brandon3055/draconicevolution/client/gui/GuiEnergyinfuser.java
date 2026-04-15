// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui;

import java.util.Random;
import java.util.List;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import cofh.redstoneflux.api.IEnergyContainerItem;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.inventory.Container;
import com.brandon3055.draconicevolution.inventory.ContainerEnergyInfuser;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyInfuser;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiEnergyinfuser extends GuiContainer
{
    public EntityPlayer player;
    public TileEnergyInfuser tile;
    private float rotation;
    
    public GuiEnergyinfuser(final EntityPlayer player, final TileEnergyInfuser tile) {
        super((Container)new ContainerEnergyInfuser(player, tile));
        this.rotation = 0.0f;
        this.tile = tile;
        this.field_146999_f = 176;
        this.field_147000_g = 140;
        this.player = player;
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.func_73732_a(this.field_146289_q, DEFeatures.energyInfuser.func_149732_F(), this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 5, 65535);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ResourceHelperDE.bindTexture("textures/gui/energy_infuser.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        if (this.tile.func_70301_a(0).func_190926_b()) {
            this.func_73729_b(this.field_147003_i + 63, this.field_147009_r + 34, 36, this.field_147000_g, 18, 18);
        }
        final float power = this.tile.energySync.value / (float)this.tile.energyStorage.getMaxEnergyStored() * -1.0f + 1.0f;
        this.func_73729_b(this.field_147003_i + 49, this.field_147009_r + 7 + (int)(power * 45.0f), this.field_146999_f, (int)(power * 45.0f), 8, 45 - (int)(power * 45.0f));
        if (this.tile.running.value && this.tile.func_70301_a(0) != null && this.tile.func_70301_a(0).func_77973_b() instanceof IEnergyContainerItem) {
            final IEnergyContainerItem item = (IEnergyContainerItem)this.tile.func_70301_a(0).func_77973_b();
            final float charge = item.getEnergyStored(this.tile.func_70301_a(0)) / (float)item.getMaxEnergyStored(this.tile.func_70301_a(0)) * -1.0f + 1.0f;
            this.func_73729_b(this.field_147003_i + 119, this.field_147009_r + 7 + (int)(charge * 45.0f), this.field_146999_f, (int)(charge * 45.0f), 8, 45 - (int)(charge * 45.0f));
        }
        this.drawAnimatedParts(partialTicks);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        this.drawEnergyBarHoverText(mouseX - this.field_147003_i, mouseY - this.field_147009_r);
    }
    
    private void drawEnergyBarHoverText(final int x, final int y) {
        if (GuiHelper.isInRect(48, 6, 9, 46, x, y)) {
            final ArrayList<String> internal = new ArrayList<String>();
            internal.add(I18n.func_74838_a("gui.de.internalStorage.txt"));
            internal.add("" + TextFormatting.DARK_BLUE + Utils.addCommas(this.tile.energySync.value) + "/" + Utils.addCommas(this.tile.energyStorage.getMaxEnergyStored()));
            this.drawHoveringText((List)internal, x, y, this.field_146289_q);
        }
        if (GuiHelper.isInRect(118, 6, 10, 46, x, y) && this.tile.running.value && this.tile.func_70301_a(0) != null && this.tile.func_70301_a(0).func_77973_b() instanceof IEnergyContainerItem) {
            final IEnergyContainerItem item = (IEnergyContainerItem)this.tile.func_70301_a(0).func_77973_b();
            final ArrayList<String> internal2 = new ArrayList<String>();
            internal2.add(I18n.func_74838_a("gui.de.itemStorage.txt"));
            internal2.add("" + TextFormatting.DARK_BLUE + Utils.addCommas(item.getEnergyStored(this.tile.func_70301_a(0))) + "/" + Utils.addCommas(item.getMaxEnergyStored(this.tile.func_70301_a(0))));
            this.drawHoveringText((List)internal2, x, y, this.field_146289_q);
        }
    }
    
    private void drawAnimatedParts(final float partial) {
        if (!this.tile.running.value) {
            this.func_73729_b(this.field_147003_i + 79, this.field_147009_r + 21, this.field_146999_f, 45, 18, 18);
        }
        if (this.tile.running.value) {
            this.rotation += 0.2f;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179109_b((float)(this.field_147003_i + 62), (float)(this.field_147009_r + 4), 0.0f);
        GlStateManager.func_179109_b(26.0f, 26.0f, 0.0f);
        GlStateManager.func_179114_b(this.rotation + partial * 0.2f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179109_b(-26.0f, -26.0f, 0.0f);
        this.func_73729_b(0, 0, this.field_146999_f, 63, 52, 52);
        if (this.tile.running.value && this.tile.charging.value) {
            final Random rand = this.tile.func_145831_w().field_73012_v;
            final int boltL = rand.nextInt(4);
            final int boltS = rand.nextInt(3);
            final int boltT = rand.nextInt(10);
            this.func_73729_b(0, 0, this.field_146999_f, 115, 52, 52);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.5f + rand.nextFloat() / 2.0f);
            this.func_73729_b(0, 0, this.field_146999_f, 167, 52, 52);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            if (boltT == 5) {
                GlStateManager.func_179109_b(26.0f, 26.0f, 0.0f);
                GlStateManager.func_179114_b((float)(boltL * 90), 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(-26.0f, -26.0f, 0.0f);
                if (boltS == 0) {
                    GlStateManager.func_179109_b((float)(-(this.field_147003_i + 62)), (float)(-(this.field_147009_r + 4)), 0.0f);
                    GlStateManager.func_179109_b((float)(this.field_147003_i + 68), (float)(this.field_147009_r + 23), 0.0f);
                    this.func_73729_b(0, 0, 0, this.field_147000_g, 27, 15);
                }
                if (boltS == 1) {
                    GlStateManager.func_179109_b((float)(-(this.field_147003_i + 62)), (float)(-(this.field_147009_r + 4)), 0.0f);
                    GlStateManager.func_179109_b((float)(this.field_147003_i + 68), (float)(this.field_147009_r + 26), 0.0f);
                    this.func_73729_b(0, 0, 0, 156, 25, 8);
                }
                if (boltS == 2) {
                    GlStateManager.func_179109_b((float)(-(this.field_147003_i + 62)), (float)(-(this.field_147009_r + 4)), 0.0f);
                    GlStateManager.func_179109_b((float)(this.field_147003_i + 68), (float)(this.field_147009_r + 27), 0.0f);
                    this.func_73729_b(0, 0, 0, 165, 23, 7);
                }
                if (boltS == 3) {
                    GlStateManager.func_179109_b((float)(-(this.field_147003_i + 62)), (float)(-(this.field_147009_r + 4)), 0.0f);
                    GlStateManager.func_179109_b((float)(this.field_147003_i + 68), (float)(this.field_147009_r + 26), 0.0f);
                    this.func_73729_b(0, 0, 0, 173, 26, 8);
                }
            }
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
}
