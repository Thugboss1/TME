// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.compat.waila;

import mcp.mobius.waila.api.SpecialChars;
import java.util.ArrayList;
import java.util.List;
import com.zeitheron.hammercore.utils.WorldLocation;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;
import com.zeitheron.hammercore.tile.tooltip.ProgressBar;
import com.zeitheron.hammercore.tile.tooltip.eTooltipEngine;
import com.zeitheron.hammercore.utils.WorldUtil;
import java.awt.Dimension;
import mcp.mobius.waila.api.IWailaCommonAccessor;
import mcp.mobius.waila.api.IWailaTooltipRenderer;
import com.zeitheron.hammercore.tile.tooltip.ITooltipTile;
import com.zeitheron.hammercore.api.ITileBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import com.zeitheron.hammercore.HammerCore;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.IWailaDataProvider;

public class GetWaila implements IWailaDataProvider
{
    public static void register(final IWailaRegistrar reg) {
        HammerCore.LOG.info("Waila API hooked!");
        final GetWaila provider = new GetWaila();
        reg.registerBodyProvider((IWailaDataProvider)provider, (Class)Block.class);
        for (final ResourceLocation r : Block.field_149771_c.func_148742_b()) {
            final Block b = (Block)Block.field_149771_c.func_82594_a((Object)r);
            if (b instanceof ITileBlock && ITooltipTile.class.isAssignableFrom(((ITileBlock)b).getTileClass())) {
                reg.registerStackProvider((IWailaDataProvider)provider, (Class)b.getClass());
            }
        }
        reg.registerTooltipRenderer("hammercore:progress_bar", (IWailaTooltipRenderer)new IWailaTooltipRenderer() {
            public Dimension getSize(final String[] args, final IWailaCommonAccessor accessor) {
                final ITooltipTile tile = WorldUtil.cast(accessor.getTileEntity(), ITooltipTile.class);
                if (tile != null && tile.isEngineSupported(eTooltipEngine.WAILA) && tile.hasProgressBars(accessor.getPlayer())) {
                    final ProgressBar[] bars = tile.getProgressBars(accessor.getPlayer());
                    if (bars != null && bars.length > 0) {
                        return new Dimension(101, 13 * bars.length);
                    }
                }
                return new Dimension(0, 0);
            }
            
            public void draw(final String[] args, final IWailaCommonAccessor accessor) {
                final ITooltipTile tile = WorldUtil.cast(accessor.getTileEntity(), ITooltipTile.class);
                if (tile != null && tile.isEngineSupported(eTooltipEngine.WAILA) && tile.hasProgressBars(accessor.getPlayer())) {
                    final ProgressBar[] bars = tile.getProgressBars(accessor.getPlayer());
                    GL11.glPushMatrix();
                    if (bars != null && bars.length > 0) {
                        for (int i = 0; i < bars.length; ++i) {
                            final ProgressBar bar = bars[i];
                            Gui.func_73734_a(0, 0, 101, 12, bar.borderColor);
                            Gui.func_73734_a(1, 1, 100, 11, bar.backgroundColor);
                            final int fill = 1 + bar.getProgressPercent();
                            Gui.func_73734_a(1, 1, fill, 11, bar.filledMainColor);
                            for (int j = 0; j < fill; j += 2) {
                                Gui.func_73734_a(1 + j, 1, 2 + j, 11, bar.filledAlternateColor);
                            }
                            Minecraft.func_71410_x().field_71466_p.func_175065_a(((bar.prefix != null) ? bar.prefix : "") + ((bar.suffix != null) ? bar.suffix : ""), 3.0f, 2.0f, 16777215, true);
                            GL11.glTranslated(0.0, 13.0, 0.0);
                        }
                    }
                    GL11.glPopMatrix();
                }
            }
        });
    }
    
    public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final WorldLocation loc = new WorldLocation(accessor.getWorld(), accessor.getPosition());
        final ITooltipTile itt = loc.getTileOfInterface(ITooltipTile.class);
        if (itt != null && itt.hasItemIconOverride()) {
            return itt.getItemIconOverride();
        }
        return accessor.getStack();
    }
    
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final WorldLocation loc = new WorldLocation(accessor.getWorld(), accessor.getPosition());
        final ITooltipTile itt = loc.getTileOfInterface(ITooltipTile.class);
        if (itt != null && itt.isEngineSupported(eTooltipEngine.WAILA)) {
            final List<String> tip = new ArrayList<String>();
            itt.getTextTooltip(tip, accessor.getPlayer());
            for (final String s : tip) {
                if (s.contains("\n")) {
                    for (final String t : s.split("\n")) {
                        currenttip.add(t);
                    }
                }
                else {
                    currenttip.add(s);
                }
            }
            if (itt.hasProgressBars(accessor.getPlayer())) {
                currenttip.add(SpecialChars.getRenderString("hammercore:progress_bar", new String[] { "handle" }));
            }
        }
        return currenttip;
    }
}
