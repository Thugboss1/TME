// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.waila;

import scala.collection.Iterable;
import scala.collection.GenTraversableOnce;
import scala.Option;
import scala.Option$;
import scala.collection.Seq;
import java.util.Locale;
import scala.collection.mutable.StringBuilder;
import scala.Predef$;
import net.bdew.lib.Misc$;
import scala.runtime.ObjectRef;
import scala.collection.immutable.List$;
import scala.Function1;
import scala.math.Ordering;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import scala.collection.TraversableOnce;
import scala.collection.immutable.List;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import net.minecraft.item.ItemStack;
import net.bdew.gendustry.machines.apiary.TileApiary;

public final class WailaApiaryDataProvider$ extends BaseDataProvider<TileApiary>
{
    public static final WailaApiaryDataProvider$ MODULE$;
    
    static {
        new WailaApiaryDataProvider$();
    }
    
    public List<String> getBodyStrings(final TileApiary target, final ItemStack stack, final IWailaDataAccessor acc, final IWailaConfigHandler cfg) {
        final ObjectRef strings = ObjectRef.create((Object)((List)((TraversableOnce)DataSlotVal$.MODULE$.slot2val((DataSlotVal)target.errorConditions())).toList().sortBy((Function1)new WailaApiaryDataProvider$$anonfun.WailaApiaryDataProvider$$anonfun$1(), (Ordering)Ordering.Ordering$Short$.MODULE$)).map((Function1)new WailaApiaryDataProvider$$anonfun.WailaApiaryDataProvider$$anonfun$2(), List$.MODULE$.canBuildFrom()));
        strings.elem = ((List)strings.elem).$colon$plus((Object)Misc$.MODULE$.toLocalF("gendustry.label.control", (Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.toLocal(new StringBuilder().append((Object)"gendustry.rsmode.").append((Object)target.rsmode().value().toString().toLowerCase(Locale.US)).toString()) })), List$.MODULE$.canBuildFrom());
        strings.elem = ((List)strings.elem).$plus$plus((GenTraversableOnce)Option$.MODULE$.option2Iterable(((Option)DataSlotVal$.MODULE$.slot2val((DataSlotVal)target.queen())).filterNot((Function1)new WailaApiaryDataProvider$$anonfun$getBodyStrings.WailaApiaryDataProvider$$anonfun$getBodyStrings$1()).map((Function1)new WailaApiaryDataProvider$$anonfun$getBodyStrings.WailaApiaryDataProvider$$anonfun$getBodyStrings$2())), List$.MODULE$.canBuildFrom());
        ((Option)((DataSlotVal)target.covers().apply((Object)acc.getSide())).value()).foreach((Function1)new WailaApiaryDataProvider$$anonfun$getBodyStrings.WailaApiaryDataProvider$$anonfun$getBodyStrings$3(strings));
        if (acc.getPlayer().func_70093_af()) {
            strings.elem = ((List)strings.elem).$plus$plus((GenTraversableOnce)target.getStats(), List$.MODULE$.canBuildFrom());
        }
        else {
            strings.elem = ((List)strings.elem).$colon$plus((Object)Misc$.MODULE$.toLocal("gendustry.label.shift"), List$.MODULE$.canBuildFrom());
        }
        return (List<String>)strings.elem;
    }
    
    private WailaApiaryDataProvider$() {
        super(TileApiary.class);
        MODULE$ = this;
    }
}
