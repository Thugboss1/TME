// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Collections;
import java.util.EnumSet;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Set;

public enum PrimitiveType
{
    BOOLEAN("Boolean"), 
    CHAR("Char"), 
    BYTE("Byte"), 
    SHORT("Short"), 
    INT("Int"), 
    FLOAT("Float"), 
    LONG("Long"), 
    DOUBLE("Double");
    
    public static final Set<PrimitiveType> NUMBER_TYPES;
    private final Name typeName;
    private final Name arrayTypeName;
    private FqName typeFqName;
    private FqName arrayTypeFqName;
    
    private PrimitiveType(final String typeName) {
        this.typeFqName = null;
        this.arrayTypeFqName = null;
        this.typeName = Name.identifier(typeName);
        this.arrayTypeName = Name.identifier(typeName + "Array");
    }
    
    @NotNull
    public Name getTypeName() {
        final Name typeName = this.typeName;
        if (typeName == null) {
            $$$reportNull$$$0(0);
        }
        return typeName;
    }
    
    @NotNull
    public FqName getTypeFqName() {
        if (this.typeFqName != null) {
            final FqName typeFqName = this.typeFqName;
            if (typeFqName == null) {
                $$$reportNull$$$0(1);
            }
            return typeFqName;
        }
        this.typeFqName = KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME.child(this.typeName);
        final FqName typeFqName2 = this.typeFqName;
        if (typeFqName2 == null) {
            $$$reportNull$$$0(2);
        }
        return typeFqName2;
    }
    
    @NotNull
    public Name getArrayTypeName() {
        final Name arrayTypeName = this.arrayTypeName;
        if (arrayTypeName == null) {
            $$$reportNull$$$0(3);
        }
        return arrayTypeName;
    }
    
    @NotNull
    public FqName getArrayTypeFqName() {
        if (this.arrayTypeFqName != null) {
            final FqName arrayTypeFqName = this.arrayTypeFqName;
            if (arrayTypeFqName == null) {
                $$$reportNull$$$0(4);
            }
            return arrayTypeFqName;
        }
        this.arrayTypeFqName = KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME.child(this.arrayTypeName);
        final FqName arrayTypeFqName2 = this.arrayTypeFqName;
        if (arrayTypeFqName2 == null) {
            $$$reportNull$$$0(5);
        }
        return arrayTypeFqName2;
    }
    
    static {
        NUMBER_TYPES = Collections.unmodifiableSet((Set<? extends PrimitiveType>)EnumSet.of(PrimitiveType.CHAR, PrimitiveType.BYTE, PrimitiveType.SHORT, PrimitiveType.INT, PrimitiveType.FLOAT, PrimitiveType.LONG, PrimitiveType.DOUBLE));
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String s = "@NotNull method %s.%s must not return null";
        final Object[] array = { "kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType", null };
        switch (n) {
            default: {
                array[1] = "getTypeName";
                break;
            }
            case 1:
            case 2: {
                array[1] = "getTypeFqName";
                break;
            }
            case 3: {
                array[1] = "getArrayTypeName";
                break;
            }
            case 4:
            case 5: {
                array[1] = "getArrayTypeFqName";
                break;
            }
        }
        throw new IllegalStateException(String.format(s, array));
    }
}
