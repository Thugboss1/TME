// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public class DeserializedAnnotations implements Annotations
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final NotNullLazyValue annotations$delegate;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeserializedAnnotations.class), "annotations", "getAnnotations()Ljava/util/List;")) };
    }
    
    private final List<AnnotationDescriptor> getAnnotations() {
        return StorageKt.getValue((NotNullLazyValue<? extends List<AnnotationDescriptor>>)this.annotations$delegate, (Object)this, (KProperty<?>)DeserializedAnnotations.$$delegatedProperties[0]);
    }
    
    @Override
    public boolean isEmpty() {
        return this.getAnnotations().isEmpty();
    }
    
    @NotNull
    @Override
    public Iterator<AnnotationDescriptor> iterator() {
        return this.getAnnotations().iterator();
    }
    
    public DeserializedAnnotations(@NotNull final StorageManager storageManager, @NotNull final Function0<? extends List<? extends AnnotationDescriptor>> compute) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(compute, "compute");
        this.annotations$delegate = storageManager.createLazyValue((Function0<?>)compute);
    }
    
    @Nullable
    @Override
    public AnnotationDescriptor findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return DefaultImpls.findAnnotation(this, fqName);
    }
    
    @Override
    public boolean hasAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return DefaultImpls.hasAnnotation(this, fqName);
    }
}
