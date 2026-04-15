// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import forestry.api.apiculture.BeeManager;
import net.minecraft.world.World;
import forestry.core.ISaveEventHandler;

public class SaveEventHandlerApiculture implements ISaveEventHandler
{
    @Override
    public void onWorldLoad(final World world) {
        BeeManager.beeRoot.resetBeekeepingMode();
    }
    
    @Override
    public void onWorldSave(final World world) {
    }
    
    @Override
    public void onWorldUnload(final World world) {
    }
}
