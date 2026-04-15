// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import net.minecraft.world.World;
import forestry.core.ISaveEventHandler;

public class SaveEventHandlerMail implements ISaveEventHandler
{
    @Override
    public void onWorldLoad(final World world) {
        PostRegistry.cachedPostOffice = null;
        PostRegistry.cachedPOBoxes.clear();
        PostRegistry.cachedTradeStations.clear();
    }
    
    @Override
    public void onWorldSave(final World world) {
    }
    
    @Override
    public void onWorldUnload(final World world) {
    }
}
