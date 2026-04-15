// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.connected;

import net.minecraft.util.math.Vec3i;
import scala.collection.immutable.Map;
import scala.Option;
import net.minecraft.block.state.IBlockState;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001I:Q!\u0001\u0002\t\u00025\t1cQ8o]\u0016\u001cG/[8ogB\u0013x\u000e]3sifT!a\u0001\u0003\u0002\u0013\r|gN\\3di\u0016$'BA\u0003\u0007\u0003\u0019\u0011XM\u001c3fe*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0001\"AD\b\u000e\u0003\t1Q\u0001\u0005\u0002\t\u0002E\u00111cQ8o]\u0016\u001cG/[8ogB\u0013x\u000e]3sif\u001c\"a\u0004\n\u0011\u0007M1\u0002$D\u0001\u0015\u0015\t)b!\u0001\u0005qe>\u0004XM\u001d;z\u0013\t9BC\u0001\fTS6\u0004H.Z+oY&\u001cH/\u001a3Qe>\u0004XM\u001d;z!\u0011IrD\t\u0017\u000f\u0005iiR\"A\u000e\u000b\u0003q\tQa]2bY\u0006L!AH\u000e\u0002\rA\u0013X\rZ3g\u0013\t\u0001\u0013EA\u0002NCBT!AH\u000e\u0011\u0005\rRS\"\u0001\u0013\u000b\u0005\u00152\u0013\u0001B7bi\"T!a\n\u0015\u0002\tU$\u0018\u000e\u001c\u0006\u0003S)\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005-\"#!\u0002,fGNJ\u0007C\u0001\u000e.\u0013\tq3DA\u0004C_>dW-\u00198\t\u000bAzA\u0011A\u0019\u0002\rqJg.\u001b;?)\u0005i\u0001")
public final class ConnectionsProperty
{
    public static Option<Map<Vec3i, Object>> get(final IBlockState state) {
        return ConnectionsProperty$.MODULE$.get(state);
    }
    
    public static boolean isValid(final Object value) {
        return ConnectionsProperty$.MODULE$.isValid((Map<Vec3i, Object>)value);
    }
    
    public static String valueToString(final Object value) {
        return ConnectionsProperty$.MODULE$.valueToString((Map<Vec3i, Object>)value);
    }
    
    public static String getName() {
        return ConnectionsProperty$.MODULE$.getName();
    }
    
    public static Class<Map<Vec3i, Object>> getType() {
        return ConnectionsProperty$.MODULE$.getType();
    }
    
    public static String name() {
        return ConnectionsProperty$.MODULE$.name();
    }
}
