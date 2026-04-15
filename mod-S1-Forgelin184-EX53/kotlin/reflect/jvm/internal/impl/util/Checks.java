// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.jvm.functions.Function1;
import java.util.Collection;
import kotlin.text.Regex;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class Checks
{
    @Nullable
    private final Name name;
    @Nullable
    private final Regex regex;
    @Nullable
    private final Collection<Name> nameList;
    @NotNull
    private final Function1<FunctionDescriptor, String> additionalCheck;
    @NotNull
    private final Check[] checks;
    
    public final boolean isApplicable(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        if (this.name != null && (Intrinsics.areEqual(functionDescriptor.getName(), this.name) ^ true)) {
            return false;
        }
        if (this.regex != null) {
            final String string = functionDescriptor.getName().asString();
            Intrinsics.checkExpressionValueIsNotNull(string, "functionDescriptor.name.asString()");
            if (!this.regex.matches(string)) {
                return false;
            }
        }
        return this.nameList == null || this.nameList.contains(functionDescriptor.getName());
    }
    
    @NotNull
    public final CheckResult checkAll(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkParameterIsNotNull(functionDescriptor, "functionDescriptor");
        for (final Check check : this.checks) {
            final String checkResult = check.invoke(functionDescriptor);
            if (checkResult != null) {
                return new CheckResult.IllegalSignature(checkResult);
            }
        }
        final String additionalCheckResult = this.additionalCheck.invoke(functionDescriptor);
        if (additionalCheckResult != null) {
            return new CheckResult.IllegalSignature(additionalCheckResult);
        }
        return CheckResult.SuccessCheck.INSTANCE;
    }
    
    private Checks(final Name name, final Regex regex, final Collection<Name> nameList, final Function1<? super FunctionDescriptor, String> additionalCheck, final Check... checks) {
        this.name = name;
        this.regex = regex;
        this.nameList = nameList;
        this.additionalCheck = (Function1<FunctionDescriptor, String>)additionalCheck;
        this.checks = checks;
    }
    
    public Checks(@NotNull final Name name, @NotNull final Check[] checks, @NotNull final Function1<? super FunctionDescriptor, String> additionalChecks) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(checks, "checks");
        Intrinsics.checkParameterIsNotNull(additionalChecks, "additionalChecks");
        this(name, null, null, additionalChecks, (Check[])Arrays.copyOf(checks, checks.length));
    }
    
    public Checks(@NotNull final Regex regex, @NotNull final Check[] checks, @NotNull final Function1<? super FunctionDescriptor, String> additionalChecks) {
        Intrinsics.checkParameterIsNotNull(regex, "regex");
        Intrinsics.checkParameterIsNotNull(checks, "checks");
        Intrinsics.checkParameterIsNotNull(additionalChecks, "additionalChecks");
        this(null, regex, null, additionalChecks, (Check[])Arrays.copyOf(checks, checks.length));
    }
    
    public Checks(@NotNull final Collection<Name> nameList, @NotNull final Check[] checks, @NotNull final Function1<? super FunctionDescriptor, String> additionalChecks) {
        Intrinsics.checkParameterIsNotNull(nameList, "nameList");
        Intrinsics.checkParameterIsNotNull(checks, "checks");
        Intrinsics.checkParameterIsNotNull(additionalChecks, "additionalChecks");
        this(null, null, nameList, additionalChecks, (Check[])Arrays.copyOf(checks, checks.length));
    }
}
