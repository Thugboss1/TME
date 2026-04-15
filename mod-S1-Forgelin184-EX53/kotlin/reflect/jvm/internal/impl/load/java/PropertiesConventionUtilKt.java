// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin._Assertions;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class PropertiesConventionUtilKt
{
    @Nullable
    public static final Name propertyNameByGetMethodName(@NotNull final Name methodName) {
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        Name name;
        if ((name = propertyNameFromAccessorMethodName$default(methodName, "get", false, null, 12, null)) == null) {
            name = propertyNameFromAccessorMethodName$default(methodName, "is", false, null, 8, null);
        }
        return name;
    }
    
    @Nullable
    public static final Name propertyNameBySetMethodName(@NotNull final Name methodName, final boolean withIsPrefix) {
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        return propertyNameFromAccessorMethodName$default(methodName, "set", false, withIsPrefix ? "is" : null, 4, null);
    }
    
    @NotNull
    public static final List<Name> propertyNamesBySetMethodName(@NotNull final Name methodName) {
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        return CollectionsKt__CollectionsKt.listOfNotNull(new Name[] { propertyNameBySetMethodName(methodName, false), propertyNameBySetMethodName(methodName, true) });
    }
    
    private static final Name propertyNameFromAccessorMethodName(final Name methodName, final String prefix, final boolean removePrefix, final String addPrefix) {
        if (methodName.isSpecial()) {
            return null;
        }
        final String identifier2 = methodName.getIdentifier();
        Intrinsics.checkExpressionValueIsNotNull(identifier2, "methodName.identifier");
        final String identifier = identifier2;
        if (!StringsKt__StringsJVMKt.startsWith$default(identifier, prefix, false, 2, null)) {
            return null;
        }
        if (identifier.length() == prefix.length()) {
            return null;
        }
        final char c = 'z';
        final char c2 = 'a';
        final char char1 = identifier.charAt(prefix.length());
        if (c2 <= char1) {
            if (c >= char1) {
                return null;
            }
        }
        if (addPrefix != null) {
            if (_Assertions.ENABLED && !removePrefix) {
                throw new AssertionError((Object)"Assertion failed");
            }
            return Name.identifier(addPrefix + StringsKt__StringsKt.removePrefix(identifier, prefix));
        }
        else {
            if (!removePrefix) {
                return methodName;
            }
            final String name = CapitalizeDecapitalizeKt.decapitalizeSmartForCompiler(StringsKt__StringsKt.removePrefix(identifier, prefix), true);
            if (!Name.isValidIdentifier(name)) {
                return null;
            }
            return Name.identifier(name);
        }
    }
    
    static /* synthetic */ Name propertyNameFromAccessorMethodName$default(final Name methodName, final String prefix, boolean removePrefix, String addPrefix, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            removePrefix = true;
        }
        if ((n & 0x8) != 0x0) {
            addPrefix = null;
        }
        return propertyNameFromAccessorMethodName(methodName, prefix, removePrefix, addPrefix);
    }
    
    @NotNull
    public static final List<Name> getPropertyNamesCandidatesByAccessorName(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        final String string = name.asString();
        Intrinsics.checkExpressionValueIsNotNull(string, "name.asString()");
        final String nameAsString = string;
        if (JvmAbi.isGetterName(nameAsString)) {
            return CollectionsKt__CollectionsKt.listOfNotNull(propertyNameByGetMethodName(name));
        }
        if (JvmAbi.isSetterName(nameAsString)) {
            return propertyNamesBySetMethodName(name);
        }
        return BuiltinSpecialProperties.INSTANCE.getPropertyNameCandidatesBySpecialGetterName(name);
    }
}
