// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import java.util.Collection;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.Utils;
import java.util.List;
import blusunrize.immersiveengineering.common.util.ListUtils;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumActionResult;
import blusunrize.immersiveengineering.common.CommonProxy;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.tool.ITool;

public class ItemSpeedloader extends ItemInternalStorage implements ITool, IEItemInterfaces.IGuiItem, IEItemInterfaces.IBulletContainer
{
    public ItemSpeedloader() {
        super("speedloader", 1, new String[0]);
    }
    
    @Override
    public int getSlotCount(final ItemStack stack) {
        return 8;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K) {
            CommonProxy.openGuiForItem(player, (hand == EnumHand.MAIN_HAND) ? EntityEquipmentSlot.MAINHAND : EntityEquipmentSlot.OFFHAND);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public boolean isEmpty(final ItemStack stack) {
        final IItemHandler inv = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        if (inv != null) {
            for (int i = 0; i < inv.getSlots(); ++i) {
                final ItemStack b = inv.getStackInSlot(i);
                if (!b.func_190926_b() && b.func_77973_b() instanceof ItemBullet && ItemNBTHelper.hasKey(b, "bullet")) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @Override
    public int getGuiID(final ItemStack stack) {
        return 65;
    }
    
    @Override
    public boolean isTool(final ItemStack item) {
        return true;
    }
    
    @Override
    public int getBulletCount(final ItemStack container) {
        return this.getSlotCount(container);
    }
    
    @Override
    public NonNullList<ItemStack> getBullets(final ItemStack revolver, boolean remote) {
        if (!remote && this.isEmpty(revolver)) {
            remote = true;
        }
        else if (remote && !ItemNBTHelper.hasKey(revolver, "bullets")) {
            remote = false;
        }
        if (!remote) {
            return ListUtils.fromItems(this.getContainedItems(revolver).subList(0, this.getSlotCount(revolver)));
        }
        return Utils.readInventory(ItemNBTHelper.getTag(revolver).func_150295_c("bullets", 10), this.getSlotCount(revolver));
    }
    
    @Nullable
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        NBTTagCompound ret = super.getNBTShareTag(stack);
        if (ret == null) {
            ret = new NBTTagCompound();
        }
        else {
            ret = ret.func_74737_b();
        }
        final IItemHandler handler = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        if (handler != null) {
            final NonNullList<ItemStack> bullets = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.getSlotCount(stack), (Object)ItemStack.field_190927_a);
            for (int i = 0; i < this.getSlotCount(stack); ++i) {
                bullets.set(i, (Object)handler.getStackInSlot(i));
            }
            ret.func_74782_a("bullets", (NBTBase)Utils.writeInventory((Collection<ItemStack>)bullets));
        }
        return ret;
    }
}
