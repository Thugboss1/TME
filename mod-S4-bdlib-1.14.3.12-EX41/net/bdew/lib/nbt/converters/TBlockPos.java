// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.nbt.converters;

import net.bdew.lib.nbt.ConvertedType;
import net.bdew.lib.nbt.Type;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.math.BlockPos;
import scala.Option;
import net.minecraft.nbt.NBTTagCompound;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001a:Q!\u0001\u0002\t\u00025\t\u0011\u0002\u0016\"m_\u000e\\\u0007k\\:\u000b\u0005\r!\u0011AC2p]Z,'\u000f^3sg*\u0011QAB\u0001\u0004]\n$(BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001\u0001\u0005\u0002\u000f\u001f5\t!AB\u0003\u0011\u0005!\u0005\u0011CA\u0005U\u00052|7m\u001b)pgN\u0011qB\u0005\t\u0005'Q1\u0002%D\u0001\u0005\u0013\t)BAA\u0007D_:4XM\u001d;fIRK\b/\u001a\t\u0003/yi\u0011\u0001\u0007\u0006\u00033i\tA!\\1uQ*\u00111\u0004H\u0001\u0005kRLGN\u0003\u0002\u001e\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003?a\u0011\u0001B\u00117pG.\u0004vn\u001d\t\u0003C\rj\u0011A\t\u0006\u0003\u000bqI!\u0001\n\u0012\u0003\u001d9\u0013E\u000bV1h\u0007>l\u0007o\\;oI\")ae\u0004C\u0001O\u00051A(\u001b8jiz\"\u0012!\u0004\u0005\u0006S=!\tEK\u0001\u0007K:\u001cw\u000eZ3\u0015\u0005\u0001Z\u0003\"\u0002\u0017)\u0001\u00041\u0012!\u0001<\t\u000b9zA\u0011I\u0018\u0002\r\u0011,7m\u001c3f)\t\u0001d\u0007E\u00022iYi\u0011A\r\u0006\u0002g\u0005)1oY1mC&\u0011QG\r\u0002\u0007\u001fB$\u0018n\u001c8\t\u000b]j\u0003\u0019\u0001\u0011\u0002\u0003Q\u0004")
public final class TBlockPos
{
    public static Option<BlockPos> decode(final NBTTagCompound t) {
        return TBlockPos$.MODULE$.decode(t);
    }
    
    public static NBTTagCompound encode(final BlockPos v) {
        return TBlockPos$.MODULE$.encode(v);
    }
    
    public static Option<BlockPos> toVal(final NBTBase v) {
        return ((ConvertedType<BlockPos, R>)TBlockPos$.MODULE$).toVal(v);
    }
    
    public static NBTBase toNBT(final Object p) {
        return ((ConvertedType<BlockPos, R>)TBlockPos$.MODULE$).toNBT((BlockPos)p);
    }
    
    public static int id() {
        return TBlockPos$.MODULE$.id();
    }
    
    public static Type<NBTTagCompound> encodedType() {
        return ((ConvertedType<T, NBTTagCompound>)TBlockPos$.MODULE$).encodedType();
    }
}
