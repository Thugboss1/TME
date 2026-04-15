// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface JavaPackage extends JavaAnnotationOwner, JavaElement
{
    @NotNull
    FqName getFqName();
    
    @NotNull
    Collection<JavaPackage> getSubPackages();
    
    @NotNull
    Collection<JavaClass> getClasses(@NotNull final Function1<? super Name, Boolean> p0);
}
