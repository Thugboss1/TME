// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import mekanism.common.config.MekanismConfig;
import io.netty.buffer.ByteBuf;
import mekanism.common.Version;

public interface IModule
{
    Version getVersion();
    
    String getName();
    
    void writeConfig(final ByteBuf p0, final MekanismConfig p1);
    
    void readConfig(final ByteBuf p0, final MekanismConfig p1);
    
    void resetClient();
}
