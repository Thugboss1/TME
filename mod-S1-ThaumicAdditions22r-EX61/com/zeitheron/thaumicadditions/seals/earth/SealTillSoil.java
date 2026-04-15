// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.seals.earth;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Random;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.init.Blocks;
import com.zeitheron.hammercore.utils.WorldLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import com.zeitheron.thaumicadditions.api.seals.SealInstance;

public class SealTillSoil extends SealInstance
{
    public SealTillSoil(final TileSeal seal) {
        super(seal);
    }
    
    @Override
    public void tick() {
        if (this.seal.atTickRate(10)) {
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
            int tries = 40;
            final int driest = 7;
            final WorldLocation drps = null;
            while (tries-- > 0) {
                final WorldLocation l = new WorldLocation(loc.getWorld(), center0.func_177982_a(rand.nextInt(rad) - rand.nextInt(rad), rand.nextInt(3) - rand.nextInt(3), rand.nextInt(rad) - rand.nextInt(rad)));
                final WorldLocation up = l.offset(EnumFacing.UP);
                if (l.getBlock() == Blocks.field_150346_d || (l.getBlock() == Blocks.field_150349_c && up.getBlock().isAir(up.getState(), (IBlockAccess)up.getWorld(), up.getPos()))) {
                    if (rand.nextInt(100) < 5) {
                        AuraHelper.polluteAura(this.seal.func_145831_w(), this.seal.func_174877_v(), 0.1f, true);
                    }
                    l.setState(Blocks.field_150458_ak.func_176223_P());
                    for (int r = 8 + rand.nextInt(9), i = 0; i < r; ++i) {
                        final Vec3d start = new Vec3d((Vec3i)l.getPos()).func_72441_c(rand.nextDouble(), 0.8, rand.nextDouble());
                        start.func_72441_c(0.0, 0.7 + rand.nextFloat() * 0.5f, 0.0);
                    }
                    break;
                }
            }
        }
    }
}
