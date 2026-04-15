// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public final class ModuleDependenciesImpl implements ModuleDependencies
{
    @NotNull
    private final List<ModuleDescriptorImpl> allDependencies;
    @NotNull
    private final Set<ModuleDescriptorImpl> modulesWhoseInternalsAreVisible;
    @NotNull
    private final List<ModuleDescriptorImpl> expectedByDependencies;
    
    @NotNull
    @Override
    public List<ModuleDescriptorImpl> getAllDependencies() {
        return this.allDependencies;
    }
    
    @NotNull
    @Override
    public Set<ModuleDescriptorImpl> getModulesWhoseInternalsAreVisible() {
        return this.modulesWhoseInternalsAreVisible;
    }
    
    @NotNull
    @Override
    public List<ModuleDescriptorImpl> getExpectedByDependencies() {
        return this.expectedByDependencies;
    }
    
    public ModuleDependenciesImpl(@NotNull final List<ModuleDescriptorImpl> allDependencies, @NotNull final Set<ModuleDescriptorImpl> modulesWhoseInternalsAreVisible, @NotNull final List<ModuleDescriptorImpl> expectedByDependencies) {
        Intrinsics.checkParameterIsNotNull(allDependencies, "allDependencies");
        Intrinsics.checkParameterIsNotNull(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        Intrinsics.checkParameterIsNotNull(expectedByDependencies, "expectedByDependencies");
        this.allDependencies = allDependencies;
        this.modulesWhoseInternalsAreVisible = modulesWhoseInternalsAreVisible;
        this.expectedByDependencies = expectedByDependencies;
    }
}
