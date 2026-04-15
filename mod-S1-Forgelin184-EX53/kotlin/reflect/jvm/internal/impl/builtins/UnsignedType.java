// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;

public enum UnsignedType
{
    UBYTE(fromString), 
    USHORT(fromString2), 
    UINT(fromString3), 
    ULONG(fromString4);
    
    @NotNull
    private final Name typeName;
    @NotNull
    private final ClassId arrayClassId;
    @NotNull
    private final ClassId classId;
    
    static {
        final UnsignedType[] $values = new UnsignedType[4];
        final int n = 0;
        final String $enum_name_or_ordinal$0 = "UBYTE";
        final int $enum_name_or_ordinal$2 = 0;
        final ClassId fromString = ClassId.fromString("kotlin/UByte");
        Intrinsics.checkExpressionValueIsNotNull(fromString, "ClassId.fromString(\"kotlin/UByte\")");
        final int n2 = 1;
        final String $enum_name_or_ordinal$3 = "USHORT";
        final int $enum_name_or_ordinal$4 = 1;
        final ClassId fromString2 = ClassId.fromString("kotlin/UShort");
        Intrinsics.checkExpressionValueIsNotNull(fromString2, "ClassId.fromString(\"kotlin/UShort\")");
        final int n3 = 2;
        final String $enum_name_or_ordinal$5 = "UINT";
        final int $enum_name_or_ordinal$6 = 2;
        final ClassId fromString3 = ClassId.fromString("kotlin/UInt");
        Intrinsics.checkExpressionValueIsNotNull(fromString3, "ClassId.fromString(\"kotlin/UInt\")");
        final int n4 = 3;
        final String $enum_name_or_ordinal$7 = "ULONG";
        final int $enum_name_or_ordinal$8 = 3;
        final ClassId fromString4 = ClassId.fromString("kotlin/ULong");
        Intrinsics.checkExpressionValueIsNotNull(fromString4, "ClassId.fromString(\"kotlin/ULong\")");
        $VALUES = $values;
    }
    
    @NotNull
    public final Name getTypeName() {
        return this.typeName;
    }
    
    @NotNull
    public final ClassId getArrayClassId() {
        return this.arrayClassId;
    }
    
    @NotNull
    public final ClassId getClassId() {
        return this.classId;
    }
    
    private UnsignedType(final ClassId classId) {
        this.classId = classId;
        final Name shortClassName = this.classId.getShortClassName();
        Intrinsics.checkExpressionValueIsNotNull(shortClassName, "classId.shortClassName");
        this.typeName = shortClassName;
        this.arrayClassId = new ClassId(this.classId.getPackageFqName(), Name.identifier(this.typeName.asString() + "Array"));
    }
}
