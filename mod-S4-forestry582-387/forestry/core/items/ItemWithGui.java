// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import forestry.core.gui.ContainerItemInventory;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.gui.GuiHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import forestry.core.gui.IGuiHandlerItem;

public abstract class ItemWithGui extends ItemForestry implements IGuiHandlerItem
{
    public ItemWithGui() {
        this.func_77625_d(1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        if (!worldIn.field_72995_K) {
            this.openGui(playerIn);
        }
        final ItemStack stack = playerIn.func_184586_b(handIn);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    protected void openGui(final EntityPlayer entityplayer) {
        GuiHandler.openGui(entityplayer, this);
    }
    
    public boolean onDroppedByPlayer(final ItemStack itemstack, final EntityPlayer player) {
        if (itemstack != null && player instanceof EntityPlayerMP && player.field_71070_bA instanceof ContainerItemInventory) {
            player.func_71053_j();
        }
        return super.onDroppedByPlayer(itemstack, player);
    }
}
