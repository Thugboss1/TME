// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.lumbermill.window;

import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.minecraft.control.ControlErrorState;
import binnie.core.gui.minecraft.control.ControlPlayerInventory;
import binnie.core.api.gui.Alignment;
import binnie.core.gui.minecraft.control.ControlEnergyBar;
import binnie.core.gui.minecraft.control.ControlLiquidTank;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.control.ControlSlot;
import binnie.core.machines.Machine;
import binnie.extratrees.ExtraTrees;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.minecraft.Window;

public class WindowLumbermill extends Window
{
    public WindowLumbermill(final EntityPlayer player, final IInventory inventory, final Side side) {
        super(220, 192, player, inventory, side);
    }
    
    @Nullable
    public static Window create(final EntityPlayer player, @Nullable final IInventory inventory, final Side side) {
        if (inventory == null) {
            return null;
        }
        return new WindowLumbermill(player, inventory, side);
    }
    
    @Override
    protected String getModId() {
        return ExtraTrees.instance.getModId();
    }
    
    @Override
    protected String getBackgroundTextureName() {
        return "Lumbermill";
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        this.setTitle(Machine.getMachine(this.getInventory()).getPackage().getDisplayName());
        new ControlSlot.Builder(this, 42, 43).assign(0);
        new ControlSlot.Builder(this, 148, 43).assign(1);
        new ControlSlot.Builder(this, 172, 28).assign(2);
        new ControlSlot.Builder(this, 172, 58).assign(3);
        new ControlLumbermillProgress(this, 70, 43);
        new ControlLiquidTank(this, 16, 32, 0);
        new ControlEnergyBar(this, 8, 112, 16, 60, Alignment.BOTTOM);
        new ControlPlayerInventory(this);
        new ControlErrorState(this, 95, 73);
    }
}
