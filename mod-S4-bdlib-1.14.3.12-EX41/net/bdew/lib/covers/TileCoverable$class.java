// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.covers;

import scala.Function0;
import scala.runtime.BoxedUnit;
import scala.runtime.AbstractFunction0$mcV$sp;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.collection.Seq;
import net.bdew.lib.data.base.UpdateKind$;
import scala.Enumeration;
import net.bdew.lib.nbt.Type;
import net.bdew.lib.data.base.DataSlotContainer;
import net.bdew.lib.PimpVanilla$;
import java.util.Locale;
import scala.collection.mutable.StringBuilder;
import scala.Predef;
import net.minecraft.item.ItemStack;
import net.bdew.lib.data.DataSlotOption;
import scala.Tuple2;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import net.minecraft.util.EnumFacing;
import scala.Predef$;
import scala.Function1;

public abstract class TileCoverable$class
{
    public static void onCoversChanged(final TileCoverable $this) {
    }
    
    public static void tickCovers(final TileCoverable $this) {
        $this.covers().withFilter((Function1)new TileCoverable$$anonfun$tickCovers.TileCoverable$$anonfun$tickCovers$1($this)).foreach((Function1)new TileCoverable$$anonfun$tickCovers.TileCoverable$$anonfun$tickCovers$2($this));
    }
    
    public static void $init$(final TileCoverable $this) {
        $this.net$bdew$lib$covers$TileCoverable$_setter_$covers_$eq(Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).map((Function1)new Serializable() {
            public final Tuple2<EnumFacing, DataSlotOption<ItemStack>> apply(final EnumFacing x) {
                return (Tuple2<EnumFacing, DataSlotOption<ItemStack>>)Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)x), (Object)new DataSlotOption(new StringBuilder().append((Object)"cover_").append((Object)x.toString().toLowerCase(Locale.US)).toString(), $this, PimpVanilla$.MODULE$.tItemStack()).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.WORLD(), UpdateKind$.MODULE$.RENDER() })));
            }
        }, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).toMap(Predef$.MODULE$.$conforms()));
        $this.serverTick().listen((Function0<BoxedUnit>)new Serializable() {
            public final void apply() {
                this.apply$mcV$sp();
            }
            
            public void apply$mcV$sp() {
                $this.tickCovers();
            }
        });
    }
}
