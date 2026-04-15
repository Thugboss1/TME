// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.jvm.JvmStatic;
import kotlin.TypeCastException;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;

public final class BuiltInFictitiousFunctionClassFactory implements ClassDescriptorFactory
{
    private final StorageManager storageManager;
    private final ModuleDescriptor module;
    public static final Companion Companion;
    
    @Override
    public boolean shouldCreateClass(@NotNull final FqName packageFqName, @NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(packageFqName, "packageFqName");
        Intrinsics.checkParameterIsNotNull(name, "name");
        final String string2 = name.asString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "name.asString()");
        final String string = string2;
        return (StringsKt__StringsJVMKt.startsWith$default(string, "Function", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(string, "KFunction", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(string, "SuspendFunction", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(string, "KSuspendFunction", false, 2, null)) && BuiltInFictitiousFunctionClassFactory.Companion.parseClassName(string, packageFqName) != null;
    }
    
    @Nullable
    @Override
    public ClassDescriptor createClass(@NotNull final ClassId classId) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "classId"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* classId */
        //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.isLocal:()Z
        //    10: ifne            20
        //    13: aload_1         /* classId */
        //    14: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.isNestedClass:()Z
        //    17: ifeq            22
        //    20: aconst_null    
        //    21: areturn        
        //    22: aload_1         /* classId */
        //    23: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getRelativeClassName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    26: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
        //    29: dup            
        //    30: ldc             "classId.relativeClassName.asString()"
        //    32: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    35: astore_2        /* className */
        //    36: aload_2         /* className */
        //    37: checkcast       Ljava/lang/CharSequence;
        //    40: ldc             "Function"
        //    42: checkcast       Ljava/lang/CharSequence;
        //    45: iconst_0       
        //    46: iconst_2       
        //    47: aconst_null    
        //    48: invokestatic    kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
        //    51: ifne            56
        //    54: aconst_null    
        //    55: areturn        
        //    56: aload_1         /* classId */
        //    57: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    60: dup            
        //    61: ldc             "classId.packageFqName"
        //    63: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    66: astore_3        /* packageFqName */
        //    67: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/BuiltInFictitiousFunctionClassFactory.Companion:Lkotlin/reflect/jvm/internal/impl/builtins/functions/BuiltInFictitiousFunctionClassFactory$Companion;
        //    70: aload_2         /* className */
        //    71: aload_3         /* packageFqName */
        //    72: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/functions/BuiltInFictitiousFunctionClassFactory$Companion.access$parseClassName:(Lkotlin/reflect/jvm/internal/impl/builtins/functions/BuiltInFictitiousFunctionClassFactory$Companion;Ljava/lang/String;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/builtins/functions/BuiltInFictitiousFunctionClassFactory$KindWithArity;
        //    75: dup            
        //    76: ifnull          82
        //    79: goto            85
        //    82: pop            
        //    83: aconst_null    
        //    84: areturn        
        //    85: astore          6
        //    87: aload           6
        //    89: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/BuiltInFictitiousFunctionClassFactory$KindWithArity.component1:()Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
        //    92: astore          4
        //    94: aload           6
        //    96: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/BuiltInFictitiousFunctionClassFactory$KindWithArity.component2:()I
        //    99: istore          arity
        //   101: aload_0         /* this */
        //   102: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/BuiltInFictitiousFunctionClassFactory.module:Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //   105: aload_3         /* packageFqName */
        //   106: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getPackage:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/descriptors/PackageViewDescriptor;
        //   111: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/PackageViewDescriptor.getFragments:()Ljava/util/List;
        //   116: checkcast       Ljava/lang/Iterable;
        //   119: astore          $this$filterIsInstance$iv
        //   121: iconst_0       
        //   122: istore          $i$f$filterIsInstance
        //   124: aload           $this$filterIsInstance$iv
        //   126: astore          9
        //   128: new             Ljava/util/ArrayList;
        //   131: dup            
        //   132: invokespecial   java/util/ArrayList.<init>:()V
        //   135: checkcast       Ljava/util/Collection;
        //   138: astore          destination$iv$iv
        //   140: iconst_0       
        //   141: istore          $i$f$filterIsInstanceTo
        //   143: aload           $this$filterIsInstanceTo$iv$iv
        //   145: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   150: astore          12
        //   152: aload           12
        //   154: invokeinterface java/util/Iterator.hasNext:()Z
        //   159: ifeq            192
        //   162: aload           12
        //   164: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   169: astore          element$iv$iv
        //   171: aload           element$iv$iv
        //   173: instanceof      Lkotlin/reflect/jvm/internal/impl/builtins/BuiltInsPackageFragment;
        //   176: ifeq            152
        //   179: aload           destination$iv$iv
        //   181: aload           element$iv$iv
        //   183: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   188: pop            
        //   189: goto            152
        //   192: aload           destination$iv$iv
        //   194: checkcast       Ljava/util/List;
        //   197: astore          builtInsFragments
        //   199: aload           builtInsFragments
        //   201: checkcast       Ljava/lang/Iterable;
        //   204: astore          $this$filterIsInstance$iv
        //   206: iconst_0       
        //   207: istore          $i$f$filterIsInstance
        //   209: aload           $this$filterIsInstance$iv
        //   211: astore          10
        //   213: new             Ljava/util/ArrayList;
        //   216: dup            
        //   217: invokespecial   java/util/ArrayList.<init>:()V
        //   220: checkcast       Ljava/util/Collection;
        //   223: astore          destination$iv$iv
        //   225: iconst_0       
        //   226: istore          $i$f$filterIsInstanceTo
        //   228: aload           $this$filterIsInstanceTo$iv$iv
        //   230: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   235: astore          13
        //   237: aload           13
        //   239: invokeinterface java/util/Iterator.hasNext:()Z
        //   244: ifeq            277
        //   247: aload           13
        //   249: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   254: astore          element$iv$iv
        //   256: aload           element$iv$iv
        //   258: instanceof      Lkotlin/reflect/jvm/internal/impl/builtins/FunctionInterfacePackageFragment;
        //   261: ifeq            237
        //   264: aload           destination$iv$iv
        //   266: aload           element$iv$iv
        //   268: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   273: pop            
        //   274: goto            237
        //   277: aload           destination$iv$iv
        //   279: checkcast       Ljava/util/List;
        //   282: invokestatic    kotlin/collections/CollectionsKt.firstOrNull:(Ljava/util/List;)Ljava/lang/Object;
        //   285: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/FunctionInterfacePackageFragment;
        //   288: dup            
        //   289: ifnull          298
        //   292: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/BuiltInsPackageFragment;
        //   295: goto            307
        //   298: pop            
        //   299: aload           builtInsFragments
        //   301: invokestatic    kotlin/collections/CollectionsKt.first:(Ljava/util/List;)Ljava/lang/Object;
        //   304: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/BuiltInsPackageFragment;
        //   307: astore          containingPackageFragment
        //   309: new             Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
        //   312: dup            
        //   313: aload_0         /* this */
        //   314: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/BuiltInFictitiousFunctionClassFactory.storageManager:Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   317: aload           containingPackageFragment
        //   319: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //   322: aload           kind
        //   324: iload           arity
        //   326: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;I)V
        //   329: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   332: areturn        
        //    StackMapTable: 00 0B F9 00 14 FD 00 01 07 00 02 07 00 4F FC 00 21 07 00 3C FF 00 19 00 00 00 01 07 00 09 FF 00 02 00 04 07 00 02 00 00 07 00 3A 00 01 07 00 09 FF 00 42 00 0D 07 00 02 00 00 00 07 00 8E 01 00 00 00 00 07 00 88 00 07 00 90 00 00 F9 00 27 FF 00 2C 00 0E 07 00 02 00 00 00 07 00 8E 01 07 00 9F 00 00 00 00 07 00 88 00 07 00 90 00 00 F9 00 27 FF 00 14 00 07 07 00 02 00 00 00 07 00 8E 01 07 00 9F 00 01 07 00 A1 FF 00 08 00 06 07 00 02 00 00 00 07 00 8E 01 00 01 07 00 99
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
    
    @NotNull
    @Override
    public Collection<ClassDescriptor> getAllContributedClassesIfPossible(@NotNull final FqName packageFqName) {
        Intrinsics.checkParameterIsNotNull(packageFqName, "packageFqName");
        return (Collection)SetsKt__SetsKt.emptySet();
    }
    
    public BuiltInFictitiousFunctionClassFactory(@NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(module, "module");
        this.storageManager = storageManager;
        this.module = module;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    private static final class KindWithArity
    {
        @NotNull
        private final FunctionClassDescriptor.Kind kind;
        private final int arity;
        
        @NotNull
        public final FunctionClassDescriptor.Kind getKind() {
            return this.kind;
        }
        
        public KindWithArity(@NotNull final FunctionClassDescriptor.Kind kind, final int arity) {
            Intrinsics.checkParameterIsNotNull(kind, "kind");
            this.kind = kind;
            this.arity = arity;
        }
        
        @NotNull
        public final FunctionClassDescriptor.Kind component1() {
            return this.kind;
        }
        
        public final int component2() {
            return this.arity;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "KindWithArity(kind=" + this.kind + ", arity=" + this.arity + ")";
        }
        
        @Override
        public int hashCode() {
            final FunctionClassDescriptor.Kind kind = this.kind;
            return ((kind != null) ? kind.hashCode() : 0) * 31 + this.arity;
        }
        
        @Override
        public boolean equals(@Nullable final Object o) {
            if (this != o) {
                if (o instanceof KindWithArity) {
                    final KindWithArity kindWithArity = (KindWithArity)o;
                    if (Intrinsics.areEqual(this.kind, kindWithArity.kind) && this.arity == kindWithArity.arity) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
    }
    
    public static final class Companion
    {
        private final KindWithArity parseClassName(final String className, final FqName packageFqName) {
            final FunctionClassDescriptor.Kind byClassNamePrefix = FunctionClassDescriptor.Kind.Companion.byClassNamePrefix(packageFqName, className);
            if (byClassNamePrefix == null) {
                return null;
            }
            final FunctionClassDescriptor.Kind kind = byClassNamePrefix;
            final String prefix = kind.getClassNamePrefix();
            final Companion companion = this;
            final int length = prefix.length();
            final Companion companion2 = companion;
            if (className == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            final String substring = className.substring(length);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.String).substring(startIndex)");
            final Integer int1 = companion2.toInt(substring);
            if (int1 != null) {
                final int arity = int1;
                return new KindWithArity(kind, arity);
            }
            return null;
        }
        
        @JvmStatic
        @Nullable
        public final FunctionClassDescriptor.Kind getFunctionalClassKind(@NotNull final String className, @NotNull final FqName packageFqName) {
            Intrinsics.checkParameterIsNotNull(className, "className");
            Intrinsics.checkParameterIsNotNull(packageFqName, "packageFqName");
            final KindWithArity className2 = this.parseClassName(className, packageFqName);
            return (className2 != null) ? className2.getKind() : null;
        }
        
        private final Integer toInt(final String s) {
            if (s.length() == 0) {
                return null;
            }
            int result = 0;
            final int length = s.length();
            int i = 0;
            while (i < length) {
                final char c = s.charAt(i);
                final int d = c - '0';
                final int n = 9;
                final int n2 = 0;
                final int n3 = d;
                if (n2 <= n3) {
                    if (n >= n3) {
                        result = result * 10 + d;
                        ++i;
                        continue;
                    }
                }
                return null;
            }
            return result;
        }
        
        private Companion() {
        }
    }
}
