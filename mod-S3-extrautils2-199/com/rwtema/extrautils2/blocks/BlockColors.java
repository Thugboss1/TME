// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import java.util.Random;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.MathHelper;
import com.rwtema.extrautils2.backend.model.Box;
import net.minecraft.util.BlockRenderLayer;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.backend.model.BoxModel;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.textures.SpriteColorMask;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlock;

public class BlockColors extends XUBlock
{
    final String tex;
    String spriteBase;
    String spriteMask;
    
    public BlockColors(final Material rock, final String tex) {
        super(rock);
        this.tex = tex;
    }
    
    @Override
    public void registerTextures() {
        this.spriteBase = SpriteColorMask.registerSupplier(this.tex, "base", false);
        this.spriteMask = SpriteColorMask.registerSupplier(this.tex, "mask", true);
    }
    
    @Nonnull
    @Override
    public BoxModel getWorldModel(final IBlockAccess world, final BlockPos pos, @Nullable final IBlockState state) {
        return BoxModel.newStandardBlock();
    }
    
    @Override
    public boolean canRenderInLayer(final IBlockState state, @Nonnull final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.TRANSLUCENT || layer == BlockRenderLayer.SOLID;
    }
    
    @Override
    public BoxModel getRenderModel(final IBlockAccess world, final BlockPos pos, @Nullable final IBlockState state) {
        final BoxModel model = new BoxModel();
        model.renderAsNormalBlock = true;
        final float eps2 = 0.0f;
        final Box mask = new Box(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        mask.texture = this.spriteMask;
        mask.setLayer(BlockRenderLayer.TRANSLUCENT);
        final long positionRandom = MathHelper.func_180186_a((Vec3i)pos);
        final Random random = new Random(positionRandom);
        mask.tint = ColorHelper.color(random.nextInt(256), random.nextInt(256), random.nextInt(256), 255);
        model.add(mask);
        final float eps3 = 0.0f;
        final Box under = new Box(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        for (final EnumFacing side : EnumFacing.values()) {
            if (world.func_180495_p(pos.func_177972_a(side)).doesSideBlockRendering(world, pos.func_177972_a(side), side.func_176734_d())) {
                under.invisible[side.ordinal()] = true;
                mask.invisible[side.ordinal()] = true;
                switch (side) {
                    case DOWN: {
                        under.minY = 0.0f;
                        break;
                    }
                    case UP: {
                        under.maxY = 1.0f;
                        break;
                    }
                    case NORTH: {
                        under.minZ = 0.0f;
                        break;
                    }
                    case SOUTH: {
                        under.maxZ = 1.0f;
                        break;
                    }
                    case WEST: {
                        under.minX = 0.0f;
                        break;
                    }
                    case EAST: {
                        under.maxX = 1.0f;
                        break;
                    }
                }
            }
        }
        under.texture = this.spriteBase;
        model.add(under);
        return model;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addItemColors(final ItemColors itemColors, final net.minecraft.client.renderer.color.BlockColors blockColors) {
        blockColors.func_186722_a((state, worldIn, pos, tintIndex) -> tintIndex, new Block[] { this });
    }
    
    @Nonnull
    @Override
    public BoxModel getInventoryModel(@Nullable final ItemStack item) {
        return BoxModel.newStandardBlock(this.spriteBase);
    }
}
