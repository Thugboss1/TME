// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

public class TypeProjectionImpl extends TypeProjectionBase
{
    private final Variance projection;
    private final KotlinType type;
    
    public TypeProjectionImpl(@NotNull final Variance projection, @NotNull final KotlinType type) {
        if (projection == null) {
            $$$reportNull$$$0(0);
        }
        if (type == null) {
            $$$reportNull$$$0(1);
        }
        this.projection = projection;
        this.type = type;
    }
    
    public TypeProjectionImpl(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(2);
        }
        this(Variance.INVARIANT, type);
    }
    
    @NotNull
    @Override
    public Variance getProjectionKind() {
        final Variance projection = this.projection;
        if (projection == null) {
            $$$reportNull$$$0(3);
        }
        return projection;
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        final KotlinType type = this.type;
        if (type == null) {
            $$$reportNull$$$0(4);
        }
        return type;
    }
    
    @Override
    public boolean isStarProjection() {
        return false;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 3,  4 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "projection";
                break;
            }
            case 1:
            case 2: {
                array[0] = "type";
                break;
            }
            case 3:
            case 4: {
                array[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            }
            case 3: {
                array[1] = "getProjectionKind";
                break;
            }
            case 4: {
                array[1] = "getType";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 3:
            case 4: {
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 3,  4 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 3,  4 -> new IllegalStateException(format);
        };
    }
}
