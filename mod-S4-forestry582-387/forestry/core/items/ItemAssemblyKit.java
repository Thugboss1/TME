// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemAssemblyKit extends ItemForestry
{
    private final ItemStack assembled;
    
    public ItemAssemblyKit(final ItemStack assembled) {
        this.field_77777_bU = 24;
        this.assembled = assembled;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack heldItem = playerIn.func_184586_b(handIn);
        if (!worldIn.field_72995_K) {
            heldItem.func_190918_g(1);
            final EntityItem entity = new EntityItem(worldIn, playerIn.field_70165_t, playerIn.field_70163_u, playerIn.field_70161_v, this.assembled.func_77946_l());
            worldIn.func_72838_d((Entity)entity);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)heldItem);
    }
}
