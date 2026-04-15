// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers;

import com.google.gson.JsonElement;

public interface IContentParser
{
    boolean parseContent(final JsonElement p0);
    
    void postProcess();
}
