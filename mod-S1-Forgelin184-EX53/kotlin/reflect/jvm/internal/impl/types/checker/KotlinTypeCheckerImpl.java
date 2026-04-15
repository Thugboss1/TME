// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import org.jetbrains.annotations.NotNull;

public class KotlinTypeCheckerImpl implements KotlinTypeChecker
{
    private final TypeCheckingProcedure procedure;
    
    @NotNull
    public static KotlinTypeChecker withAxioms(@NotNull final TypeConstructorEquality equalityAxioms) {
        if (equalityAxioms == null) {
            $$$reportNull$$$0(0);
        }
        return new KotlinTypeCheckerImpl(new TypeCheckingProcedure(new TypeCheckerProcedureCallbacksImpl() {
            @Override
            public boolean assertEqualTypeConstructors(@NotNull final TypeConstructor constructor1, @NotNull final TypeConstructor constructor2) {
                if (constructor1 == null) {
                    $$$reportNull$$$0(0);
                }
                if (constructor2 == null) {
                    $$$reportNull$$$0(1);
                }
                return constructor1.equals(constructor2) || equalityAxioms.equals(constructor1, constructor2);
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] array = new Object[3];
                switch (n) {
                    default: {
                        array[0] = "constructor1";
                        break;
                    }
                    case 1: {
                        array[0] = "constructor2";
                        break;
                    }
                }
                array[1] = "kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeCheckerImpl$1";
                array[2] = "assertEqualTypeConstructors";
                throw new IllegalArgumentException(String.format(s, array));
            }
        }));
    }
    
    protected KotlinTypeCheckerImpl(@NotNull final TypeCheckingProcedure procedure) {
        if (procedure == null) {
            $$$reportNull$$$0(1);
        }
        this.procedure = procedure;
    }
    
    @Override
    public boolean isSubtypeOf(@NotNull final KotlinType subtype, @NotNull final KotlinType supertype) {
        if (subtype == null) {
            $$$reportNull$$$0(2);
        }
        if (supertype == null) {
            $$$reportNull$$$0(3);
        }
        return this.procedure.isSubtypeOf(subtype, supertype);
    }
    
    @Override
    public boolean equalTypes(@NotNull final KotlinType a, @NotNull final KotlinType b) {
        if (a == null) {
            $$$reportNull$$$0(4);
        }
        if (b == null) {
            $$$reportNull$$$0(5);
        }
        return this.procedure.equalTypes(a, b);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] array = new Object[3];
        switch (n) {
            default: {
                array[0] = "equalityAxioms";
                break;
            }
            case 1: {
                array[0] = "procedure";
                break;
            }
            case 2: {
                array[0] = "subtype";
                break;
            }
            case 3: {
                array[0] = "supertype";
                break;
            }
            case 4: {
                array[0] = "a";
                break;
            }
            case 5: {
                array[0] = "b";
                break;
            }
        }
        array[1] = "kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeCheckerImpl";
        switch (n) {
            default: {
                array[2] = "withAxioms";
                break;
            }
            case 1: {
                array[2] = "<init>";
                break;
            }
            case 2:
            case 3: {
                array[2] = "isSubtypeOf";
                break;
            }
            case 4:
            case 5: {
                array[2] = "equalTypes";
                break;
            }
        }
        throw new IllegalArgumentException(String.format(s, array));
    }
}
