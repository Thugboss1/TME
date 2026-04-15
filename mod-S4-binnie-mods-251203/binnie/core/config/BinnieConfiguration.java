// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.config;

import java.io.File;
import binnie.core.BinnieCore;
import binnie.core.AbstractMod;
import net.minecraftforge.common.config.Configuration;

class BinnieConfiguration extends Configuration
{
    public AbstractMod mod;
    private final String filename;
    
    public BinnieConfiguration(final String filename, final AbstractMod mod) {
        super(new File(BinnieCore.getBinnieProxy().getDirectory(), filename));
        this.mod = mod;
        this.filename = filename;
    }
}
