// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design;

import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import binnie.core.block.TileEntityMetadata;
import net.minecraft.item.ItemStack;
import binnie.design.blocks.BlockDesign;
import binnie.design.api.IDesign;
import binnie.design.api.IDesignMaterial;
import net.minecraft.util.EnumFacing;
import binnie.design.blocks.DesignBlock;
import binnie.design.api.IDesignSystem;

public final class DesignHelper
{
    private DesignHelper() {
    }
    
    public static DesignBlock getDesignBlock(final IDesignSystem system, final int meta) {
        final int plankID1 = meta & 0xFF;
        final int plankID2 = meta >> 8 & 0xFF;
        final int tile = meta >> 16 & 0x3FF;
        final int rotation = meta >> 26 & 0x3;
        final int axis = meta >> 28 & 0x7;
        final IDesignMaterial type1 = system.getMaterial(plankID1);
        final IDesignMaterial type2 = system.getMaterial(plankID2);
        final IDesign type3 = Design.getDesignManager().getDesign(tile);
        return new DesignBlock(system, type1, type2, type3, rotation, EnumFacing.field_82609_l[axis]);
    }
    
    public static int getBlockMetadata(final IDesignSystem system, final DesignBlock block) {
        final int plank1 = system.getMaterialIndex(block.getPrimaryMaterial());
        final int plank2 = system.getMaterialIndex(block.getSecondaryMaterial());
        final int design = Design.getDesignManager().getDesignIndex(block.getDesign());
        final int rotation = block.getRotation();
        final int facing = block.getFacing().ordinal();
        return getMetadata(plank1, plank2, design, rotation, facing);
    }
    
    public static int getItemMetadata(final IDesignSystem system, final DesignBlock block) {
        final int plank1 = system.getMaterialIndex(block.getPrimaryMaterial());
        final int plank2 = system.getMaterialIndex(block.getSecondaryMaterial());
        final int design = Design.getDesignManager().getDesignIndex(block.getDesign());
        return getMetadata(plank1, plank2, design, 0, EnumFacing.UP.ordinal());
    }
    
    public static ItemStack getItemStack(final BlockDesign block, final IDesignMaterial type1, final IDesignMaterial type2, final IDesign design) {
        final int designIndex = Design.getDesignManager().getDesignIndex(design);
        final int materialIndex1 = block.getDesignSystem().getMaterialIndex(type1);
        final int materialIndex2 = block.getDesignSystem().getMaterialIndex(type2);
        return getItemStack(block, materialIndex1, materialIndex2, designIndex);
    }
    
    public static ItemStack getItemStack(final BlockDesign block, final int type1, final int type2, final int design) {
        return TileEntityMetadata.getItemStack((Block)block, getMetadata(type1, type2, design, 0, EnumFacing.UP.ordinal()));
    }
    
    public static ItemStack getItemStack(final BlockDesign blockC, final DesignBlock block) {
        return getItemStack(blockC, block.getPrimaryMaterial(), block.getSecondaryMaterial(), block.getDesign());
    }
    
    public static int getMetadata(final int plank1, final int plank2, final int design, final int rotation, final int facing) {
        return plank1 + (plank2 << 8) + (design << 16) + (rotation << 26) + (facing << 28);
    }
    
    public static boolean isValidPanelPlacement(final IBlockAccess world, BlockPos pos, @Nullable final EnumFacing facing) {
        if (facing == null) {
            return false;
        }
        pos = pos.func_177972_a(facing);
        final IBlockState state = world.func_180495_p(pos);
        return state.isSideSolid(world, pos, facing.func_176734_d());
    }
}
