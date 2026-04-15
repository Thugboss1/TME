// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.jvm.functions.Function1;

public final class ClassDeserializer
{
    private final Function1<ClassKey, ClassDescriptor> classes;
    private final DeserializationComponents components;
    @NotNull
    private static final Set<ClassId> BLACK_LIST;
    public static final Companion Companion;
    
    @Nullable
    public final ClassDescriptor deserializeClass(@NotNull final ClassId classId, @Nullable final ClassData classData) {
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        return this.classes.invoke(new ClassKey(classId, classData));
    }
    
    private final ClassDescriptor createClass(final ClassKey key) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer$ClassKey.getClassId:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //     4: astore_2        /* classId */
        //     5: aload_0         /* this */
        //     6: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer.components:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //     9: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getFictitiousClassDescriptorFactories:()Ljava/lang/Iterable;
        //    12: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    17: astore          4
        //    19: aload           4
        //    21: invokeinterface java/util/Iterator.hasNext:()Z
        //    26: ifeq            73
        //    29: aload           4
        //    31: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    36: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/ClassDescriptorFactory;
        //    39: astore_3        /* factory */
        //    40: aload_3         /* factory */
        //    41: aload_2         /* classId */
        //    42: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/deserialization/ClassDescriptorFactory.createClass:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    47: dup            
        //    48: ifnull          69
        //    51: astore          5
        //    53: iconst_0       
        //    54: istore          6
        //    56: iconst_0       
        //    57: istore          7
        //    59: aload           5
        //    61: astore          it
        //    63: iconst_0       
        //    64: istore          $i$a$-let-ClassDeserializer$createClass$1
        //    66: aload           it
        //    68: areturn        
        //    69: pop            
        //    70: goto            19
        //    73: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer.BLACK_LIST:Ljava/util/Set;
        //    76: aload_2         /* classId */
        //    77: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //    82: ifeq            87
        //    85: aconst_null    
        //    86: areturn        
        //    87: aload_1         /* key */
        //    88: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer$ClassKey.getClassData:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassData;
        //    91: dup            
        //    92: ifnull          98
        //    95: goto            112
        //    98: pop            
        //    99: aload_0         /* this */
        //   100: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer.components:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   103: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getClassDataFinder:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDataFinder;
        //   106: aload_2         /* classId */
        //   107: invokeinterface kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDataFinder.findClassData:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassData;
        //   112: dup            
        //   113: ifnull          119
        //   116: goto            122
        //   119: pop            
        //   120: aconst_null    
        //   121: areturn        
        //   122: astore          7
        //   124: aload           7
        //   126: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassData.component1:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   129: astore_3       
        //   130: aload           7
        //   132: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassData.component2:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
        //   135: astore          4
        //   137: aload           7
        //   139: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassData.component3:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;
        //   142: astore          5
        //   144: aload           7
        //   146: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassData.component4:()Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   149: astore          sourceElement
        //   151: aload_2         /* classId */
        //   152: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getOuterClassId:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   155: astore          outerClassId
        //   157: aload           outerClassId
        //   159: ifnull          223
        //   162: aload_0         /* this */
        //   163: aload           outerClassId
        //   165: aconst_null    
        //   166: iconst_2       
        //   167: aconst_null    
        //   168: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer.deserializeClass$default:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassData;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   171: dup            
        //   172: instanceof      Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
        //   175: ifne            180
        //   178: pop            
        //   179: aconst_null    
        //   180: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
        //   183: dup            
        //   184: ifnull          190
        //   187: goto            193
        //   190: pop            
        //   191: aconst_null    
        //   192: areturn        
        //   193: astore          outerClass
        //   195: aload           outerClass
        //   197: aload_2         /* classId */
        //   198: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getShortClassName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   201: dup            
        //   202: ldc             "classId.shortClassName"
        //   204: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   207: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.hasNestedClass$deserialization:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Z
        //   210: ifne            215
        //   213: aconst_null    
        //   214: areturn        
        //   215: aload           outerClass
        //   217: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   220: goto            401
        //   223: aload_0         /* this */
        //   224: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer.components:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   227: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getPackageFragmentProvider:()Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;
        //   230: aload_2         /* classId */
        //   231: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   234: dup            
        //   235: ldc             "classId.packageFqName"
        //   237: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   240: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider.getPackageFragments:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Ljava/util/List;
        //   245: astore          fragments
        //   247: aload           fragments
        //   249: checkcast       Ljava/lang/Iterable;
        //   252: astore          $this$firstOrNull$iv
        //   254: iconst_0       
        //   255: istore          $i$f$firstOrNull
        //   257: aload           $this$firstOrNull$iv
        //   259: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   264: astore          13
        //   266: aload           13
        //   268: invokeinterface java/util/Iterator.hasNext:()Z
        //   273: ifeq            337
        //   276: aload           13
        //   278: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   283: astore          element$iv
        //   285: aload           element$iv
        //   287: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //   290: astore          it
        //   292: iconst_0       
        //   293: istore          $i$a$-firstOrNull-ClassDeserializer$createClass$outerContext$fragment$1
        //   295: aload           it
        //   297: instanceof      Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializedPackageFragment;
        //   300: ifeq            324
        //   303: aload           it
        //   305: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializedPackageFragment;
        //   308: aload_2         /* classId */
        //   309: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getShortClassName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   312: dup            
        //   313: ldc             "classId.shortClassName"
        //   315: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   318: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializedPackageFragment.hasTopLevelClass:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Z
        //   321: ifeq            328
        //   324: iconst_1       
        //   325: goto            329
        //   328: iconst_0       
        //   329: ifeq            266
        //   332: aload           element$iv
        //   334: goto            338
        //   337: aconst_null    
        //   338: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //   341: dup            
        //   342: ifnull          348
        //   345: goto            351
        //   348: pop            
        //   349: aconst_null    
        //   350: areturn        
        //   351: astore          fragment
        //   353: aload_0         /* this */
        //   354: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDeserializer.components:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   357: aload           fragment
        //   359: aload_3         /* nameResolver */
        //   360: new             Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //   363: dup            
        //   364: aload           classProto
        //   366: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getTypeTable:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;
        //   369: dup            
        //   370: ldc             "classProto.typeTable"
        //   372: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   375: invokespecial   kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable.<init>:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable;)V
        //   378: getstatic       kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable.Companion:Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable$Companion;
        //   381: aload           classProto
        //   383: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getVersionRequirementTable:()Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable;
        //   386: dup            
        //   387: ldc             "classProto.versionRequirementTable"
        //   389: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   392: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable$Companion.create:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$VersionRequirementTable;)Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;
        //   395: aload           metadataVersion
        //   397: aconst_null    
        //   398: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.createContext:(Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/VersionRequirementTable;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedContainerSource;)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   401: astore          outerContext
        //   403: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
        //   406: dup            
        //   407: aload           outerContext
        //   409: aload           classProto
        //   411: aload_3         /* nameResolver */
        //   412: aload           metadataVersion
        //   414: aload           sourceElement
        //   416: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //   419: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   422: areturn        
        //    StackMapTable: 00 16 FE 00 13 07 00 51 00 07 00 53 71 07 00 30 F9 00 03 0D FF 00 0A 00 03 07 00 02 00 07 00 51 00 01 07 00 39 4D 07 00 39 FF 00 06 00 00 00 01 07 00 39 FF 00 02 00 03 07 00 02 00 07 00 51 00 01 07 00 39 FF 00 39 00 07 00 00 07 00 51 07 00 8F 07 00 91 07 00 93 07 00 95 00 01 07 00 30 FF 00 09 00 00 00 01 07 00 8D FF 00 02 00 07 00 00 07 00 51 07 00 8F 07 00 91 07 00 93 07 00 95 00 01 07 00 8D FF 00 15 00 0A 00 00 00 07 00 8F 07 00 91 07 00 93 07 00 95 00 00 07 00 8D 00 00 FF 00 07 00 07 07 00 02 00 07 00 51 07 00 8F 07 00 91 07 00 93 07 00 95 00 00 FF 00 2A 00 0E 07 00 02 00 07 00 51 07 00 8F 07 00 91 07 00 93 07 00 95 00 00 00 00 00 00 07 00 53 00 00 FC 00 39 07 00 04 03 40 01 FF 00 07 00 07 07 00 02 00 00 07 00 8F 07 00 91 07 00 93 07 00 95 00 00 40 07 00 04 FF 00 09 00 00 00 01 07 00 B8 FF 00 02 00 07 07 00 02 00 00 07 00 8F 07 00 91 07 00 93 07 00 95 00 01 07 00 B8 FF 00 31 00 07 00 00 00 07 00 8F 07 00 91 07 00 93 07 00 95 00 01 07 00 DF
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
    
    public ClassDeserializer(@NotNull final DeserializationComponents components) {
        Intrinsics.checkParameterIsNotNull(components, "components");
        this.components = components;
        this.classes = (Function1)this.components.getStorageManager().createMemoizedFunctionWithNullableValues((Function1<? super Object, ?>)new ClassDeserializer$classes.ClassDeserializer$classes$1(this));
    }
    
    static {
        Companion = new Companion(null);
        BLACK_LIST = SetsKt__SetsJVMKt.setOf(ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.cloneable.toSafe()));
    }
    
    public static final /* synthetic */ Set access$getBLACK_LIST$cp() {
        return ClassDeserializer.BLACK_LIST;
    }
    
    private static final class ClassKey
    {
        @NotNull
        private final ClassId classId;
        @Nullable
        private final ClassData classData;
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return other instanceof ClassKey && Intrinsics.areEqual(this.classId, ((ClassKey)other).classId);
        }
        
        @Override
        public int hashCode() {
            return this.classId.hashCode();
        }
        
        @NotNull
        public final ClassId getClassId() {
            return this.classId;
        }
        
        @Nullable
        public final ClassData getClassData() {
            return this.classData;
        }
        
        public ClassKey(@NotNull final ClassId classId, @Nullable final ClassData classData) {
            Intrinsics.checkParameterIsNotNull(classId, "classId");
            this.classId = classId;
            this.classData = classData;
        }
    }
    
    public static final class Companion
    {
        @NotNull
        public final Set<ClassId> getBLACK_LIST() {
            return ClassDeserializer.access$getBLACK_LIST$cp();
        }
        
        private Companion() {
        }
    }
}
