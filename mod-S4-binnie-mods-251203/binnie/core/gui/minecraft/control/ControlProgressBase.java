// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft.control;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.text.NumberFormat;
import net.minecraft.util.text.TextFormatting;
import binnie.core.machines.Machine;
import binnie.core.machines.power.IProcess;
import binnie.core.util.I18N;
import binnie.core.ModId;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import binnie.core.gui.minecraft.Window;
import binnie.core.machines.power.ProcessInfo;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.core.Control;

public class ControlProgressBase extends Control
{
    protected float progress;
    
    public ControlProgressBase(final IWidget parent, final int x, final int y, final int w, final int h) {
        super(parent, x, y, w, h);
        this.progress = 0.0f;
        this.addAttribute(Attribute.MOUSE_OVER);
    }
    
    public static String convertTime(final int time) {
        int seconds = (int)(time / 20.0f);
        int minutes = 0;
        while (seconds >= 60) {
            ++minutes;
            seconds -= 60;
        }
        String ts = "";
        if (minutes > 0) {
            ts = ts + minutes + " minute" + ((minutes == 1) ? "" : "s");
        }
        if (seconds > 0) {
            if (ts.length() > 0) {
                ts += " ";
            }
            ts = ts + seconds + " second" + ((seconds == 1) ? "" : "s");
        }
        return ts;
    }
    
    public void setProgress(final float progress) {
        this.progress = progress;
        if (this.progress < 0.0f) {
            this.progress = 0.0f;
        }
        else if (this.progress > 1.0f) {
            this.progress = 1.0f;
        }
    }
    
    protected ProcessInfo getProcess() {
        return Window.get(this).getContainer().getProcessInfo();
    }
    
    @Override
    public void onUpdateClient() {
        final ProcessInfo process = this.getProcess();
        if (process != null) {
            this.setProgress(process.getCurrentProgress() / 100.0f);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getHelpTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        final ProcessInfo process = this.getProcess();
        if (process != null) {
            tooltip.add(I18N.localise(ModId.CORE, "gui.progress.title", new Object[0]));
            if (this.progress == 0.0f) {
                tooltip.add(I18N.localise(ModId.CORE, "gui.progress.no.progress", new Object[0]));
            }
            else if (process.getProcessTime() > 0) {
                final IProcess machineProcess = Machine.getMachine(Window.get(this).getInventory()).getInterface(IProcess.class);
                final String percentProgress = I18N.getPercentFormat().format((int)process.getCurrentProgress() / 100.0);
                tooltip.add(machineProcess.getTooltip() + " (" + percentProgress + ')');
            }
            else {
                tooltip.add(I18N.localise(ModId.CORE, "gui.progress.in.progress", new Object[0]));
            }
            if (tooltipFlag.func_194127_a()) {
                final NumberFormat numberFormat = I18N.getNumberFormat();
                if (process.getProcessTime() > 0) {
                    final String timeLeft = convertTime((int)((1.0f - this.progress) * process.getProcessTime()));
                    tooltip.add(TextFormatting.GRAY + I18N.localise(ModId.CORE, "gui.progress.time.left", timeLeft));
                    final String timeTotal = convertTime(process.getProcessTime());
                    tooltip.add(TextFormatting.GRAY + I18N.localise(ModId.CORE, "gui.progress.time.total", timeTotal));
                    final String energyCostTotal = numberFormat.format(process.getProcessEnergy() * 10);
                    tooltip.add(TextFormatting.GRAY + I18N.localise(ModId.CORE, "gui.progress.energy.cost.total", energyCostTotal));
                }
                else {
                    final String energyCostPerTick = numberFormat.format(process.getEnergyPerTick() * 10.0f);
                    tooltip.add(TextFormatting.GRAY + I18N.localise(ModId.CORE, "gui.energy.cost.per.tick", energyCostPerTick));
                }
            }
        }
    }
    
    @Override
    public boolean showBasicHelpTooltipsByDefault() {
        return true;
    }
}
