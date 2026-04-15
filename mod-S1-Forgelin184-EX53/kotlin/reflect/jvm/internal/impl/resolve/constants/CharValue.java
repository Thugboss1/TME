// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Arrays;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public final class CharValue extends IntegerValueConstant<Character>
{
    @NotNull
    @Override
    public SimpleType getType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        final SimpleType charType = module.getBuiltIns().getCharType();
        Intrinsics.checkExpressionValueIsNotNull(charType, "module.builtIns.charType");
        return charType;
    }
    
    @NotNull
    @Override
    public String toString() {
        final String s = "\\u%04X ('%s')";
        final Object[] array = { this.getValue(), this.getPrintablePart(this.getValue()) };
        final String s2 = s;
        final Object[] array2 = array;
        final String format = String.format(s2, Arrays.copyOf(array2, array2.length));
        Intrinsics.checkExpressionValueIsNotNull(format, "java.lang.String.format(this, *args)");
        return format;
    }
    
    private final String getPrintablePart(final char c) {
        return switch (c) {
            case '\b' -> "\\b";
            case '\t' -> "\\t";
            case '\n' -> "\\n";
            case '\f' -> "\\f";
            case '\r' -> "\\r";
            default -> this.isPrintableUnicode(c) ? String.valueOf(c) : "?";
        };
    }
    
    private final boolean isPrintableUnicode(final char c) {
        final byte t = (byte)Character.getType(c);
        return t != 0 && t != 13 && t != 14 && t != 15 && t != 16 && t != 18 && t != 19;
    }
    
    public CharValue(final char value) {
        super(value);
    }
}
