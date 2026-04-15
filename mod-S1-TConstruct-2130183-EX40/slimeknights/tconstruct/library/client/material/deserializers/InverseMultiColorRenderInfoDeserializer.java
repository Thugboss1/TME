// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.material.deserializers;

import slimeknights.tconstruct.library.client.MaterialRenderInfo;

public class InverseMultiColorRenderInfoDeserializer extends MultiColorRenderInfoDeserializer
{
    @Override
    public MaterialRenderInfo getMaterialRenderInfo() {
        return new MaterialRenderInfo.InverseMultiColor(this.fromHex(this.dark), this.fromHex(this.mid), this.fromHex(this.bright));
    }
}
