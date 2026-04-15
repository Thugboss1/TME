// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import java.util.function.Predicate;
import java.util.HashSet;

public class RotationUtil
{
    public static HashSet<Predicate<IBlockState>> permittedRotation;
    public static HashSet<Predicate<TileEntity>> permittedTileRotation;
    
    public static boolean rotateBlock(final World world, final BlockPos pos, final EnumFacing axis) {
        final IBlockState state = world.func_180495_p(pos);
        for (final Predicate<IBlockState> pred : RotationUtil.permittedRotation) {
            if (!pred.test(state)) {
                return false;
            }
        }
        if (state.func_177230_c().hasTileEntity(state)) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null) {
                for (final Predicate<TileEntity> pred2 : RotationUtil.permittedTileRotation) {
                    if (!pred2.test(tile)) {
                        return false;
                    }
                }
            }
        }
        return state.func_177230_c().rotateBlock(world, pos, axis);
    }
    
    public static boolean rotateEntity(final Entity entity, final EntityPlayer player) {
        if (entity instanceof EntityArmorStand) {}
        return false;
    }
    
    static {
        RotationUtil.permittedRotation = new HashSet<Predicate<IBlockState>>();
        RotationUtil.permittedTileRotation = new HashSet<Predicate<TileEntity>>();
        RotationUtil.permittedRotation.add(state -> (state.func_177230_c() != Blocks.field_150331_J && state.func_177230_c() != Blocks.field_150320_F) || !(boolean)state.func_177229_b((IProperty)BlockPistonBase.field_176320_b));
        RotationUtil.permittedRotation.add(state -> state.func_177230_c() != Blocks.field_150324_C);
        RotationUtil.permittedRotation.add(state -> state.func_177230_c() != Blocks.field_150378_br && state.func_177230_c() != Blocks.field_150465_bP);
        RotationUtil.permittedTileRotation.add(tile -> {
            if (tile instanceof TileEntityChest) {
                final TileEntityChest chest = (TileEntityChest)tile;
                return chest.field_145991_k != null || chest.field_145990_j != null || chest.field_145992_i != null || chest.field_145988_l != null;
            }
            else {
                return true;
            }
        });
    }
}
