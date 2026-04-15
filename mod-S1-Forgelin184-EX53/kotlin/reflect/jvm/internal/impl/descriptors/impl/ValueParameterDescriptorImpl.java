// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.Lazy;
import kotlin.reflect.KProperty;
import kotlin.jvm.JvmStatic;
import java.util.List;
import kotlin.jvm.functions.Function0;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;

public class ValueParameterDescriptorImpl extends VariableDescriptorImpl implements ValueParameterDescriptor
{
    private final ValueParameterDescriptor original;
    private final int index;
    private final boolean declaresDefaultValue;
    private final boolean isCrossinline;
    private final boolean isNoinline;
    @Nullable
    private final KotlinType varargElementType;
    public static final Companion Companion;
    
    @NotNull
    @Override
    public CallableDescriptor getContainingDeclaration() {
        final DeclarationDescriptor containingDeclaration = super.getContainingDeclaration();
        if (containingDeclaration == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        }
        return (CallableDescriptor)containingDeclaration;
    }
    
    @Override
    public boolean declaresDefaultValue() {
        if (this.declaresDefaultValue) {
            final CallableDescriptor containingDeclaration = this.getContainingDeclaration();
            if (containingDeclaration == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
            }
            final CallableMemberDescriptor.Kind kind = ((CallableMemberDescriptor)containingDeclaration).getKind();
            Intrinsics.checkExpressionValueIsNotNull(kind, "(containingDeclaration a\u2026bleMemberDescriptor).kind");
            if (kind.isReal()) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    @Override
    public ValueParameterDescriptor getOriginal() {
        return (this.original == this) ? this : this.original.getOriginal();
    }
    
    @NotNull
    @Override
    public ValueParameterDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        Intrinsics.checkParameterIsNotNull(substitutor, "substitutor");
        if (substitutor.isEmpty()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <R, D> R accept(@NotNull final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        Intrinsics.checkParameterIsNotNull(visitor, "visitor");
        return visitor.visitValueParameterDescriptor(this, data);
    }
    
    @Override
    public boolean isVar() {
        return false;
    }
    
    @Nullable
    public Void getCompileTimeInitializer() {
        return null;
    }
    
    @NotNull
    @Override
    public ValueParameterDescriptor copy(@NotNull final CallableDescriptor newOwner, @NotNull final Name newName, final int newIndex) {
        Intrinsics.checkParameterIsNotNull(newOwner, "newOwner");
        Intrinsics.checkParameterIsNotNull(newName, "newName");
        final ValueParameterDescriptor original = null;
        final Annotations annotations = this.getAnnotations();
        Intrinsics.checkExpressionValueIsNotNull(annotations, "annotations");
        final KotlinType type = this.getType();
        Intrinsics.checkExpressionValueIsNotNull(type, "type");
        final boolean declaresDefaultValue = this.declaresDefaultValue();
        final boolean crossinline = this.isCrossinline();
        final boolean noinline = this.isNoinline();
        final KotlinType varargElementType = this.getVarargElementType();
        final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
        Intrinsics.checkExpressionValueIsNotNull(no_SOURCE, "SourceElement.NO_SOURCE");
        return new ValueParameterDescriptorImpl(newOwner, original, newIndex, annotations, newName, type, declaresDefaultValue, crossinline, noinline, varargElementType, no_SOURCE);
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        final Visibility local = Visibilities.LOCAL;
        Intrinsics.checkExpressionValueIsNotNull(local, "Visibilities.LOCAL");
        return local;
    }
    
    @NotNull
    @Override
    public Collection<ValueParameterDescriptor> getOverriddenDescriptors() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getOverriddenDescriptors:()Ljava/util/Collection;
        //     9: dup            
        //    10: ldc             "containingDeclaration.overriddenDescriptors"
        //    12: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    15: checkcast       Ljava/lang/Iterable;
        //    18: astore_1        /* $this$map$iv */
        //    19: iconst_0       
        //    20: istore_2        /* $i$f$map */
        //    21: aload_1         /* $this$map$iv */
        //    22: astore_3       
        //    23: new             Ljava/util/ArrayList;
        //    26: dup            
        //    27: aload_1         /* $this$map$iv */
        //    28: bipush          10
        //    30: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    33: invokespecial   java/util/ArrayList.<init>:(I)V
        //    36: checkcast       Ljava/util/Collection;
        //    39: astore          destination$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$mapTo
        //    44: aload_3         /* $this$mapTo$iv$iv */
        //    45: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    50: astore          6
        //    52: aload           6
        //    54: invokeinterface java/util/Iterator.hasNext:()Z
        //    59: ifeq            125
        //    62: aload           6
        //    64: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    69: astore          item$iv$iv
        //    71: aload           destination$iv$iv
        //    73: aload           item$iv$iv
        //    75: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //    78: astore          8
        //    80: astore          10
        //    82: iconst_0       
        //    83: istore          $i$a$-map-ValueParameterDescriptorImpl$getOverriddenDescriptors$1
        //    85: aload           it
        //    87: dup            
        //    88: ldc             "it"
        //    90: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    93: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getValueParameters:()Ljava/util/List;
        //    98: aload_0         /* this */
        //    99: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl.getIndex:()I
        //   102: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   107: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   110: astore          11
        //   112: aload           10
        //   114: aload           11
        //   116: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   121: pop            
        //   122: goto            52
        //   125: aload           destination$iv$iv
        //   127: checkcast       Ljava/util/List;
        //   130: checkcast       Ljava/util/Collection;
        //   133: areturn        
        //    Signature:
        //  ()Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;>;
        //    StackMapTable: 00 02 FF 00 34 00 07 07 00 02 00 00 00 07 00 CA 00 07 00 D0 00 00 FF 00 48 00 05 00 00 00 00 07 00 CA 00 00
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
    public int getIndex() {
        return this.index;
    }
    
    @Override
    public boolean isCrossinline() {
        return this.isCrossinline;
    }
    
    @Override
    public boolean isNoinline() {
        return this.isNoinline;
    }
    
    @Nullable
    @Override
    public KotlinType getVarargElementType() {
        return this.varargElementType;
    }
    
    public ValueParameterDescriptorImpl(@NotNull final CallableDescriptor containingDeclaration, @Nullable final ValueParameterDescriptor original, final int index, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final KotlinType outType, final boolean declaresDefaultValue, final boolean isCrossinline, final boolean isNoinline, @Nullable final KotlinType varargElementType, @NotNull final SourceElement source) {
        Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(outType, "outType");
        Intrinsics.checkParameterIsNotNull(source, "source");
        super(containingDeclaration, annotations, name, outType, source);
        this.index = index;
        this.declaresDefaultValue = declaresDefaultValue;
        this.isCrossinline = isCrossinline;
        this.isNoinline = isNoinline;
        this.varargElementType = varargElementType;
        ValueParameterDescriptor original2 = original;
        if (original == null) {
            original2 = this;
        }
        this.original = original2;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Override
    public boolean isLateInit() {
        return DefaultImpls.isLateInit(this);
    }
    
    @JvmStatic
    @NotNull
    public static final ValueParameterDescriptorImpl createWithDestructuringDeclarations(@NotNull final CallableDescriptor containingDeclaration, @Nullable final ValueParameterDescriptor original, final int index, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final KotlinType outType, final boolean declaresDefaultValue, final boolean isCrossinline, final boolean isNoinline, @Nullable final KotlinType varargElementType, @NotNull final SourceElement source, @Nullable final Function0<? extends List<? extends VariableDescriptor>> destructuringVariables) {
        return ValueParameterDescriptorImpl.Companion.createWithDestructuringDeclarations(containingDeclaration, original, index, annotations, name, outType, declaresDefaultValue, isCrossinline, isNoinline, varargElementType, source, destructuringVariables);
    }
    
    public static final class Companion
    {
        @JvmStatic
        @NotNull
        public final ValueParameterDescriptorImpl createWithDestructuringDeclarations(@NotNull final CallableDescriptor containingDeclaration, @Nullable final ValueParameterDescriptor original, final int index, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final KotlinType outType, final boolean declaresDefaultValue, final boolean isCrossinline, final boolean isNoinline, @Nullable final KotlinType varargElementType, @NotNull final SourceElement source, @Nullable final Function0<? extends List<? extends VariableDescriptor>> destructuringVariables) {
            Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
            Intrinsics.checkParameterIsNotNull(annotations, "annotations");
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(outType, "outType");
            Intrinsics.checkParameterIsNotNull(source, "source");
            return (destructuringVariables == null) ? new ValueParameterDescriptorImpl(containingDeclaration, original, index, annotations, name, outType, declaresDefaultValue, isCrossinline, isNoinline, varargElementType, source) : new WithDestructuringDeclaration(containingDeclaration, original, index, annotations, name, outType, declaresDefaultValue, isCrossinline, isNoinline, varargElementType, source, destructuringVariables);
        }
        
        private Companion() {
        }
    }
    
    public static final class WithDestructuringDeclaration extends ValueParameterDescriptorImpl
    {
        static final /* synthetic */ KProperty[] $$delegatedProperties;
        @NotNull
        private final Lazy destructuringVariables$delegate;
        
        static {
            $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WithDestructuringDeclaration.class), "destructuringVariables", "getDestructuringVariables()Ljava/util/List;")) };
        }
        
        @NotNull
        public final List<VariableDescriptor> getDestructuringVariables() {
            final Lazy destructuringVariables$delegate = this.destructuringVariables$delegate;
            final KProperty kProperty = WithDestructuringDeclaration.$$delegatedProperties[0];
            return (List<VariableDescriptor>)destructuringVariables$delegate.getValue();
        }
        
        @NotNull
        @Override
        public ValueParameterDescriptor copy(@NotNull final CallableDescriptor newOwner, @NotNull final Name newName, final int newIndex) {
            Intrinsics.checkParameterIsNotNull(newOwner, "newOwner");
            Intrinsics.checkParameterIsNotNull(newName, "newName");
            final ValueParameterDescriptor original = null;
            final Annotations annotations = this.getAnnotations();
            Intrinsics.checkExpressionValueIsNotNull(annotations, "annotations");
            final KotlinType type = this.getType();
            Intrinsics.checkExpressionValueIsNotNull(type, "type");
            final boolean declaresDefaultValue = this.declaresDefaultValue();
            final boolean crossinline = this.isCrossinline();
            final boolean noinline = this.isNoinline();
            final KotlinType varargElementType = this.getVarargElementType();
            final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
            Intrinsics.checkExpressionValueIsNotNull(no_SOURCE, "SourceElement.NO_SOURCE");
            return new WithDestructuringDeclaration(newOwner, original, newIndex, annotations, newName, type, declaresDefaultValue, crossinline, noinline, varargElementType, no_SOURCE, (Function0<? extends List<? extends VariableDescriptor>>)new ValueParameterDescriptorImpl$WithDestructuringDeclaration$copy.ValueParameterDescriptorImpl$WithDestructuringDeclaration$copy$1(this));
        }
        
        public WithDestructuringDeclaration(@NotNull final CallableDescriptor containingDeclaration, @Nullable final ValueParameterDescriptor original, final int index, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final KotlinType outType, final boolean declaresDefaultValue, final boolean isCrossinline, final boolean isNoinline, @Nullable final KotlinType varargElementType, @NotNull final SourceElement source, @NotNull final Function0<? extends List<? extends VariableDescriptor>> destructuringVariables) {
            Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
            Intrinsics.checkParameterIsNotNull(annotations, "annotations");
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(outType, "outType");
            Intrinsics.checkParameterIsNotNull(source, "source");
            Intrinsics.checkParameterIsNotNull(destructuringVariables, "destructuringVariables");
            super(containingDeclaration, original, index, annotations, name, outType, declaresDefaultValue, isCrossinline, isNoinline, varargElementType, source);
            this.destructuringVariables$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)destructuringVariables);
        }
    }
}
