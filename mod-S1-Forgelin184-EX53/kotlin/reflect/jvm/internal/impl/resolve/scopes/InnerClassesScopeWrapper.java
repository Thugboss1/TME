// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Set;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

public final class InnerClassesScopeWrapper extends MemberScopeImpl
{
    @NotNull
    private final MemberScope workerScope;
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        final ClassifierDescriptor contributedClassifier = this.workerScope.getContributedClassifier(name, location);
        ClassifierDescriptor classifierDescriptor2;
        if (contributedClassifier != null) {
            final ClassifierDescriptor it = contributedClassifier;
            final int n = 0;
            ClassifierDescriptor classifierDescriptor;
            if (!((classifierDescriptor = it) instanceof ClassDescriptor)) {
                classifierDescriptor = null;
            }
            final ClassDescriptor classDescriptor = (ClassDescriptor)classifierDescriptor;
            if (classDescriptor != null) {
                classifierDescriptor2 = classDescriptor;
            }
            else {
                ClassifierDescriptor classifierDescriptor3;
                if (!((classifierDescriptor3 = it) instanceof TypeAliasDescriptor)) {
                    classifierDescriptor3 = null;
                }
                classifierDescriptor2 = classifierDescriptor3;
            }
        }
        else {
            classifierDescriptor2 = null;
        }
        return classifierDescriptor2;
    }
    
    @NotNull
    @Override
    public List<ClassifierDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "kindFilter"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameFilter */
        //     7: ldc             "nameFilter"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* kindFilter */
        //    13: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    16: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.getCLASSIFIERS_MASK:()I
        //    19: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.restrictedToKindsOrNull:(I)Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;
        //    22: dup            
        //    23: ifnull          29
        //    26: goto            37
        //    29: pop            
        //    30: iconst_0       
        //    31: istore          4
        //    33: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    36: areturn        
        //    37: astore_3        /* restrictedFilter */
        //    38: aload_0         /* this */
        //    39: getfield        kotlin/reflect/jvm/internal/impl/resolve/scopes/InnerClassesScopeWrapper.workerScope:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    42: aload_3         /* restrictedFilter */
        //    43: aload_2         /* nameFilter */
        //    44: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedDescriptors:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //    49: checkcast       Ljava/lang/Iterable;
        //    52: astore          $this$filterIsInstance$iv
        //    54: iconst_0       
        //    55: istore          $i$f$filterIsInstance
        //    57: aload           $this$filterIsInstance$iv
        //    59: astore          6
        //    61: new             Ljava/util/ArrayList;
        //    64: dup            
        //    65: invokespecial   java/util/ArrayList.<init>:()V
        //    68: checkcast       Ljava/util/Collection;
        //    71: astore          destination$iv$iv
        //    73: iconst_0       
        //    74: istore          $i$f$filterIsInstanceTo
        //    76: aload           $this$filterIsInstanceTo$iv$iv
        //    78: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    83: astore          9
        //    85: aload           9
        //    87: invokeinterface java/util/Iterator.hasNext:()Z
        //    92: ifeq            125
        //    95: aload           9
        //    97: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   102: astore          element$iv$iv
        //   104: aload           element$iv$iv
        //   106: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;
        //   109: ifeq            85
        //   112: aload           destination$iv$iv
        //   114: aload           element$iv$iv
        //   116: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   121: pop            
        //   122: goto            85
        //   125: aload           destination$iv$iv
        //   127: checkcast       Ljava/util/List;
        //   130: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;>;
        //    StackMapTable: 00 04 FF 00 1D 00 00 00 01 07 00 31 FF 00 07 00 03 07 00 02 00 07 00 47 00 01 07 00 31 FF 00 2F 00 0A 00 00 00 00 00 00 00 07 00 54 00 07 00 5A 00 00 F9 00 27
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
    public Set<Name> getFunctionNames() {
        return this.workerScope.getFunctionNames();
    }
    
    @NotNull
    @Override
    public Set<Name> getVariableNames() {
        return this.workerScope.getVariableNames();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Classes from " + this.workerScope;
    }
    
    public InnerClassesScopeWrapper(@NotNull final MemberScope workerScope) {
        Intrinsics.checkParameterIsNotNull(workerScope, "workerScope");
        this.workerScope = workerScope;
    }
}
