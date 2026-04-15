// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.LinkedList;
import java.util.List;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public final class NameResolverImpl implements NameResolver
{
    private final ProtoBuf.StringTable strings;
    private final ProtoBuf.QualifiedNameTable qualifiedNames;
    
    @NotNull
    @Override
    public String getString(final int index) {
        final String string = this.strings.getString(index);
        Intrinsics.checkExpressionValueIsNotNull(string, "strings.getString(index)");
        return string;
    }
    
    @NotNull
    @Override
    public String getQualifiedClassName(final int index) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iload_1         /* index */
        //     2: invokespecial   kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolverImpl.traverseIds:(I)Lkotlin/Triple;
        //     5: astore          4
        //     7: aload           4
        //     9: invokevirtual   kotlin/Triple.component1:()Ljava/lang/Object;
        //    12: checkcast       Ljava/util/List;
        //    15: astore_2       
        //    16: aload           4
        //    18: invokevirtual   kotlin/Triple.component2:()Ljava/lang/Object;
        //    21: checkcast       Ljava/util/List;
        //    24: astore_3        /* relativeClassNameSegments */
        //    25: aload_3         /* relativeClassNameSegments */
        //    26: checkcast       Ljava/lang/Iterable;
        //    29: ldc             "."
        //    31: checkcast       Ljava/lang/CharSequence;
        //    34: aconst_null    
        //    35: aconst_null    
        //    36: iconst_0       
        //    37: aconst_null    
        //    38: aconst_null    
        //    39: bipush          62
        //    41: aconst_null    
        //    42: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //    45: astore          className
        //    47: aload_2         /* packageFqNameSegments */
        //    48: invokeinterface java/util/List.isEmpty:()Z
        //    53: ifeq            61
        //    56: aload           className
        //    58: goto            104
        //    61: new             Ljava/lang/StringBuilder;
        //    64: dup            
        //    65: invokespecial   java/lang/StringBuilder.<init>:()V
        //    68: aload_2         /* packageFqNameSegments */
        //    69: checkcast       Ljava/lang/Iterable;
        //    72: ldc             "/"
        //    74: checkcast       Ljava/lang/CharSequence;
        //    77: aconst_null    
        //    78: aconst_null    
        //    79: iconst_0       
        //    80: aconst_null    
        //    81: aconst_null    
        //    82: bipush          62
        //    84: aconst_null    
        //    85: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //    88: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    91: bipush          47
        //    93: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    96: aload           className
        //    98: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   101: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   104: areturn        
        //    StackMapTable: 00 02 FF 00 3D 00 05 00 00 07 00 2D 00 07 00 42 00 00 FF 00 2A 00 00 00 01 07 00 42
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean isLocalClassName(final int index) {
        return this.traverseIds(index).getThird();
    }
    
    private final Triple<List<String>, List<String>, Boolean> traverseIds(final int startingIndex) {
        int index = startingIndex;
        final LinkedList packageNameSegments = new LinkedList();
        final LinkedList relativeClassNameSegments = new LinkedList();
        boolean local = false;
        while (index != -1) {
            final ProtoBuf.QualifiedNameTable.QualifiedName proto = this.qualifiedNames.getQualifiedName(index);
            final ProtoBuf.StringTable strings = this.strings;
            final ProtoBuf.QualifiedNameTable.QualifiedName value = proto;
            Intrinsics.checkExpressionValueIsNotNull(value, "proto");
            final String shortName = strings.getString(value.getShortName());
            final ProtoBuf.QualifiedNameTable.QualifiedName.Kind kind = proto.getKind();
            if (kind == null) {
                Intrinsics.throwNpe();
            }
            switch (NameResolverImpl$WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1: {
                    relativeClassNameSegments.addFirst(shortName);
                    break;
                }
                case 2: {
                    packageNameSegments.addFirst(shortName);
                    break;
                }
                case 3: {
                    relativeClassNameSegments.addFirst(shortName);
                    local = true;
                    break;
                }
            }
            index = proto.getParentQualifiedName();
        }
        return new Triple<List<String>, List<String>, Boolean>(packageNameSegments, relativeClassNameSegments, local);
    }
    
    public NameResolverImpl(@NotNull final ProtoBuf.StringTable strings, @NotNull final ProtoBuf.QualifiedNameTable qualifiedNames) {
        Intrinsics.checkParameterIsNotNull(strings, "strings");
        Intrinsics.checkParameterIsNotNull(qualifiedNames, "qualifiedNames");
        this.strings = strings;
        this.qualifiedNames = qualifiedNames;
    }
}
