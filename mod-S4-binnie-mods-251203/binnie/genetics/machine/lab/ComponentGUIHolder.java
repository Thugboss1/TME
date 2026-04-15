// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.lab;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.api.gui.IGuiItem;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import binnie.core.machines.IMachine;
import binnie.core.machines.component.IInteraction;
import binnie.core.machines.network.INetwork;
import binnie.core.machines.MachineComponent;

public class ComponentGUIHolder extends MachineComponent implements INetwork.TilePacketSync, IInteraction.RightClick
{
    public ComponentGUIHolder(final IMachine machine) {
        super(machine);
    }
    
    public ItemStack getStack() {
        final IInventory inventory = this.getMachine().getMachineUtil().getInventory();
        return inventory.func_70301_a(0);
    }
    
    private void setStack(final ItemStack itemStack) {
        final IInventory inventory = this.getMachine().getMachineUtil().getInventory();
        inventory.func_70299_a(0, itemStack);
    }
    
    @Override
    public void onRightClick(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack heldItem = player.func_184586_b(hand);
        final ItemStack stack = this.getStack();
        if (stack.func_190926_b()) {
            if (!heldItem.func_190926_b()) {
                this.setStack(heldItem.func_77979_a(1));
                world.func_175704_b(pos, pos);
            }
        }
        else if (player.func_70093_af()) {
            if (heldItem.func_190926_b()) {
                player.func_184611_a(hand, stack);
                this.setStack(ItemStack.field_190927_a);
                world.func_175704_b(pos, pos);
            }
        }
        else if (stack.func_77973_b() instanceof IGuiItem) {
            final IGuiItem labStandItem = (IGuiItem)stack.func_77973_b();
            labStandItem.openGuiOnRightClick(stack, world, player);
        }
    }
    
    @Override
    public void syncToNBT(final NBTTagCompound nbt) {
        final ItemStack stack = this.getStack();
        nbt.func_74782_a("Item", (NBTBase)stack.serializeNBT());
    }
    
    @Override
    public void syncFromNBT(final NBTTagCompound nbt) {
        final ItemStack stack = new ItemStack(nbt.func_74775_l("Item"));
        this.setStack(stack);
    }
}
