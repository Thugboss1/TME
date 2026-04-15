// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.name;

import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class FqName
{
    public static final FqName ROOT;
    @NotNull
    private final FqNameUnsafe fqName;
    private transient FqName parent;
    
    public FqName(@NotNull final String fqName) {
        if (fqName == null) {
            $$$reportNull$$$0(1);
        }
        this.fqName = new FqNameUnsafe(fqName, this);
    }
    
    public FqName(@NotNull final FqNameUnsafe fqName) {
        if (fqName == null) {
            $$$reportNull$$$0(2);
        }
        this.fqName = fqName;
    }
    
    private FqName(@NotNull final FqNameUnsafe fqName, final FqName parent) {
        if (fqName == null) {
            $$$reportNull$$$0(3);
        }
        this.fqName = fqName;
        this.parent = parent;
    }
    
    @NotNull
    public String asString() {
        final String string = this.fqName.asString();
        if (string == null) {
            $$$reportNull$$$0(4);
        }
        return string;
    }
    
    @NotNull
    public FqNameUnsafe toUnsafe() {
        final FqNameUnsafe fqName = this.fqName;
        if (fqName == null) {
            $$$reportNull$$$0(5);
        }
        return fqName;
    }
    
    public boolean isRoot() {
        return this.fqName.isRoot();
    }
    
    @NotNull
    public FqName parent() {
        if (this.parent != null) {
            final FqName parent = this.parent;
            if (parent == null) {
                $$$reportNull$$$0(6);
            }
            return parent;
        }
        if (this.isRoot()) {
            throw new IllegalStateException("root");
        }
        this.parent = new FqName(this.fqName.parent());
        final FqName parent2 = this.parent;
        if (parent2 == null) {
            $$$reportNull$$$0(7);
        }
        return parent2;
    }
    
    @NotNull
    public FqName child(@NotNull final Name name) {
        if (name == null) {
            $$$reportNull$$$0(8);
        }
        return new FqName(this.fqName.child(name), this);
    }
    
    @NotNull
    public Name shortName() {
        final Name shortName = this.fqName.shortName();
        if (shortName == null) {
            $$$reportNull$$$0(9);
        }
        return shortName;
    }
    
    @NotNull
    public Name shortNameOrSpecial() {
        final Name shortNameOrSpecial = this.fqName.shortNameOrSpecial();
        if (shortNameOrSpecial == null) {
            $$$reportNull$$$0(10);
        }
        return shortNameOrSpecial;
    }
    
    @NotNull
    public List<Name> pathSegments() {
        final List<Name> pathSegments = this.fqName.pathSegments();
        if (pathSegments == null) {
            $$$reportNull$$$0(11);
        }
        return pathSegments;
    }
    
    public boolean startsWith(@NotNull final Name segment) {
        if (segment == null) {
            $$$reportNull$$$0(12);
        }
        return this.fqName.startsWith(segment);
    }
    
    @NotNull
    public static FqName topLevel(@NotNull final Name shortName) {
        if (shortName == null) {
            $$$reportNull$$$0(13);
        }
        return new FqName(FqNameUnsafe.topLevel(shortName));
    }
    
    @Override
    public String toString() {
        return this.fqName.toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FqName)) {
            return false;
        }
        final FqName otherFqName = (FqName)o;
        return this.fqName.equals(otherFqName.fqName);
    }
    
    @Override
    public int hashCode() {
        return this.fqName.hashCode();
    }
    
    static {
        ROOT = new FqName("");
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 4,  5,  6,  7,  9,  10,  11 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "names";
                break;
            }
            case 1:
            case 2:
            case 3: {
                array[0] = "fqName";
                break;
            }
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11: {
                array[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            }
            case 8: {
                array[0] = "name";
                break;
            }
            case 12: {
                array[0] = "segment";
                break;
            }
            case 13: {
                array[0] = "shortName";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            }
            case 4: {
                array[1] = "asString";
                break;
            }
            case 5: {
                array[1] = "toUnsafe";
                break;
            }
            case 6:
            case 7: {
                array[1] = "parent";
                break;
            }
            case 9: {
                array[1] = "shortName";
                break;
            }
            case 10: {
                array[1] = "shortNameOrSpecial";
                break;
            }
            case 11: {
                array[1] = "pathSegments";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "fromSegments";
                break;
            }
            case 1:
            case 2:
            case 3: {
                array[2] = "<init>";
                break;
            }
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11: {
                break;
            }
            case 8: {
                array[2] = "child";
                break;
            }
            case 12: {
                array[2] = "startsWith";
                break;
            }
            case 13: {
                array[2] = "topLevel";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  5,  6,  7,  9,  10,  11 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 4,  5,  6,  7,  9,  10,  11 -> new IllegalStateException(format);
        };
    }
}
