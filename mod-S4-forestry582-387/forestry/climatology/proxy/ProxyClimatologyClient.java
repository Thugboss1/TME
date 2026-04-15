// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.proxy;

import forestry.climatology.PreviewHandlerClient;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyClimatologyClient extends ProxyClimatology
{
    @Override
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)new PreviewHandlerClient());
    }
}
