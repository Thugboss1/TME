// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import forestry.api.core.INbtReadable;
import forestry.api.core.INbtWritable;

public interface IEffectData extends INbtWritable, INbtReadable
{
    void setInteger(final int p0, final int p1);
    
    void setBoolean(final int p0, final boolean p1);
    
    int getInteger(final int p0);
    
    boolean getBoolean(final int p0);
}
