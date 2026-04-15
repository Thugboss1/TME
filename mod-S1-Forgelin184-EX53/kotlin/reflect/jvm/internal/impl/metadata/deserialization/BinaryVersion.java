// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function1;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public abstract class BinaryVersion
{
    private final int major;
    private final int minor;
    private final int patch;
    @NotNull
    private final List<Integer> rest;
    private final int[] numbers;
    public static final Companion Companion;
    
    public final int getMajor() {
        return this.major;
    }
    
    public final int getMinor() {
        return this.minor;
    }
    
    @NotNull
    public final int[] toArray() {
        return this.numbers;
    }
    
    protected final boolean isCompatibleTo(@NotNull final BinaryVersion ourVersion) {
        Intrinsics.checkParameterIsNotNull(ourVersion, "ourVersion");
        return (this.major == 0) ? (ourVersion.major == 0 && this.minor == ourVersion.minor) : (this.major == ourVersion.major && this.minor <= ourVersion.minor);
    }
    
    public final boolean isAtLeast(@NotNull final BinaryVersion version) {
        Intrinsics.checkParameterIsNotNull(version, "version");
        return this.isAtLeast(version.major, version.minor, version.patch);
    }
    
    public final boolean isAtLeast(final int major, final int minor, final int patch) {
        return this.major > major || (this.major >= major && (this.minor > minor || (this.minor >= minor && this.patch >= patch)));
    }
    
    @NotNull
    @Override
    public String toString() {
        final int[] $this$takeWhile$iv = this.toArray();
        final int $i$f$takeWhile = 0;
        final ArrayList list$iv = new ArrayList();
        for (final int it : $this$takeWhile$iv) {
            final int item$iv = it;
            final int n = 0;
            if (it == -1) {
                break;
            }
            list$iv.add(item$iv);
        }
        final List versions = list$iv;
        return versions.isEmpty() ? "unknown" : CollectionsKt___CollectionsKt.joinToString$default(versions, ".", null, null, 0, null, null, 62, null);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other != null && Intrinsics.areEqual(this.getClass(), other.getClass()) && this.major == ((BinaryVersion)other).major && this.minor == ((BinaryVersion)other).minor && this.patch == ((BinaryVersion)other).patch && Intrinsics.areEqual(this.rest, ((BinaryVersion)other).rest);
    }
    
    @Override
    public int hashCode() {
        int result = this.major;
        result += 31 * result + this.minor;
        result += 31 * result + this.patch;
        result += 31 * result + this.rest.hashCode();
        return result;
    }
    
    public BinaryVersion(@NotNull final int... numbers) {
        Intrinsics.checkParameterIsNotNull(numbers, "numbers");
        this.numbers = numbers;
        final Integer orNull = ArraysKt___ArraysKt.getOrNull(this.numbers, 0);
        this.major = ((orNull != null) ? orNull : -1);
        final Integer orNull2 = ArraysKt___ArraysKt.getOrNull(this.numbers, 1);
        this.minor = ((orNull2 != null) ? orNull2 : -1);
        final Integer orNull3 = ArraysKt___ArraysKt.getOrNull(this.numbers, 2);
        this.patch = ((orNull3 != null) ? orNull3 : -1);
        this.rest = ((this.numbers.length > 3) ? CollectionsKt___CollectionsKt.toList((Iterable<? extends Integer>)ArraysKt___ArraysJvmKt.asList(this.numbers).subList(3, this.numbers.length)) : CollectionsKt__CollectionsKt.emptyList());
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
