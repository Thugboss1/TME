// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.client.renderer;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import com.jaquadro.minecraft.storagedrawers.item.ItemCustomTrim;
import com.jaquadro.minecraft.storagedrawers.block.BlockTrimCustom;
import com.jaquadro.minecraft.storagedrawers.item.ItemCustomDrawers;
import com.jaquadro.minecraft.storagedrawers.block.BlockDrawersCustom;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import com.jaquadro.minecraft.storagedrawers.block.BlockFramingTable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityFramingTable;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class TileEntityFramingRenderer extends TileEntitySpecialRenderer<TileEntityFramingTable>
{
    public void render(final TileEntityFramingTable tile, final double x, final double y, final double z, final float partialTickTime, final int destroyStage, final float par7) {
        if (tile == null) {
            return;
        }
        final IBlockState state = this.func_178459_a().func_180495_p(tile.func_174877_v());
        if (!(state.func_177230_c() instanceof BlockFramingTable)) {
            return;
        }
        if (!(boolean)state.func_177229_b((IProperty)BlockFramingTable.RIGHT_SIDE)) {
            return;
        }
        final ItemStack target = tile.func_70301_a(0);
        if (!target.func_190926_b()) {
            final Block block = Block.func_149634_a(target.func_77973_b());
            final IBlockState blockState = block.func_176203_a(target.func_77960_j());
            if (block instanceof BlockDrawersCustom) {
                final ItemStack result = ItemCustomDrawers.makeItemStack(blockState, 1, tile.func_70301_a(1), tile.func_70301_a(2), tile.func_70301_a(3));
                this.renderSlot(tile, x, y, z, result, 1.0f, 0.5f, 0.25f, -0.5f);
            }
            else if (block instanceof BlockTrimCustom) {
                final ItemStack result = ItemCustomTrim.makeItemStack(block, 1, tile.func_70301_a(1), tile.func_70301_a(2));
                this.renderSlot(tile, x, y, z, result, 1.0f, 0.5f, 0.25f, -0.5f);
            }
        }
        this.renderSlot(tile, x, y, z, tile.func_70301_a(1), 0.575f, 1.15f, 0.15f, -0.275f);
        this.renderSlot(tile, x, y, z, tile.func_70301_a(2), 0.575f, -0.14999998f, 0.15f, -0.275f);
        this.renderSlot(tile, x, y, z, tile.func_70301_a(3), 0.575f, 1.15f, 0.15f, -0.725f);
    }
    
    private void renderSlot(final TileEntityFramingTable tileTable, final double x, final double y, final double z, final ItemStack item, final float scale, final float tx, final float ty, final float tz) {
        if (item == null) {
            return;
        }
        final Block itemBlock = Block.func_149634_a(item.func_77973_b());
        if (itemBlock == null) {
            return;
        }
        final IBlockState state = this.func_178459_a().func_180495_p(tileTable.func_174877_v());
        final EnumFacing dir = (EnumFacing)state.func_177229_b((IProperty)BlockFramingTable.FACING);
        final int side = dir.func_176745_a();
        GL11.glPushMatrix();
        GL11.glTranslated(x + 0.5, y + 1.0, z + 0.5);
        if (side == 3) {
            GL11.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
        }
        if (side == 4) {
            GL11.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
        }
        if (side == 5) {
            GL11.glRotatef(270.0f, 0.0f, 1.0f, 0.0f);
        }
        GL11.glTranslatef(0.0f, 0.0f, 0.5f);
        GL11.glTranslatef(tx, ty, tz);
        GL11.glScalef(scale, scale, scale);
        GL11.glDisable(3042);
        GL11.glEnable(2896);
        try {
            Minecraft.func_71410_x().func_175599_af().func_181564_a(item, ItemCameraTransforms.TransformType.FIXED);
        }
        catch (final Exception ex) {}
        GL11.glPopMatrix();
    }
}
