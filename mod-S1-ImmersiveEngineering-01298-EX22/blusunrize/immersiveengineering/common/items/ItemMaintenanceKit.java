// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import net.minecraft.util.EnumActionResult;
import blusunrize.immersiveengineering.common.CommonProxy;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemMaintenanceKit extends ItemIEBase implements IEItemInterfaces.IGuiItem
{
    public ItemMaintenanceKit() {
        super("maintenance_kit", 1, new String[0]);
        this.func_77656_e(50);
    }
    
    @Override
    public int getGuiID(final ItemStack stack) {
        return 67;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K) {
            CommonProxy.openGuiForItem(player, (hand == EnumHand.MAIN_HAND) ? EntityEquipmentSlot.MAINHAND : EntityEquipmentSlot.OFFHAND);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
}
