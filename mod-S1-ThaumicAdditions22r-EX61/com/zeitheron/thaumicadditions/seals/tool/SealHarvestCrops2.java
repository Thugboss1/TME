// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.seals.tool;

import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Random;
import thaumcraft.api.aura.AuraHelper;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraftforge.common.IPlantable;
import com.zeitheron.thaumicadditions.api.seals.SealManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.common.util.FakePlayerFactory;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.WorldServer;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.block.IGrowable;
import com.zeitheron.hammercore.utils.WorldLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import com.zeitheron.thaumicadditions.api.seals.SealInstance;

public class SealHarvestCrops2 extends SealInstance
{
    public SealHarvestCrops2(final TileSeal seal) {
        super(seal);
    }
    
    @Override
    public void tick() {
        if (!this.seal.atTickRate(10)) {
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
        int tries = 50;
        final int driest = 7;
        WorldLocation drps = null;
        while (tries-- > 0) {
            final WorldLocation l = new WorldLocation(loc.getWorld(), center0.func_177982_a(rand.nextInt(rad) - rand.nextInt(rad), rand.nextInt(3) - rand.nextInt(3), rand.nextInt(rad) - rand.nextInt(rad)));
            final IGrowable grow = (IGrowable)Cast.cast((Object)l.getBlock(), (Class)IGrowable.class);
            if (!l.getWorld().field_72995_K && grow != null && !grow.func_176473_a(l.getWorld(), l.getPos(), l.getState(), l.getWorld().field_72995_K)) {
                drps = l;
                final WorldServer server = (WorldServer)Cast.cast((Object)l.getWorld(), (Class)WorldServer.class);
                final GameProfile owner = new GameProfile((UUID)null, this.seal.placer.get());
                final FakePlayer player = FakePlayerFactory.get(server, owner);
                player.func_70012_b((double)this.seal.func_174877_v().func_177958_n(), -255.0, (double)this.seal.func_174877_v().func_177952_p(), 0.0f, 0.0f);
                final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                ItemStack seed = ItemStack.field_190927_a;
                SealManager.CROP_SEAL_DROP_GET.set(true);
                int attempts = 20;
            Label_0666:
                while (--attempts > 0) {
                    drops.clear();
                    l.getBlock().getDrops((NonNullList)drops, (IBlockAccess)l.getWorld(), l.getPos(), l.getState(), 0);
                    for (final ItemStack i : drops) {
                        if (i.func_77973_b() instanceof IPlantable) {
                            seed = i.func_77979_a(1);
                            break Label_0666;
                        }
                    }
                }
                SealManager.CROP_SEAL_DROP_GET.set(false);
                final IBlockState state = l.getState();
                final Block block = l.getBlock();
                server.func_175718_b(2001, l.getPos(), Block.func_176210_f(state));
                final boolean flag = l.getBlock().removedByPlayer(state, (World)server, l.getPos(), (EntityPlayer)player, false);
                if (flag) {
                    block.func_176206_d((World)server, l.getPos(), state);
                }
                player.func_184611_a(EnumHand.MAIN_HAND, seed);
                seed.func_179546_a((EntityPlayer)player, (World)server, l.getPos().func_177977_b(), EnumHand.MAIN_HAND, EnumFacing.UP, 0.5f, 1.0f, 0.5f);
                for (final ItemStack i : drops) {
                    if (!i.func_190926_b()) {
                        WorldUtil.spawnItemStack(l, i);
                    }
                }
                break;
            }
        }
        if (drps != null) {
            final WorldLocation l = drps;
            if (rand.nextInt(100) < 5) {
                AuraHelper.polluteAura(this.seal.func_145831_w(), this.seal.func_174877_v(), 0.1f, true);
            }
            for (int r = 8 + rand.nextInt(9), j = 0; j < r; ++j) {
                final Vec3d start = new Vec3d((Vec3i)l.getPos()).func_72441_c(rand.nextDouble(), 0.8, rand.nextDouble());
                start.func_72441_c(0.0, 0.7 + rand.nextFloat() * 0.5f, 0.0);
            }
        }
    }
}
