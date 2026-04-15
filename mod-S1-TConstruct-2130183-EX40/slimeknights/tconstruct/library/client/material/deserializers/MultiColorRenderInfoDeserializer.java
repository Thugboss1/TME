// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.material.deserializers;

import slimeknights.tconstruct.library.client.MaterialRenderInfo;

public class MultiColorRenderInfoDeserializer extends AbstractRenderInfoDeserializer
{
    protected String dark;
    protected String mid;
    protected String bright;
    
    @Override
    public MaterialRenderInfo getMaterialRenderInfo() {
        return new MaterialRenderInfo.MultiColor(this.fromHex(this.dark), this.fromHex(this.mid), this.fromHex(this.bright));
    }
}
