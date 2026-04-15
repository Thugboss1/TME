// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.waila;

import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import de.teamlapen.vampirism_integrations.IModCompat;

public class WailaModCompat implements IModCompat
{
    @GameRegistry.ObjectHolder("vampirism:garlic_beacon")
    static Block garlicBeacon;
    
    @Override
    public String getModID() {
        return "waila";
    }
    
    @Override
    public void loadConfigs(final Configuration config, final ConfigCategory category) {
    }
    
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
        if (step == IInitListener.Step.INIT) {
            FMLInterModComms.sendMessage(this.getModID(), "register", WailaHandler.class.getName() + ".onRegister");
        }
    }
}
