// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraftforge.fml.common.versioning.ComparableVersion;

public class VersionCompareTool
{
    public final ComparableVersion version;
    
    public VersionCompareTool(final String version) {
        this.version = new ComparableVersion(version);
    }
    
    public EnumVersionLevel compare(final VersionCompareTool other) {
        final int level = this.version.compareTo(other.version);
        return (level > 0) ? EnumVersionLevel.NEWER : ((level < 0) ? EnumVersionLevel.OLDER : EnumVersionLevel.SAME);
    }
    
    public enum EnumVersionLevel
    {
        SAME, 
        NEWER, 
        OLDER;
    }
}
