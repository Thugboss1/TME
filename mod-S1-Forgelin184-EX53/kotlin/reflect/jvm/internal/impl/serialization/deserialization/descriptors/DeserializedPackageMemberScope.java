// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public class DeserializedPackageMemberScope extends DeserializedMemberScope
{
    private final FqName packageFqName;
    private final PackageFragmentDescriptor packageDescriptor;
    
    @NotNull
    @Override
    public List<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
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
        //    12: aload_0         /* this */
        //    13: aload_1         /* kindFilter */
        //    14: aload_2         /* nameFilter */
        //    15: getstatic       kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS:Lkotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation;
        //    18: checkcast       Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;
        //    21: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPackageMemberScope.computeDescriptors:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    24: aload_0         /* this */
        //    25: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPackageMemberScope.getC:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //    28: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //    31: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getFictitiousClassDescriptorFactories:()Ljava/lang/Iterable;
        //    34: astore_3       
        //    35: astore          12
        //    37: iconst_0       
        //    38: istore          $i$f$flatMap
        //    40: aload_3         /* $this$flatMap$iv */
        //    41: astore          5
        //    43: new             Ljava/util/ArrayList;
        //    46: dup            
        //    47: invokespecial   java/util/ArrayList.<init>:()V
        //    50: checkcast       Ljava/util/Collection;
        //    53: astore          destination$iv$iv
        //    55: iconst_0       
        //    56: istore          $i$f$flatMapTo
        //    58: aload           $this$flatMapTo$iv$iv
        //    60: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    65: astore          8
        //    67: aload           8
        //    69: invokeinterface java/util/Iterator.hasNext:()Z
        //    74: ifeq            123
        //    77: aload           8
        //    79: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    84: astore          element$iv$iv
        //    86: aload           element$iv$iv
        //    88: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/ClassDescriptorFactory;
        //    91: astore          it
        //    93: iconst_0       
        //    94: istore          $i$a$-flatMap-DeserializedPackageMemberScope$getContributedDescriptors$1
        //    96: aload           it
        //    98: aload_0         /* this */
        //    99: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedPackageMemberScope.packageFqName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   102: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/deserialization/ClassDescriptorFactory.getAllContributedClassesIfPossible:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Ljava/util/Collection;
        //   107: checkcast       Ljava/lang/Iterable;
        //   110: astore          list$iv$iv
        //   112: aload           destination$iv$iv
        //   114: aload           list$iv$iv
        //   116: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   119: pop            
        //   120: goto            67
        //   123: aload           destination$iv$iv
        //   125: checkcast       Ljava/util/List;
        //   128: astore          13
        //   130: aload           12
        //   132: aload           13
        //   134: checkcast       Ljava/lang/Iterable;
        //   137: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   140: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;>;
        //    StackMapTable: 00 02 FF 00 43 00 0D 07 00 02 00 00 00 00 00 07 00 3A 00 07 00 42 00 00 00 07 00 3A 00 00 FF 00 37 00 0D 00 00 00 00 00 00 07 00 3A 00 00 00 00 00 07 00 3A 00 00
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
    protected boolean hasClass(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        if (!super.hasClass(name)) {
            final Iterable $this$any$iv = this.getC().getComponents().getFictitiousClassDescriptorFactories();
            final int $i$f$any = 0;
            boolean b = false;
            Label_0107: {
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    b = false;
                }
                else {
                    for (final Object element$iv : $this$any$iv) {
                        final ClassDescriptorFactory it = (ClassDescriptorFactory)element$iv;
                        final int n = 0;
                        if (it.shouldCreateClass(this.packageFqName, name)) {
                            b = true;
                            break Label_0107;
                        }
                    }
                    b = false;
                }
            }
            if (!b) {
                return false;
            }
        }
        return true;
    }
    
    @NotNull
    @Override
    protected ClassId createClassId(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return new ClassId(this.packageFqName, name);
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        this.recordLookup(name, location);
        return super.getContributedClassifier(name, location);
    }
    
    @Override
    public void recordLookup(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        UtilsKt.record(this.getC().getComponents().getLookupTracker(), location, this.packageDescriptor, name);
    }
    
    @NotNull
    @Override
    protected Set<Name> getNonDeclaredFunctionNames() {
        return SetsKt__SetsKt.emptySet();
    }
    
    @NotNull
    @Override
    protected Set<Name> getNonDeclaredVariableNames() {
        return SetsKt__SetsKt.emptySet();
    }
    
    @Override
    protected void addEnumEntryDescriptors(@NotNull final Collection<DeclarationDescriptor> result, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(result, "result");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
    }
    
    public DeserializedPackageMemberScope(@NotNull final PackageFragmentDescriptor packageDescriptor, @NotNull final ProtoBuf.Package proto, @NotNull final NameResolver nameResolver, @NotNull final BinaryVersion metadataVersion, @Nullable final DeserializedContainerSource containerSource, @NotNull final DeserializationComponents components, @NotNull final Function0<? extends Collection<Name>> classNames) {
        Intrinsics.checkParameterIsNotNull(packageDescriptor, "packageDescriptor");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
        Intrinsics.checkParameterIsNotNull(metadataVersion, "metadataVersion");
        Intrinsics.checkParameterIsNotNull(components, "components");
        Intrinsics.checkParameterIsNotNull(classNames, "classNames");
        final ProtoBuf.TypeTable typeTable = proto.getTypeTable();
        Intrinsics.checkExpressionValueIsNotNull(typeTable, "proto.typeTable");
        final TypeTable typeTable2 = new TypeTable(typeTable);
        final VersionRequirementTable.Companion companion = VersionRequirementTable.Companion;
        final ProtoBuf.VersionRequirementTable versionRequirementTable = proto.getVersionRequirementTable();
        Intrinsics.checkExpressionValueIsNotNull(versionRequirementTable, "proto.versionRequirementTable");
        final DeserializationContext context = components.createContext(packageDescriptor, nameResolver, typeTable2, companion.create(versionRequirementTable), metadataVersion, containerSource);
        final List<ProtoBuf.Function> functionList = proto.getFunctionList();
        Intrinsics.checkExpressionValueIsNotNull(functionList, "proto.functionList");
        final Collection functionList2 = functionList;
        final List<ProtoBuf.Property> propertyList = proto.getPropertyList();
        Intrinsics.checkExpressionValueIsNotNull(propertyList, "proto.propertyList");
        final Collection propertyList2 = propertyList;
        final List<ProtoBuf.TypeAlias> typeAliasList = proto.getTypeAliasList();
        Intrinsics.checkExpressionValueIsNotNull(typeAliasList, "proto.typeAliasList");
        super(context, functionList2, propertyList2, typeAliasList, classNames);
        this.packageDescriptor = packageDescriptor;
        this.packageFqName = this.packageDescriptor.getFqName();
    }
}
