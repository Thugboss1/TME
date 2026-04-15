// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.full.KClassifiers;
import java.util.Collections;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import java.util.List;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KMutableProperty2;
import kotlin.jvm.internal.MutablePropertyReference2;
import kotlin.reflect.KProperty2;
import kotlin.jvm.internal.PropertyReference2;
import kotlin.reflect.KMutableProperty1;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.reflect.KProperty1;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KMutableProperty0;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.reflect.KProperty0;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReference;
import kotlin.reflect.KFunction;
import kotlin.Function;
import kotlin.reflect.jvm.ReflectLambdaKt;
import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KClass;
import kotlin.jvm.internal.ReflectionFactory;

public class ReflectionFactoryImpl extends ReflectionFactory
{
    @Override
    public KClass createKotlinClass(final Class javaClass) {
        return new KClassImpl(javaClass);
    }
    
    @Override
    public KClass createKotlinClass(final Class javaClass, final String internalName) {
        return new KClassImpl(javaClass);
    }
    
    @Override
    public KDeclarationContainer getOrCreateKotlinPackage(final Class javaClass, final String moduleName) {
        return new KPackageImpl(javaClass, moduleName);
    }
    
    @Override
    public KClass getOrCreateKotlinClass(final Class javaClass) {
        return KClassCacheKt.getOrCreateKotlinClass((Class<Object>)javaClass);
    }
    
    @Override
    public KClass getOrCreateKotlinClass(final Class javaClass, final String internalName) {
        return KClassCacheKt.getOrCreateKotlinClass((Class<Object>)javaClass);
    }
    
    @Override
    public String renderLambdaToString(final Lambda lambda) {
        return this.renderLambdaToString((FunctionBase)lambda);
    }
    
    @Override
    public String renderLambdaToString(final FunctionBase lambda) {
        final KFunction kFunction = ReflectLambdaKt.reflect((Function<?>)lambda);
        if (kFunction != null) {
            final KFunctionImpl impl = UtilKt.asKFunctionImpl(kFunction);
            if (impl != null) {
                return ReflectionObjectRenderer.INSTANCE.renderLambda(impl.getDescriptor());
            }
        }
        return super.renderLambdaToString(lambda);
    }
    
    @Override
    public KFunction function(final FunctionReference f) {
        return new KFunctionImpl(getOwner(f), f.getName(), f.getSignature(), f.getBoundReceiver());
    }
    
    @Override
    public KProperty0 property0(final PropertyReference0 p) {
        return new KProperty0Impl(getOwner(p), p.getName(), p.getSignature(), p.getBoundReceiver());
    }
    
    @Override
    public KMutableProperty0 mutableProperty0(final MutablePropertyReference0 p) {
        return new KMutableProperty0Impl(getOwner(p), p.getName(), p.getSignature(), p.getBoundReceiver());
    }
    
    @Override
    public KProperty1 property1(final PropertyReference1 p) {
        return new KProperty1Impl(getOwner(p), p.getName(), p.getSignature(), p.getBoundReceiver());
    }
    
    @Override
    public KMutableProperty1 mutableProperty1(final MutablePropertyReference1 p) {
        return new KMutableProperty1Impl(getOwner(p), p.getName(), p.getSignature(), p.getBoundReceiver());
    }
    
    @Override
    public KProperty2 property2(final PropertyReference2 p) {
        return new KProperty2Impl(getOwner(p), p.getName(), p.getSignature());
    }
    
    @Override
    public KMutableProperty2 mutableProperty2(final MutablePropertyReference2 p) {
        return new KMutableProperty2Impl(getOwner(p), p.getName(), p.getSignature());
    }
    
    private static KDeclarationContainerImpl getOwner(final CallableReference reference) {
        final KDeclarationContainer owner = reference.getOwner();
        return (owner instanceof KDeclarationContainerImpl) ? ((KDeclarationContainerImpl)owner) : EmptyContainerForLocal.INSTANCE;
    }
    
    @Override
    public KType typeOf(final KClassifier klass, final List<KTypeProjection> arguments, final boolean isMarkedNullable) {
        return KClassifiers.createType(klass, arguments, isMarkedNullable, Collections.emptyList());
    }
    
    public static void clearCaches() {
        KClassCacheKt.clearKClassCache();
        ModuleByClassLoaderKt.clearModuleByClassLoaderCache();
    }
}
