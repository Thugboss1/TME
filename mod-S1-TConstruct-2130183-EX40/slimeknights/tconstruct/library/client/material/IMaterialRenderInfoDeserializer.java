// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.material;

import slimeknights.tconstruct.library.client.MaterialRenderInfo;

public interface IMaterialRenderInfoDeserializer
{
    MaterialRenderInfo getMaterialRenderInfo();
    
    String getSuffix();
    
    void setSuffix(final String p0);
}
