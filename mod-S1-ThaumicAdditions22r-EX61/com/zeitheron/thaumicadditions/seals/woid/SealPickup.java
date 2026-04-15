// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.seals.woid;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.utils.ItemStackUtil;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import com.zeitheron.hammercore.utils.WorldLocation;
import com.zeitheron.thaumicadditions.utils.ThaumicMath;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import com.zeitheron.thaumicadditions.api.seals.SealInstance;

public class SealPickup extends SealInstance
{
    public SealPickup(final TileSeal seal) {
        super(seal);
    }
    
    @Override
    public void tick() {
        if (!this.seal.atTickRate(3)) {
            return;
        }
        final WorldLocation loc = this.seal.getLocation();
        final Random rand = loc.getWorld().field_73012_v;
        if (loc.getRedstone() > 0) {
            return;
        }
        final EnumFacing to = this.seal.orientation;
        final EnumFacing from = to.func_176734_d();
        final float mult = 0.7f;
        final float modX = (rand.nextFloat() - rand.nextFloat()) * 0.5f;
        final float modY = (rand.nextFloat() - rand.nextFloat()) * 0.5f;
        final float modZ = (rand.nextFloat() - rand.nextFloat()) * 0.5f;
        final Vec3d pos = new Vec3d((Vec3i)loc.getPos()).func_72441_c(0.5, 0.5, 0.5);
        BlockPos center0 = loc.getPos().func_177967_a(to, 4);
        if (to.func_176740_k() == EnumFacing.Axis.Y) {
            center0 = loc.getPos().func_177967_a(to, (to == EnumFacing.UP) ? 2 : 4);
        }
        final AxisAlignedBB suck = new AxisAlignedBB(center0).func_72314_b(5.0, 3.0, 5.0);
        final List<EntityItem> drops = loc.getWorld().func_72872_a((Class)EntityItem.class, suck);
        for (final EntityItem ei : drops) {
            final double moveX = ThaumicMath.cap((pos.field_72450_a - ei.field_70165_t) / 30.0, 0.025);
            final double moveY = ThaumicMath.cap((pos.field_72448_b - ei.field_70163_u) / 30.0, 0.025);
            final double moveZ = ThaumicMath.cap((pos.field_72449_c - ei.field_70161_v) / 30.0, 0.025);
            ei.func_189654_d(true);
            ei.field_70159_w = moveX;
            ei.field_70181_x = moveY;
            ei.field_70179_y = moveZ;
        }
    }
    
    @Override
    public void onEntityCollisionWithSeal(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        if (entityIn instanceof EntityItem && this.seal.getLocation().getRedstone() <= 0) {
            final BlockPos rock = this.seal.func_174877_v().func_177972_a(this.seal.orientation.func_176734_d());
            for (final EnumFacing face : EnumFacing.field_82609_l) {
                ItemStack it = ((EntityItem)entityIn).func_92059_d();
                if (it.func_190926_b()) {
                    entityIn.func_70106_y();
                    return;
                }
                final TileEntity tile = worldIn.func_175625_s(rock.func_177972_a(face));
                ((EntityItem)entityIn).func_92058_a(it = ItemStackUtil.inject(it, tile, face.func_176734_d()));
                if (it.func_190926_b()) {
                    entityIn.func_70106_y();
                    return;
                }
            }
        }
    }
}
