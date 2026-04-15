// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Set;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public interface ModuleDependencies
{
    @NotNull
    List<ModuleDescriptorImpl> getAllDependencies();
    
    @NotNull
    Set<ModuleDescriptorImpl> getModulesWhoseInternalsAreVisible();
    
    @NotNull
    List<ModuleDescriptorImpl> getExpectedByDependencies();
}
