// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.name;

import org.jetbrains.annotations.NotNull;

public final class Name implements Comparable<Name>
{
    @NotNull
    private final String name;
    private final boolean special;
    
    private Name(@NotNull final String name, final boolean special) {
        if (name == null) {
            $$$reportNull$$$0(0);
        }
        this.name = name;
        this.special = special;
    }
    
    @NotNull
    public String asString() {
        final String name = this.name;
        if (name == null) {
            $$$reportNull$$$0(1);
        }
        return name;
    }
    
    @NotNull
    public String getIdentifier() {
        if (this.special) {
            throw new IllegalStateException("not identifier: " + this);
        }
        final String string = this.asString();
        if (string == null) {
            $$$reportNull$$$0(2);
        }
        return string;
    }
    
    public boolean isSpecial() {
        return this.special;
    }
    
    @Override
    public int compareTo(final Name that) {
        return this.name.compareTo(that.name);
    }
    
    @NotNull
    public static Name identifier(@NotNull final String name) {
        if (name == null) {
            $$$reportNull$$$0(3);
        }
        return new Name(name, false);
    }
    
    public static boolean isValidIdentifier(@NotNull final String name) {
        if (name == null) {
            $$$reportNull$$$0(4);
        }
        if (name.isEmpty() || name.startsWith("<")) {
            return false;
        }
        for (int i = 0; i < name.length(); ++i) {
            final char ch = name.charAt(i);
            if (ch == '.' || ch == '/' || ch == '\\') {
                return false;
            }
        }
        return true;
    }
    
    @NotNull
    public static Name special(@NotNull final String name) {
        if (name == null) {
            $$$reportNull$$$0(5);
        }
        if (!name.startsWith("<")) {
            throw new IllegalArgumentException("special name must start with '<': " + name);
        }
        return new Name(name, true);
    }
    
    @NotNull
    public static Name guessByFirstCharacter(@NotNull final String name) {
        if (name == null) {
            $$$reportNull$$$0(6);
        }
        if (name.startsWith("<")) {
            return special(name);
        }
        return identifier(name);
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Name)) {
            return false;
        }
        final Name name1 = (Name)o;
        return this.special == name1.special && this.name.equals(name1.name);
    }
    
    @Override
    public int hashCode() {
        int result = this.name.hashCode();
        result = 31 * result + (this.special ? 1 : 0);
        return result;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 1,  2 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "name";
                break;
            }
            case 1:
            case 2: {
                array[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
                break;
            }
            case 1: {
                array[1] = "asString";
                break;
            }
            case 2: {
                array[1] = "getIdentifier";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 1:
            case 2: {
                break;
            }
            case 3: {
                array[2] = "identifier";
                break;
            }
            case 4: {
                array[2] = "isValidIdentifier";
                break;
            }
            case 5: {
                array[2] = "special";
                break;
            }
            case 6: {
                array[2] = "guessByFirstCharacter";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 1,  2 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 1,  2 -> new IllegalStateException(format);
        };
    }
}
