// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.theoneprobe;

import com.google.common.eventbus.Subscribe;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import slimeknights.mantle.pulsar.pulse.Pulse;

@Pulse(id = "theoneprobeIntegration", modsRequired = "theoneprobe", defaultEnable = true)
public class TheOneProbe
{
    public static final String modid = "theoneprobe";
    public static final String PulseId = "theoneprobeIntegration";
    
    @Subscribe
    public void preInit(final FMLPreInitializationEvent event) {
        FMLInterModComms.sendFunctionMessage("theoneprobe", "getTheOneProbe", "slimeknights.tconstruct.plugin.theoneprobe.GetTheOneProbe");
    }
}
