// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.functions.Function0;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.KProperty;

public final class StaticScopeForKotlinEnum extends MemberScopeImpl
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final NotNullLazyValue functions$delegate;
    private final ClassDescriptor containingClass;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(StaticScopeForKotlinEnum.class), "functions", "getFunctions()Ljava/util/List;")) };
    }
    
    @Nullable
    public Void getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return null;
    }
    
    private final List<SimpleFunctionDescriptor> getFunctions() {
        return StorageKt.getValue((NotNullLazyValue<? extends List<SimpleFunctionDescriptor>>)this.functions$delegate, (Object)this, (KProperty<?>)StaticScopeForKotlinEnum.$$delegatedProperties[0]);
    }
    
    @NotNull
    @Override
    public List<SimpleFunctionDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        return this.getFunctions();
    }
    
    @NotNull
    @Override
    public ArrayList<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* location */
        //     7: ldc             "location"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/StaticScopeForKotlinEnum.getFunctions:()Ljava/util/List;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_3       
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: iconst_1       
        //    25: invokespecial   java/util/ArrayList.<init>:(I)V
        //    28: checkcast       Ljava/util/Collection;
        //    31: astore          destination$iv
        //    33: iconst_0       
        //    34: istore          $i$f$filterTo
        //    36: aload_3         /* $this$filterTo$iv */
        //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    42: astore          6
        //    44: aload           6
        //    46: invokeinterface java/util/Iterator.hasNext:()Z
        //    51: ifeq            100
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    61: astore          element$iv
        //    63: aload           element$iv
        //    65: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    68: astore          it
        //    70: iconst_0       
        //    71: istore          $i$a$-filterTo-StaticScopeForKotlinEnum$getContributedFunctions$1
        //    73: aload           it
        //    75: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    80: aload_1         /* name */
        //    81: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    84: ifeq            44
        //    87: aload           destination$iv
        //    89: aload           element$iv
        //    91: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    96: pop            
        //    97: goto            44
        //   100: aload           destination$iv
        //   102: checkcast       Ljava/util/ArrayList;
        //   105: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/ArrayList<Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 02 FF 00 2C 00 07 00 07 00 68 00 00 07 00 59 00 07 00 6A 00 00 FF 00 37 00 05 00 00 00 00 07 00 59 00 00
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
    
    public StaticScopeForKotlinEnum(@NotNull final StorageManager storageManager, @NotNull final ClassDescriptor containingClass) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(containingClass, "containingClass");
        this.containingClass = containingClass;
        final boolean b = this.containingClass.getKind() == ClassKind.ENUM_CLASS;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Class should be an enum: " + this.containingClass));
        }
        this.functions$delegate = storageManager.createLazyValue((Function0<?>)new StaticScopeForKotlinEnum$functions.StaticScopeForKotlinEnum$functions$2(this));
    }
}
