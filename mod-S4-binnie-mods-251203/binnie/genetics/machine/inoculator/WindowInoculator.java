// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.inoculator;

import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.genetics.core.GeneticsTexture;
import binnie.genetics.Genetics;
import binnie.core.util.I18N;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.minecraft.control.ControlPlayerInventory;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.minecraft.control.ControlErrorState;
import binnie.core.gui.minecraft.control.ControlEnergyBar;
import binnie.core.api.gui.Alignment;
import binnie.core.gui.minecraft.control.ControlMachineProgress;
import binnie.core.gui.geometry.CraftGUIUtil;
import binnie.core.gui.minecraft.control.ControlSlot;
import binnie.core.gui.minecraft.control.ControlIconDisplay;
import binnie.core.gui.minecraft.GUIIcon;
import binnie.core.gui.minecraft.control.ControlSlotArray;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.control.ControlLiquidTank;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.gui.window.WindowMachine;

public class WindowInoculator extends WindowMachine
{
    private static final Texture PROGRESS_BASE;
    private static final Texture PROGRESS;
    
    public WindowInoculator(final EntityPlayer player, final IInventory inventory, final Side side) {
        super(266, 240, player, inventory, side);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        super.initialiseClient();
        int x = 16;
        final int y = 32;
        new ControlLiquidTank(this, x, 66, 0);
        CraftGUIUtil.horizontalGrid(x, 32, new ControlSlotArray.Builder(this, 0, 0, 2, 1).create(Inoculator.SLOT_SERUM_RESERVE), new ControlIconDisplay(this, 0, 0, GUIIcon.ARROW_RIGHT.getIcon().getResourceLocation()), new ControlSlot.Builder(this, 0, 0).assign(0), new ControlIconDisplay(this, 0, 0, GUIIcon.ARROW_RIGHT.getIcon().getResourceLocation()), new ControlSlotArray.Builder(this, 0, 0, 2, 1).create(Inoculator.SLOT_SERUM_EXPENDED));
        x += 18;
        new ControlMachineProgress(this, x, 56, WindowInoculator.PROGRESS_BASE, WindowInoculator.PROGRESS, Alignment.LEFT);
        new ControlEnergyBar(this, 91, 118, 60, 16, Alignment.LEFT);
        new ControlErrorState(this, 161, 118);
        x += 142;
        CraftGUIUtil.verticalGrid(x, 32, TextJustification.MIDDLE_LEFT, 8, new ControlSlotArray.Builder(this, x, 32, 4, 1).create(Inoculator.SLOT_RESERVE), new ControlSlot.Builder(this, x, 58).assign(9), new ControlSlotArray.Builder(this, x, 84, 4, 1).create(Inoculator.SLOT_FINISHED));
        new ControlIconDisplay(this, x + 18, 52, GUIIcon.ARROW_UP_LEFT.getIcon().getResourceLocation());
        new ControlIconDisplay(this, x + 18, 68, GUIIcon.ARROW_LEFT_DOWN.getIcon().getResourceLocation());
        new ControlPlayerInventory(this);
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.machine.inoculator");
    }
    
    @Override
    protected String getModId() {
        return Genetics.instance.getModId();
    }
    
    @Override
    protected String getBackgroundTextureName() {
        return "inoculator";
    }
    
    static {
        PROGRESS_BASE = new StandardTexture(0, 72, 142, 72, GeneticsTexture.GUI_PROCESS_2);
        PROGRESS = new StandardTexture(0, 0, 142, 72, GeneticsTexture.GUI_PROCESS_2);
    }
}
