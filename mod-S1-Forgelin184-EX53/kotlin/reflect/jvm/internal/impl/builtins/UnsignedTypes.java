// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Set;

public final class UnsignedTypes
{
    private static final Set<Name> unsignedTypeNames;
    private static final HashMap<ClassId, ClassId> arrayClassIdToUnsignedClassId;
    private static final HashMap<ClassId, ClassId> unsignedClassIdToArrayClassId;
    private static final Set<Name> arrayClassesShortNames;
    public static final UnsignedTypes INSTANCE;
    
    public final boolean isShortNameOfUnsignedArray(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return UnsignedTypes.arrayClassesShortNames.contains(name);
    }
    
    @Nullable
    public final ClassId getUnsignedClassIdByArrayClassId(@NotNull final ClassId arrayClassId) {
        Intrinsics.checkParameterIsNotNull(arrayClassId, "arrayClassId");
        return UnsignedTypes.arrayClassIdToUnsignedClassId.get(arrayClassId);
    }
    
    public final boolean isUnsignedType(@NotNull final KotlinType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        if (TypeUtils.noExpectedType(type)) {
            return false;
        }
        final ClassifierDescriptor declarationDescriptor = type.getConstructor().getDeclarationDescriptor();
        if (declarationDescriptor != null) {
            Intrinsics.checkExpressionValueIsNotNull(declarationDescriptor, "type.constructor.declara\u2026escriptor ?: return false");
            final ClassifierDescriptor descriptor = declarationDescriptor;
            return this.isUnsignedClass(descriptor);
        }
        return false;
    }
    
    public final boolean isUnsignedClass(@NotNull final DeclarationDescriptor descriptor) {
        Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
        final DeclarationDescriptor container = descriptor.getContainingDeclaration();
        return container instanceof PackageFragmentDescriptor && Intrinsics.areEqual(((PackageFragmentDescriptor)container).getFqName(), KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME) && UnsignedTypes.unsignedTypeNames.contains(descriptor.getName());
    }
    
    private UnsignedTypes() {
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.<init>:()V
        //     7: astore_0       
        //     8: aload_0        
        //     9: putstatic       kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes;
        //    12: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.values:()[Lkotlin/reflect/jvm/internal/impl/builtins/UnsignedType;
        //    15: astore_1        /* $this$map$iv */
        //    16: iconst_0       
        //    17: istore_2        /* $i$f$map */
        //    18: aload_1         /* $this$map$iv */
        //    19: astore_3       
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: aload_1         /* $this$map$iv */
        //    25: arraylength    
        //    26: invokespecial   java/util/ArrayList.<init>:(I)V
        //    29: checkcast       Ljava/util/Collection;
        //    32: astore          destination$iv$iv
        //    34: iconst_0       
        //    35: istore          $i$f$mapTo
        //    37: aload_3         /* $this$mapTo$iv$iv */
        //    38: astore          6
        //    40: aload           6
        //    42: arraylength    
        //    43: istore          7
        //    45: iconst_0       
        //    46: istore          8
        //    48: iload           8
        //    50: iload           7
        //    52: if_icmpge       96
        //    55: aload           6
        //    57: iload           8
        //    59: aaload         
        //    60: astore          item$iv$iv
        //    62: aload           destination$iv$iv
        //    64: aload           item$iv$iv
        //    66: astore          10
        //    68: astore          12
        //    70: iconst_0       
        //    71: istore          $i$a$-map-UnsignedTypes$unsignedTypeNames$1
        //    73: aload           it
        //    75: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.getTypeName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    78: astore          13
        //    80: aload           12
        //    82: aload           13
        //    84: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    89: pop            
        //    90: iinc            8, 1
        //    93: goto            48
        //    96: aload           destination$iv$iv
        //    98: checkcast       Ljava/util/List;
        //   101: checkcast       Ljava/lang/Iterable;
        //   104: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   107: putstatic       kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.unsignedTypeNames:Ljava/util/Set;
        //   110: iconst_0       
        //   111: istore_1       
        //   112: new             Ljava/util/HashMap;
        //   115: dup            
        //   116: invokespecial   java/util/HashMap.<init>:()V
        //   119: putstatic       kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.arrayClassIdToUnsignedClassId:Ljava/util/HashMap;
        //   122: iconst_0       
        //   123: istore_1       
        //   124: new             Ljava/util/HashMap;
        //   127: dup            
        //   128: invokespecial   java/util/HashMap.<init>:()V
        //   131: putstatic       kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.unsignedClassIdToArrayClassId:Ljava/util/HashMap;
        //   134: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.values:()[Lkotlin/reflect/jvm/internal/impl/builtins/UnsignedType;
        //   137: astore_1       
        //   138: iconst_0       
        //   139: istore_2       
        //   140: new             Ljava/util/LinkedHashSet;
        //   143: dup            
        //   144: invokespecial   java/util/LinkedHashSet.<init>:()V
        //   147: checkcast       Ljava/util/Set;
        //   150: checkcast       Ljava/util/Collection;
        //   153: astore_2        /* destination$iv */
        //   154: iconst_0       
        //   155: istore_3        /* $i$f$mapTo */
        //   156: aload_1         /* $this$mapTo$iv */
        //   157: astore          4
        //   159: aload           4
        //   161: arraylength    
        //   162: istore          5
        //   164: iconst_0       
        //   165: istore          6
        //   167: iload           6
        //   169: iload           5
        //   171: if_icmpge       217
        //   174: aload           4
        //   176: iload           6
        //   178: aaload         
        //   179: astore          item$iv
        //   181: aload_2         /* destination$iv */
        //   182: aload           item$iv
        //   184: astore          8
        //   186: astore          12
        //   188: iconst_0       
        //   189: istore          $i$a$-mapTo-UnsignedTypes$arrayClassesShortNames$1
        //   191: aload           it
        //   193: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.getArrayClassId:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   196: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getShortClassName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   199: astore          13
        //   201: aload           12
        //   203: aload           13
        //   205: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   210: pop            
        //   211: iinc            6, 1
        //   214: goto            167
        //   217: aload_2         /* destination$iv */
        //   218: checkcast       Ljava/util/Set;
        //   221: putstatic       kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.arrayClassesShortNames:Ljava/util/Set;
        //   224: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.values:()[Lkotlin/reflect/jvm/internal/impl/builtins/UnsignedType;
        //   227: astore_3       
        //   228: aload_3        
        //   229: arraylength    
        //   230: istore          4
        //   232: iconst_0       
        //   233: istore_2       
        //   234: iload_2        
        //   235: iload           4
        //   237: if_icmpge       290
        //   240: aload_3        
        //   241: iload_2        
        //   242: aaload         
        //   243: astore_1        /* unsignedType */
        //   244: getstatic       kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.arrayClassIdToUnsignedClassId:Ljava/util/HashMap;
        //   247: checkcast       Ljava/util/Map;
        //   250: aload_1         /* unsignedType */
        //   251: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.getArrayClassId:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   254: aload_1         /* unsignedType */
        //   255: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.getClassId:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   258: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   263: pop            
        //   264: getstatic       kotlin/reflect/jvm/internal/impl/builtins/UnsignedTypes.unsignedClassIdToArrayClassId:Ljava/util/HashMap;
        //   267: checkcast       Ljava/util/Map;
        //   270: aload_1         /* unsignedType */
        //   271: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.getClassId:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   274: aload_1         /* unsignedType */
        //   275: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/UnsignedType.getArrayClassId:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   278: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   283: pop            
        //   284: iinc            2, 1
        //   287: goto            234
        //   290: return         
        //    StackMapTable: 00 06 FF 00 30 00 09 00 00 00 00 07 00 8B 00 07 00 8D 01 01 00 00 FF 00 2F 00 05 00 00 00 00 07 00 8B 00 00 FF 00 46 00 07 00 00 07 00 8B 00 07 00 8D 01 01 00 00 FF 00 31 00 03 00 00 07 00 8B 00 00 FF 00 10 00 05 00 00 01 07 00 8D 01 00 00 FF 00 37 00 00 00 00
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
}
