// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.compat.top;

import mcjty.theoneprobe.api.IProgressStyle;
import com.zeitheron.hammercore.tile.tooltip.ProgressBar;
import java.util.Iterator;
import java.util.List;
import mcjty.theoneprobe.api.NumberFormat;
import java.util.ArrayList;
import com.zeitheron.hammercore.tile.tooltip.eTooltipEngine;
import com.zeitheron.hammercore.tile.tooltip.ITooltipTile;
import com.zeitheron.hammercore.utils.WorldLocation;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import com.zeitheron.hammercore.HammerCore;
import mcjty.theoneprobe.api.ITheOneProbe;
import java.util.function.Function;
import mcjty.theoneprobe.api.IProbeInfoProvider;

public class GetTOP implements IProbeInfoProvider, Function<ITheOneProbe, Void>
{
    public Void apply(final ITheOneProbe top) {
        HammerCore.LOG.info("TheOneProbe API hooked!");
        top.registerProvider((IProbeInfoProvider)this);
        return null;
    }
    
    public String getID() {
        return "hammercore";
    }
    
    public void addProbeInfo(final ProbeMode mode, final IProbeInfo info, final EntityPlayer player, final World world, final IBlockState state, final IProbeHitData hitData) {
        final WorldLocation loc = new WorldLocation(world, hitData.getPos());
        final ITooltipTile tile = loc.getTileOfInterface(ITooltipTile.class);
        if (tile != null && tile.isEngineSupported(eTooltipEngine.THEONEPROBE)) {
            final List<String> tip = new ArrayList<String>();
            tile.getTextTooltip(tip, player);
            for (final String s : tip) {
                if (s.contains("\n")) {
                    for (final String t : s.split("\n")) {
                        info.text(t);
                    }
                }
                else {
                    info.text(s);
                }
            }
            if (tile.hasProgressBars(player)) {
                final ProgressBar[] bars = tile.getProgressBars(player);
                if (bars != null && bars.length > 0) {
                    for (final ProgressBar bar : bars) {
                        IProgressStyle style = info.defaultProgressStyle().filledColor(bar.filledMainColor).alternateFilledColor(bar.filledAlternateColor).backgroundColor(bar.backgroundColor).borderColor(bar.borderColor);
                        if (bar.suffix != null && !bar.suffix.isEmpty()) {
                            style = style.suffix(bar.suffix);
                        }
                        if (bar.prefix != null && !bar.prefix.isEmpty()) {
                            style = style.prefix(bar.prefix);
                        }
                        if (bar.numberFormat != null) {
                            style = style.numberFormat(NumberFormat.values()[bar.numberFormat.ordinal()]);
                        }
                        info.progress(bar.getProgressPercent(), 100, style);
                    }
                }
            }
        }
    }
}
