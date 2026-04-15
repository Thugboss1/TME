// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketHeldItemChange;
import net.minecraft.entity.player.EntityPlayerMP;
import ic2.core.util.StackUtil;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.IInventory;
import ic2.core.ContainerBase;
import ic2.core.item.tool.HandHeldInventory;

public class ContainerHandHeldInventory<T extends HandHeldInventory> extends ContainerBase<T>
{
    public ContainerHandHeldInventory(final T inventory) {
        super((IInventory)inventory);
    }
    
    @Override
    public ItemStack func_184996_a(final int slot, final int button, final ClickType type, final EntityPlayer player) {
        boolean closeGUI = false;
        switch (type) {
            case CLONE: {
                break;
            }
            case PICKUP: {
                if (slot >= 0 && slot < this.field_75151_b.size()) {
                    closeGUI = this.base.isThisContainer(this.field_75151_b.get(slot).func_75211_c());
                    break;
                }
                break;
            }
            case PICKUP_ALL: {
                break;
            }
            case QUICK_CRAFT: {
                break;
            }
            case QUICK_MOVE: {
                if (slot >= 0 && slot < this.field_75151_b.size() && this.base.isThisContainer(this.field_75151_b.get(slot).func_75211_c())) {
                    return StackUtil.emptyStack;
                }
                break;
            }
            case SWAP: {
                assert slot >= 0 && slot < this.field_75151_b.size();
                assert this.func_75147_a((IInventory)player.field_71071_by, button) != null;
                final boolean swapOut = this.base.isThisContainer(this.func_75147_a((IInventory)player.field_71071_by, button).func_75211_c());
                final boolean swapTo = this.base.isThisContainer(this.field_75151_b.get(slot).func_75211_c());
                if (swapOut || swapTo) {
                    int i = 0;
                    while (i < 9) {
                        if ((swapOut && slot == this.func_75147_a((IInventory)player.field_71071_by, i).field_75222_d) || (swapTo && button == i)) {
                            if (player instanceof EntityPlayerMP) {
                                ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketHeldItemChange(i));
                                break;
                            }
                            break;
                        }
                        else {
                            ++i;
                        }
                    }
                    break;
                }
                break;
            }
            case THROW: {
                if (slot >= 0 && slot < this.field_75151_b.size()) {
                    closeGUI = this.base.isThisContainer(this.field_75151_b.get(slot).func_75211_c());
                    break;
                }
                break;
            }
            default: {
                throw new RuntimeException("Unexpected ClickType: " + type);
            }
        }
        final ItemStack stack = super.func_184996_a(slot, button, type, player);
        if (closeGUI && !player.func_130014_f_().field_72995_K) {
            this.base.saveAndThrow(stack);
            player.func_71053_j();
        }
        else if (type == ClickType.CLONE) {
            final ItemStack held = player.field_71071_by.func_70445_o();
            if (this.base.isThisContainer(held)) {
                held.func_77978_p().func_82580_o("uid");
            }
        }
        return stack;
    }
    
    public void func_75134_a(final EntityPlayer player) {
        this.base.onGuiClosed(player);
        super.func_75134_a(player);
    }
}
