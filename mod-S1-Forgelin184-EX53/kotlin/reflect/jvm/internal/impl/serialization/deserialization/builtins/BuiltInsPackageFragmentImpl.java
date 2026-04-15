// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.io.InputStream;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.builtins.BuiltInsBinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl;

public final class BuiltInsPackageFragmentImpl extends DeserializedPackageFragmentImpl implements BuiltInsPackageFragment
{
    private final boolean isFallback;
    public static final Companion Companion;
    
    private BuiltInsPackageFragmentImpl(final FqName fqName, final StorageManager storageManager, final ModuleDescriptor module, final ProtoBuf.PackageFragment proto, final BuiltInsBinaryVersion metadataVersion, final boolean isFallback) {
        super(fqName, storageManager, module, proto, metadataVersion, null);
        this.isFallback = isFallback;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        @NotNull
        public final BuiltInsPackageFragmentImpl create(@NotNull final FqName fqName, @NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor module, @NotNull final InputStream inputStream, final boolean isFallback) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "fqName"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* storageManager */
            //     7: ldc             "storageManager"
            //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_3         /* module */
            //    13: ldc             "module"
            //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    18: aload           inputStream
            //    20: ldc             "inputStream"
            //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    25: aconst_null    
            //    26: astore          version
            //    28: aload           inputStream
            //    30: checkcast       Ljava/io/Closeable;
            //    33: astore          8
            //    35: iconst_0       
            //    36: istore          9
            //    38: aconst_null    
            //    39: checkcast       Ljava/lang/Throwable;
            //    42: astore          10
            //    44: nop            
            //    45: aload           8
            //    47: checkcast       Ljava/io/InputStream;
            //    50: astore          stream
            //    52: iconst_0       
            //    53: istore          $i$a$-use-BuiltInsPackageFragmentImpl$Companion$create$proto$1
            //    55: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion.Companion:Lkotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion$Companion;
            //    58: aload           stream
            //    60: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion$Companion.readFrom:(Ljava/io/InputStream;)Lkotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion;
            //    63: astore          version
            //    65: aload           version
            //    67: dup            
            //    68: ifnonnull       76
            //    71: ldc             "version"
            //    73: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
            //    76: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion.isCompatible:()Z
            //    79: ifne            139
            //    82: new             Ljava/lang/UnsupportedOperationException;
            //    85: dup            
            //    86: new             Ljava/lang/StringBuilder;
            //    89: dup            
            //    90: invokespecial   java/lang/StringBuilder.<init>:()V
            //    93: ldc             "Kotlin built-in definition format version is not supported: "
            //    95: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //    98: ldc             "expected "
            //   100: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   103: getstatic       kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion.INSTANCE:Lkotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion;
            //   106: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
            //   109: ldc             ", actual "
            //   111: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   114: aload           version
            //   116: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
            //   119: ldc             ". "
            //   121: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   124: ldc             "Please update Kotlin"
            //   126: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   129: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   132: invokespecial   java/lang/UnsupportedOperationException.<init>:(Ljava/lang/String;)V
            //   135: checkcast       Ljava/lang/Throwable;
            //   138: athrow         
            //   139: aload           stream
            //   141: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol;
            //   144: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol.getExtensionRegistry:()Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;
            //   147: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.parseFrom:(Ljava/io/InputStream;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment;
            //   150: astore          null
            //   152: aload           8
            //   154: aload           10
            //   156: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
            //   159: aload           11
            //   161: goto            185
            //   164: astore          11
            //   166: aload           11
            //   168: astore          10
            //   170: aload           11
            //   172: athrow         
            //   173: astore          11
            //   175: aload           8
            //   177: aload           10
            //   179: invokestatic    kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
            //   182: aload           11
            //   184: athrow         
            //   185: astore          proto
            //   187: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl;
            //   190: dup            
            //   191: aload_1         /* fqName */
            //   192: aload_2         /* storageManager */
            //   193: aload_3         /* module */
            //   194: aload           proto
            //   196: dup            
            //   197: ldc             "proto"
            //   199: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   202: aload           version
            //   204: iload           isFallback
            //   206: aconst_null    
            //   207: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment;Lkotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V
            //   210: areturn        
            //    StackMapTable: 00 05 FF 00 4C 00 0C 00 07 00 32 07 00 34 07 00 36 00 01 07 00 21 00 07 00 1D 00 07 00 0D 07 00 1F 00 01 07 00 21 3E FF 00 18 00 0B 00 00 00 00 00 00 00 00 07 00 1D 00 07 00 0D 00 01 07 00 0D 48 07 00 0D FF 00 0B 00 07 00 07 00 32 07 00 34 07 00 36 00 01 07 00 21 00 01 07 00 68
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type                 
            //  -----  -----  -----  -----  ---------------------
            //  44     152    164    173    Ljava/lang/Throwable;
            //  44     152    173    185    Any
            //  164    173    173    185    Any
            //  173    175    173    185    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.ArrayIndexOutOfBoundsException: -1
            //     at java.util.ArrayList.elementData(ArrayList.java:424)
            //     at java.util.ArrayList.remove(ArrayList.java:501)
            //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
            //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        private Companion() {
        }
    }
}
