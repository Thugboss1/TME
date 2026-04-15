// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.nbt.converters;

import net.bdew.lib.nbt.ConvertedType;
import net.bdew.lib.nbt.Type;
import scala.Option;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import scala.Some;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001M:Q!\u0001\u0002\t\u00025\t1\u0002V#ok64\u0015mY5oO*\u00111\u0001B\u0001\u000bG>tg/\u001a:uKJ\u001c(BA\u0003\u0007\u0003\rq'\r\u001e\u0006\u0003\u000f!\t1\u0001\\5c\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0011\u00059yQ\"\u0001\u0002\u0007\u000bA\u0011\u0001\u0012A\t\u0003\u0017Q+e.^7GC\u000eLgnZ\n\u0003\u001fI\u0001Ba\u0005\u000b\u0017=5\tA!\u0003\u0002\u0016\t\ti1i\u001c8wKJ$X\r\u001a+za\u0016\u0004\"a\u0006\u000f\u000e\u0003aQ!!\u0007\u000e\u0002\tU$\u0018\u000e\u001c\u0006\u00037)\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005uA\"AC#ok64\u0015mY5oOB\u0011qDI\u0007\u0002A)\t\u0011%A\u0003tG\u0006d\u0017-\u0003\u0002$A\t!!)\u001f;f\u0011\u0015)s\u0002\"\u0001'\u0003\u0019a\u0014N\\5u}Q\tQ\u0002C\u0003)\u001f\u0011\u0005\u0013&\u0001\u0004f]\u000e|G-\u001a\u000b\u0003=)BQaK\u0014A\u0002Y\t\u0011A\u001e\u0005\u0006[=!\tEL\u0001\u0007I\u0016\u001cw\u000eZ3\u0015\u0005=\u0012\u0004cA\u00101-%\u0011\u0011\u0007\t\u0002\u0005'>lW\rC\u0003,Y\u0001\u0007a\u0004")
public final class TEnumFacing
{
    public static Some<EnumFacing> decode(final byte v) {
        return TEnumFacing$.MODULE$.decode(v);
    }
    
    public static byte encode(final EnumFacing v) {
        return TEnumFacing$.MODULE$.encode(v);
    }
    
    public static Option<EnumFacing> toVal(final NBTBase v) {
        return ((ConvertedType<EnumFacing, R>)TEnumFacing$.MODULE$).toVal(v);
    }
    
    public static NBTBase toNBT(final Object p) {
        return ((ConvertedType<EnumFacing, R>)TEnumFacing$.MODULE$).toNBT((EnumFacing)p);
    }
    
    public static int id() {
        return TEnumFacing$.MODULE$.id();
    }
    
    public static Type<Object> encodedType() {
        return ((ConvertedType<T, Object>)TEnumFacing$.MODULE$).encodedType();
    }
}
