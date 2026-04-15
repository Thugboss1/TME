// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.seals.life;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Random;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import com.zeitheron.thaumicadditions.api.seals.ISealFertilizable;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.block.IGrowable;
import com.zeitheron.hammercore.utils.WorldLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import com.zeitheron.thaumicadditions.api.seals.SealInstance;

public class SealFertilizeCrops extends SealInstance
{
    public SealFertilizeCrops(final TileSeal seal) {
        super(seal);
    }
    
    @Override
    public void tick() {
        if (!this.seal.atTickRate(50)) {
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
        final AxisAlignedBB thus = loc.getState().func_185900_c((IBlockAccess)loc.getWorld(), loc.getPos());
        Vec3d pos = new Vec3d(thus.field_72340_a + (thus.field_72336_d - thus.field_72340_a) * 0.5, thus.field_72338_b + (thus.field_72337_e - thus.field_72338_b) * 0.5, thus.field_72339_c + (thus.field_72334_f - thus.field_72339_c) * 0.5).func_178787_e(new Vec3d((Vec3i)loc.getPos()));
        pos = pos.func_72441_c(from.func_82601_c() * 0.05, from.func_96559_d() * 0.05, from.func_82599_e() * 0.05);
        final Vec3d end = pos.func_72441_c((double)(to.func_82601_c() * mult + modX), (double)(to.func_96559_d() * mult + modY), (double)(to.func_82599_e() * mult + modZ));
        BlockPos center0 = loc.getPos().func_177967_a(to, 4);
        if (to.func_176740_k() == EnumFacing.Axis.Y) {
            center0 = loc.getPos().func_177967_a(to, (to == EnumFacing.UP) ? 2 : 4);
        }
        final int rad = 5;
        int tries = 20;
        WorldLocation drps = null;
        while (tries-- > 0) {
            final WorldLocation l = new WorldLocation(loc.getWorld(), center0.func_177982_a(rand.nextInt(rad) - rand.nextInt(rad), -1 - rand.nextInt(2), rand.nextInt(rad) - rand.nextInt(rad)));
            final IGrowable grow = (IGrowable)Cast.cast((Object)l.getBlock(), (Class)IGrowable.class);
            final ISealFertilizable fertilizable = (ISealFertilizable)Cast.cast((Object)l.getBlock(), (Class)ISealFertilizable.class);
            if (!l.getWorld().field_72995_K && fertilizable != null && fertilizable.fertilize(l.getWorld(), l.getPos())) {
                drps = l;
                break;
            }
            if (l.getWorld().field_72995_K || grow == null) {
                continue;
            }
            final ItemStack meal = new ItemStack(Items.field_151100_aR, 1, 15);
            if (grow.func_180670_a(l.getWorld(), rand, l.getPos(), l.getState()) && ItemDye.func_179234_a(meal, l.getWorld(), l.getPos())) {
                drps = l;
            }
            if (!meal.func_190926_b()) {
                l.getBlock().func_180650_b(l.getWorld(), l.getPos(), l.getState(), rand);
                break;
            }
            break;
        }
        if (drps != null) {
            final WorldLocation l = drps;
            if (rand.nextInt(100) < 5) {
                AuraHelper.polluteAura(this.seal.func_145831_w(), this.seal.func_174877_v(), 0.1f, true);
            }
            for (int r = 8 + rand.nextInt(9), i = 0; i < r; ++i) {
                final Vec3d start = new Vec3d((Vec3i)l.getPos()).func_72441_c(rand.nextDouble(), 0.8, rand.nextDouble());
                start.func_72441_c(0.0, 0.7 + rand.nextFloat() * 0.5f, 0.0);
            }
        }
    }
}
