// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.nbt.converters;

import net.bdew.lib.nbt.ConvertedType;
import net.bdew.lib.nbt.Type;
import scala.Option;
import net.minecraft.nbt.NBTBase;
import scala.Some;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u00019:Q!\u0001\u0002\t\u00025\t\u0001\u0002\u0016\"p_2,\u0017M\u001c\u0006\u0003\u0007\u0011\t!bY8om\u0016\u0014H/\u001a:t\u0015\t)a!A\u0002oERT!a\u0002\u0005\u0002\u00071L'M\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u0001\u0001C\u0001\b\u0010\u001b\u0005\u0011a!\u0002\t\u0003\u0011\u0003\t\"\u0001\u0003+C_>dW-\u00198\u0014\u0005=\u0011\u0002\u0003B\n\u0015-qi\u0011\u0001B\u0005\u0003+\u0011\u0011QbQ8om\u0016\u0014H/\u001a3UsB,\u0007CA\f\u001b\u001b\u0005A\"\"A\r\u0002\u000bM\u001c\u0017\r\\1\n\u0005mA\"a\u0002\"p_2,\u0017M\u001c\t\u0003/uI!A\b\r\u0003\t\tKH/\u001a\u0005\u0006A=!\t!I\u0001\u0007y%t\u0017\u000e\u001e \u0015\u00035AQaI\b\u0005B\u0011\na!\u001a8d_\u0012,GC\u0001\u000f&\u0011\u00151#\u00051\u0001\u0017\u0003\u00051\b\"\u0002\u0015\u0010\t\u0003J\u0013A\u00023fG>$W\r\u0006\u0002+[A\u0019qc\u000b\f\n\u00051B\"\u0001B*p[\u0016DQAJ\u0014A\u0002q\u0001")
public final class TBoolean
{
    public static Some<Object> decode(final byte v) {
        return TBoolean$.MODULE$.decode(v);
    }
    
    public static byte encode(final boolean v) {
        return TBoolean$.MODULE$.encode(v);
    }
    
    public static Option<Object> toVal(final NBTBase v) {
        return ((ConvertedType<Object, R>)TBoolean$.MODULE$).toVal(v);
    }
    
    public static NBTBase toNBT(final Object p) {
        return ((ConvertedType<Object, R>)TBoolean$.MODULE$).toNBT(p);
    }
    
    public static int id() {
        return TBoolean$.MODULE$.id();
    }
    
    public static Type<Object> encodedType() {
        return ((ConvertedType<T, Object>)TBoolean$.MODULE$).encodedType();
    }
}
