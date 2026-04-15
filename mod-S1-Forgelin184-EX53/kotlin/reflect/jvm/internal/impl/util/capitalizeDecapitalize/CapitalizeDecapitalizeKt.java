// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize;

import kotlin.TypeCastException;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class CapitalizeDecapitalizeKt
{
    @NotNull
    public static final String decapitalizeSmartForCompiler(@NotNull final String $this$decapitalizeSmartForCompiler, final boolean asciiOnly) {
        Intrinsics.checkParameterIsNotNull($this$decapitalizeSmartForCompiler, "$this$decapitalizeSmartForCompiler");
        if ($this$decapitalizeSmartForCompiler.length() == 0 || !isUpperCaseCharAt($this$decapitalizeSmartForCompiler, 0, asciiOnly)) {
            return $this$decapitalizeSmartForCompiler;
        }
        if ($this$decapitalizeSmartForCompiler.length() == 1 || !isUpperCaseCharAt($this$decapitalizeSmartForCompiler, 1, asciiOnly)) {
            return asciiOnly ? decapitalizeAsciiOnly($this$decapitalizeSmartForCompiler) : StringsKt__StringsJVMKt.decapitalize($this$decapitalizeSmartForCompiler);
        }
        final Iterable $this$firstOrNull$iv = StringsKt__StringsKt.getIndices($this$decapitalizeSmartForCompiler);
        final int $i$f$firstOrNull = 0;
        while (true) {
            for (final Object element$iv : $this$firstOrNull$iv) {
                final int it = ((Number)element$iv).intValue();
                final int n = 0;
                if (!isUpperCaseCharAt($this$decapitalizeSmartForCompiler, it, asciiOnly)) {
                    final Object o = element$iv;
                    final Integer n2 = (Integer)o;
                    if (n2 != null) {
                        final int secondWordStart = n2 - 1;
                        final StringBuilder sb = new StringBuilder();
                        final int n3 = 0;
                        final StringBuilder sb2 = sb;
                        final String substring = $this$decapitalizeSmartForCompiler.substring(n3, secondWordStart);
                        Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)");
                        final StringBuilder append = sb2.append(toLowerCase(substring, asciiOnly));
                        final String substring2 = $this$decapitalizeSmartForCompiler.substring(secondWordStart);
                        Intrinsics.checkExpressionValueIsNotNull(substring2, "(this as java.lang.String).substring(startIndex)");
                        return append.append(substring2).toString();
                    }
                    return toLowerCase($this$decapitalizeSmartForCompiler, asciiOnly);
                }
            }
            final Object o = null;
            continue;
        }
    }
    
    private static final boolean isUpperCaseCharAt(@NotNull final String $this$isUpperCaseCharAt, final int index, final boolean asciiOnly) {
        final char c = $this$isUpperCaseCharAt.charAt(index);
        boolean upperCase;
        if (asciiOnly) {
            final char c2 = 'Z';
            final char c3 = 'A';
            final char c4 = c;
            if (c3 <= c4) {
                if (c2 >= c4) {
                    upperCase = true;
                    return upperCase;
                }
            }
            upperCase = false;
        }
        else {
            upperCase = Character.isUpperCase(c);
        }
        return upperCase;
    }
    
    private static final String toLowerCase(final String string, final boolean asciiOnly) {
        String s;
        if (asciiOnly) {
            s = toLowerCaseAsciiOnly(string);
        }
        else {
            if (string == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            Intrinsics.checkExpressionValueIsNotNull(s = string.toLowerCase(), "(this as java.lang.String).toLowerCase()");
        }
        return s;
    }
    
    @NotNull
    public static final String capitalizeAsciiOnly(@NotNull final String $this$capitalizeAsciiOnly) {
        Intrinsics.checkParameterIsNotNull($this$capitalizeAsciiOnly, "$this$capitalizeAsciiOnly");
        if ($this$capitalizeAsciiOnly.length() == 0) {
            return $this$capitalizeAsciiOnly;
        }
        final char c = $this$capitalizeAsciiOnly.charAt(0);
        final char c2 = 'z';
        final char c3 = 'a';
        final char c4 = c;
        if (c3 <= c4) {
            if (c2 >= c4) {
                final char upperCase = Character.toUpperCase(c);
                final String substring = $this$capitalizeAsciiOnly.substring(1);
                Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.String).substring(startIndex)");
                return String.valueOf(upperCase) + substring;
            }
        }
        return $this$capitalizeAsciiOnly;
    }
    
    @NotNull
    public static final String decapitalizeAsciiOnly(@NotNull final String $this$decapitalizeAsciiOnly) {
        Intrinsics.checkParameterIsNotNull($this$decapitalizeAsciiOnly, "$this$decapitalizeAsciiOnly");
        if ($this$decapitalizeAsciiOnly.length() == 0) {
            return $this$decapitalizeAsciiOnly;
        }
        final char c = $this$decapitalizeAsciiOnly.charAt(0);
        final char c2 = 'Z';
        final char c3 = 'A';
        final char c4 = c;
        if (c3 <= c4) {
            if (c2 >= c4) {
                final char lowerCase = Character.toLowerCase(c);
                final String substring = $this$decapitalizeAsciiOnly.substring(1);
                Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.String).substring(startIndex)");
                return String.valueOf(lowerCase) + substring;
            }
        }
        return $this$decapitalizeAsciiOnly;
    }
    
    @NotNull
    public static final String toLowerCaseAsciiOnly(@NotNull final String $this$toLowerCaseAsciiOnly) {
        Intrinsics.checkParameterIsNotNull($this$toLowerCaseAsciiOnly, "$this$toLowerCaseAsciiOnly");
        final StringBuilder builder = new StringBuilder($this$toLowerCaseAsciiOnly.length());
        for (int length = $this$toLowerCaseAsciiOnly.length(), i = 0; i < length; ++i) {
            final char c = $this$toLowerCaseAsciiOnly.charAt(i);
            final StringBuilder sb = builder;
            final char c2 = 'Z';
            final char c3 = 'A';
            final char c4 = c;
            char lowerCase = '\0';
            Label_0088: {
                if (c3 <= c4) {
                    if (c2 >= c4) {
                        lowerCase = Character.toLowerCase(c);
                        break Label_0088;
                    }
                }
                lowerCase = c;
            }
            sb.append(lowerCase);
        }
        final String string = builder.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "builder.toString()");
        return string;
    }
}
