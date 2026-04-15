// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import thaumcraft.api.aura.AuraHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.common.tiles.TileThaumcraft;
import com.zeitheron.hammercore.tile.TileSyncable;
import thaumcraft.common.tiles.essentia.TileJarFillable;
import thaumcraft.api.ThaumcraftApiHelper;
import com.zeitheron.hammercore.utils.SoundUtil;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.util.EnumFacing;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.hammercore.tile.ITileDroppable;
import thaumcraft.api.aspects.IAspectContainer;
import thaumcraft.api.aspects.IEssentiaTransport;
import com.zeitheron.hammercore.tile.TileSyncableTickable;

public class TileAspectCombiner extends TileSyncableTickable implements IEssentiaTransport, IAspectContainer, ITileDroppable
{
    public Aspect inA;
    public Aspect inB;
    public Aspect output;
    public int craftingTime;
    public int prevCraftingTime;
    public EnumFacing front;
    public int vis;
    public int prevVis;
    public float rotation;
    public float prevRotation;
    public boolean prevPowered;
    public int toggle;
    
    public TileAspectCombiner() {
        this.toggle = 0;
    }
    
    public int getMaxCraftTime() {
        return 100;
    }
    
    public void tick() {
        this.front = WorldUtil.getFacing(this.field_145850_b.func_180495_p(this.field_174879_c));
        this.prevCraftingTime = this.craftingTime;
        this.prevRotation = this.rotation;
        final boolean powered = this.gettingPower();
        boolean crafting = false;
        this.prevVis = this.vis;
        this.vis = 0;
        if (this.inA != null) {
            ++this.vis;
        }
        if (this.inB != null) {
            ++this.vis;
        }
        if (this.output != null) {
            ++this.vis;
        }
        final Aspect cout = getOutput(this.inA, this.inB);
        if (this.inA != null && this.inB != null && this.output == null && cout != null) {
            final int max = this.getMaxCraftTime();
            if (this.craftingTime < max) {
                if (this.craftingTime == 0 && !this.field_145850_b.field_72995_K) {
                    this.sendChangesToNearby();
                }
                if (!powered) {
                    ++this.craftingTime;
                    crafting = true;
                }
                if (this.atTickRate(10) && !this.field_145850_b.field_72995_K && !powered) {
                    this.sendChangesToNearby();
                    SoundUtil.playSoundEffect(this.field_145850_b, SoundsTC.pump.getRegistryName().toString(), this.field_174879_c, 1.0f, 1.0f, SoundCategory.BLOCKS);
                }
            }
            if (this.craftingTime >= max) {
                this.output = cout;
                this.craftingTime = 0;
                if (!this.field_145850_b.field_72995_K) {
                    this.inA = null;
                    this.inB = null;
                    this.sendChangesToNearby();
                }
            }
        }
        if (crafting != this.prevPowered) {
            this.toggle = 36;
        }
        final float cRot = (float)Math.sqrt((crafting ? ((36 - this.toggle) / 36.0f) : (this.toggle / 36.0f)) * 81.0f) / 9.0f * 8.0f;
        this.rotation += cRot;
        if (this.toggle != 0) {
            this.toggle += ((this.toggle < 0) ? 1 : -1);
        }
        this.prevPowered = crafting;
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.atTickRate(20)) {
            this.sendChangesToNearby();
        }
        final EnumFacing lf = this.front.func_176746_e();
        final EnumFacing rf = this.front.func_176735_f();
        final IEssentiaTransport l = (IEssentiaTransport)ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, lf);
        final IEssentiaTransport r = (IEssentiaTransport)ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, rf);
        if (l != null && l.canOutputTo(rf)) {
            final Aspect lasp = l.getEssentiaType(rf);
            if (this.canAccept(lasp) && this.inA == null && l.takeEssentia(lasp, 1, rf) == 1) {
                this.inA = lasp;
                this.sendChangesToNearby();
            }
        }
        if (r != null && r.canOutputTo(lf)) {
            final Aspect lasp = r.getEssentiaType(lf);
            if (this.canAccept(lasp) && this.inB == null && r.takeEssentia(lasp, 1, lf) == 1) {
                this.inB = lasp;
                this.sendChangesToNearby();
            }
        }
        if (this.output != null) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.field_174879_c.func_177984_a());
            if (te instanceof TileJarFillable) {
                final TileJarFillable tjf = (TileJarFillable)te;
                final int cap = (tjf instanceof TileAbstractJarFillable) ? ((TileAbstractJarFillable)tjf).getCapacity() : 250;
                if (tjf.aspect == this.output && tjf.amount < cap) {
                    final TileJarFillable tileJarFillable = tjf;
                    ++tileJarFillable.amount;
                    this.output = null;
                    this.sendChangesToNearby();
                    tjf.syncTile(true);
                }
                else if (tjf.aspect == null && (tjf.aspectFilter == this.output || tjf.aspectFilter == null) && tjf.amount < cap) {
                    tjf.aspect = this.output;
                    final TileJarFillable tileJarFillable2 = tjf;
                    ++tileJarFillable2.amount;
                    this.output = null;
                    this.sendChangesToNearby();
                    tjf.syncTile(true);
                }
            }
            else {
                final IEssentiaTransport u = (IEssentiaTransport)ThaumcraftApiHelper.getConnectableTile(this.field_145850_b, this.field_174879_c, EnumFacing.UP);
                if (u != null && u.canInputFrom(EnumFacing.DOWN) && u.addEssentia(this.output, 1, EnumFacing.DOWN) == 1) {
                    this.output = null;
                    this.sendChangesToNearby();
                    if (u instanceof TileSyncable) {
                        ((TileSyncable)u).sync();
                    }
                    else if (u instanceof TileThaumcraft) {
                        ((TileThaumcraft)u).syncTile(true);
                    }
                }
            }
        }
    }
    
    public boolean gettingPower() {
        return this.field_145850_b.func_175687_A(this.field_174879_c) > 0;
    }
    
    public boolean canAccept(final Aspect type) {
        if (this.inA == null && this.inB == null) {
            return isUsable(type);
        }
        if (this.inA == null && this.inB != null) {
            return getOutput(this.inB, type) != null;
        }
        return this.inA != null && this.inB == null && getOutput(this.inA, type) != null;
    }
    
    public void writeNBT(final NBTTagCompound nbt) {
        if (this.output != null) {
            nbt.func_74778_a("Output", this.output.getTag());
        }
        if (this.inA != null) {
            nbt.func_74778_a("InA", this.inA.getTag());
        }
        if (this.inB != null) {
            nbt.func_74778_a("InB", this.inB.getTag());
        }
        nbt.func_74768_a("Vis", this.vis);
        nbt.func_74768_a("PrevVis", this.prevVis);
        nbt.func_74768_a("CraftingTime", this.craftingTime);
        nbt.func_74776_a("Rotation", this.rotation);
        nbt.func_74776_a("PrevRotation", this.prevRotation);
        nbt.func_74768_a("Toggle", this.toggle);
    }
    
    public void readNBT(final NBTTagCompound nbt) {
        this.output = (nbt.func_74764_b("Output") ? Aspect.getAspect(nbt.func_74779_i("Output")) : null);
        this.inA = (nbt.func_74764_b("InA") ? Aspect.getAspect(nbt.func_74779_i("InA")) : null);
        this.inB = (nbt.func_74764_b("InB") ? Aspect.getAspect(nbt.func_74779_i("InB")) : null);
        this.vis = nbt.func_74762_e("Vis");
        this.prevVis = nbt.func_74762_e("PrevVis");
        this.craftingTime = nbt.func_74762_e("CraftingTime");
        this.rotation = nbt.func_74760_g("Rotation");
        this.prevRotation = nbt.func_74760_g("PrevRotation");
        this.toggle = nbt.func_74762_e("Toggle");
    }
    
    public static Aspect getOutput(final Aspect a, final Aspect b) {
        if (a == null || b == null) {
            return null;
        }
        return Aspect.aspects.values().stream().filter(s -> !s.isPrimal() && s.getComponents() != null && s.getComponents().length == 2 && contains(s.getComponents(), a) && contains(s.getComponents(), b)).findAny().orElse(null);
    }
    
    public static boolean isUsable(final Aspect a) {
        return Aspect.aspects.values().stream().filter(s -> !s.isPrimal() && s.getComponents() != null && s.getComponents().length == 2 && contains(s.getComponents(), a)).findAny().isPresent();
    }
    
    public static boolean contains(final Aspect[] co, final Aspect a) {
        for (final Aspect s : co) {
            if (s == a) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isConnectable(final EnumFacing face) {
        return this.canInputFrom(face) || this.canOutputTo(face);
    }
    
    public boolean canInputFrom(final EnumFacing f) {
        return this.front != null && (f == this.front.func_176746_e() || f == this.front.func_176735_f());
    }
    
    public boolean canOutputTo(final EnumFacing f) {
        return f == EnumFacing.UP;
    }
    
    public void setSuction(final Aspect var1, final int var2) {
    }
    
    public Aspect getSuctionType(final EnumFacing f) {
        return (f == EnumFacing.UP) ? this.output : null;
    }
    
    public int getSuctionAmount(final EnumFacing f) {
        return (this.canInputFrom(f) && this.getEssentiaType(f) == null) ? 128 : 0;
    }
    
    public int takeEssentia(final Aspect a, final int q, final EnumFacing f) {
        if (this.canOutputTo(f) && q > 0 && this.output == a) {
            this.output = null;
            return 1;
        }
        return 0;
    }
    
    public int addEssentia(final Aspect a, final int q, final EnumFacing f) {
        if (this.canInputFrom(f) && this.canAccept(a)) {
            if (this.inA == null) {
                this.inA = a;
                return 1;
            }
            if (this.inB == null) {
                this.inB = a;
                return 1;
            }
        }
        return 0;
    }
    
    public Aspect getEssentiaType(final EnumFacing f) {
        if (this.front == null) {
            return null;
        }
        return (f == EnumFacing.UP) ? this.output : ((f == this.front.func_176746_e()) ? this.inA : ((f == this.front.func_176735_f()) ? this.inB : null));
    }
    
    public int getEssentiaAmount(final EnumFacing f) {
        return (this.getEssentiaType(f) != null) ? 1 : 0;
    }
    
    public int getMinimumSuction() {
        return 0;
    }
    
    public AspectList getAspects() {
        final AspectList aspects = new AspectList();
        if (this.output != null) {
            aspects.add(this.output, 1);
        }
        if (this.inA != null) {
            aspects.add(this.inA, 1);
        }
        if (this.inB != null) {
            aspects.add(this.inB, 1);
        }
        if (this.inA != null && this.inB != null) {
            final Aspect r = getOutput(this.inA, this.inB);
            if (r != null) {
                aspects.add(r, 0);
            }
        }
        return aspects;
    }
    
    public void setAspects(final AspectList var1) {
    }
    
    public boolean doesContainerAccept(final Aspect asp) {
        return false;
    }
    
    public int addToContainer(final Aspect var1, final int var2) {
        return 0;
    }
    
    public boolean takeFromContainer(final Aspect a, final int q) {
        return q == 1 && this.takeEssentia(a, q, EnumFacing.UP) == 1;
    }
    
    public boolean takeFromContainer(final AspectList al) {
        return false;
    }
    
    public boolean doesContainerContainAmount(final Aspect a, final int q) {
        return q == 1 && a == this.output;
    }
    
    public boolean doesContainerContain(final AspectList al) {
        return false;
    }
    
    public int containerContains(final Aspect a) {
        return (a == this.output) ? 1 : 0;
    }
    
    public void createDrop(final EntityPlayer player, final World world, final BlockPos pos) {
        if (!world.field_72995_K) {
            AuraHelper.polluteAura(world, pos, (float)this.vis, true);
        }
    }
}
