// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import thaumcraft.api.aspects.AspectList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import com.zeitheron.thaumicadditions.api.RecipesFluxConcentrator;
import thaumcraft.api.damagesource.DamageSourceThaumcraft;
import net.minecraft.potion.PotionEffect;
import thaumcraft.api.potions.PotionVisExhaust;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import java.util.Objects;
import com.zeitheron.thaumicadditions.utils.BlockSideHelper;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.util.math.Vec3i;
import thaumcraft.client.fx.FXDispatcher;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.ThaumcraftApiHelper;
import com.zeitheron.hammercore.utils.WorldUtil;
import java.util.HashMap;
import java.util.ArrayList;
import com.zeitheron.hammercore.utils.FrictionRotator;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.api.aspects.IAspectContainer;
import com.zeitheron.hammercore.tile.TileSyncableTickable;

public class TileFluxConcentrator extends TileSyncableTickable implements IAspectContainer, IEssentiaTransport
{
    public static final int CAPACITY = 10;
    public int vitium;
    public int fuel;
    public int cooldown;
    List<BlockPos> fluxed;
    EnumFacing facing;
    Map<BlockPos, IBlockState> cache;
    public final FrictionRotator valve;
    
    public TileFluxConcentrator() {
        this.fluxed = new ArrayList<BlockPos>();
        this.cache = new HashMap<BlockPos, IBlockState>();
        this.valve = new FrictionRotator();
        this.valve.friction = 0.1f;
    }
    
    public void tick() {
        this.valve.update();
        if (this.fuel <= 10 && this.vitium > 0) {
            --this.vitium;
            this.fuel += 10;
            this.sendChangesToNearby();
        }
        if (this.cooldown > 0) {
            --this.cooldown;
        }
        this.facing = WorldUtil.getFacing(this.field_145850_b.func_180495_p(this.field_174879_c));
        if (!this.field_145850_b.field_72995_K) {
            final EnumFacing rf = this.facing.func_176734_d();
            final IEssentiaTransport l = (IEssentiaTransport)ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, rf.func_176734_d());
            if (l != null && l.canOutputTo(rf)) {
                final Aspect lasp = l.getEssentiaType(rf);
                if (lasp == Aspect.FLUX) {
                    final int amt = 10 - this.vitium;
                    final int taken;
                    if (amt > 0 && (taken = l.takeEssentia(lasp, amt, rf)) > 0) {
                        this.vitium += taken;
                        this.sendChangesToNearby();
                    }
                }
            }
        }
        if (this.field_145850_b.field_72995_K && this.fuel > 0 && !this.fluxed.isEmpty()) {
            this.valve.speedup(0.25f);
            for (int i = 0; i < Math.min(this.fluxed.size() / 2, 5); ++i) {
                final BlockPos sel = this.fluxed.get(this.getRNG().nextInt(this.fluxed.size()));
                FXDispatcher.INSTANCE.drawTaintParticles(sel.func_177958_n() + this.getRNG().nextFloat(), sel.func_177956_o() + this.getRNG().nextFloat(), sel.func_177952_p() + this.getRNG().nextFloat(), (this.getRNG().nextFloat() - this.getRNG().nextFloat()) / 10.0f, (this.getRNG().nextFloat() - this.getRNG().nextFloat()) / 10.0f, (this.getRNG().nextFloat() - this.getRNG().nextFloat()) / 10.0f, 0.75f);
            }
        }
        if (this.getLocation().getRedstone() > 0) {
            if (!this.field_145850_b.field_72995_K && !this.fluxed.isEmpty() && this.atTickRate(5)) {
                BlockPos furthest = this.fluxed.get(0);
                for (final BlockPos pos : this.fluxed) {
                    if (pos.func_177951_i((Vec3i)this.func_174877_v()) > furthest.func_177951_i((Vec3i)this.func_174877_v())) {
                        furthest = pos;
                    }
                }
                this.fluxed.remove(furthest);
                this.sendChangesToNearby();
            }
            return;
        }
        if (!this.field_145850_b.field_72995_K && !this.fluxed.isEmpty() && this.atTickRate(600) && this.getRNG().nextBoolean()) {
            final BlockPos sel2 = this.fluxed.get(this.getRNG().nextInt(this.fluxed.size()));
            AuraHelper.polluteAura(this.field_145850_b, sel2, 0.5f + this.getRNG().nextFloat() * 0.5f, true);
        }
        if (this.atTickRate(20) && this.fuel > 0 && !this.field_145850_b.field_72995_K) {
            if (this.fluxed.isEmpty()) {
                this.fluxed.add(this.field_174879_c.func_177972_a(this.facing.func_176734_d()));
                this.cache.put(this.fluxed.get(0), this.field_145850_b.func_180495_p((BlockPos)this.fluxed.get(0)));
            }
            final int fs = this.fluxed.size();
            int mx = Integer.MAX_VALUE;
            int my = Integer.MAX_VALUE;
            int mz = Integer.MAX_VALUE;
            int xx = Integer.MIN_VALUE;
            int xy = Integer.MIN_VALUE;
            int xz = Integer.MIN_VALUE;
            boolean changed = false;
            for (int j = 0; j < fs; ++j) {
                final BlockPos pos2 = this.fluxed.get(j);
                mx = Math.min(pos2.func_177958_n(), mx);
                my = Math.min(pos2.func_177956_o(), my);
                mz = Math.min(pos2.func_177952_p(), mz);
                xx = Math.max(pos2.func_177958_n(), xx);
                xy = Math.max(pos2.func_177956_o(), xy);
                xz = Math.max(pos2.func_177952_p(), xz);
                for (int k = pos2.func_177956_o(); k < this.field_145850_b.func_72800_K(); ++k) {
                    final BlockPos ap = pos2.func_177981_b(k - pos2.func_177956_o());
                    if (!BlockSideHelper.isPassable(this.field_145850_b, ap, EnumFacing.UP)) {
                        break;
                    }
                    if (k == this.field_145850_b.func_72800_K() - 1) {
                        this.fluxed.clear();
                        return;
                    }
                }
                if (pos2.func_177951_i((Vec3i)this.func_174877_v()) < 256.0) {
                    final IBlockState cached = this.cache.get(pos2);
                    final IBlockState state = this.field_145850_b.func_180495_p(pos2);
                    if (!Objects.equals(cached, state)) {
                        changed = true;
                    }
                    for (final EnumFacing face : EnumFacing.field_82609_l) {
                        final BlockPos targ;
                        if (BlockSideHelper.isPassable(this.field_145850_b, pos2, face) && !this.fluxed.contains(targ = pos2.func_177972_a(face))) {
                            final IBlockState rs = this.field_145850_b.func_180495_p(targ);
                            if (BlockSideHelper.isPassable(this.field_145850_b, targ, face.func_176734_d())) {
                                this.fluxed.add(targ);
                                this.cache.put(targ, rs);
                                --this.fuel;
                                this.sendChangesToNearby();
                            }
                        }
                    }
                }
            }
            if (changed) {
                this.redefine();
            }
            for (final EntityLivingBase elb : this.field_145850_b.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB((double)mx, (double)my, (double)mz, (double)(xx + 1), (double)(xy + 1), (double)(xz + 1)))) {
                if (this.fluxed.contains(elb.func_180425_c())) {
                    elb.func_70690_d(new PotionEffect(PotionVisExhaust.instance, 219));
                    if (this.atTickRate(30)) {
                        elb.func_70097_a(DamageSourceThaumcraft.dissolve, 1.0f);
                    }
                    if (this.fuel < 5) {
                        continue;
                    }
                    this.fuel -= 5;
                }
            }
            if (this.cooldown <= 0 && this.fuel >= 10) {
                this.cooldown += 200;
                for (int j = 0; j < this.fluxed.size(); ++j) {
                    final BlockPos pos2 = this.fluxed.get(j);
                    if (RecipesFluxConcentrator.handle(this.field_145850_b, pos2)) {
                        this.cooldown += 400;
                        this.fuel -= 10;
                        this.sendChangesToNearby();
                        break;
                    }
                }
            }
        }
    }
    
    public void redefine() {
        this.fluxed.clear();
        this.cache.clear();
        this.fluxed.add(this.field_174879_c.func_177972_a(this.facing.func_176734_d()));
        this.cache.put(this.fluxed.get(0), this.field_145850_b.func_180495_p((BlockPos)this.fluxed.get(0)));
        for (int i = 0; i < this.fluxed.size(); ++i) {
            final BlockPos pos = this.fluxed.get(i);
            for (int j = pos.func_177956_o(); j < this.field_145850_b.func_72800_K(); ++j) {
                final BlockPos ap = pos.func_177981_b(j - pos.func_177956_o());
                if (!BlockSideHelper.isPassable(this.field_145850_b, ap, EnumFacing.UP)) {
                    break;
                }
                if (j == this.field_145850_b.func_72800_K() - 1) {
                    this.fluxed.clear();
                    return;
                }
            }
            if (pos.func_177951_i((Vec3i)this.func_174877_v()) < 256.0) {
                final IBlockState state = this.field_145850_b.func_180495_p(pos);
                for (final EnumFacing face : EnumFacing.field_82609_l) {
                    final BlockPos targ;
                    if (BlockSideHelper.isPassable(this.field_145850_b, pos, face) && !this.fluxed.contains(targ = pos.func_177972_a(face))) {
                        final IBlockState rs = this.field_145850_b.func_180495_p(targ);
                        if (BlockSideHelper.isPassable(this.field_145850_b, targ, face.func_176734_d())) {
                            this.fluxed.add(targ);
                            this.cache.put(targ, rs);
                            this.sendChangesToNearby();
                        }
                    }
                }
            }
        }
    }
    
    public List<BlockPos> getFluxed() {
        return this.fluxed;
    }
    
    public boolean isFluxed(final BlockPos pos) {
        return this.fluxed.contains(pos);
    }
    
    public void writeNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("Flux", this.vitium);
        nbt.func_74768_a("Fuel", this.fuel);
        nbt.func_74768_a("Cooldown", this.cooldown);
        final NBTTagList fps = new NBTTagList();
        for (int i = 0; i < this.fluxed.size(); ++i) {
            fps.func_74742_a((NBTBase)new NBTTagLong(this.fluxed.get(i).func_177986_g()));
        }
        nbt.func_74782_a("FPS", (NBTBase)fps);
    }
    
    public void readNBT(final NBTTagCompound nbt) {
        this.vitium = nbt.func_74762_e("Flux");
        this.fuel = nbt.func_74762_e("Fuel");
        this.cooldown = nbt.func_74762_e("Cooldown");
        final NBTTagList fps = nbt.func_150295_c("FPS", 4);
        this.fluxed.clear();
        for (int i = 0; i < fps.func_74745_c(); ++i) {
            this.fluxed.add(BlockPos.func_177969_a(((NBTTagLong)fps.func_179238_g(i)).func_150291_c()));
        }
    }
    
    public AspectList getAspects() {
        return new AspectList().add(Aspect.FLUX, this.vitium);
    }
    
    public void setAspects(final AspectList list) {
        this.vitium = list.getAmount(Aspect.FLUX);
    }
    
    public boolean doesContainerAccept(final Aspect asp) {
        return asp == Aspect.FLUX && this.vitium < 10;
    }
    
    public int addToContainer(final Aspect asp, final int amt) {
        if (asp == Aspect.FLUX) {
            final int ma = Math.min(amt, 10 - this.vitium);
            this.vitium += ma;
            this.sendChangesToNearby();
            return ma;
        }
        return 0;
    }
    
    public boolean takeFromContainer(final Aspect asp, final int amt) {
        return false;
    }
    
    public boolean takeFromContainer(final AspectList list) {
        return false;
    }
    
    public boolean doesContainerContainAmount(final Aspect asp, final int amt) {
        return asp == Aspect.FLUX && this.vitium >= amt;
    }
    
    public boolean doesContainerContain(final AspectList list) {
        return false;
    }
    
    public int containerContains(final Aspect asp) {
        return (asp == Aspect.FLUX) ? this.vitium : 0;
    }
    
    public boolean isConnectable(final EnumFacing face) {
        return this.facing == face;
    }
    
    public boolean canInputFrom(final EnumFacing face) {
        return this.isConnectable(face);
    }
    
    public boolean canOutputTo(final EnumFacing face) {
        return false;
    }
    
    public void setSuction(final Aspect var1, final int var2) {
    }
    
    public Aspect getSuctionType(final EnumFacing face) {
        return this.isConnectable(face) ? Aspect.FLUX : null;
    }
    
    public int getSuctionAmount(final EnumFacing face) {
        return this.isConnectable(face) ? 128 : 0;
    }
    
    public int takeEssentia(final Aspect asp, final int amt, final EnumFacing face) {
        return 0;
    }
    
    public int addEssentia(final Aspect asp, final int amt, final EnumFacing face) {
        return this.addToContainer(asp, amt);
    }
    
    public Aspect getEssentiaType(final EnumFacing face) {
        return Aspect.FLUX;
    }
    
    public int getEssentiaAmount(final EnumFacing face) {
        return this.vitium;
    }
    
    public int getMinimumSuction() {
        return 0;
    }
}
