// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.typesafe.config;

import java.io.File;

public interface ConfigIncluderFile
{
    ConfigObject includeFile(final ConfigIncludeContext p0, final File p1);
}
