// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.gui;

import thaumcraft.api.aspects.Aspect;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import com.zeitheron.hammercore.client.render.world.VirtualWorldRenderer;
import org.lwjgl.util.Rectangle;
import org.lwjgl.opengl.GL11;
import net.minecraft.tileentity.TileEntity;
import com.zeitheron.thaumicadditions.tiles.TileCrystalBlock;
import net.minecraft.util.EnumFacing;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import net.minecraft.util.math.BlockPos;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.client.render.world.VirtualWorld;
import com.zeitheron.thaumicadditions.tiles.TileGrowthChamber;
import com.zeitheron.thaumicadditions.inventory.container.ContainerGrowthChamber;
import com.zeitheron.hammercore.client.gui.GuiWTFMojang;

public class GuiGrowthChamber extends GuiWTFMojang<ContainerGrowthChamber>
{
    public TileGrowthChamber tile;
    VirtualWorld world;
    public float prevAmount;
    
    public GuiGrowthChamber(final EntityPlayer player, final TileGrowthChamber tile) {
        super((Container)new ContainerGrowthChamber(player, tile));
        this.world = new VirtualWorld();
        this.tile = tile;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.world.setBlockState(BlockPos.field_177992_a, BlocksTAR.CRYSTAL_BLOCK.func_176203_a(EnumFacing.DOWN.ordinal()));
        final TileCrystalBlock tcb = new TileCrystalBlock();
        this.world.setTileEntity(BlockPos.field_177992_a, (TileEntity)tcb);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        if (this.tile.slotAspect != null) {
            final float rotY = System.currentTimeMillis() % 7200L / 20.0f;
            GL11.glPushMatrix();
            GL11.glTranslated(81.0, 27.0, 250.0);
            VirtualWorldRenderer.renderVirtualWorld(this.world, this.field_146297_k, new Rectangle(0, 0, 56, 56), 135.0f, rotY, 2000.0f);
            GL11.glPopMatrix();
        }
    }
    
    public void func_73876_c() {
        this.prevAmount = this.tile.toDrainAura;
        ((TileCrystalBlock)this.world.func_175625_s(BlockPos.field_177992_a)).setAspect(this.tile.slotAspect);
        super.func_73876_c();
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        UtilsFX.bindTexture("thaumadditions", "textures/gui/growth_chamber.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        this.func_73729_b(this.field_147003_i + 45, this.field_147009_r + 7, 191, 0, 12, 62);
        final Aspect a = this.tile.slotAspect;
        if (a != null) {
            ColorHelper.gl(0xFF000000 | this.tile.slotAspect.getColor());
            final float fill = (20.0f - (this.prevAmount + (this.tile.toDrainAura - this.prevAmount) * partialTicks)) / 20.0f;
            RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 47), (double)(this.field_147009_r + 13 + 50 - fill * 50.0f), 176.0, 0.0, 8.0, (double)(fill * 50.0f));
            RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 47), (double)(this.field_147009_r + 13 + 50 - fill * 50.0f), 248.0, (double)((this.tile.ticksExisted + partialTicks) % 256.0f), 8.0, (double)(fill * 50.0f));
            ColorHelper.gl(-1);
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_146276_q_();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }
}
