// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin;

import net.minecraftforge.fml.common.event.FMLInterModComms;
import com.google.common.eventbus.Subscribe;
import slimeknights.tconstruct.world.TinkerWorld;
import slimeknights.tconstruct.shared.TinkerCommons;
import net.minecraft.block.Block;
import slimeknights.tconstruct.smeltery.TinkerSmeltery;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import slimeknights.mantle.pulsar.pulse.Pulse;

@Pulse(id = "chiselsandbitsIntegration", modsRequired = "chiselsandbits", defaultEnable = true)
public class ChiselAndBits
{
    public static final String modid = "chiselsandbits";
    public static final String PulseId = "chiselsandbitsIntegration";
    
    @Subscribe
    public void init(final FMLInitializationEvent event) {
        this.imc((Block)TinkerSmeltery.searedBlock);
        this.imc(TinkerCommons.blockClearGlass);
        this.imc((Block)TinkerCommons.blockClearStainedGlass);
        this.imc((Block)TinkerCommons.blockSlime);
        this.imc(TinkerCommons.blockSlimeCongealed);
        this.imc((Block)TinkerWorld.slimeLeaves);
    }
    
    protected void imc(final Block block) {
        if (block != null) {
            FMLInterModComms.sendMessage("chiselsandbits", "ignoreblocklogic", block.getRegistryName());
        }
    }
}
