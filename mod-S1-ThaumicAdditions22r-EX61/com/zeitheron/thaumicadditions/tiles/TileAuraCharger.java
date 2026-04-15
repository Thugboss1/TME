// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import thaumcraft.api.aura.AuraHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import thaumcraft.client.fx.particles.FXVisSparkle;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.util.math.MathHelper;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.ThaumcraftApiHelper;
import net.minecraft.util.EnumFacing;
import com.zeitheron.thaumicadditions.net.PacketBlockEvent;
import thaumcraft.common.world.aura.AuraHandler;
import java.util.Random;
import com.zeitheron.hammercore.utils.FrictionRotator;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.hammercore.tile.ITileDroppable;
import thaumcraft.api.aspects.IAspectContainer;
import thaumcraft.api.aspects.IEssentiaTransport;
import com.zeitheron.hammercore.tile.TileSyncableTickable;

public class TileAuraCharger extends TileSyncableTickable implements IEssentiaTransport, IAspectContainer, ITileDroppable
{
    public static final Aspect AURA;
    protected int capacity;
    public int amount;
    public final FrictionRotator rotator;
    
    public TileAuraCharger() {
        this.capacity = 10;
        this.rotator = new FrictionRotator();
        this.rotator.degree = new Random().nextFloat() * 360.0f;
    }
    
    public int getCapacity() {
        return this.capacity;
    }
    
    public void tick() {
        this.rotator.friction = 0.25f;
        if (this.field_145850_b.field_72995_K) {
            this.rotator.update();
        }
        final float base = (float)AuraHandler.getAuraBase(this.field_145850_b, this.field_174879_c);
        final float vis = AuraHandler.getVis(this.field_145850_b, this.field_174879_c);
        if (this.field_145850_b.func_175687_A(this.field_174879_c) > 0) {
            return;
        }
        if (this.amount > 0 && vis < base * 2.5) {
            if (this.field_145850_b.field_72995_K) {
                PacketBlockEvent.performBlockEvent(this.field_145850_b, this.field_174879_c, 1, 0);
            }
            if (this.atTickRate(100) && !this.field_145850_b.field_72995_K) {
                AuraHandler.addVis(this.field_145850_b, this.field_174879_c, 10.0f);
                --this.amount;
                this.sendChangesToNearby();
            }
            if (this.atTickRate(40)) {
                this.sendChangesToNearby();
            }
        }
        if (!this.field_145850_b.field_72995_K) {
            final EnumFacing rf = EnumFacing.UP;
            final IEssentiaTransport l = (IEssentiaTransport)ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, EnumFacing.DOWN);
            if (l != null && l.canOutputTo(rf)) {
                final Aspect lasp = l.getEssentiaType(rf);
                if (lasp == TileAuraCharger.AURA) {
                    final int amt = this.capacity - this.amount;
                    final int taken;
                    if (amt > 0 && (taken = l.takeEssentia(lasp, amt, rf)) > 0) {
                        this.amount += taken;
                        this.sendChangesToNearby();
                    }
                }
            }
        }
    }
    
    public void writeNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("Amount", this.amount);
    }
    
    public void readNBT(final NBTTagCompound nbt) {
        this.amount = nbt.func_74762_e("Amount");
    }
    
    public AspectList getAspects() {
        return new AspectList().add(TileAuraCharger.AURA, this.amount);
    }
    
    public void setAspects(final AspectList asp) {
        this.amount = asp.getAmount(TileAuraCharger.AURA);
        this.sendChangesToNearby();
    }
    
    public boolean doesContainerAccept(final Aspect a) {
        return a == TileAuraCharger.AURA;
    }
    
    public int addToContainer(final Aspect a, final int q) {
        if (a == TileAuraCharger.AURA) {
            final int ma = Math.min(q, this.capacity - this.amount);
            this.amount += ma;
            this.sendChangesToNearby();
            return ma;
        }
        return 0;
    }
    
    public boolean takeFromContainer(final Aspect a, final int q) {
        return false;
    }
    
    public boolean takeFromContainer(final AspectList al) {
        return false;
    }
    
    public boolean doesContainerContainAmount(final Aspect a, final int q) {
        return a == TileAuraCharger.AURA && this.amount >= q;
    }
    
    public boolean doesContainerContain(final AspectList al) {
        return this.amount >= al.getAmount(TileAuraCharger.AURA);
    }
    
    public int containerContains(final Aspect a) {
        return (a == TileAuraCharger.AURA) ? this.amount : 0;
    }
    
    public boolean isConnectable(final EnumFacing f) {
        return this.canInputFrom(f);
    }
    
    public boolean canInputFrom(final EnumFacing f) {
        return f == EnumFacing.DOWN;
    }
    
    public boolean canOutputTo(final EnumFacing f) {
        return false;
    }
    
    public void setSuction(final Aspect var1, final int var2) {
    }
    
    public Aspect getSuctionType(final EnumFacing f) {
        return this.canInputFrom(f) ? TileAuraCharger.AURA : null;
    }
    
    public int getSuctionAmount(final EnumFacing f) {
        return this.canInputFrom(f) ? 128 : 0;
    }
    
    public int takeEssentia(final Aspect a, final int q, final EnumFacing f) {
        return 0;
    }
    
    public int addEssentia(final Aspect a, final int q, final EnumFacing f) {
        return (f == EnumFacing.DOWN) ? this.addToContainer(a, q) : 0;
    }
    
    public Aspect getEssentiaType(final EnumFacing f) {
        return this.canInputFrom(f) ? TileAuraCharger.AURA : null;
    }
    
    public int getEssentiaAmount(final EnumFacing f) {
        return this.canInputFrom(f) ? this.amount : 0;
    }
    
    public int getMinimumSuction() {
        return 0;
    }
    
    public boolean func_145842_c(final int id, final int type) {
        if (id == 1 && this.field_145850_b.field_72995_K) {
            final int rays = 2;
            this.rotator.slowdown(0.5f);
            for (int i = 0; i < rays; ++i) {
                final float deg = this.rotator.getActualRotation(1.0f) - 5.0f + i * (360.0f / rays);
                final float rad = (float)Math.toRadians(deg);
                final float sin = MathHelper.func_76126_a(rad);
                final float cos = MathHelper.func_76134_b(rad);
                this.visSparkle(this.field_174879_c.func_177958_n() + cos * 0.3f + 0.5f, this.field_174879_c.func_177956_o() + 0.5f, this.field_174879_c.func_177952_p() + sin * 0.3f + 0.5f, this.field_174879_c.func_177958_n() + 0.5f + cos * this.getRNG().nextFloat() * 6.0f, this.field_174879_c.func_177956_o() + 1.5f + this.getRNG().nextFloat() * 4.0f, this.field_174879_c.func_177952_p() + 0.5f + sin * this.getRNG().nextFloat() * 6.0f, TileAuraCharger.AURA.getColor());
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void visSparkle(final float x, final float y, final float z, final float x2, final float y2, final float z2, final int color) {
        final FXVisSparkle fb = new FXVisSparkle(FXDispatcher.INSTANCE.getWorld(), (double)x, (double)y, (double)z, (double)x2, (double)y2, (double)z2);
        fb.func_70538_b(ColorHelper.getRed(color), ColorHelper.getGreen(color), ColorHelper.getBlue(color));
        ParticleEngine.addEffect(FXDispatcher.INSTANCE.getWorld(), (Particle)fb);
    }
    
    public void createDrop(final EntityPlayer player, final World world, final BlockPos pos) {
        if (!world.field_72995_K) {
            AuraHelper.polluteAura(world, pos, (float)this.amount, true);
        }
    }
    
    static {
        AURA = Aspect.AURA;
    }
}
