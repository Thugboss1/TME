// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Map;
import java.util.List;
import com.zeitheron.hammercore.utils.base.Cast;
import com.zeitheron.thaumicadditions.utils.AspectOperator;
import thaumcraft.common.tiles.essentia.TileJarFillable;
import com.zeitheron.hammercore.utils.PositionedSearching;
import com.zeitheron.thaumicadditions.utils.AspectRule;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.hammercore.lib.zlib.utils.IndexedMap;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.IAspectContainer;
import com.zeitheron.hammercore.tile.TileSyncableTickable;

public class TileAspectFactory extends TileSyncableTickable implements IAspectContainer
{
    public final AspectList contained;
    public final AspectList toDissolve;
    public final IndexedMap<Aspect, AspectRule> rules;
    public PositionedSearching<TileJarFillable> jars;
    public AspectOperator currentOperation;
    public int speed;
    
    public TileAspectFactory() {
        this.contained = new AspectList();
        this.toDissolve = new AspectList();
        this.rules = (IndexedMap<Aspect, AspectRule>)new IndexedMap();
        this.currentOperation = null;
        this.speed = 40;
    }
    
    public void tick() {
        if (this.jars == null) {
            (this.jars = (PositionedSearching<TileJarFillable>)new PositionedSearching(pos -> Cast.cast((Object)this.field_145850_b.func_175625_s(pos), (Class)TileJarFillable.class), te -> te != null && !te.func_145837_r(), (Class)TileJarFillable.class)).setCenter(this.field_174879_c);
            this.jars.setRadius(8, 3, 8);
        }
        this.jars.update(4);
        if (this.atTickRate(20)) {
            final AspectList left = addAspects(this.jars.located, this.contained, (Map<Aspect, AspectRule>)this.rules);
            this.contained.aspects.clear();
            this.contained.add(left);
            final AspectList al = getAspects(this.jars.located);
            for (final Aspect a : al.getAspectsSortedByAmount()) {
                final AspectRule ar;
                if ((ar = (AspectRule)this.rules.get((Object)a)) != null) {
                    final int amt = al.getAmount(a);
                    if (amt > ar.max) {
                        final boolean cd = !a.isPrimal();
                        if (ar.voidExcess || cd) {
                            final int overfill = amt - ar.max;
                            final int newOverfill = takeAspect(this.jars.located, a, overfill);
                            final int taken = overfill - newOverfill;
                            if (cd) {
                                this.toDissolve.add(a, taken);
                            }
                        }
                    }
                    else if (amt >= ar.min || !a.isPrimal()) {}
                }
            }
        }
        if (this.currentOperation == null && this.toDissolve != null && this.toDissolve.visSize() > 0) {
            final Aspect[] as = this.toDissolve.getAspectsSortedByAmount();
            if (as != null && as.length > 0) {
                final Aspect dissolven = as[as.length - 1];
                this.toDissolve.remove(dissolven, 1);
                this.currentOperation = new AspectOperator(this.speed, dissolven);
            }
        }
        if (this.currentOperation != null) {
            final AspectList al2 = this.currentOperation.update();
            if (al2 != null) {
                this.currentOperation = null;
                this.contained.add(al2);
            }
        }
    }
    
    public void writeNBT(final NBTTagCompound nbt) {
        this.contained.writeToNBT(nbt, "Aspects");
        this.toDissolve.writeToNBT(nbt, "Disolve");
        if (this.currentOperation != null) {
            nbt.func_74782_a("CurrentOperation", (NBTBase)this.currentOperation.write());
        }
        final NBTTagList list = new NBTTagList();
        for (final Aspect a : this.rules.getKeys()) {
            final AspectRule ar = (AspectRule)this.rules.get((Object)a);
            if (ar != null) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74778_a("Aspect", a.getTag());
                ar.write(tag);
                list.func_74742_a((NBTBase)tag);
            }
        }
        nbt.func_74782_a("Rules", (NBTBase)list);
    }
    
    public void readNBT(final NBTTagCompound nbt) {
        this.contained.readFromNBT(nbt, "Aspects");
        this.toDissolve.readFromNBT(nbt, "Disolve");
        if (nbt.func_74764_b("CurrentOperation")) {
            this.currentOperation = AspectOperator.read(nbt.func_74775_l("CurrentOperation"));
        }
        this.rules.clear();
        final NBTTagList list = nbt.func_150295_c("Rules", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound tag = list.func_150305_b(i);
            final Aspect a = Aspect.getAspect(tag.func_74779_i("Aspect"));
            if (a != null) {
                this.rules.put((Object)a, (Object)new AspectRule().read(tag));
            }
        }
    }
    
    public AspectList getAspects() {
        return this.contained.copy().add(this.toDissolve);
    }
    
    public void setAspects(final AspectList aspects) {
    }
    
    public boolean doesContainerAccept(final Aspect tag) {
        return false;
    }
    
    public int addToContainer(final Aspect tag, final int amount) {
        return amount;
    }
    
    public boolean takeFromContainer(final Aspect tag, final int amount) {
        return false;
    }
    
    public boolean takeFromContainer(final AspectList ot) {
        return false;
    }
    
    public boolean doesContainerContainAmount(final Aspect tag, final int amount) {
        return this.contained.getAmount(tag) >= amount;
    }
    
    public boolean doesContainerContain(final AspectList ot) {
        for (final Aspect a : ot.aspects.keySet()) {
            if (!this.doesContainerContainAmount(a, ot.getAmount(a))) {
                return false;
            }
        }
        return true;
    }
    
    public int containerContains(final Aspect tag) {
        return this.contained.getAmount(tag);
    }
    
    public static AspectList getAspects(final List<TileJarFillable> jars) {
        final AspectList al = new AspectList();
        for (final TileJarFillable tjf : jars) {
            if (tjf.aspect != null && tjf.amount > 0) {
                al.add(tjf.aspect, tjf.amount);
            }
        }
        return al;
    }
    
    public static int takeAspect(final List<TileJarFillable> jars, final Aspect a, int amount) {
        for (final TileJarFillable tjf : jars) {
            if (tjf.aspect != null && tjf.amount > 0) {
                final int aboutToTake = Math.min(tjf.amount, amount);
                final TileJarFillable tileJarFillable = tjf;
                tileJarFillable.amount -= aboutToTake;
                amount -= aboutToTake;
                if (tjf.amount <= 0) {
                    tjf.aspect = null;
                    tjf.amount = 0;
                }
                if (amount <= 0) {
                    return 0;
                }
                continue;
            }
        }
        return amount;
    }
    
    public static AspectList takeAspects(final List<TileJarFillable> jars, AspectList list) {
        list = list.copy();
        for (final TileJarFillable tjf : jars) {
            if (tjf.aspect != null && tjf.amount > 0 && list.getAmount(tjf.aspect) > 0) {
                final int aboutToTake = Math.min(tjf.amount, list.getAmount(tjf.aspect));
                final TileJarFillable tileJarFillable = tjf;
                tileJarFillable.amount -= aboutToTake;
                list.remove(tjf.aspect, aboutToTake);
                if (tjf.amount > 0) {
                    continue;
                }
                tjf.aspect = null;
                tjf.amount = 0;
            }
        }
        return list;
    }
    
    public static int addAspect(final List<TileJarFillable> jars, final Aspect a, int amount, final AspectRule rule) {
        for (final TileJarFillable tjf : jars) {
            final int left = tjf.addToContainer(a, amount);
            if ((amount = left) <= 0) {
                break;
            }
        }
        return (rule != null && rule.voidExcess) ? 0 : amount;
    }
    
    public static AspectList addAspects(final List<TileJarFillable> jars, AspectList list, final Map<Aspect, AspectRule> rules) {
        list = list.copy();
        for (final TileJarFillable tjf : jars) {
            if (tjf.aspect != null && list.getAmount(tjf.aspect) > 0) {
                final int amount = list.getAmount(tjf.aspect);
                final int left = tjf.addToContainer(tjf.aspect, amount);
                final int used = amount - left;
                list.remove(tjf.aspect, used);
            }
            if (list.visSize() <= 0) {
                return list;
            }
        }
        for (final Aspect key : list.aspects.keySet()) {
            final AspectRule ar;
            if ((ar = rules.get(key)) != null && ar.voidExcess) {
                list.aspects.remove(key);
            }
        }
        for (final Aspect a : list.getAspectsSortedByAmount()) {
            final int pval = list.getAmount(a);
            final int val = addAspect(jars, a, pval, rules.get(a));
            final int use = pval - val;
            list.remove(a, use);
        }
        return list;
    }
}
