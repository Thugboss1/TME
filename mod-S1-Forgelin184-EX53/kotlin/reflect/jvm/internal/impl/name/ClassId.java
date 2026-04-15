// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.name;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public final class ClassId
{
    private final FqName packageFqName;
    private final FqName relativeClassName;
    private final boolean local;
    
    @NotNull
    public static ClassId topLevel(@NotNull final FqName topLevelFqName) {
        if (topLevelFqName == null) {
            $$$reportNull$$$0(0);
        }
        return new ClassId(topLevelFqName.parent(), topLevelFqName.shortName());
    }
    
    public ClassId(@NotNull final FqName packageFqName, @NotNull final FqName relativeClassName, final boolean local) {
        if (packageFqName == null) {
            $$$reportNull$$$0(1);
        }
        if (relativeClassName == null) {
            $$$reportNull$$$0(2);
        }
        this.packageFqName = packageFqName;
        assert !relativeClassName.isRoot() : "Class name must not be root: " + packageFqName + (local ? " (local)" : "");
        this.relativeClassName = relativeClassName;
        this.local = local;
    }
    
    public ClassId(@NotNull final FqName packageFqName, @NotNull final Name topLevelName) {
        if (packageFqName == null) {
            $$$reportNull$$$0(3);
        }
        if (topLevelName == null) {
            $$$reportNull$$$0(4);
        }
        this(packageFqName, FqName.topLevel(topLevelName), false);
    }
    
    @NotNull
    public FqName getPackageFqName() {
        final FqName packageFqName = this.packageFqName;
        if (packageFqName == null) {
            $$$reportNull$$$0(5);
        }
        return packageFqName;
    }
    
    @NotNull
    public FqName getRelativeClassName() {
        final FqName relativeClassName = this.relativeClassName;
        if (relativeClassName == null) {
            $$$reportNull$$$0(6);
        }
        return relativeClassName;
    }
    
    @NotNull
    public Name getShortClassName() {
        final Name shortName = this.relativeClassName.shortName();
        if (shortName == null) {
            $$$reportNull$$$0(7);
        }
        return shortName;
    }
    
    public boolean isLocal() {
        return this.local;
    }
    
    @NotNull
    public ClassId createNestedClassId(@NotNull final Name name) {
        if (name == null) {
            $$$reportNull$$$0(8);
        }
        return new ClassId(this.getPackageFqName(), this.relativeClassName.child(name), this.local);
    }
    
    @Nullable
    public ClassId getOuterClassId() {
        final FqName parent = this.relativeClassName.parent();
        return parent.isRoot() ? null : new ClassId(this.getPackageFqName(), parent, this.local);
    }
    
    public boolean isNestedClass() {
        return !this.relativeClassName.parent().isRoot();
    }
    
    @NotNull
    public FqName asSingleFqName() {
        if (this.packageFqName.isRoot()) {
            final FqName relativeClassName = this.relativeClassName;
            if (relativeClassName == null) {
                $$$reportNull$$$0(9);
            }
            return relativeClassName;
        }
        return new FqName(this.packageFqName.asString() + "." + this.relativeClassName.asString());
    }
    
    @NotNull
    public static ClassId fromString(@NotNull final String string) {
        if (string == null) {
            $$$reportNull$$$0(11);
        }
        return fromString(string, false);
    }
    
    @NotNull
    public static ClassId fromString(@NotNull final String string, final boolean isLocal) {
        if (string == null) {
            $$$reportNull$$$0(12);
        }
        final String packageName = StringsKt__StringsKt.substringBeforeLast(string, '/', "").replace('/', '.');
        final String className = StringsKt__StringsKt.substringAfterLast(string, '/', string);
        return new ClassId(new FqName(packageName), new FqName(className), isLocal);
    }
    
    @NotNull
    public String asString() {
        if (this.packageFqName.isRoot()) {
            final String string = this.relativeClassName.asString();
            if (string == null) {
                $$$reportNull$$$0(13);
            }
            return string;
        }
        final String string2 = this.packageFqName.asString().replace('.', '/') + "/" + this.relativeClassName.asString();
        if (string2 == null) {
            $$$reportNull$$$0(14);
        }
        return string2;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ClassId id = (ClassId)o;
        return this.packageFqName.equals(id.packageFqName) && this.relativeClassName.equals(id.relativeClassName) && this.local == id.local;
    }
    
    @Override
    public int hashCode() {
        int result = this.packageFqName.hashCode();
        result = 31 * result + this.relativeClassName.hashCode();
        result = 31 * result + Boolean.valueOf(this.local).hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return this.packageFqName.isRoot() ? ("/" + this.asString()) : this.asString();
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 5,  6,  7,  9,  13,  14 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "topLevelFqName";
                break;
            }
            case 1:
            case 3: {
                array[0] = "packageFqName";
                break;
            }
            case 2: {
                array[0] = "relativeClassName";
                break;
            }
            case 4: {
                array[0] = "topLevelName";
                break;
            }
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14: {
                array[0] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                break;
            }
            case 8: {
                array[0] = "name";
                break;
            }
            case 10: {
                array[0] = "segment";
                break;
            }
            case 11:
            case 12: {
                array[0] = "string";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                break;
            }
            case 5: {
                array[1] = "getPackageFqName";
                break;
            }
            case 6: {
                array[1] = "getRelativeClassName";
                break;
            }
            case 7: {
                array[1] = "getShortClassName";
                break;
            }
            case 9: {
                array[1] = "asSingleFqName";
                break;
            }
            case 13:
            case 14: {
                array[1] = "asString";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "topLevel";
                break;
            }
            case 1:
            case 2:
            case 3:
            case 4: {
                array[2] = "<init>";
                break;
            }
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14: {
                break;
            }
            case 8: {
                array[2] = "createNestedClassId";
                break;
            }
            case 10: {
                array[2] = "startsWith";
                break;
            }
            case 11:
            case 12: {
                array[2] = "fromString";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 5,  6,  7,  9,  13,  14 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 5,  6,  7,  9,  13,  14 -> new IllegalStateException(format);
        };
    }
}
