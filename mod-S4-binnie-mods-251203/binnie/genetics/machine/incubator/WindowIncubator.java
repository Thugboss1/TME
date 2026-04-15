// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.incubator;

import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.genetics.core.GeneticsTexture;
import binnie.genetics.Genetics;
import binnie.core.util.I18N;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.minecraft.control.ControlPlayerInventory;
import binnie.core.gui.minecraft.control.ControlErrorState;
import binnie.core.gui.minecraft.control.ControlEnergyBar;
import binnie.core.gui.minecraft.control.ControlSlot;
import binnie.core.api.gui.Alignment;
import binnie.core.gui.minecraft.control.ControlMachineProgress;
import binnie.core.gui.minecraft.GUIIcon;
import binnie.core.gui.minecraft.control.ControlIconDisplay;
import binnie.core.gui.minecraft.control.ControlSlotArray;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.control.ControlLiquidTank;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.gui.window.WindowMachine;

public class WindowIncubator extends WindowMachine
{
    private static final Texture PROGRESS_BASE;
    private static final Texture PROGRESS;
    
    public WindowIncubator(final EntityPlayer player, final IInventory inventory, final Side side) {
        super(228, 196, player, inventory, side);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        super.initialiseClient();
        int x = 16;
        final int y = 32;
        new ControlLiquidTank(this, x, 32, 0);
        x += 26;
        new ControlSlotArray.Builder(this, x, 35, 1, 3).create(Incubator.SLOT_QUEUE);
        x += 20;
        new ControlIconDisplay(this, x, 45, GUIIcon.ARROW_RIGHT.getIcon().getResourceLocation());
        x += 18;
        new ControlMachineProgress(this, x, 38, WindowIncubator.PROGRESS_BASE, WindowIncubator.PROGRESS, Alignment.LEFT);
        new ControlSlot.Builder(this, x + 11, 45).assign(3);
        x += 40;
        new ControlIconDisplay(this, x, 45, GUIIcon.ARROW_RIGHT.getIcon().getResourceLocation());
        x += 18;
        new ControlSlotArray.Builder(this, x, 35, 1, 3).create(Incubator.SLOT_OUTPUT);
        x += 26;
        new ControlLiquidTank(this, x, 32, 1);
        x += 34;
        new ControlEnergyBar(this, x, 35, 16, 54, Alignment.BOTTOM);
        new ControlErrorState(this, 91, 82);
        new ControlPlayerInventory(this);
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.machine.lab_machine.incubator");
    }
    
    @Override
    protected String getModId() {
        return Genetics.instance.getModId();
    }
    
    @Override
    protected String getBackgroundTextureName() {
        return "incubator";
    }
    
    static {
        PROGRESS_BASE = new StandardTexture(0, 91, 38, 32, GeneticsTexture.GUI_PROCESS);
        PROGRESS = new StandardTexture(38, 91, 38, 32, GeneticsTexture.GUI_PROCESS);
    }
}
