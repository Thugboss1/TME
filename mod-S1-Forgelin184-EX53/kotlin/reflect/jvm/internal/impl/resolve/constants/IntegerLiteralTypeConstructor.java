// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import java.util.Iterator;
import java.util.Collection;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.Lazy;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

public final class IntegerLiteralTypeConstructor implements TypeConstructor
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final long value;
    private final ModuleDescriptor module;
    @NotNull
    private final Set<KotlinType> possibleTypes;
    private final SimpleType type;
    private final Lazy supertypes$delegate;
    public static final Companion Companion;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(IntegerLiteralTypeConstructor.class), "supertypes", "getSupertypes()Ljava/util/List;")) };
        Companion = new Companion(null);
    }
    
    @NotNull
    public final Set<KotlinType> getPossibleTypes() {
        return this.possibleTypes;
    }
    
    private final boolean isContainsOnlyUnsignedTypes() {
        final Iterable $this$all$iv = PrimitiveTypeUtilKt.getAllSignedLiteralTypes(this.module);
        final int $i$f$all = 0;
        boolean b;
        if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
            b = true;
        }
        else {
            for (final Object element$iv : $this$all$iv) {
                final KotlinType it = (KotlinType)element$iv;
                final int n = 0;
                if (this.possibleTypes.contains(it)) {
                    b = false;
                    return b;
                }
            }
            b = true;
        }
        return b;
    }
    
    private final List<KotlinType> getSupertypes() {
        final Lazy supertypes$delegate = this.supertypes$delegate;
        final KProperty kProperty = IntegerLiteralTypeConstructor.$$delegatedProperties[0];
        return (List<KotlinType>)supertypes$delegate.getValue();
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getParameters() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Collection<KotlinType> getSupertypes() {
        return this.getSupertypes();
    }
    
    @Override
    public boolean isDenotable() {
        return false;
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getDeclarationDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public KotlinBuiltIns getBuiltIns() {
        return this.module.getBuiltIns();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "IntegerLiteralType" + this.valueToString();
    }
    
    public final boolean checkConstructor(@NotNull final TypeConstructor constructor) {
        Intrinsics.checkParameterIsNotNull(constructor, "constructor");
        final Iterable $this$any$iv = this.possibleTypes;
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final KotlinType it = (KotlinType)element$iv;
                final int n = 0;
                if (Intrinsics.areEqual(it.getConstructor(), constructor)) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    private final String valueToString() {
        return '[' + CollectionsKt___CollectionsKt.joinToString$default(this.possibleTypes, ",", null, null, 0, null, (Function1)IntegerLiteralTypeConstructor$valueToString.IntegerLiteralTypeConstructor$valueToString$1.INSTANCE, 30, null) + ']';
    }
    
    private IntegerLiteralTypeConstructor(final long value, final ModuleDescriptor module, final Set<? extends KotlinType> possibleTypes) {
        this.type = KotlinTypeFactory.integerLiteralType(Annotations.Companion.getEMPTY(), this, false);
        this.supertypes$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new IntegerLiteralTypeConstructor$supertypes.IntegerLiteralTypeConstructor$supertypes$2(this));
        this.value = value;
        this.module = module;
        this.possibleTypes = (Set<KotlinType>)possibleTypes;
    }
    
    public static final /* synthetic */ long access$getValue$p(final IntegerLiteralTypeConstructor $this) {
        return $this.value;
    }
    
    public static final /* synthetic */ ModuleDescriptor access$getModule$p(final IntegerLiteralTypeConstructor $this) {
        return $this.module;
    }
    
    public static final class Companion
    {
        @Nullable
        public final SimpleType findIntersectionType(@NotNull final Collection<? extends SimpleType> types) {
            Intrinsics.checkParameterIsNotNull(types, "types");
            return this.findCommonSuperTypeOrIntersectionType(types, Mode.INTERSECTION_TYPE);
        }
        
        private final SimpleType findCommonSuperTypeOrIntersectionType(final Collection<? extends SimpleType> types, final Mode mode) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokeinterface java/util/Collection.isEmpty:()Z
            //     6: ifeq            11
            //     9: aconst_null    
            //    10: areturn        
            //    11: aload_1         /* types */
            //    12: checkcast       Ljava/lang/Iterable;
            //    15: astore_3        /* $this$reduce$iv */
            //    16: iconst_0       
            //    17: istore          $i$f$reduce
            //    19: aload_3         /* $this$reduce$iv */
            //    20: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    25: astore          iterator$iv
            //    27: aload           iterator$iv
            //    29: invokeinterface java/util/Iterator.hasNext:()Z
            //    34: ifne            50
            //    37: new             Ljava/lang/UnsupportedOperationException;
            //    40: dup            
            //    41: ldc             "Empty collection can't be reduced."
            //    43: invokespecial   java/lang/UnsupportedOperationException.<init>:(Ljava/lang/String;)V
            //    46: checkcast       Ljava/lang/Throwable;
            //    49: athrow         
            //    50: aload           iterator$iv
            //    52: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    57: astore          accumulator$iv
            //    59: aload           iterator$iv
            //    61: invokeinterface java/util/Iterator.hasNext:()Z
            //    66: ifeq            107
            //    69: aload           accumulator$iv
            //    71: aload           iterator$iv
            //    73: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    78: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //    81: astore          7
            //    83: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //    86: astore          left
            //    88: iconst_0       
            //    89: istore          $i$a$-reduce-IntegerLiteralTypeConstructor$Companion$findCommonSuperTypeOrIntersectionType$1
            //    91: getstatic       kotlin/reflect/jvm/internal/impl/resolve/constants/IntegerLiteralTypeConstructor.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/constants/IntegerLiteralTypeConstructor$Companion;
            //    94: aload           left
            //    96: aload           right
            //    98: aload_2         /* mode */
            //    99: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/constants/IntegerLiteralTypeConstructor$Companion.fold:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/resolve/constants/IntegerLiteralTypeConstructor$Companion$Mode;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   102: astore          accumulator$iv
            //   104: goto            59
            //   107: aload           accumulator$iv
            //   109: checkcast       Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   112: areturn        
            //    Signature:
            //  (Ljava/util/Collection<+Lkotlin/reflect/jvm/internal/impl/types/SimpleType;>;Lkotlin/reflect/jvm/internal/impl/resolve/constants/IntegerLiteralTypeConstructor$Companion$Mode;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //    StackMapTable: 00 04 FF 00 0B 00 03 00 07 00 24 07 00 07 00 00 FF 00 26 00 06 00 00 07 00 07 00 00 07 00 30 00 00 FC 00 08 07 00 04 FF 00 2F 00 07 00 00 00 00 00 00 07 00 04 00 00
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
        
        private final SimpleType fold(final SimpleType left, final SimpleType right, final Mode mode) {
            if (left == null || right == null) {
                return null;
            }
            final TypeConstructor leftConstructor = left.getConstructor();
            final TypeConstructor rightConstructor = right.getConstructor();
            return (leftConstructor instanceof IntegerLiteralTypeConstructor && rightConstructor instanceof IntegerLiteralTypeConstructor) ? this.fold((IntegerLiteralTypeConstructor)leftConstructor, (IntegerLiteralTypeConstructor)rightConstructor, mode) : ((leftConstructor instanceof IntegerLiteralTypeConstructor) ? this.fold((IntegerLiteralTypeConstructor)leftConstructor, right) : ((rightConstructor instanceof IntegerLiteralTypeConstructor) ? this.fold((IntegerLiteralTypeConstructor)rightConstructor, left) : null));
        }
        
        private final SimpleType fold(final IntegerLiteralTypeConstructor left, final IntegerLiteralTypeConstructor right, final Mode mode) {
            final Set possibleTypes = switch (IntegerLiteralTypeConstructor$Companion$WhenMappings.$EnumSwitchMapping$0[mode.ordinal()]) {
                case 1 -> CollectionsKt___CollectionsKt.intersect((Iterable<?>)left.getPossibleTypes(), (Iterable<?>)right.getPossibleTypes());
                case 2 -> CollectionsKt___CollectionsKt.union((Iterable<?>)left.getPossibleTypes(), (Iterable<?>)right.getPossibleTypes());
                default -> throw new NoWhenBranchMatchedException();
            };
            final IntegerLiteralTypeConstructor constructor = new IntegerLiteralTypeConstructor(IntegerLiteralTypeConstructor.access$getValue$p(left), IntegerLiteralTypeConstructor.access$getModule$p(left), possibleTypes, null);
            return KotlinTypeFactory.integerLiteralType(Annotations.Companion.getEMPTY(), constructor, false);
        }
        
        private final SimpleType fold(final IntegerLiteralTypeConstructor left, final SimpleType right) {
            return left.getPossibleTypes().contains(right) ? right : null;
        }
        
        private Companion() {
        }
        
        private enum Mode
        {
            COMMON_SUPER_TYPE, 
            INTERSECTION_TYPE;
        }
    }
}
