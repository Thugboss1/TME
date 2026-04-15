// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.material.deserializers;

import slimeknights.tconstruct.library.client.MaterialRenderInfo;

public class ColoredRenderInfoDeserializer extends AbstractRenderInfoDeserializer
{
    protected String color;
    
    @Override
    public MaterialRenderInfo getMaterialRenderInfo() {
        return new MaterialRenderInfo.Default(this.fromHex(this.color));
    }
}
