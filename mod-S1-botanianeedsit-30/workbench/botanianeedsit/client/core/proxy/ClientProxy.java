// 
// Decompiled by Procyon v0.6.0
// 

package workbench.botanianeedsit.client.core.proxy;

import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import workbench.botanianeedsit.client.render.RendererManaCharger;
import workbench.botanianeedsit.common.tile.ManaChargerTile;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import workbench.botanianeedsit.common.core.proxy.IProxy;

public class ClientProxy implements IProxy
{
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        this.bindTESRs();
    }
    
    public void bindTESRs() {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)ManaChargerTile.class, (TileEntitySpecialRenderer)new RendererManaCharger());
    }
}
