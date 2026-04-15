// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.JvmField;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

public final class Jsr305State
{
    @NotNull
    private final Lazy description$delegate;
    @NotNull
    private final ReportLevel global;
    @Nullable
    private final ReportLevel migration;
    @NotNull
    private final Map<String, ReportLevel> user;
    private final boolean enableCompatqualCheckerFrameworkAnnotations;
    @JvmField
    @NotNull
    public static final Jsr305State DEFAULT;
    @JvmField
    @NotNull
    public static final Jsr305State DISABLED;
    @JvmField
    @NotNull
    public static final Jsr305State STRICT;
    public static final Companion Companion;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Jsr305State.class), "description", "getDescription()[Ljava/lang/String;")) };
        Companion = new Companion(null);
        DEFAULT = new Jsr305State(ReportLevel.WARN, null, MapsKt__MapsKt.emptyMap(), false, 8, null);
        DISABLED = new Jsr305State(ReportLevel.IGNORE, ReportLevel.IGNORE, MapsKt__MapsKt.emptyMap(), false, 8, null);
        STRICT = new Jsr305State(ReportLevel.STRICT, ReportLevel.STRICT, MapsKt__MapsKt.emptyMap(), false, 8, null);
    }
    
    public final boolean getDisabled() {
        return this == Jsr305State.DISABLED;
    }
    
    @NotNull
    public final ReportLevel getGlobal() {
        return this.global;
    }
    
    @Nullable
    public final ReportLevel getMigration() {
        return this.migration;
    }
    
    @NotNull
    public final Map<String, ReportLevel> getUser() {
        return this.user;
    }
    
    public final boolean getEnableCompatqualCheckerFrameworkAnnotations() {
        return this.enableCompatqualCheckerFrameworkAnnotations;
    }
    
    public Jsr305State(@NotNull final ReportLevel global, @Nullable final ReportLevel migration, @NotNull final Map<String, ? extends ReportLevel> user, final boolean enableCompatqualCheckerFrameworkAnnotations) {
        Intrinsics.checkParameterIsNotNull(global, "global");
        Intrinsics.checkParameterIsNotNull(user, "user");
        this.global = global;
        this.migration = migration;
        this.user = (Map<String, ReportLevel>)user;
        this.enableCompatqualCheckerFrameworkAnnotations = enableCompatqualCheckerFrameworkAnnotations;
        this.description$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new Jsr305State$description.Jsr305State$description$2(this));
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Jsr305State(global=" + this.global + ", migration=" + this.migration + ", user=" + this.user + ", enableCompatqualCheckerFrameworkAnnotations=" + this.enableCompatqualCheckerFrameworkAnnotations + ")";
    }
    
    @Override
    public int hashCode() {
        final ReportLevel global = this.global;
        final int n = ((global != null) ? global.hashCode() : 0) * 31;
        final ReportLevel migration = this.migration;
        final int n2 = (n + ((migration != null) ? migration.hashCode() : 0)) * 31;
        final Map<String, ReportLevel> user = this.user;
        final int n3 = (n2 + ((user != null) ? user.hashCode() : 0)) * 31;
        int enableCompatqualCheckerFrameworkAnnotations;
        if ((enableCompatqualCheckerFrameworkAnnotations = (this.enableCompatqualCheckerFrameworkAnnotations ? 1 : 0)) != 0) {
            enableCompatqualCheckerFrameworkAnnotations = 1;
        }
        return n3 + enableCompatqualCheckerFrameworkAnnotations;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof Jsr305State) {
                final Jsr305State jsr305State = (Jsr305State)o;
                if (Intrinsics.areEqual(this.global, jsr305State.global) && Intrinsics.areEqual(this.migration, jsr305State.migration) && Intrinsics.areEqual(this.user, jsr305State.user) && this.enableCompatqualCheckerFrameworkAnnotations == jsr305State.enableCompatqualCheckerFrameworkAnnotations) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
