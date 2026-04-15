// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rich;

import scala.Function0;
import scala.Option$;
import scala.Option;
import net.minecraft.item.ItemStack;
import scala.Some;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import scala.Function1;
import scala.collection.immutable.IndexedSeq$;
import scala.Predef$;
import scala.runtime.RichInt$;
import net.bdew.lib.nbt.Type$;
import scala.collection.Iterable;
import net.bdew.lib.nbt.Type;
import net.minecraft.nbt.NBTTagCompound;

public final class RichNBTTagCompound$
{
    public static final RichNBTTagCompound$ MODULE$;
    
    static {
        new RichNBTTagCompound$();
    }
    
    public final <T> Iterable<T> getList$extension(final NBTTagCompound $this, final String name, final Type<T> evidence$1) {
        final Type vtype = Type$.MODULE$.apply(evidence$1);
        final NBTTagList list = $this.func_150295_c(name, vtype.id());
        return (Iterable<T>)RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), list.func_74745_c()).flatMap((Function1)new RichNBTTagCompound$$anonfun$getList$extension.RichNBTTagCompound$$anonfun$getList$extension$1(vtype, list), IndexedSeq$.MODULE$.canBuildFrom());
    }
    
    public final <T> void setList$extension(final NBTTagCompound $this, final String name, final Iterable<T> v, final Type<T> evidence$2) {
        final NBTTagList list = new NBTTagList();
        v.foreach((Function1)new RichNBTTagCompound$$anonfun$setList$extension.RichNBTTagCompound$$anonfun$setList$extension$1(list, (Type)evidence$2));
        $this.func_74782_a(name, (NBTBase)list);
    }
    
    public final Some<ItemStack> toItemStack$extension(final NBTTagCompound $this) {
        return (Some<ItemStack>)new Some((Object)new ItemStack($this));
    }
    
    public final <T> Option<T> get$extension0(final NBTTagCompound $this, final String name, final Type<T> evidence$3) {
        final Type vtype = Type$.MODULE$.apply(evidence$3);
        return (Option<T>)Option$.MODULE$.apply((Object)$this.func_74781_a(name)).flatMap((Function1)new RichNBTTagCompound$$anonfun$get$extension0.RichNBTTagCompound$$anonfun$get$extension0$1(vtype));
    }
    
    public final <T> T get$extension1(final NBTTagCompound $this, final String name, final Function0<T> default, final Type<T> evidence$4) {
        return (T)this.get$extension0($this, name, evidence$4).getOrElse((Function0)default);
    }
    
    public final <T> void set$extension(final NBTTagCompound $this, final String name, final T value, final Type<T> evidence$5) {
        $this.func_74782_a(name, Type$.MODULE$.apply(evidence$5).toNBT(value));
    }
    
    public final int hashCode$extension(final NBTTagCompound $this) {
        return $this.hashCode();
    }
    
    public final boolean equals$extension(final NBTTagCompound $this, final Object x$1) {
        if (x$1 instanceof RichNBTTagCompound) {
            final NBTTagCompound nbtTagCompound = (x$1 == null) ? null : ((RichNBTTagCompound)x$1).tag();
            boolean b = false;
            Label_0071: {
                Label_0070: {
                    if ($this == null) {
                        if (nbtTagCompound != null) {
                            break Label_0070;
                        }
                    }
                    else if (!$this.equals(nbtTagCompound)) {
                        break Label_0070;
                    }
                    b = true;
                    break Label_0071;
                }
                b = false;
            }
            if (b) {
                return true;
            }
        }
        return false;
    }
    
    private RichNBTTagCompound$() {
        MODULE$ = this;
    }
}
