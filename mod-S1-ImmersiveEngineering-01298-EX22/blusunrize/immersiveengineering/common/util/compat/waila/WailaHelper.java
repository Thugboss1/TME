// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.waila;

import net.minecraftforge.fml.common.event.FMLInterModComms;
import blusunrize.immersiveengineering.common.util.compat.IECompatModule;

public class WailaHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        FMLInterModComms.sendMessage("waila", "register", "blusunrize.immersiveengineering.common.util.compat.waila.IEWailaDataProvider.callbackRegister");
    }
    
    @Override
    public void postInit() {
    }
}
