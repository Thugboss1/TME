// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.utils;

import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.thaumicadditions.tiles.TileAspectCombiner;
import thaumcraft.api.aspects.AspectHelper;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.Aspect;

public class AspectOperator
{
    public final EnumAOP function;
    public final int ticks;
    public final Aspect a;
    public final Aspect b;
    public int ticksRunnin;
    
    public AspectOperator(final int ticks, final Aspect aspect) {
        this.ticksRunnin = 0;
        this.a = aspect;
        this.b = null;
        this.function = EnumAOP.DISSOLVE;
        this.ticks = ticks;
    }
    
    public AspectOperator(final int ticks, final Aspect a, final Aspect b) {
        this.ticksRunnin = 0;
        this.a = a;
        this.b = b;
        this.function = EnumAOP.COMBINE;
        this.ticks = ticks;
    }
    
    public AspectList update() {
        if (this.ticksRunnin >= this.ticks) {
            return this.getResult();
        }
        ++this.ticksRunnin;
        return null;
    }
    
    public AspectList getResult() {
        final AspectList al = new AspectList();
        if (this.function == EnumAOP.DISSOLVE) {
            if (this.a != null) {
                al.add(this.a, 1);
            }
            return AspectHelper.reduceToPrimals(al);
        }
        if (this.function == EnumAOP.COMBINE) {
            final Aspect res = TileAspectCombiner.getOutput(this.a, this.b);
            if (res != null) {
                al.add(res, 1);
            }
            else {
                if (this.a != null) {
                    al.add(this.a, 1);
                }
                if (this.b != null) {
                    al.add(this.b, 1);
                }
            }
        }
        return al;
    }
    
    public NBTTagCompound write() {
        final NBTTagCompound nbt = new NBTTagCompound();
        if (this.a != null) {
            nbt.func_74778_a("a", this.a.getTag());
        }
        if (this.b != null) {
            nbt.func_74778_a("b", this.b.getTag());
        }
        nbt.func_74768_a("t", this.ticksRunnin);
        nbt.func_74768_a("tt", this.ticks);
        return nbt;
    }
    
    public static AspectOperator read(final NBTTagCompound nbt) {
        final Aspect a = Aspect.getAspect(nbt.func_74779_i("a"));
        final Aspect b = Aspect.getAspect(nbt.func_74779_i("b"));
        final int time = nbt.func_74762_e("t");
        final int tt = nbt.func_74762_e("tt");
        final AspectOperator ao = (a != null && b == null) ? new AspectOperator(tt, a) : ((a != null && b != null) ? new AspectOperator(tt, a, b) : null);
        if (ao != null) {
            ao.ticksRunnin = time;
        }
        return ao;
    }
    
    public enum EnumAOP
    {
        DISSOLVE, 
        COMBINE;
    }
}
