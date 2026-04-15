// 
// Decompiled by Procyon v0.6.0
// 

package me.xfl03.thaumicwaila.provider;

import me.xfl03.thaumicwaila.ThaumicWaila;
import mcp.mobius.waila.api.IWailaRegistrar;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.resources.I18n;
import thaumcraft.api.crafting.IStabilizable;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

public class StabilizableProvider implements IWailaDataProvider
{
    @Nonnull
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> tooltip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final TileEntity te = accessor.getTileEntity();
        if (!(te instanceof IStabilizable)) {
            return tooltip;
        }
        final IStabilizable stabilizable = (IStabilizable)te;
        tooltip.add(I18n.func_135052_a("stability." + stabilizable.getStability().name(), new Object[0]));
        return tooltip;
    }
    
    public static void register(final IWailaRegistrar registrar) {
        try {
            Class.forName("thaumcraft.api.crafting.IStabilizable");
        }
        catch (final Exception ignored) {
            ThaumicWaila.LOG.warn("CLASS 'thaumcraft.api.crafting.IStabilizable' not detected.");
            return;
        }
        registrar.registerBodyProvider((IWailaDataProvider)new StabilizableProvider(), (Class)IStabilizable.class);
        ThaumicWaila.LOG.info("StabilizableProvider registered.");
    }
}
