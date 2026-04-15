// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.fruitpress.window;

import net.minecraft.item.ItemStack;
import binnie.extratrees.machines.fruitpress.FruitPressLogic;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.minecraft.InventoryType;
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

public class WindowPress extends Window
{
    public WindowPress(final EntityPlayer player, final IInventory inventory, final Side side) {
        super(194, 192, player, inventory, side);
    }
    
    @Nullable
    public static Window create(final EntityPlayer player, @Nullable final IInventory inventory, final Side side) {
        if (inventory == null) {
            return null;
        }
        return new WindowPress(player, inventory, side);
    }
    
    @Override
    protected String getModId() {
        return ExtraTrees.instance.getModId();
    }
    
    @Override
    protected String getBackgroundTextureName() {
        return "Press";
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialiseClient() {
        this.setTitle(Machine.getMachine(this.getInventory()).getPackage().getDisplayName());
        new ControlSlot.Builder(this, 24, 52).assign(0);
        new ControlLiquidTank(this, 99, 32, 0);
        new ControlEnergyBar(this, 154, 32, 16, 60, Alignment.BOTTOM);
        new ControlPlayerInventory(this);
        new ControlErrorState(this, 128, 54);
        new ControlFruitPressProgress(this, 62, 24);
        ((Window)this.getTopParent()).getContainer().createClientSlot(InventoryType.MACHINE, 1);
    }
    
    @Override
    public void receiveGuiNBTOnServer(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        super.receiveGuiNBTOnServer(player, name, nbt);
        final FruitPressLogic logic = Machine.getInterface(FruitPressLogic.class, this.getInventory());
        if (logic != null) {
            if (name.equals("fruitpress-click") && logic.canWork() == null && (logic.canProgress() == null || logic.canProgress().isPowerError())) {
                logic.alterProgress(2.0f);
            }
            else if (name.equals("clear-fruit")) {
                logic.setProgress(0.0f);
                this.getInventory().func_70299_a(1, ItemStack.field_190927_a);
            }
        }
    }
}
