// 
// Decompiled by Procyon v0.6.0
// 

package me.xfl03.thaumicwaila.provider;

import me.xfl03.thaumicwaila.ThaumicWaila;
import mcp.mobius.waila.api.IWailaRegistrar;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import java.util.Collection;
import java.util.Arrays;
import thaumcraft.api.items.IGogglesDisplayExtended;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

public class GogglesDisplayProvider implements IWailaDataProvider
{
    @Nonnull
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> tooltip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final TileEntity te = accessor.getTileEntity();
        if (!(te instanceof IGogglesDisplayExtended)) {
            return tooltip;
        }
        final IGogglesDisplayExtended display = (IGogglesDisplayExtended)te;
        tooltip.addAll(Arrays.asList(display.getIGogglesText()));
        return tooltip;
    }
    
    public static void register(final IWailaRegistrar registrar) {
        try {
            Class.forName("thaumcraft.api.items.IGogglesDisplayExtended");
        }
        catch (final Exception ignored) {
            ThaumicWaila.LOG.warn("CLASS 'thaumcraft.api.items.IGogglesDisplayExtended' not detected.");
            return;
        }
        registrar.registerBodyProvider((IWailaDataProvider)new GogglesDisplayProvider(), (Class)IGogglesDisplayExtended.class);
        ThaumicWaila.LOG.info("GogglesDisplayProvider registered.");
    }
}
