// 
// Decompiled by Procyon v0.6.0
// 

package me.xfl03.thaumicwaila.provider;

import me.xfl03.thaumicwaila.ThaumicWaila;
import mcp.mobius.waila.api.IWailaRegistrar;
import thaumcraft.common.blocks.devices.BlockVisBattery;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

public class BlockVisBatteryProvider implements IWailaDataProvider
{
    private int max;
    
    public BlockVisBatteryProvider() {
        this.max = 0;
    }
    
    @Nonnull
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> tooltip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final Block block = accessor.getBlock();
        final IBlockState state = accessor.getBlockState();
        final int charge = block.func_176201_c(state);
        final int max = this.getMax();
        tooltip.add(String.format("%s / %s", charge, max));
        return tooltip;
    }
    
    public int getMax() {
        if (this.max != 0) {
            return this.max;
        }
        return this.max = BlockVisBattery.CHARGE.func_177700_c().size() - 1;
    }
    
    public static void register(final IWailaRegistrar registrar) {
        try {
            Class.forName("thaumcraft.common.blocks.devices.BlockVisBattery");
        }
        catch (final Exception ignored) {
            ThaumicWaila.LOG.warn("CLASS 'thaumcraft.common.blocks.devices.BlockVisBattery' not detected.");
            return;
        }
        registrar.registerBodyProvider((IWailaDataProvider)new BlockVisBatteryProvider(), (Class)BlockVisBattery.class);
        ThaumicWaila.LOG.info("BlockVisBatteryProvider registered.");
    }
}
