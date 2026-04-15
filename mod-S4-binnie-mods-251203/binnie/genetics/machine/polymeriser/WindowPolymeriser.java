// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.polymeriser;

import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.genetics.core.GeneticsTexture;
import binnie.genetics.Genetics;
import binnie.core.util.I18N;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.minecraft.control.ControlPlayerInventory;
import binnie.core.gui.minecraft.control.ControlErrorState;
import binnie.core.gui.minecraft.control.ControlSlotCharge;
import binnie.core.gui.minecraft.control.ControlEnergyBar;
import binnie.core.gui.minecraft.control.ControlLiquidTank;
import binnie.core.gui.minecraft.control.ControlSlot;
import binnie.core.api.gui.Alignment;
import binnie.core.gui.minecraft.control.ControlMachineProgress;
import binnie.core.gui.minecraft.GUIIcon;
import binnie.core.gui.minecraft.control.ControlIconDisplay;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.control.ControlSlotArray;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.gui.window.WindowMachine;

public class WindowPolymeriser extends WindowMachine
{
    private static final Texture PROGRESS_BASE;
    private static final Texture PROGRESS;
    
    public WindowPolymeriser(final EntityPlayer player, final IInventory inventory, final Side side) {
        super(278, 212, player, inventory, side);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        super.initialiseClient();
        int x = 16;
        final int y = 38;
        new ControlSlotArray.Builder(this, x, 38, 1, 4).create(Polymeriser.SLOT_SERUM_RESERVE);
        new ControlIconDisplay(this, x + 18, 39, GUIIcon.ARROW_RIGHT.getIcon().getResourceLocation());
        x += 34;
        new ControlMachineProgress(this, x + 18, 32, WindowPolymeriser.PROGRESS_BASE, WindowPolymeriser.PROGRESS, Alignment.LEFT);
        new ControlSlot.Builder(this, x, 38).assign(0);
        new ControlLiquidTank(this, x, 72, 0, true);
        new ControlLiquidTank(this, x, 98, 1, true);
        new ControlEnergyBar(this, x + 120, 96, 64, 16, Alignment.LEFT);
        x += 40;
        new ControlSlot.Builder(this, x + 30, 64).assign(1);
        new ControlSlotCharge(this, x + 30 + 20, 64, 1).setColor(16766976);
        x += 138;
        new ControlSlotArray.Builder(this, x, 47, 2, 2).create(Polymeriser.SLOT_SERUM_FINISHED);
        final ControlErrorState errorState = new ControlErrorState(this, 244, 97);
        new ControlPlayerInventory(this);
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.machine.polymeriser");
    }
    
    @Override
    protected String getModId() {
        return Genetics.instance.getModId();
    }
    
    @Override
    protected String getBackgroundTextureName() {
        return "polymeriser";
    }
    
    static {
        PROGRESS_BASE = new StandardTexture(76, 170, 160, 79, GeneticsTexture.GUI_PROCESS);
        PROGRESS = new StandardTexture(76, 91, 160, 79, GeneticsTexture.GUI_PROCESS);
    }
}
