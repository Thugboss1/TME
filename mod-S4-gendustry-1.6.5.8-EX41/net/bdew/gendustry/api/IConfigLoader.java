// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.api;

import java.io.Reader;
import java.io.File;

public interface IConfigLoader
{
    boolean loadConfig(final File p0);
    
    boolean loadConfig(final Reader p0);
    
    boolean loadConfig(final String p0);
}
