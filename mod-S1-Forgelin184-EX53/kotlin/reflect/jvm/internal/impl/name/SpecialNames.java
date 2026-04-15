// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.name;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SpecialNames
{
    public static final Name NO_NAME_PROVIDED;
    public static final Name ROOT_PACKAGE;
    public static final Name DEFAULT_NAME_FOR_COMPANION_OBJECT;
    public static final Name SAFE_IDENTIFIER_FOR_NO_NAME;
    public static final Name ANONYMOUS_FUNCTION;
    
    @NotNull
    public static Name safeIdentifier(@Nullable final Name name) {
        Name name2;
        Name safe_IDENTIFIER_FOR_NO_NAME;
        if (name != null && !name.isSpecial()) {
            name2 = name;
            safe_IDENTIFIER_FOR_NO_NAME = name;
        }
        else {
            name2 = (safe_IDENTIFIER_FOR_NO_NAME = SpecialNames.SAFE_IDENTIFIER_FOR_NO_NAME);
        }
        if (safe_IDENTIFIER_FOR_NO_NAME == null) {
            $$$reportNull$$$0(0);
        }
        return name2;
    }
    
    public static boolean isSafeIdentifier(@NotNull final Name name) {
        if (name == null) {
            $$$reportNull$$$0(1);
        }
        return !name.asString().isEmpty() && !name.isSpecial();
    }
    
    static {
        NO_NAME_PROVIDED = Name.special("<no name provided>");
        ROOT_PACKAGE = Name.special("<root package>");
        DEFAULT_NAME_FOR_COMPANION_OBJECT = Name.identifier("Companion");
        SAFE_IDENTIFIER_FOR_NO_NAME = Name.identifier("no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40");
        ANONYMOUS_FUNCTION = Name.special("<anonymous>");
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 2;
            case 1 -> 3;
        }];
        switch (n) {
            default: {
                array[0] = "kotlin/reflect/jvm/internal/impl/name/SpecialNames";
                break;
            }
            case 1: {
                array[0] = "name";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "safeIdentifier";
                break;
            }
            case 1: {
                array[1] = "kotlin/reflect/jvm/internal/impl/name/SpecialNames";
                break;
            }
        }
        switch (n) {
            case 1: {
                array[2] = "isSafeIdentifier";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "@NotNull method %s.%s must not return null";
            case 1 -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        }, array);
        throw switch (n) {
            default -> new IllegalStateException(format);
            case 1 -> new IllegalArgumentException(format);
        };
    }
}
