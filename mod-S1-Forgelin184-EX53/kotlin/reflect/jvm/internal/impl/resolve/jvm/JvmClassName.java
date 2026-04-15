// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public class JvmClassName
{
    private final String internalName;
    private FqName fqName;
    
    @NotNull
    public static JvmClassName byInternalName(@NotNull final String internalName) {
        if (internalName == null) {
            $$$reportNull$$$0(0);
        }
        return new JvmClassName(internalName);
    }
    
    @NotNull
    public static JvmClassName byClassId(@NotNull final ClassId classId) {
        if (classId == null) {
            $$$reportNull$$$0(1);
        }
        final FqName packageFqName = classId.getPackageFqName();
        final String relativeClassName = classId.getRelativeClassName().asString().replace('.', '$');
        return packageFqName.isRoot() ? new JvmClassName(relativeClassName) : new JvmClassName(packageFqName.asString().replace('.', '/') + "/" + relativeClassName);
    }
    
    @NotNull
    public static JvmClassName byFqNameWithoutInnerClasses(@NotNull final FqName fqName) {
        if (fqName == null) {
            $$$reportNull$$$0(2);
        }
        final JvmClassName r = new JvmClassName(fqName.asString().replace('.', '/'));
        r.fqName = fqName;
        final JvmClassName jvmClassName = r;
        if (jvmClassName == null) {
            $$$reportNull$$$0(3);
        }
        return jvmClassName;
    }
    
    private JvmClassName(@NotNull final String internalName) {
        if (internalName == null) {
            $$$reportNull$$$0(5);
        }
        this.internalName = internalName;
    }
    
    @NotNull
    public FqName getFqNameForTopLevelClassMaybeWithDollars() {
        return new FqName(this.internalName.replace('/', '.'));
    }
    
    @NotNull
    public FqName getPackageFqName() {
        final int lastSlash = this.internalName.lastIndexOf("/");
        if (lastSlash == -1) {
            final FqName root = FqName.ROOT;
            if (root == null) {
                $$$reportNull$$$0(7);
            }
            return root;
        }
        return new FqName(this.internalName.substring(0, lastSlash).replace('/', '.'));
    }
    
    @NotNull
    public String getInternalName() {
        final String internalName = this.internalName;
        if (internalName == null) {
            $$$reportNull$$$0(8);
        }
        return internalName;
    }
    
    @Override
    public String toString() {
        return this.internalName;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.internalName.equals(((JvmClassName)o).internalName));
    }
    
    @Override
    public int hashCode() {
        return this.internalName.hashCode();
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 3,  6,  7,  8 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "internalName";
                break;
            }
            case 1: {
                array[0] = "classId";
                break;
            }
            case 2:
            case 4: {
                array[0] = "fqName";
                break;
            }
            case 3:
            case 6:
            case 7:
            case 8: {
                array[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            }
            case 3: {
                array[1] = "byFqNameWithoutInnerClasses";
                break;
            }
            case 6: {
                array[1] = "getFqNameForClassNameWithoutDollars";
                break;
            }
            case 7: {
                array[1] = "getPackageFqName";
                break;
            }
            case 8: {
                array[1] = "getInternalName";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "byInternalName";
                break;
            }
            case 1: {
                array[2] = "byClassId";
                break;
            }
            case 2:
            case 4: {
                array[2] = "byFqNameWithoutInnerClasses";
                break;
            }
            case 3:
            case 6:
            case 7:
            case 8: {
                break;
            }
            case 5: {
                array[2] = "<init>";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 3,  6,  7,  8 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 3,  6,  7,  8 -> new IllegalStateException(format);
        };
    }
}
