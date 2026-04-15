// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.world;

import javax.annotation.Nullable;
import java.util.function.BiConsumer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;

public class WorldUtils
{
    public static final EnumFacing[] FACES_AND_NULL;
    
    public static void dropItem(final World world, final Vec3d pos, final ItemStack stack) {
        if (!world.field_72995_K && !stack.func_190926_b()) {
            final EntityItem ent = new EntityItem(world, pos.field_72450_a, pos.field_72448_b, pos.field_72449_c, stack);
            ent.field_70159_w = world.field_73012_v.nextGaussian() * 0.05;
            ent.field_70181_x = world.field_73012_v.nextGaussian() * 0.05 + 0.2;
            ent.field_70179_y = world.field_73012_v.nextGaussian() * 0.05;
            ent.func_174869_p();
            world.func_72838_d((Entity)ent);
        }
    }
    
    public static void dropItem(final World world, final BlockPos pos, final ItemStack stack) {
        if (!world.field_72995_K && !stack.func_190926_b()) {
            final EntityItem ent = new EntityItem(world, pos.func_177958_n() + world.field_73012_v.nextFloat() * 0.5f + 0.25, pos.func_177956_o() + world.field_73012_v.nextFloat() * 0.5f + 0.25, pos.func_177952_p() + world.field_73012_v.nextFloat() * 0.5f + 0.25, stack);
            ent.field_70159_w = world.field_73012_v.nextGaussian() * 0.05;
            ent.field_70181_x = world.field_73012_v.nextGaussian() * 0.05 + 0.2;
            ent.field_70179_y = world.field_73012_v.nextGaussian() * 0.05;
            ent.func_174869_p();
            world.func_72838_d((Entity)ent);
        }
    }
    
    public static void dropItem(final WorldBlockPos pos, final ItemStack stack) {
        dropItem(pos.getWorld(), pos.getPos(), stack);
    }
    
    public static void iterateAdjacentTiles(final TileEntity tile, final BiConsumer<TileEntity, EnumFacing> func) {
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            final TileEntity adj = getAdjacentTile(tile, dir);
            if (adj != null) {
                func.accept(adj, dir);
            }
        }
    }
    
    @Nullable
    public static TileEntity getAdjacentTile(final TileEntity base, final EnumFacing dir) {
        return base.func_145831_w().func_175625_s(base.func_174877_v().func_177971_a(dir.func_176730_m()));
    }
    
    public static Vec3d getBlockCenter(final BlockPos pos) {
        return new Vec3d(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5);
    }
    
    public static boolean pointLiesInBlock(final Vec3d point, final BlockPos block) {
        return point.field_72450_a >= block.func_177958_n() && point.field_72450_a <= block.func_177958_n() + 1 && point.field_72448_b >= block.func_177956_o() && point.field_72448_b <= block.func_177956_o() + 1 && point.field_72449_c >= block.func_177952_p() && point.field_72449_c <= block.func_177952_p() + 1;
    }
    
    static {
        FACES_AND_NULL = new EnumFacing[] { null, EnumFacing.DOWN, EnumFacing.UP, EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST };
    }
}
