// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.integration;

import net.minecraftforge.fml.common.versioning.ArtifactVersion;
import java.util.List;
import net.minecraftforge.fml.common.versioning.InvalidVersionSpecificationException;
import net.minecraftforge.fml.common.versioning.DefaultArtifactVersion;
import net.minecraftforge.fml.common.versioning.VersionRange;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;

public abstract class IntegrationModule
{
    public abstract String getModID();
    
    public boolean versionCheck() {
        final String pattern = this.versionPattern();
        if (pattern == null) {
            return true;
        }
        final List<ModContainer> modList = Loader.instance().getModList();
        for (int i = 0, n = modList.size(); i < n; ++i) {
            final ModContainer mod = modList.get(i);
            if (mod.getModId().equals(this.getModID())) {
                try {
                    final VersionRange validVersions = VersionRange.createFromVersionSpec(pattern);
                    final ArtifactVersion version = (ArtifactVersion)new DefaultArtifactVersion(mod.getVersion());
                    return validVersions.containsVersion(version);
                }
                catch (final InvalidVersionSpecificationException e) {
                    return false;
                }
            }
        }
        return false;
    }
    
    protected String versionPattern() {
        return null;
    }
    
    public abstract void init() throws Throwable;
    
    public abstract void postInit();
}
