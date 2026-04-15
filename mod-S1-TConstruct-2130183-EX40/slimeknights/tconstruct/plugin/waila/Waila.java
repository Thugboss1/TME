// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.waila;

import com.google.common.eventbus.Subscribe;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import slimeknights.mantle.pulsar.pulse.Pulse;

@Pulse(id = "wailaIntegration", modsRequired = "waila", defaultEnable = true)
public class Waila
{
    public static final String modid = "waila";
    public static final String PulseId = "wailaIntegration";
    
    @Subscribe
    public void preInit(final FMLPreInitializationEvent event) {
        FMLInterModComms.sendMessage("waila", "register", "slimeknights.tconstruct.plugin.waila.WailaRegistrar.wailaCallback");
    }
}
