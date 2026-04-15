// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface JavaClass extends JavaClassifier, JavaModifierListOwner, JavaTypeParameterListOwner
{
    @Nullable
    FqName getFqName();
    
    @NotNull
    Collection<JavaClassifierType> getSupertypes();
    
    @NotNull
    Collection<Name> getInnerClassNames();
    
    @Nullable
    JavaClass getOuterClass();
    
    boolean isInterface();
    
    boolean isAnnotationType();
    
    boolean isEnum();
    
    @Nullable
    LightClassOriginKind getLightClassOriginKind();
    
    @NotNull
    Collection<JavaMethod> getMethods();
    
    @NotNull
    Collection<JavaField> getFields();
    
    @NotNull
    Collection<JavaConstructor> getConstructors();
}
