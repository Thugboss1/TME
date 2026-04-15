// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.addons.core;

import net.minecraft.entity.Entity;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.Block;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.WailaPlugin;
import mcp.mobius.waila.api.IWailaPlugin;

@WailaPlugin
public class PluginCore implements IWailaPlugin
{
    @Override
    public void register(final IWailaRegistrar registrar) {
        registrar.registerHeadProvider(HUDHandlerBlocks.INSTANCE, Block.class);
        registrar.registerBodyProvider(HUDHandlerBlocks.INSTANCE, Block.class);
        registrar.registerTailProvider(HUDHandlerBlocks.INSTANCE, Block.class);
        registrar.registerStackProvider(HUDHandlerFluids.INSTANCE, BlockLiquid.class);
        registrar.registerHeadProvider(HUDHandlerFluids.INSTANCE, BlockLiquid.class);
        registrar.registerTailProvider(HUDHandlerFluids.INSTANCE, BlockLiquid.class);
        registrar.registerStackProvider(HUDHandlerFluids.INSTANCE, IFluidBlock.class);
        registrar.registerHeadProvider(HUDHandlerFluids.INSTANCE, IFluidBlock.class);
        registrar.registerTailProvider(HUDHandlerFluids.INSTANCE, IFluidBlock.class);
        registrar.registerHeadProvider(HUDHandlerEntities.INSTANCE, Entity.class);
        registrar.registerBodyProvider(HUDHandlerEntities.INSTANCE, Entity.class);
        registrar.registerTailProvider(HUDHandlerEntities.INSTANCE, Entity.class);
        registrar.addConfig("General", "general.showents");
        registrar.addConfig("General", "general.showhp");
        registrar.addConfig("General", "general.showcrop");
        registrar.addConfig("General", "general.showstates", false);
    }
}
