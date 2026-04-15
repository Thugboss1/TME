// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.name;

import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.functions.Function1;
import java.util.regex.Pattern;

public final class FqNameUnsafe
{
    private static final Name ROOT_NAME;
    private static final Pattern SPLIT_BY_DOTS;
    private static final Function1<String, Name> STRING_TO_NAME;
    @NotNull
    private final String fqName;
    private transient FqName safe;
    private transient FqNameUnsafe parent;
    private transient Name shortName;
    
    FqNameUnsafe(@NotNull final String fqName, @NotNull final FqName safe) {
        if (fqName == null) {
            $$$reportNull$$$0(0);
        }
        if (safe == null) {
            $$$reportNull$$$0(1);
        }
        this.fqName = fqName;
        this.safe = safe;
    }
    
    public FqNameUnsafe(@NotNull final String fqName) {
        if (fqName == null) {
            $$$reportNull$$$0(2);
        }
        this.fqName = fqName;
    }
    
    private FqNameUnsafe(@NotNull final String fqName, final FqNameUnsafe parent, final Name shortName) {
        if (fqName == null) {
            $$$reportNull$$$0(3);
        }
        this.fqName = fqName;
        this.parent = parent;
        this.shortName = shortName;
    }
    
    private void compute() {
        final int lastDot = this.fqName.lastIndexOf(46);
        if (lastDot >= 0) {
            this.shortName = Name.guessByFirstCharacter(this.fqName.substring(lastDot + 1));
            this.parent = new FqNameUnsafe(this.fqName.substring(0, lastDot));
        }
        else {
            this.shortName = Name.guessByFirstCharacter(this.fqName);
            this.parent = FqName.ROOT.toUnsafe();
        }
    }
    
    @NotNull
    public String asString() {
        final String fqName = this.fqName;
        if (fqName == null) {
            $$$reportNull$$$0(4);
        }
        return fqName;
    }
    
    public boolean isSafe() {
        return this.safe != null || this.asString().indexOf(60) < 0;
    }
    
    @NotNull
    public FqName toSafe() {
        if (this.safe != null) {
            final FqName safe = this.safe;
            if (safe == null) {
                $$$reportNull$$$0(5);
            }
            return safe;
        }
        this.safe = new FqName(this);
        final FqName safe2 = this.safe;
        if (safe2 == null) {
            $$$reportNull$$$0(6);
        }
        return safe2;
    }
    
    public boolean isRoot() {
        return this.fqName.isEmpty();
    }
    
    @NotNull
    public FqNameUnsafe parent() {
        if (this.parent != null) {
            final FqNameUnsafe parent = this.parent;
            if (parent == null) {
                $$$reportNull$$$0(7);
            }
            return parent;
        }
        if (this.isRoot()) {
            throw new IllegalStateException("root");
        }
        this.compute();
        final FqNameUnsafe parent2 = this.parent;
        if (parent2 == null) {
            $$$reportNull$$$0(8);
        }
        return parent2;
    }
    
    @NotNull
    public FqNameUnsafe child(@NotNull final Name name) {
        if (name == null) {
            $$$reportNull$$$0(9);
        }
        String childFqName;
        if (this.isRoot()) {
            childFqName = name.asString();
        }
        else {
            childFqName = this.fqName + "." + name.asString();
        }
        return new FqNameUnsafe(childFqName, this, name);
    }
    
    @NotNull
    public Name shortName() {
        if (this.shortName != null) {
            final Name shortName = this.shortName;
            if (shortName == null) {
                $$$reportNull$$$0(10);
            }
            return shortName;
        }
        if (this.isRoot()) {
            throw new IllegalStateException("root");
        }
        this.compute();
        final Name shortName2 = this.shortName;
        if (shortName2 == null) {
            $$$reportNull$$$0(11);
        }
        return shortName2;
    }
    
    @NotNull
    public Name shortNameOrSpecial() {
        if (this.isRoot()) {
            final Name root_NAME = FqNameUnsafe.ROOT_NAME;
            if (root_NAME == null) {
                $$$reportNull$$$0(12);
            }
            return root_NAME;
        }
        final Name shortName = this.shortName();
        if (shortName == null) {
            $$$reportNull$$$0(13);
        }
        return shortName;
    }
    
    @NotNull
    public List<Name> pathSegments() {
        final List<Object> list = (List<Object>)(this.isRoot() ? Collections.emptyList() : ArraysKt___ArraysKt.map(FqNameUnsafe.SPLIT_BY_DOTS.split(this.fqName), (Function1<? super String, ? extends Name>)FqNameUnsafe.STRING_TO_NAME));
        if (list == null) {
            $$$reportNull$$$0(14);
        }
        return (List<Name>)list;
    }
    
    public boolean startsWith(@NotNull final Name segment) {
        if (segment == null) {
            $$$reportNull$$$0(15);
        }
        final int firstDot = this.fqName.indexOf(46);
        return !this.isRoot() && this.fqName.regionMatches(0, segment.asString(), 0, (firstDot == -1) ? this.fqName.length() : firstDot);
    }
    
    @NotNull
    public static FqNameUnsafe topLevel(@NotNull final Name shortName) {
        if (shortName == null) {
            $$$reportNull$$$0(16);
        }
        return new FqNameUnsafe(shortName.asString(), FqName.ROOT.toUnsafe(), shortName);
    }
    
    @NotNull
    @Override
    public String toString() {
        final String s = this.isRoot() ? FqNameUnsafe.ROOT_NAME.asString() : this.fqName;
        if (s == null) {
            $$$reportNull$$$0(17);
        }
        return s;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FqNameUnsafe)) {
            return false;
        }
        final FqNameUnsafe that = (FqNameUnsafe)o;
        return this.fqName.equals(that.fqName);
    }
    
    @Override
    public int hashCode() {
        return this.fqName.hashCode();
    }
    
    static {
        ROOT_NAME = Name.special("<root>");
        SPLIT_BY_DOTS = Pattern.compile("\\.");
        STRING_TO_NAME = new Function1<String, Name>() {
            @Override
            public Name invoke(final String name) {
                return Name.guessByFirstCharacter(name);
            }
        };
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 4,  5,  6,  7,  8,  10,  11,  12,  13,  
                 14,  17 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "fqName";
                break;
            }
            case 1: {
                array[0] = "safe";
                break;
            }
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17: {
                array[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
            }
            case 9: {
                array[0] = "name";
                break;
            }
            case 15: {
                array[0] = "segment";
                break;
            }
            case 16: {
                array[0] = "shortName";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
            }
            case 4: {
                array[1] = "asString";
                break;
            }
            case 5:
            case 6: {
                array[1] = "toSafe";
                break;
            }
            case 7:
            case 8: {
                array[1] = "parent";
                break;
            }
            case 10:
            case 11: {
                array[1] = "shortName";
                break;
            }
            case 12:
            case 13: {
                array[1] = "shortNameOrSpecial";
                break;
            }
            case 14: {
                array[1] = "pathSegments";
                break;
            }
            case 17: {
                array[1] = "toString";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17: {
                break;
            }
            case 9: {
                array[2] = "child";
                break;
            }
            case 15: {
                array[2] = "startsWith";
                break;
            }
            case 16: {
                array[2] = "topLevel";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  5,  6,  7,  8,  10,  11,  12,  13,  
                 14,  17 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 4,  5,  6,  7,  8,  10,  11,  12,  13,  
                 14,  17 -> new IllegalStateException(format);
        };
    }
}
