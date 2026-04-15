// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.quark;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import slimeknights.tconstruct.shared.TinkerCommons;
import slimeknights.tconstruct.shared.block.BlockSlime;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import slimeknights.mantle.pulsar.pulse.Pulse;
import slimeknights.tconstruct.common.TinkerPulse;

@Pulse(id = "quarkIntegration", modsRequired = "quark", defaultEnable = true)
public class QuarkPlugin extends TinkerPulse
{
    public static final String modid = "quark";
    public static final String PulseId = "quarkIntegration";
    @GameRegistry.ObjectHolder("quark:color_slime")
    public static final Block colorSlime;
    
    @SubscribeEvent
    public void registerBlocks(final RegistryEvent.Register<Block> event) {
        final IForgeRegistry<Block> registry = (IForgeRegistry<Block>)event.getRegistry();
        TinkerCommons.blockSlime = TinkerPulse.registerBlock(registry, SlimeBlockProvider.get(), "slime");
    }
    
    static {
        colorSlime = null;
    }
}
