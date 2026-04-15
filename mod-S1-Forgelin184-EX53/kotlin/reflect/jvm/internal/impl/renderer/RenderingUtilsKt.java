// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class RenderingUtilsKt
{
    @NotNull
    public static final String render(@NotNull final Name $this$render) {
        Intrinsics.checkParameterIsNotNull($this$render, "$this$render");
        String s;
        if (shouldBeEscaped($this$render)) {
            final StringBuilder sb = new StringBuilder();
            final char c = '`';
            final String string = $this$render.asString();
            Intrinsics.checkExpressionValueIsNotNull(string, "asString()");
            s = sb.append(String.valueOf(c) + string).append('`').toString();
        }
        else {
            Intrinsics.checkExpressionValueIsNotNull(s = $this$render.asString(), "asString()");
        }
        return s;
    }
    
    private static final boolean shouldBeEscaped(@NotNull final Name $this$shouldBeEscaped) {
        if ($this$shouldBeEscaped.isSpecial()) {
            return false;
        }
        final String string2 = $this$shouldBeEscaped.asString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "asString()");
        final String string = string2;
        if (!KeywordStringsGenerated.KEYWORDS.contains(string)) {
            final CharSequence $this$any$iv = string;
            final int $i$f$any = 0;
            final CharSequence charSequence = $this$any$iv;
            int i = 0;
            while (true) {
                while (i < charSequence.length()) {
                    final char it;
                    final char element$iv = it = charSequence.charAt(i);
                    final int n = 0;
                    if (!Character.isLetterOrDigit(it) && it != '_') {
                        final boolean b = true;
                        if (b) {
                            return true;
                        }
                        return false;
                    }
                    else {
                        ++i;
                    }
                }
                final boolean b = false;
                continue;
            }
        }
        return true;
    }
    
    @NotNull
    public static final String render(@NotNull final FqNameUnsafe $this$render) {
        Intrinsics.checkParameterIsNotNull($this$render, "$this$render");
        final List<Name> pathSegments = $this$render.pathSegments();
        Intrinsics.checkExpressionValueIsNotNull(pathSegments, "pathSegments()");
        return renderFqName(pathSegments);
    }
    
    @NotNull
    public static final String renderFqName(@NotNull final List<Name> pathSegments) {
        Intrinsics.checkParameterIsNotNull(pathSegments, "pathSegments");
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder();
        final int n = 0;
        for (final Name element : pathSegments) {
            if ($this$buildString.length() > 0) {
                $this$buildString.append(".");
            }
            $this$buildString.append(render(element));
        }
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
