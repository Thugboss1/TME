// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct;

import net.minecraft.client.renderer.texture.TextureMap;

public class DuctTransport extends Duct
{
    public DuctTransport(final int id, final boolean opaque, final int pathWeight, final int type, final String name, final Type ductType, final IDuctFactory factory, final String baseTexture, final String connectionTexture, final String fluidTexture, final int fluidTransparency, final String frameTexture, final String frameFluidTexture, final int frameFluidTransparency) {
        super(id, opaque, pathWeight, type, name, ductType, factory, baseTexture, connectionTexture, fluidTexture, fluidTransparency, frameTexture, frameFluidTexture, frameFluidTransparency);
    }
    
    @Override
    public void registerIcons(final TextureMap textureMap) {
        super.registerIcons(textureMap);
        this.frameType = 4;
    }
}
