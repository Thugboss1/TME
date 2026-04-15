// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.baubles;

import com.brandon3055.draconicevolution.entity.EntityPersistentItem;
import net.minecraft.entity.Entity;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaublesApi;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import baubles.api.IBauble;
import com.brandon3055.brandonscore.items.ItemBCore;

public class BasicBauble extends ItemBCore implements IBauble
{
    public BasicBauble() {
        this.func_77625_d(1);
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.TRINKET;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
        for (int i = 0; i < baubles.getSlots(); ++i) {
            if ((baubles.getStackInSlot(i) == null || baubles.getStackInSlot(i).func_190926_b()) && baubles.isItemValidForSlot(i, player.func_184586_b(hand), (EntityLivingBase)player)) {
                final ItemStack bauble = player.func_184586_b(hand).func_77979_a(1).func_77946_l();
                player.func_184185_a(SoundEvents.field_187716_o, 0.75f, 1.75f);
                baubles.setStackInSlot(i, bauble);
                break;
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack stack) {
        return (Entity)new EntityPersistentItem(world, location, stack);
    }
    
    public void onEquipped(final ItemStack stack, final EntityLivingBase player) {
        player.func_184185_a(SoundEvents.field_187716_o, 0.75f, 1.75f);
    }
    
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
        player.func_184185_a(SoundEvents.field_187716_o, 0.75f, 2.0f);
    }
}
