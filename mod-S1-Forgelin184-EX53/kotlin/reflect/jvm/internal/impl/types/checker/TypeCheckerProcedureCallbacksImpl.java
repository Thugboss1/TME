// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

class TypeCheckerProcedureCallbacksImpl implements TypeCheckingProcedureCallbacks
{
    @Override
    public boolean assertEqualTypes(@NotNull final KotlinType a, @NotNull final KotlinType b, @NotNull final TypeCheckingProcedure typeCheckingProcedure) {
        if (a == null) {
            $$$reportNull$$$0(0);
        }
        if (b == null) {
            $$$reportNull$$$0(1);
        }
        if (typeCheckingProcedure == null) {
            $$$reportNull$$$0(2);
        }
        return typeCheckingProcedure.equalTypes(a, b);
    }
    
    @Override
    public boolean assertEqualTypeConstructors(@NotNull final TypeConstructor a, @NotNull final TypeConstructor b) {
        if (a == null) {
            $$$reportNull$$$0(3);
        }
        if (b == null) {
            $$$reportNull$$$0(4);
        }
        return a.equals(b);
    }
    
    @Override
    public boolean assertSubtype(@NotNull final KotlinType subtype, @NotNull final KotlinType supertype, @NotNull final TypeCheckingProcedure typeCheckingProcedure) {
        if (subtype == null) {
            $$$reportNull$$$0(5);
        }
        if (supertype == null) {
            $$$reportNull$$$0(6);
        }
        if (typeCheckingProcedure == null) {
            $$$reportNull$$$0(7);
        }
        return typeCheckingProcedure.isSubtypeOf(subtype, supertype);
    }
    
    @Override
    public boolean capture(@NotNull final KotlinType type, @NotNull final TypeProjection typeProjection) {
        if (type == null) {
            $$$reportNull$$$0(8);
        }
        if (typeProjection == null) {
            $$$reportNull$$$0(9);
        }
        return false;
    }
    
    @Override
    public boolean noCorrespondingSupertype(@NotNull final KotlinType subtype, @NotNull final KotlinType supertype) {
        if (subtype == null) {
            $$$reportNull$$$0(10);
        }
        if (supertype == null) {
            $$$reportNull$$$0(11);
        }
        return false;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] array = new Object[3];
        switch (n) {
            default: {
                array[0] = "a";
                break;
            }
            case 1:
            case 4: {
                array[0] = "b";
                break;
            }
            case 2:
            case 7: {
                array[0] = "typeCheckingProcedure";
                break;
            }
            case 5:
            case 10: {
                array[0] = "subtype";
                break;
            }
            case 6:
            case 11: {
                array[0] = "supertype";
                break;
            }
            case 8: {
                array[0] = "type";
                break;
            }
            case 9: {
                array[0] = "typeProjection";
                break;
            }
        }
        array[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (n) {
            default: {
                array[2] = "assertEqualTypes";
                break;
            }
            case 3:
            case 4: {
                array[2] = "assertEqualTypeConstructors";
                break;
            }
            case 5:
            case 6:
            case 7: {
                array[2] = "assertSubtype";
                break;
            }
            case 8:
            case 9: {
                array[2] = "capture";
                break;
            }
            case 10:
            case 11: {
                array[2] = "noCorrespondingSupertype";
                break;
            }
        }
        throw new IllegalArgumentException(String.format(s, array));
    }
}
