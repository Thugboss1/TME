// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.client.gui.component;

import io.github.phantamanta44.libnine.util.format.FormatUtils;
import io.github.phantamanta44.threng.constant.ResConst;
import net.minecraftforge.energy.IEnergyStorage;
import io.github.phantamanta44.libnine.client.gui.component.impl.GuiComponentVerticalBar;

public class GuiComponentEnergyBar extends GuiComponentVerticalBar
{
    public GuiComponentEnergyBar(final IEnergyStorage energy) {
        super(165, 7, ResConst.GUI_COMP_ENERGY_BG, ResConst.GUI_COMP_ENERGY_FG, 1, 1, () -> energy.getEnergyStored() / (float)energy.getMaxEnergyStored(), () -> String.format("%s / %s", FormatUtils.formatSI(energy.getEnergyStored(), "FE"), FormatUtils.formatSI(energy.getMaxEnergyStored(), "FE")));
    }
}
