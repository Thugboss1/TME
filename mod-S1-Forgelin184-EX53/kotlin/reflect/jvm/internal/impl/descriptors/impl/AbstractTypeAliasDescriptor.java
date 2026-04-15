// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.TypeCastException;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;

public abstract class AbstractTypeAliasDescriptor extends DeclarationDescriptorNonRootImpl implements TypeAliasDescriptor
{
    private List<? extends TypeParameterDescriptor> declaredTypeParametersImpl;
    private final AbstractTypeAliasDescriptor$typeConstructor.AbstractTypeAliasDescriptor$typeConstructor$1 typeConstructor;
    private final Visibility visibilityImpl;
    
    @NotNull
    protected abstract StorageManager getStorageManager();
    
    public final void initialize(@NotNull final List<? extends TypeParameterDescriptor> declaredTypeParameters) {
        Intrinsics.checkParameterIsNotNull(declaredTypeParameters, "declaredTypeParameters");
        this.declaredTypeParametersImpl = declaredTypeParameters;
    }
    
    @Override
    public <R, D> R accept(@NotNull final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        Intrinsics.checkParameterIsNotNull(visitor, "visitor");
        return visitor.visitTypeAliasDescriptor(this, data);
    }
    
    @Override
    public boolean isInner() {
        return TypeUtils.contains(this.getUnderlyingType(), (Function1<UnwrappedType, Boolean>)new AbstractTypeAliasDescriptor$isInner.AbstractTypeAliasDescriptor$isInner$1(this));
    }
    
    @NotNull
    public final Collection<TypeAliasConstructorDescriptor> getTypeAliasConstructors() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeAliasDescriptor.getClassDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //     4: dup            
        //     5: ifnull          11
        //     8: goto            19
        //    11: pop            
        //    12: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    15: checkcast       Ljava/util/Collection;
        //    18: areturn        
        //    19: astore_1        /* classDescriptor */
        //    20: aload_1         /* classDescriptor */
        //    21: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getConstructors:()Ljava/util/Collection;
        //    26: dup            
        //    27: ldc             "classDescriptor.constructors"
        //    29: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: checkcast       Ljava/lang/Iterable;
        //    35: astore_2        /* $this$mapNotNull$iv */
        //    36: iconst_0       
        //    37: istore_3        /* $i$f$mapNotNull */
        //    38: aload_2         /* $this$mapNotNull$iv */
        //    39: astore          4
        //    41: new             Ljava/util/ArrayList;
        //    44: dup            
        //    45: invokespecial   java/util/ArrayList.<init>:()V
        //    48: checkcast       Ljava/util/Collection;
        //    51: astore          destination$iv$iv
        //    53: iconst_0       
        //    54: istore          $i$f$mapNotNullTo
        //    56: aload           $this$mapNotNullTo$iv$iv
        //    58: astore          $this$forEach$iv$iv$iv
        //    60: iconst_0       
        //    61: istore          $i$f$forEach
        //    63: aload           $this$forEach$iv$iv$iv
        //    65: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    70: astore          9
        //    72: aload           9
        //    74: invokeinterface java/util/Iterator.hasNext:()Z
        //    79: ifeq            167
        //    82: aload           9
        //    84: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    89: astore          element$iv$iv$iv
        //    91: aload           element$iv$iv$iv
        //    93: astore          element$iv$iv
        //    95: iconst_0       
        //    96: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    98: aload           element$iv$iv
        //   100: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   103: astore          it
        //   105: iconst_0       
        //   106: istore          $i$a$-mapNotNull-AbstractTypeAliasDescriptor$getTypeAliasConstructors$1
        //   108: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion;
        //   111: aload_0         /* this */
        //   112: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeAliasDescriptor.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   115: aload_0         /* this */
        //   116: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   119: aload           it
        //   121: dup            
        //   122: ldc             "it"
        //   124: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   127: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion.createIfAvailable:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptor;
        //   130: dup            
        //   131: ifnull          162
        //   134: astore          15
        //   136: iconst_0       
        //   137: istore          16
        //   139: iconst_0       
        //   140: istore          17
        //   142: aload           15
        //   144: astore          it$iv$iv
        //   146: iconst_0       
        //   147: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   149: aload           destination$iv$iv
        //   151: aload           it$iv$iv
        //   153: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   158: pop            
        //   159: goto            163
        //   162: pop            
        //   163: nop            
        //   164: goto            72
        //   167: nop            
        //   168: aload           destination$iv$iv
        //   170: checkcast       Ljava/util/List;
        //   173: checkcast       Ljava/util/Collection;
        //   176: areturn        
        //    Signature:
        //  ()Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptor;>;
        //    StackMapTable: 00 06 FF 00 0B 00 00 00 01 07 00 4C FF 00 07 00 01 07 00 02 00 01 07 00 4C FF 00 34 00 0A 07 00 02 00 00 00 00 07 00 54 00 00 00 07 00 69 00 00 F7 00 59 07 00 88 00 FF 00 03 00 06 00 00 00 00 00 07 00 54 00 00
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
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        final List<? extends TypeParameterDescriptor> declaredTypeParametersImpl = this.declaredTypeParametersImpl;
        if (declaredTypeParametersImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("declaredTypeParametersImpl");
        }
        return (List<TypeParameterDescriptor>)declaredTypeParametersImpl;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        return Modality.FINAL;
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        return this.visibilityImpl;
    }
    
    @Override
    public boolean isExpect() {
        return false;
    }
    
    @Override
    public boolean isActual() {
        return false;
    }
    
    @Override
    public boolean isExternal() {
        return false;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        return (TypeConstructor)this.typeConstructor;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "typealias " + this.getName().asString();
    }
    
    @NotNull
    @Override
    public TypeAliasDescriptor getOriginal() {
        final DeclarationDescriptorWithSource original = super.getOriginal();
        if (original == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        }
        return (TypeAliasDescriptor)original;
    }
    
    @NotNull
    protected abstract List<TypeParameterDescriptor> getTypeConstructorTypeParameters();
    
    @NotNull
    protected final SimpleType computeDefaultType() {
        final ClassifierDescriptor classifierDescriptor = this;
        final ClassDescriptor classDescriptor = this.getClassDescriptor();
        MemberScope unsubstitutedMemberScope;
        if (classDescriptor == null || (unsubstitutedMemberScope = classDescriptor.getUnsubstitutedMemberScope()) == null) {
            unsubstitutedMemberScope = MemberScope.Empty.INSTANCE;
        }
        final SimpleType unsubstitutedType = TypeUtils.makeUnsubstitutedType(classifierDescriptor, unsubstitutedMemberScope);
        Intrinsics.checkExpressionValueIsNotNull(unsubstitutedType, "TypeUtils.makeUnsubstitu\u2026ope ?: MemberScope.Empty)");
        return unsubstitutedType;
    }
    
    public AbstractTypeAliasDescriptor(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final SourceElement sourceElement, @NotNull final Visibility visibilityImpl) {
        Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(sourceElement, "sourceElement");
        Intrinsics.checkParameterIsNotNull(visibilityImpl, "visibilityImpl");
        super(containingDeclaration, annotations, name, sourceElement);
        this.visibilityImpl = visibilityImpl;
        this.typeConstructor = new AbstractTypeAliasDescriptor$typeConstructor.AbstractTypeAliasDescriptor$typeConstructor$1(this);
    }
}
