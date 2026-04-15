// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile.inventory;

import scala.collection.Seq$;
import scala.collection.mutable.IndexedSeqView$;
import scala.Predef$;
import scala.collection.TraversableViewLike;
import scala.collection.Iterable;
import scala.Function1;
import net.bdew.lib.nbt.Type$;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichNBTTagCompound$;
import scala.Function0;
import scala.reflect.ClassTag$;
import scala.Array$;
import net.minecraft.item.ItemStack;
import scala.runtime.BoxedUnit;
import net.minecraft.nbt.NBTTagCompound;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import net.bdew.lib.tile.TileExtended;

public abstract class PersistentInventoryTile$class
{
    public static void $init$(final PersistentInventoryTile $this) {
        ((TileExtended)$this).persistLoad().listen((scala.Function1<NBTTagCompound, BoxedUnit>)new Serializable() {
            public final void apply(final NBTTagCompound tag) {
                $this.inv_$eq((ItemStack[])Array$.MODULE$.fill($this.func_70302_i_(), (Function0)new PersistentInventoryTile$$anonfun$1$$anonfun$apply.PersistentInventoryTile$$anonfun$1$$anonfun$apply$1(this), ClassTag$.MODULE$.apply((Class)ItemStack.class)));
                RichNBTTagCompound$.MODULE$.getList$extension(PimpVanilla$.MODULE$.pimpNBT(tag), "Items", Type$.MODULE$.TCompound()).foreach((Function1)new PersistentInventoryTile$$anonfun$1$$anonfun$apply.PersistentInventoryTile$$anonfun$1$$anonfun$apply$2(this));
            }
        });
        ((TileExtended)$this).persistSave().listen((scala.Function1<NBTTagCompound, BoxedUnit>)new Serializable() {
            public final void apply(final NBTTagCompound tag) {
                RichNBTTagCompound$.MODULE$.setList$extension(PimpVanilla$.MODULE$.pimpNBT(tag), "Items", (scala.collection.Iterable<NBTTagCompound>)((TraversableViewLike)Predef$.MODULE$.refArrayOps((Object[])$this.inv()).view().zipWithIndex(IndexedSeqView$.MODULE$.arrCanBuildFrom())).withFilter((Function1)new PersistentInventoryTile$$anonfun$2$$anonfun$apply.PersistentInventoryTile$$anonfun$2$$anonfun$apply$3(this)).withFilter((Function1)new PersistentInventoryTile$$anonfun$2$$anonfun$apply.PersistentInventoryTile$$anonfun$2$$anonfun$apply$4(this)).map((Function1)new PersistentInventoryTile$$anonfun$2$$anonfun$apply.PersistentInventoryTile$$anonfun$2$$anonfun$apply$5(this), Seq$.MODULE$.canBuildFrom()), Type$.MODULE$.TCompound());
            }
        });
    }
}
