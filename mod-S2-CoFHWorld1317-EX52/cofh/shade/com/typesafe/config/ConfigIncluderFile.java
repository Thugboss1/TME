// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config;

import java.io.File;

public interface ConfigIncluderFile
{
    ConfigObject includeFile(final ConfigIncludeContext p0, final File p1);
}
