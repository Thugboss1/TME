// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ULongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.LongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UIntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UShortValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ShortValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ByteValue;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationDeserializer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;

public final class BinaryClassAnnotationAndConstantLoaderImpl extends AbstractBinaryClassAnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>>
{
    private final AnnotationDeserializer annotationDeserializer;
    private final ModuleDescriptor module;
    private final NotFoundClasses notFoundClasses;
    
    @NotNull
    @Override
    protected AnnotationDescriptor loadTypeAnnotation(@NotNull final ProtoBuf.Annotation proto, @NotNull final NameResolver nameResolver) {
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
        return this.annotationDeserializer.deserializeAnnotation(proto, nameResolver);
    }
    
    @Nullable
    @Override
    protected ConstantValue<?> loadConstant(@NotNull final String desc, @NotNull final Object initializer) {
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        Intrinsics.checkParameterIsNotNull(initializer, "initializer");
        Object o = null;
        Label_0193: {
            if (StringsKt__StringsKt.contains$default("ZBCS", desc, false, 2, null)) {
                final int intValue = (int)initializer;
                switch (desc.hashCode()) {
                    case 66: {
                        if (desc.equals("B")) {
                            o = (byte)intValue;
                            break Label_0193;
                        }
                        break;
                    }
                    case 67: {
                        if (desc.equals("C")) {
                            o = (char)intValue;
                            break Label_0193;
                        }
                        break;
                    }
                    case 83: {
                        if (desc.equals("S")) {
                            o = (short)intValue;
                            break Label_0193;
                        }
                        break;
                    }
                    case 90: {
                        if (desc.equals("Z")) {
                            o = (intValue != 0);
                            break Label_0193;
                        }
                        break;
                    }
                }
                throw new AssertionError((Object)desc);
            }
            o = initializer;
        }
        final Object normalizedValue = o;
        return ConstantValueFactory.INSTANCE.createConstantValue(normalizedValue);
    }
    
    @Nullable
    @Override
    protected ConstantValue<?> transformToUnsignedConstant(@NotNull final ConstantValue<?> constant) {
        Intrinsics.checkParameterIsNotNull(constant, "constant");
        return (constant instanceof ByteValue) ? new UByteValue(((ConstantValue<Number>)constant).getValue().byteValue()) : ((constant instanceof ShortValue) ? new UShortValue(((ConstantValue<Number>)constant).getValue().shortValue()) : ((constant instanceof IntValue) ? new UIntValue(((ConstantValue<Number>)constant).getValue().intValue()) : ((constant instanceof LongValue) ? ((ConstantValue)new ULongValue(((ConstantValue<Number>)constant).getValue().longValue())) : constant)));
    }
    
    @Nullable
    @Override
    protected KotlinJvmBinaryClass.AnnotationArgumentVisitor loadAnnotation(@NotNull final ClassId annotationClassId, @NotNull final SourceElement source, @NotNull final List<AnnotationDescriptor> result) {
        Intrinsics.checkParameterIsNotNull(annotationClassId, "annotationClassId");
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(result, "result");
        final ClassDescriptor annotationClass = this.resolveClass(annotationClassId);
        return (KotlinJvmBinaryClass.AnnotationArgumentVisitor)new BinaryClassAnnotationAndConstantLoaderImpl$loadAnnotation.BinaryClassAnnotationAndConstantLoaderImpl$loadAnnotation$1(this, annotationClass, (List)result, source);
    }
    
    private final ClassDescriptor resolveClass(final ClassId classId) {
        return FindClassInModuleKt.findNonGenericClassAcrossDependencies(this.module, classId, this.notFoundClasses);
    }
    
    public BinaryClassAnnotationAndConstantLoaderImpl(@NotNull final ModuleDescriptor module, @NotNull final NotFoundClasses notFoundClasses, @NotNull final StorageManager storageManager, @NotNull final KotlinClassFinder kotlinClassFinder) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        Intrinsics.checkParameterIsNotNull(notFoundClasses, "notFoundClasses");
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(kotlinClassFinder, "kotlinClassFinder");
        super(storageManager, kotlinClassFinder);
        this.module = module;
        this.notFoundClasses = notFoundClasses;
        this.annotationDeserializer = new AnnotationDeserializer(this.module, this.notFoundClasses);
    }
}
