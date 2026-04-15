// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.nbt.converters;

import scala.None$;
import scala.Some;
import scala.Option;
import net.minecraft.nbt.NBTBase;
import scala.collection.Seq;
import net.bdew.lib.nbt.Type$;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.nbt.NBT;
import scala.Predef;
import scala.Tuple2;
import scala.Predef$;
import net.bdew.lib.nbt.NBT$;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.bdew.lib.nbt.ConvertedType;

public final class TBlockPos$ extends ConvertedType<BlockPos, NBTTagCompound>
{
    public static final TBlockPos$ MODULE$;
    
    static {
        new TBlockPos$();
    }
    
    @Override
    public NBTTagCompound encode(final BlockPos v) {
        return NBT$.MODULE$.apply((Seq<Tuple2<String, NBTBase>>)Predef$.MODULE$.wrapRefArray((Object[])new Tuple2[] { Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)"x"), (Object)new NBT.NBTSerialized(NBT.NBT$NBTSerialized$.MODULE$.serializeNbtPrimitive(BoxesRunTime.boxToInteger(v.func_177958_n()), Type$.MODULE$.TInt()))), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)"y"), (Object)new NBT.NBTSerialized(NBT.NBT$NBTSerialized$.MODULE$.serializeNbtPrimitive(BoxesRunTime.boxToInteger(v.func_177956_o()), Type$.MODULE$.TInt()))), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)"z"), (Object)new NBT.NBTSerialized(NBT.NBT$NBTSerialized$.MODULE$.serializeNbtPrimitive(BoxesRunTime.boxToInteger(v.func_177952_p()), Type$.MODULE$.TInt()))) }));
    }
    
    @Override
    public Option<BlockPos> decode(final NBTTagCompound t) {
        return (Option<BlockPos>)((t.func_150297_b("x", Type$.MODULE$.TInt().id()) && t.func_150297_b("y", Type$.MODULE$.TInt().id()) && t.func_150297_b("z", Type$.MODULE$.TInt().id())) ? new Some((Object)new BlockPos(t.func_74762_e("x"), t.func_74762_e("y"), t.func_74762_e("z"))) : None$.MODULE$);
    }
    
    private TBlockPos$() {
        super(Type$.MODULE$.TCompound());
        MODULE$ = this;
    }
}
