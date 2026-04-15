// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.server;

import net.minecraftforge.fml.common.network.IGuiHandler;
import li.cil.scannable.common.gui.GuiHandlerCommon;
import li.cil.scannable.common.Scannable;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import li.cil.scannable.common.ProxyCommon;

public final class ProxyServer extends ProxyCommon
{
    @Override
    public void onInit(final FMLInitializationEvent event) {
        super.onInit(event);
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)Scannable.instance, (IGuiHandler)new GuiHandlerCommon());
    }
}
