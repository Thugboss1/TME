// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.covers;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import scala.Option;
import net.minecraft.block.state.IBlockState;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001E:Q!\u0001\u0002\t\u0002-\tabQ8wKJ\u001c\bK]8qKJ$\u0018P\u0003\u0002\u0004\t\u000511m\u001c<feNT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001\u0001C\u0001\u0007\u000e\u001b\u0005\u0011a!\u0002\b\u0003\u0011\u0003y!AD\"pm\u0016\u00148\u000f\u0015:pa\u0016\u0014H/_\n\u0003\u001bA\u00012!\u0005\u000b\u0017\u001b\u0005\u0011\"BA\n\u0005\u0003!\u0001(o\u001c9feRL\u0018BA\u000b\u0013\u0005Y\u0019\u0016.\u001c9mKVsG.[:uK\u0012\u0004&o\u001c9feRL\b\u0003B\f\u001eA!r!\u0001G\u000e\u000e\u0003eQ\u0011AG\u0001\u0006g\u000e\fG.Y\u0005\u00039e\ta\u0001\u0015:fI\u00164\u0017B\u0001\u0010 \u0005\ri\u0015\r\u001d\u0006\u00039e\u0001\"!\t\u0014\u000e\u0003\tR!a\t\u0013\u0002\tU$\u0018\u000e\u001c\u0006\u0003K!\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005\u001d\u0012#AC#ok64\u0015mY5oOB\u0011\u0011\u0006L\u0007\u0002U)\u00111\u0006J\u0001\u0005SR,W.\u0003\u0002.U\tI\u0011\n^3n'R\f7m\u001b\u0005\u0006_5!\t\u0001M\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003-\u0001")
public final class CoversProperty
{
    public static Option<Map<EnumFacing, ItemStack>> get(final IBlockState state) {
        return CoversProperty$.MODULE$.get(state);
    }
    
    public static boolean isValid(final Object value) {
        return CoversProperty$.MODULE$.isValid((Map<EnumFacing, ItemStack>)value);
    }
    
    public static String valueToString(final Object value) {
        return CoversProperty$.MODULE$.valueToString((Map<EnumFacing, ItemStack>)value);
    }
    
    public static String getName() {
        return CoversProperty$.MODULE$.getName();
    }
    
    public static Class<Map<EnumFacing, ItemStack>> getType() {
        return CoversProperty$.MODULE$.getType();
    }
    
    public static String name() {
        return CoversProperty$.MODULE$.name();
    }
}
