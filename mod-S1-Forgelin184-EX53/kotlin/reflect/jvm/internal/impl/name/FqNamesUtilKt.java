// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.name;

import org.jetbrains.annotations.Nullable;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class FqNamesUtilKt
{
    public static final boolean isSubpackageOf(@NotNull final FqName $this$isSubpackageOf, @NotNull final FqName packageName) {
        Intrinsics.checkParameterIsNotNull($this$isSubpackageOf, "$this$isSubpackageOf");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        boolean subpackage;
        if (Intrinsics.areEqual($this$isSubpackageOf, packageName)) {
            subpackage = true;
        }
        else if (packageName.isRoot()) {
            subpackage = true;
        }
        else {
            final String string = $this$isSubpackageOf.asString();
            Intrinsics.checkExpressionValueIsNotNull(string, "this.asString()");
            final String string2 = packageName.asString();
            Intrinsics.checkExpressionValueIsNotNull(string2, "packageName.asString()");
            subpackage = isSubpackageOf(string, string2);
        }
        return subpackage;
    }
    
    private static final boolean isSubpackageOf(final String subpackageNameStr, final String packageNameStr) {
        return StringsKt__StringsJVMKt.startsWith$default(subpackageNameStr, packageNameStr, false, 2, null) && subpackageNameStr.charAt(packageNameStr.length()) == '.';
    }
    
    @NotNull
    public static final FqName tail(@NotNull final FqName $this$tail, @NotNull final FqName prefix) {
        Intrinsics.checkParameterIsNotNull($this$tail, "$this$tail");
        Intrinsics.checkParameterIsNotNull(prefix, "prefix");
        FqName root;
        if (!isSubpackageOf($this$tail, prefix) || prefix.isRoot()) {
            root = $this$tail;
        }
        else if (Intrinsics.areEqual($this$tail, prefix)) {
            Intrinsics.checkExpressionValueIsNotNull(root = FqName.ROOT, "FqName.ROOT");
        }
        else {
            final String string = $this$tail.asString();
            Intrinsics.checkExpressionValueIsNotNull(string, "asString()");
            final String s = string;
            final int n = prefix.asString().length() + 1;
            final String s2 = s;
            if (s2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            final String substring = s2.substring(n);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.String).substring(startIndex)");
            root = new FqName(substring);
        }
        return root;
    }
    
    public static final boolean isValidJavaFqName(@Nullable final String qualifiedName) {
        if (qualifiedName == null) {
            return false;
        }
        State state = State.BEGINNING;
        for (int length = qualifiedName.length(), i = 0; i < length; ++i) {
            final char c = qualifiedName.charAt(i);
            switch (FqNamesUtilKt$WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                case 1:
                case 2: {
                    if (!Character.isJavaIdentifierPart(c)) {
                        return false;
                    }
                    state = State.MIDDLE;
                    break;
                }
                case 3: {
                    if (c == '.') {
                        state = State.AFTER_DOT;
                        break;
                    }
                    if (!Character.isJavaIdentifierPart(c)) {
                        return false;
                    }
                    break;
                }
            }
        }
        return state != State.AFTER_DOT;
    }
}
