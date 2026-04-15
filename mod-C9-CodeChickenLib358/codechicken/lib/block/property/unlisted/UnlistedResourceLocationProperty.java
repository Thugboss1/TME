// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

import net.minecraft.util.ResourceLocation;

public class UnlistedResourceLocationProperty extends UnlistedPropertyBase<ResourceLocation>
{
    public UnlistedResourceLocationProperty(final String name) {
        super(name);
    }
    
    public Class<ResourceLocation> getType() {
        return ResourceLocation.class;
    }
    
    public String valueToString(final ResourceLocation value) {
        return value.toString();
    }
}
