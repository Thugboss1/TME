// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassData;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;

public final class DeserializedDescriptorResolver
{
    @NotNull
    public DeserializationComponents components;
    @NotNull
    private static final Set<KotlinClassHeader.Kind> KOTLIN_CLASS;
    private static final Set<KotlinClassHeader.Kind> KOTLIN_FILE_FACADE_OR_MULTIFILE_CLASS_PART;
    private static final JvmMetadataVersion KOTLIN_1_1_EAP_METADATA_VERSION;
    private static final JvmMetadataVersion KOTLIN_1_3_M1_METADATA_VERSION;
    @NotNull
    private static final JvmMetadataVersion KOTLIN_1_3_RC_METADATA_VERSION;
    public static final Companion Companion;
    
    @NotNull
    public final DeserializationComponents getComponents() {
        final DeserializationComponents components = this.components;
        if (components == null) {
            Intrinsics.throwUninitializedPropertyAccessException("components");
        }
        return components;
    }
    
    public final void setComponents(@NotNull final DeserializationComponentsForJava components) {
        Intrinsics.checkParameterIsNotNull(components, "components");
        this.components = components.getComponents();
    }
    
    private final boolean getSkipMetadataVersionCheck() {
        final DeserializationComponents components = this.components;
        if (components == null) {
            Intrinsics.throwUninitializedPropertyAccessException("components");
        }
        return components.getConfiguration().getSkipMetadataVersionCheck();
    }
    
    @Nullable
    public final ClassDescriptor resolveClass(@NotNull final KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.checkParameterIsNotNull(kotlinClass, "kotlinClass");
        final ClassData classData$descriptors_jvm = this.readClassData$descriptors_jvm(kotlinClass);
        if (classData$descriptors_jvm != null) {
            final ClassData classData = classData$descriptors_jvm;
            final DeserializationComponents components = this.components;
            if (components == null) {
                Intrinsics.throwUninitializedPropertyAccessException("components");
            }
            return components.getClassDeserializer().deserializeClass(kotlinClass.getClassId(), classData);
        }
        return null;
    }
    
    @Nullable
    public final ClassData readClassData$descriptors_jvm(@NotNull final KotlinJvmBinaryClass kotlinClass) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "kotlinClass"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_1         /* kotlinClass */
        //     8: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.KOTLIN_CLASS:Ljava/util/Set;
        //    11: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.readData:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;Ljava/util/Set;)[Ljava/lang/String;
        //    14: dup            
        //    15: ifnull          21
        //    18: goto            24
        //    21: pop            
        //    22: aconst_null    
        //    23: areturn        
        //    24: astore_2        /* data */
        //    25: aload_1         /* kotlinClass */
        //    26: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass.getClassHeader:()Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader;
        //    31: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader.getStrings:()[Ljava/lang/String;
        //    34: dup            
        //    35: ifnull          41
        //    38: goto            44
        //    41: pop            
        //    42: aconst_null    
        //    43: areturn        
        //    44: astore_3        /* strings */
        //    45: aload_0         /* this */
        //    46: astore          this_$iv
        //    48: iconst_0       
        //    49: istore          $i$f$parseProto
        //    51: nop            
        //    52: nop            
        //    53: iconst_0       
        //    54: istore          $i$a$-parseProto-DeserializedDescriptorResolver$readClassData$1
        //    56: aload_2         /* data */
        //    57: aload_3         /* strings */
        //    58: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.readClassDataFrom:([Ljava/lang/String;[Ljava/lang/String;)Lkotlin/Pair;
        //    61: astore          10
        //    63: goto            108
        //    66: astore          e$iv
        //    68: new             Ljava/lang/IllegalStateException;
        //    71: dup            
        //    72: new             Ljava/lang/StringBuilder;
        //    75: dup            
        //    76: invokespecial   java/lang/StringBuilder.<init>:()V
        //    79: ldc             "Could not read data from "
        //    81: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    84: aload_1         /* kotlinClass */
        //    85: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass.getLocation:()Ljava/lang/String;
        //    90: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    93: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    96: aload           e$iv
        //    98: checkcast       Ljava/lang/Throwable;
        //   101: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   104: checkcast       Ljava/lang/Throwable;
        //   107: athrow         
        //   108: aload           10
        //   110: astore          10
        //   112: goto            146
        //   115: astore          e$iv
        //   117: aload           this_$iv
        //   119: invokestatic    kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.access$getSkipMetadataVersionCheck$p:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver;)Z
        //   122: ifne            140
        //   125: aload_1         /* kotlinClass */
        //   126: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass.getClassHeader:()Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader;
        //   131: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader.getMetadataVersion:()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;
        //   134: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion.isCompatible:()Z
        //   137: ifeq            143
        //   140: aload           e$iv
        //   142: athrow         
        //   143: aconst_null    
        //   144: astore          10
        //   146: aload           10
        //   148: dup            
        //   149: ifnull          155
        //   152: goto            158
        //   155: pop            
        //   156: aconst_null    
        //   157: areturn        
        //   158: astore          6
        //   160: aload           6
        //   162: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   165: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver;
        //   168: astore          4
        //   170: aload           6
        //   172: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   175: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
        //   178: astore          classProto
        //   180: new             Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinarySourceElement;
        //   183: dup            
        //   184: aload_1         /* kotlinClass */
        //   185: aload_0         /* this */
        //   186: aload_1         /* kotlinClass */
        //   187: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.getIncompatibility:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/IncompatibleVersionErrorData;
        //   190: aload_0         /* this */
        //   191: aload_1         /* kotlinClass */
        //   192: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.isPreReleaseInvisible:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;)Z
        //   195: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinarySourceElement.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/IncompatibleVersionErrorData;Z)V
        //   198: astore          source
        //   200: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassData;
        //   203: dup            
        //   204: aload           nameResolver
        //   206: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   209: aload           classProto
        //   211: aload_1         /* kotlinClass */
        //   212: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass.getClassHeader:()Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader;
        //   217: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader.getMetadataVersion:()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;
        //   220: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;
        //   223: aload           source
        //   225: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   228: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassData.<init>:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //   231: areturn        
        //    StackMapTable: 00 0C FF 00 15 00 00 00 01 07 00 64 FF 00 02 00 02 07 00 02 07 00 47 00 01 07 00 64 FF 00 10 00 00 00 01 07 00 64 FF 00 02 00 03 07 00 02 07 00 47 07 00 64 00 01 07 00 64 FF 00 15 00 08 07 00 02 07 00 47 00 00 00 00 00 07 00 02 00 01 07 00 5A FE 00 29 00 00 07 00 8E FF 00 06 00 08 07 00 02 07 00 47 00 00 00 00 00 07 00 02 00 01 07 00 5C FF 00 18 00 0C 00 00 00 00 00 00 00 00 00 00 00 07 00 5C 00 00 FF 00 02 00 02 07 00 02 07 00 47 00 00 FF 00 02 00 0B 07 00 02 07 00 47 00 00 00 00 00 00 00 00 07 00 8E 00 00 FF 00 08 00 00 00 01 07 00 8E FF 00 02 00 02 07 00 02 07 00 47 00 01 07 00 8E
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                                                      
        //  -----  -----  -----  -----  --------------------------------------------------------------------------
        //  52     63     66     108    Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
        //  51     112    115    146    Ljava/lang/Throwable;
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
    
    @Nullable
    public final MemberScope createKotlinPackagePartScope(@NotNull final PackageFragmentDescriptor descriptor, @NotNull final KotlinJvmBinaryClass kotlinClass) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "descriptor"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* kotlinClass */
        //     7: ldc             "kotlinClass"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: aload_2         /* kotlinClass */
        //    14: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.KOTLIN_FILE_FACADE_OR_MULTIFILE_CLASS_PART:Ljava/util/Set;
        //    17: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.readData:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;Ljava/util/Set;)[Ljava/lang/String;
        //    20: dup            
        //    21: ifnull          27
        //    24: goto            30
        //    27: pop            
        //    28: aconst_null    
        //    29: areturn        
        //    30: astore_3        /* data */
        //    31: aload_2         /* kotlinClass */
        //    32: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass.getClassHeader:()Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader;
        //    37: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader.getStrings:()[Ljava/lang/String;
        //    40: dup            
        //    41: ifnull          47
        //    44: goto            50
        //    47: pop            
        //    48: aconst_null    
        //    49: areturn        
        //    50: astore          strings
        //    52: aload_0         /* this */
        //    53: astore          this_$iv
        //    55: iconst_0       
        //    56: istore          $i$f$parseProto
        //    58: nop            
        //    59: nop            
        //    60: iconst_0       
        //    61: istore          $i$a$-parseProto-DeserializedDescriptorResolver$createKotlinPackagePartScope$1
        //    63: aload_3         /* data */
        //    64: aload           strings
        //    66: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.readPackageDataFrom:([Ljava/lang/String;[Ljava/lang/String;)Lkotlin/Pair;
        //    69: astore          11
        //    71: goto            116
        //    74: astore          e$iv
        //    76: new             Ljava/lang/IllegalStateException;
        //    79: dup            
        //    80: new             Ljava/lang/StringBuilder;
        //    83: dup            
        //    84: invokespecial   java/lang/StringBuilder.<init>:()V
        //    87: ldc             "Could not read data from "
        //    89: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    92: aload_2         /* kotlinClass */
        //    93: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass.getLocation:()Ljava/lang/String;
        //    98: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   101: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   104: aload           e$iv
        //   106: checkcast       Ljava/lang/Throwable;
        //   109: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   112: checkcast       Ljava/lang/Throwable;
        //   115: athrow         
        //   116: aload           11
        //   118: astore          11
        //   120: goto            154
        //   123: astore          e$iv
        //   125: aload           this_$iv
        //   127: invokestatic    kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.access$getSkipMetadataVersionCheck$p:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver;)Z
        //   130: ifne            148
        //   133: aload_2         /* kotlinClass */
        //   134: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass.getClassHeader:()Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader;
        //   139: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader.getMetadataVersion:()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;
        //   142: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion.isCompatible:()Z
        //   145: ifeq            151
        //   148: aload           e$iv
        //   150: athrow         
        //   151: aconst_null    
        //   152: astore          11
        //   154: aload           11
        //   156: dup            
        //   157: ifnull          163
        //   160: goto            166
        //   163: pop            
        //   164: aconst_null    
        //   165: areturn        
        //   166: astore          7
        //   168: aload           7
        //   170: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   173: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver;
        //   176: astore          5
        //   178: aload           7
        //   180: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   183: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;
        //   186: astore          packageProto
        //   188: new             Lkotlin/reflect/jvm/internal/impl/load/kotlin/JvmPackagePartSource;
        //   191: dup            
        //   192: aload_2         /* kotlinClass */
        //   193: aload           packageProto
        //   195: aload           nameResolver
        //   197: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   200: aload_0         /* this */
        //   201: aload_2         /* kotlinClass */
        //   202: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.getIncompatibility:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/IncompatibleVersionErrorData;
        //   205: aload_0         /* this */
        //   206: aload_2         /* kotlinClass */
        //   207: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.isPreReleaseInvisible:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;)Z
        //   210: invokespecial   kotlin/reflect/jvm/internal/impl/load/kotlin/JvmPackagePartSource.<init>:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/IncompatibleVersionErrorData;Z)V
        //   213: astore          source
        //   215: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPackageMemberScope;
        //   218: dup            
        //   219: aload_1         /* descriptor */
        //   220: aload           packageProto
        //   222: aload           nameResolver
        //   224: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   227: aload_2         /* kotlinClass */
        //   228: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass.getClassHeader:()Lkotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader;
        //   233: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/header/KotlinClassHeader.getMetadataVersion:()Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;
        //   236: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;
        //   239: aload           source
        //   241: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerSource;
        //   244: aload_0         /* this */
        //   245: getfield        kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.components:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   248: dup            
        //   249: ifnonnull       257
        //   252: ldc             "components"
        //   254: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //   257: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver$createKotlinPackagePartScope$2.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver$createKotlinPackagePartScope$2;
        //   260: checkcast       Lkotlin/jvm/functions/Function0;
        //   263: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPackageMemberScope.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerSource;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;Lkotlin/jvm/functions/Function0;)V
        //   266: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   269: areturn        
        //    StackMapTable: 00 0D FF 00 1B 00 00 00 01 07 00 64 FF 00 02 00 03 07 00 02 07 00 D3 07 00 47 00 01 07 00 64 FF 00 10 00 00 00 01 07 00 64 FF 00 02 00 04 07 00 02 07 00 D3 07 00 47 07 00 64 00 01 07 00 64 FF 00 17 00 09 07 00 02 07 00 D3 07 00 47 00 00 00 00 00 07 00 02 00 01 07 00 5A FE 00 29 00 00 07 00 8E FF 00 06 00 09 07 00 02 07 00 D3 07 00 47 00 00 00 00 00 07 00 02 00 01 07 00 5C FF 00 18 00 0D 00 00 00 00 00 00 00 00 00 00 00 00 07 00 5C 00 00 FF 00 02 00 03 07 00 02 07 00 D3 07 00 47 00 00 FF 00 02 00 0C 07 00 02 07 00 D3 07 00 47 00 00 00 00 00 00 00 00 07 00 8E 00 00 FF 00 08 00 00 00 01 07 00 8E FF 00 02 00 03 07 00 02 07 00 D3 07 00 47 00 01 07 00 8E FF 00 5A 00 00 00 08 08 00 D7 08 00 D7 07 00 D3 07 00 D8 07 00 B5 07 00 B7 07 00 E1 07 00 23
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                                                      
        //  -----  -----  -----  -----  --------------------------------------------------------------------------
        //  59     71     74     116    Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;
        //  58     120    123    154    Ljava/lang/Throwable;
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
    
    private final IncompatibleVersionErrorData<JvmMetadataVersion> getIncompatibility(@NotNull final KotlinJvmBinaryClass $this$incompatibility) {
        if (this.getSkipMetadataVersionCheck() || $this$incompatibility.getClassHeader().getMetadataVersion().isCompatible()) {
            return null;
        }
        return new IncompatibleVersionErrorData<JvmMetadataVersion>($this$incompatibility.getClassHeader().getMetadataVersion(), JvmMetadataVersion.INSTANCE, $this$incompatibility.getLocation(), $this$incompatibility.getClassId());
    }
    
    private final boolean isPreReleaseInvisible(@NotNull final KotlinJvmBinaryClass $this$isPreReleaseInvisible) {
        final DeserializationComponents components = this.components;
        if (components == null) {
            Intrinsics.throwUninitializedPropertyAccessException("components");
        }
        return (components.getConfiguration().getReportErrorsOnPreReleaseDependencies() && ($this$isPreReleaseInvisible.getClassHeader().isPreRelease() || Intrinsics.areEqual($this$isPreReleaseInvisible.getClassHeader().getMetadataVersion(), DeserializedDescriptorResolver.KOTLIN_1_1_EAP_METADATA_VERSION))) || this.isCompiledWith13M1($this$isPreReleaseInvisible);
    }
    
    private final boolean isCompiledWith13M1(@NotNull final KotlinJvmBinaryClass $this$isCompiledWith13M1) {
        final DeserializationComponents components = this.components;
        if (components == null) {
            Intrinsics.throwUninitializedPropertyAccessException("components");
        }
        return !components.getConfiguration().getSkipMetadataVersionCheck() && $this$isCompiledWith13M1.getClassHeader().isPreRelease() && Intrinsics.areEqual($this$isCompiledWith13M1.getClassHeader().getMetadataVersion(), DeserializedDescriptorResolver.KOTLIN_1_3_M1_METADATA_VERSION);
    }
    
    private final String[] readData(final KotlinJvmBinaryClass kotlinClass, final Set<? extends KotlinClassHeader.Kind> expectedKinds) {
        final KotlinClassHeader header = kotlinClass.getClassHeader();
        String[] data;
        String[] incompatibleData;
        if ((incompatibleData = (data = header.getData())) == null) {
            data = (incompatibleData = header.getIncompatibleData());
        }
        String[] array;
        if (incompatibleData != null) {
            final String[] it = data;
            final int n = 0;
            array = (String[])(expectedKinds.contains(header.getKind()) ? it : null);
        }
        else {
            array = null;
        }
        return array;
    }
    
    static {
        Companion = new Companion(null);
        KOTLIN_CLASS = SetsKt__SetsJVMKt.setOf(KotlinClassHeader.Kind.CLASS);
        KOTLIN_FILE_FACADE_OR_MULTIFILE_CLASS_PART = SetsKt__SetsKt.setOf(new KotlinClassHeader.Kind[] { KotlinClassHeader.Kind.FILE_FACADE, KotlinClassHeader.Kind.MULTIFILE_CLASS_PART });
        KOTLIN_1_1_EAP_METADATA_VERSION = new JvmMetadataVersion(new int[] { 1, 1, 2 });
        KOTLIN_1_3_M1_METADATA_VERSION = new JvmMetadataVersion(new int[] { 1, 1, 11 });
        KOTLIN_1_3_RC_METADATA_VERSION = new JvmMetadataVersion(new int[] { 1, 1, 13 });
    }
    
    public static final /* synthetic */ JvmMetadataVersion access$getKOTLIN_1_3_RC_METADATA_VERSION$cp() {
        return DeserializedDescriptorResolver.KOTLIN_1_3_RC_METADATA_VERSION;
    }
    
    public static final class Companion
    {
        @NotNull
        public final JvmMetadataVersion getKOTLIN_1_3_RC_METADATA_VERSION$descriptors_jvm() {
            return DeserializedDescriptorResolver.access$getKOTLIN_1_3_RC_METADATA_VERSION$cp();
        }
        
        private Companion() {
        }
    }
}
