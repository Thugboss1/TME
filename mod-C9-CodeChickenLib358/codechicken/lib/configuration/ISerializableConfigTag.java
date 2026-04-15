// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.configuration;

import codechicken.lib.data.MCDataOutput;
import codechicken.lib.data.MCDataInput;

public interface ISerializableConfigTag<E extends ISerializableConfigTag>
{
    void read(final MCDataInput p0);
    
    void write(final MCDataOutput p0);
}
