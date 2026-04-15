// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.acclimatiser;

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
import binnie.core.gui.minecraft.control.ControlSlotArray;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.Alignment;
import binnie.core.gui.minecraft.control.ControlProgress;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.gui.window.WindowMachine;

public class WindowAcclimatiser extends WindowMachine
{
    private static final Texture PROGRESS_BASE;
    private static final Texture PROGRESS;
    
    public WindowAcclimatiser(final EntityPlayer player, final IInventory inventory, final Side side) {
        super(280, 198, player, inventory, side);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        super.initialiseClient();
        new ControlProgress(this, 65, 28, WindowAcclimatiser.PROGRESS_BASE, WindowAcclimatiser.PROGRESS, Alignment.RIGHT);
        int x = 16;
        final int y = 32;
        new ControlSlotArray.Builder(this, x, 32, 2, 2).create(Acclimatiser.SLOT_RESERVE);
        x += 54;
        new ControlSlot.Builder(this, x + 18, 32).assign(4);
        new ControlSlotArray.Builder(this, x, 68, 3, 1).create(Acclimatiser.SLOT_ACCLIMATISER);
        x += 72;
        new ControlSlotArray.Builder(this, x, 32, 2, 2).create(Acclimatiser.SLOT_DRONE);
        new ControlEnergyBar(this, 21, 115, 16, 60, Alignment.BOTTOM);
        new ControlErrorState(this, 181, 83);
        new ControlPlayerInventory(this);
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.machine.lab_machine.acclimatiser");
    }
    
    @Override
    protected String getModId() {
        return Genetics.instance.getModId();
    }
    
    @Override
    protected String getBackgroundTextureName() {
        return "acclimatiser";
    }
    
    static {
        PROGRESS_BASE = new StandardTexture(0, 64, 64, 64, GeneticsTexture.GUI_PROCESS_3);
        PROGRESS = new StandardTexture(0, 64, 64, 64, GeneticsTexture.GUI_PROCESS_3);
    }
}
