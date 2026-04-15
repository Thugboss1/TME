// 
// Decompiled by Procyon v0.6.0
// 

package me.xfl03.thaumicwaila.provider;

import me.xfl03.thaumicwaila.ThaumicWaila;
import mcp.mobius.waila.api.IWailaRegistrar;
import org.apache.commons.lang3.text.WordUtils;
import com.mojang.realmsclient.gui.ChatFormatting;
import mcp.mobius.waila.api.SpecialChars;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.Map;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.tileentity.TileEntity;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.IAspectContainer;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

public class AspectContainerProvider implements IWailaDataProvider
{
    @Nonnull
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> tooltip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final TileEntity te = accessor.getTileEntity();
        if (!(te instanceof IAspectContainer)) {
            return tooltip;
        }
        final IAspectContainer container = (IAspectContainer)te;
        final AspectList list = container.getAspects();
        if (list == null || list.size() <= 0) {
            return tooltip;
        }
        final Map<Aspect, Integer> aspects = list.aspects;
        for (final Aspect aspect : aspects.keySet()) {
            processAspect(tooltip, aspect.getTag(), aspects.get(aspect));
        }
        return tooltip;
    }
    
    private static void processAspect(final List<String> tooltip, final String aspect, final int amount) {
        final String str = SpecialChars.getRenderString("thaumicwaila.aspect", new String[] { aspect }) + String.format("%s" + SpecialChars.TAB + SpecialChars.ALIGNRIGHT + ChatFormatting.WHITE + "%d  ", WordUtils.capitalizeFully(aspect), amount);
        tooltip.add(str);
    }
    
    public static void register(final IWailaRegistrar registrar) {
        try {
            Class.forName("thaumcraft.api.aspects.IAspectContainer");
        }
        catch (final Exception ignored) {
            ThaumicWaila.LOG.warn("CLASS 'thaumcraft.api.aspects.IAspectContainer' not detected.");
            return;
        }
        final AspectContainerProvider provider = new AspectContainerProvider();
        registrar.registerBodyProvider((IWailaDataProvider)provider, (Class)IAspectContainer.class);
        ThaumicWaila.LOG.info("AspectContainerProvider registered.");
    }
}
