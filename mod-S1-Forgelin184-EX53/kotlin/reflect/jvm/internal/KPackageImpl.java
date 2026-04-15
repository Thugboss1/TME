// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.components.ReflectKotlinClass;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.structure.ReflectClassUtilKt;
import kotlin.Triple;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.KCallable;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001,B\u001d\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0002J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\b2\u0006\u0010#\u001a\u00020$H\u0016J\u0012\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(H\u0016J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\b2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010*\u001a\u00020(H\u0016J\b\u0010+\u001a\u00020\u0005H\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0018\u0012\u0014\u0012\u0012 \u000f*\b\u0018\u00010\u000eR\u00020\u00000\u000eR\u00020\u00000\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u0018\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00038TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006-" }, d2 = { "Lkotlin/reflect/jvm/internal/KPackageImpl;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "jClass", "Ljava/lang/Class;", "usageModuleName", "", "(Ljava/lang/Class;Ljava/lang/String;)V", "constructorDescriptors", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "getConstructorDescriptors", "()Ljava/util/Collection;", "data", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "Lkotlin/reflect/jvm/internal/KPackageImpl$Data;", "kotlin.jvm.PlatformType", "getJClass", "()Ljava/lang/Class;", "members", "Lkotlin/reflect/KCallable;", "getMembers", "methodOwner", "getMethodOwner", "scope", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "getUsageModuleName", "()Ljava/lang/String;", "equals", "", "other", "", "getFunctions", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "name", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "getLocalProperty", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "index", "", "getProperties", "hashCode", "toString", "Data", "kotlin-reflection" })
public final class KPackageImpl extends KDeclarationContainerImpl
{
    private final ReflectProperties.LazyVal<Data> data;
    @NotNull
    private final Class<?> jClass;
    @Nullable
    private final String usageModuleName;
    
    @NotNull
    @Override
    protected Class<?> getMethodOwner() {
        Class<?> clazz;
        if ((clazz = this.data.invoke().getMultifileFacade()) == null) {
            clazz = this.getJClass();
        }
        return clazz;
    }
    
    private final MemberScope getScope() {
        return this.data.invoke().getScope();
    }
    
    @NotNull
    @Override
    public Collection<KCallable<?>> getMembers() {
        return (Collection<KCallable<?>>)this.data.invoke().getMembers();
    }
    
    @NotNull
    @Override
    public Collection<ConstructorDescriptor> getConstructorDescriptors() {
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getProperties(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return (Collection<PropertyDescriptor>)this.getScope().getContributedVariables(name, NoLookupLocation.FROM_REFLECTION);
    }
    
    @NotNull
    @Override
    public Collection<FunctionDescriptor> getFunctions(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return (Collection<FunctionDescriptor>)this.getScope().getContributedFunctions(name, NoLookupLocation.FROM_REFLECTION);
    }
    
    @Nullable
    @Override
    public PropertyDescriptor getLocalProperty(final int index) {
        final Triple<JvmNameResolver, ProtoBuf.Package, JvmMetadataVersion> metadata = this.data.invoke().getMetadata();
        PropertyDescriptor propertyDescriptor;
        if (metadata != null) {
            final Triple $dstr$nameResolver$packageProto$metadataVersion = metadata;
            final int n = 0;
            final JvmNameResolver nameResolver = $dstr$nameResolver$packageProto$metadataVersion.component1();
            final ProtoBuf.Package packageProto = $dstr$nameResolver$packageProto$metadataVersion.component2();
            final JvmMetadataVersion metadataVersion = $dstr$nameResolver$packageProto$metadataVersion.component3();
            final GeneratedMessageLite.ExtendableMessage $this$getExtensionOrNull = (GeneratedMessageLite.ExtendableMessage)packageProto;
            final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, List<ProtoBuf.Property>> packageLocalVariable = JvmProtoBuf.packageLocalVariable;
            Intrinsics.checkExpressionValueIsNotNull(packageLocalVariable, "JvmProtoBuf.packageLocalVariable");
            final ProtoBuf.Property property = ProtoBufUtilKt.getExtensionOrNull($this$getExtensionOrNull, (GeneratedMessageLite.GeneratedExtension<GeneratedMessageLite.ExtendableMessage, List<ProtoBuf.Property>>)packageLocalVariable, index);
            if (property != null) {
                final ProtoBuf.Property proto = property;
                final int n2 = 0;
                final Class<?> jClass = this.getJClass();
                final MessageLite proto2 = proto;
                final NameResolver nameResolver2 = nameResolver;
                final ProtoBuf.TypeTable typeTable = packageProto.getTypeTable();
                Intrinsics.checkExpressionValueIsNotNull(typeTable, "packageProto.typeTable");
                propertyDescriptor = UtilKt.deserializeToDescriptor(jClass, proto2, nameResolver2, new TypeTable(typeTable), (BinaryVersion)metadataVersion, (Function2<? super MemberDeserializer, ? super MessageLite, ? extends PropertyDescriptor>)KPackageImpl$getLocalProperty$1$1.KPackageImpl$getLocalProperty$1$1$1.INSTANCE);
            }
            else {
                propertyDescriptor = null;
            }
        }
        else {
            propertyDescriptor = null;
        }
        return propertyDescriptor;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof KPackageImpl && Intrinsics.areEqual(this.getJClass(), ((KPackageImpl)other).getJClass());
    }
    
    @Override
    public int hashCode() {
        return this.getJClass().hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "file class " + ReflectClassUtilKt.getClassId(this.getJClass()).asSingleFqName();
    }
    
    @NotNull
    @Override
    public Class<?> getJClass() {
        return this.jClass;
    }
    
    public KPackageImpl(@NotNull final Class<?> jClass, @Nullable final String usageModuleName) {
        Intrinsics.checkParameterIsNotNull(jClass, "jClass");
        this.jClass = jClass;
        this.usageModuleName = usageModuleName;
        final ReflectProperties.LazyVal<Data> lazy = ReflectProperties.lazy((Function0<Data>)new KPackageImpl$data.KPackageImpl$data$1(this));
        Intrinsics.checkExpressionValueIsNotNull(lazy, "ReflectProperties.lazy { Data() }");
        this.data = lazy;
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R%\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\r\u0010\u000eR/\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R!\u0010\u0019\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b \u0010!¨\u0006#" }, d2 = { "Lkotlin/reflect/jvm/internal/KPackageImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "(Lkotlin/reflect/jvm/internal/KPackageImpl;)V", "kotlinClass", "Lkotlin/reflect/jvm/internal/components/ReflectKotlinClass;", "getKotlinClass", "()Lkotlin/reflect/jvm/internal/components/ReflectKotlinClass;", "kotlinClass$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "members", "", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "getMembers", "()Ljava/util/Collection;", "members$delegate", "metadata", "Lkotlin/Triple;", "Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver;", "Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;", "Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;", "getMetadata", "()Lkotlin/Triple;", "metadata$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "multifileFacade", "Ljava/lang/Class;", "getMultifileFacade", "()Ljava/lang/Class;", "multifileFacade$delegate", "scope", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "scope$delegate", "kotlin-reflection" })
    private final class Data extends KDeclarationContainerImpl.Data
    {
        static final /* synthetic */ KProperty[] $$delegatedProperties;
        private final ReflectProperties.LazySoftVal kotlinClass$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal scope$delegate;
        @Nullable
        private final ReflectProperties.LazyVal multifileFacade$delegate;
        @Nullable
        private final ReflectProperties.LazyVal metadata$delegate;
        @NotNull
        private final ReflectProperties.LazySoftVal members$delegate;
        
        static {
            $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "kotlinClass", "getKotlinClass()Lkotlin/reflect/jvm/internal/components/ReflectKotlinClass;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "multifileFacade", "getMultifileFacade()Ljava/lang/Class;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "metadata", "getMetadata()Lkotlin/Triple;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "members", "getMembers()Ljava/util/Collection;")) };
        }
        
        private final ReflectKotlinClass getKotlinClass() {
            return (ReflectKotlinClass)this.kotlinClass$delegate.getValue(this, Data.$$delegatedProperties[0]);
        }
        
        @NotNull
        public final MemberScope getScope() {
            return (MemberScope)this.scope$delegate.getValue(this, Data.$$delegatedProperties[1]);
        }
        
        @Nullable
        public final Class<?> getMultifileFacade() {
            return (Class)this.multifileFacade$delegate.getValue(this, Data.$$delegatedProperties[2]);
        }
        
        @Nullable
        public final Triple<JvmNameResolver, ProtoBuf.Package, JvmMetadataVersion> getMetadata() {
            return (Triple)this.metadata$delegate.getValue(this, Data.$$delegatedProperties[3]);
        }
        
        @NotNull
        public final Collection<KCallableImpl<?>> getMembers() {
            return (Collection)this.members$delegate.getValue(this, Data.$$delegatedProperties[4]);
        }
        
        public Data() {
            this.kotlinClass$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KPackageImpl$Data$kotlinClass.KPackageImpl$Data$kotlinClass$2(this));
            this.scope$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KPackageImpl$Data$scope.KPackageImpl$Data$scope$2(this));
            this.multifileFacade$delegate = (ReflectProperties.LazyVal)ReflectProperties.lazy((Function0<Object>)new KPackageImpl$Data$multifileFacade.KPackageImpl$Data$multifileFacade$2(this));
            this.metadata$delegate = (ReflectProperties.LazyVal)ReflectProperties.lazy((Function0<Object>)new KPackageImpl$Data$metadata.KPackageImpl$Data$metadata$2(this));
            this.members$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KPackageImpl$Data$members.KPackageImpl$Data$members$2(this));
        }
    }
}
