// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.light;

import cofh.core.network.PacketHandler;
import cofh.thermaldynamics.render.TextureTransparent;
import cofh.thermaldynamics.render.TextureOverlay;
import net.minecraft.client.renderer.texture.TextureMap;
import cofh.thermaldynamics.duct.IDuctFactory;
import cofh.thermaldynamics.duct.Duct;

public class DuctLight extends Duct
{
    public DuctLight(final int id, final int type, final String name, final Type ductType, final IDuctFactory factory, final String baseTexture, final String connectionTexture, final String fluidTexture, final int fluidTransparency) {
        super(id, false, 0, type, name, ductType, factory, baseTexture, connectionTexture, fluidTexture, fluidTransparency, null, null, 0);
    }
    
    @Override
    public void registerIcons(final TextureMap textureMap) {
        this.iconBaseTexture = TextureOverlay.generateBaseTexture(textureMap, this.baseTexture, new String[0]);
        if (this.connectionTexture != null) {
            this.iconConnectionTexture = TextureOverlay.generateConnectionTexture(textureMap, this.connectionTexture);
        }
        if (this.fluidTexture != null) {
            this.iconFluidTexture = TextureTransparent.registerTransparentIcon(textureMap, this.fluidTexture, this.fluidTransparency);
        }
    }
    
    static {
        PacketHandler.INSTANCE.registerPacket((Class)PacketLight.class);
    }
}
