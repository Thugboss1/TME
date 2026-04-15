// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.sequencer;

import net.minecraft.item.ItemStack;
import binnie.core.machines.MachineUtil;
import binnie.core.machines.IMachine;
import java.util.Random;
import binnie.core.machines.Machine;
import binnie.core.gui.minecraft.Window;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.window.Panel;
import binnie.core.gui.minecraft.MinecraftGUI;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.ControlText;
import net.minecraft.util.text.TextFormatting;
import binnie.core.gui.minecraft.control.ControlProgressBase;

public class ControlSequencerProgress extends ControlProgressBase
{
    private static final String[] CODES;
    private static final TextFormatting[] COLORS;
    private final ControlText textControl;
    
    public ControlSequencerProgress(final IWidget parent, final int x, final int y) {
        super(parent, x, y, 100, 52);
        final Panel panel = new Panel(this, 0, 0, 100, 52, MinecraftGUI.PanelType.GRAY);
        this.textControl = new ControlText(panel, new Area(4, 4, 92, 44), "", TextJustification.MIDDLE_CENTER);
    }
    
    @Override
    public void onUpdateClient() {
        super.onUpdateClient();
        final IMachine machine = Machine.getMachine(Window.get(this).getInventory());
        final MachineUtil machineUtil = machine.getMachineUtil();
        final ItemStack stackTarget = machineUtil.getStack(5);
        if (stackTarget.func_190926_b()) {
            this.textControl.setValue("");
        }
        else {
            final Random rand = new Random(stackTarget.func_82833_r().length());
            final StringBuilder text = new StringBuilder();
            for (int i = 0; i < 65; ++i) {
                final int k = rand.nextInt(4);
                final String code = ControlSequencerProgress.CODES[k];
                if (rand.nextFloat() < this.progress) {
                    text.append(TextFormatting.RESET).append(ControlSequencerProgress.COLORS[k]).append(TextFormatting.BOLD).append(code);
                }
                else {
                    text.append(TextFormatting.RESET).append(TextFormatting.GRAY).append(TextFormatting.OBFUSCATED).append(TextFormatting.BOLD).append(code);
                }
            }
            this.textControl.setValue(text.toString());
        }
    }
    
    static {
        CODES = new String[] { "A", "T", "G", "C" };
        COLORS = new TextFormatting[] { TextFormatting.GREEN, TextFormatting.LIGHT_PURPLE, TextFormatting.AQUA, TextFormatting.RED };
    }
}
