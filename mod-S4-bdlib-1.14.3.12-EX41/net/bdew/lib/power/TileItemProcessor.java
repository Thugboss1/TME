// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.power;

import net.bdew.lib.data.base.UpdateKind$;
import scala.Enumeration;
import scala.Predef$;
import net.bdew.lib.nbt.Type;
import net.bdew.lib.data.base.DataSlotContainer;
import net.bdew.lib.PimpVanilla$;
import scala.Function1;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import scala.Option;
import scala.collection.Seq;
import net.minecraft.item.ItemStack;
import net.bdew.lib.data.DataSlotOption;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u00153Q!\u0001\u0002\u0002\u0002-\u0011\u0011\u0003V5mK&#X-\u001c)s_\u000e,7o]8s\u0015\t\u0019A!A\u0003q_^,'O\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0003\u00011\u0001\"!\u0004\b\u000e\u0003\tI!a\u0004\u0002\u0003#QKG.\u001a\"bg\u0016\u0004&o\\2fgN|'\u000fC\u0003\u0012\u0001\u0011\u0005!#\u0001\u0004=S:LGO\u0010\u000b\u0002'A\u0011Q\u0002\u0001\u0005\b+\u0001\u0011\r\u0011\"\u0001\u0017\u0003\u0019yW\u000f\u001e9viV\tq\u0003E\u0002\u00197ui\u0011!\u0007\u0006\u00035\u0011\tA\u0001Z1uC&\u0011A$\u0007\u0002\u000f\t\u0006$\u0018m\u00157pi>\u0003H/[8o!\tq2%D\u0001 \u0015\t\u0001\u0013%\u0001\u0003ji\u0016l'B\u0001\u0012\t\u0003%i\u0017N\\3de\u00064G/\u0003\u0002%?\tI\u0011\n^3n'R\f7m\u001b\u0005\u0007M\u0001\u0001\u000b\u0011B\f\u0002\u000f=,H\u000f];uA!9\u0001\u0006\u0001b\u0001\u000e\u0003I\u0013aC8viB,Ho\u00157piN,\u0012A\u000b\t\u0004WUBdB\u0001\u00173\u001d\ti\u0003'D\u0001/\u0015\ty#\"\u0001\u0004=e>|GOP\u0005\u0002c\u0005)1oY1mC&\u00111\u0007N\u0001\ba\u0006\u001c7.Y4f\u0015\u0005\t\u0014B\u0001\u001c8\u0005\r\u0019V-\u001d\u0006\u0003gQ\u0002\"!\u000f\u001e\u000e\u0003QJ!a\u000f\u001b\u0003\u0007%sG\u000fC\u0003>\u0001\u0011\u0005a(A\u0005jg^{'o[5oOV\tq\b\u0005\u0002:\u0001&\u0011\u0011\t\u000e\u0002\b\u0005>|G.Z1o\u0011\u0015\u0019\u0005\u0001\"\u0001E\u0003%!(/\u001f$j]&\u001c\b\u000eF\u0001@\u0001")
public abstract class TileItemProcessor extends TileBaseProcessor
{
    private final DataSlotOption<ItemStack> output;
    
    public DataSlotOption<ItemStack> output() {
        return this.output;
    }
    
    public abstract Seq<Object> outputSlots();
    
    @Override
    public boolean isWorking() {
        return DataSlotVal$.MODULE$.slot2val((DataSlotVal<Option>)this.output()).isDefined();
    }
    
    @Override
    public boolean tryFinish() {
        DataSlotVal$.MODULE$.slot2val((DataSlotVal<Option>)this.output()).foreach((Function1)new TileItemProcessor$$anonfun$tryFinish.TileItemProcessor$$anonfun$tryFinish$1(this));
        return DataSlotVal$.MODULE$.slot2val((DataSlotVal<Option>)this.output()).isEmpty();
    }
    
    public TileItemProcessor() {
        this.output = (DataSlotOption)new DataSlotOption("output", this, PimpVanilla$.MODULE$.tItemStack()).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE() }));
    }
}
