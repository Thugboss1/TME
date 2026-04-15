// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.nbt;

import scala.runtime.BoxedUnit;
import scala.Function1;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import scala.Tuple2;
import scala.collection.Seq;

public final class NBT$
{
    public static final NBT$ MODULE$;
    
    static {
        new NBT$();
    }
    
    public NBTTagCompound apply(final Seq<Tuple2<String, NBTBase>> pairs) {
        final NBTTagCompound tag = new NBTTagCompound();
        pairs.withFilter((Function1)new NBT$$anonfun$apply.NBT$$anonfun$apply$1()).foreach((Function1)new NBT$$anonfun$apply.NBT$$anonfun$apply$2(tag));
        return tag;
    }
    
    public NBTTagCompound from(final Function1<NBTTagCompound, BoxedUnit> f) {
        final NBTTagCompound v = new NBTTagCompound();
        f.apply((Object)v);
        return v;
    }
    
    private NBT$() {
        MODULE$ = this;
    }
}
