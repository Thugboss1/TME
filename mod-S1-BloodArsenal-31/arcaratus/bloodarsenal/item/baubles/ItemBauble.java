// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.baubles;

import net.minecraft.init.SoundEvents;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import baubles.api.BaublesApi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import baubles.api.BaubleType;
import net.minecraftforge.fml.common.Mod;
import baubles.api.IBauble;
import net.minecraft.item.Item;

@Mod.EventBusSubscriber(modid = "bloodarsenal")
public abstract class ItemBauble extends Item implements IBauble
{
    private final BaubleType baubleType;
    
    @SubscribeEvent
    public static void onDeath(final LivingDeathEvent evt) {
        if (!evt.getEntityLiving().field_70170_p.field_72995_K && evt.getEntityLiving() instanceof EntityPlayer && !evt.getEntityLiving().field_70170_p.func_82736_K().func_82766_b("keepInventory") && !((EntityPlayer)evt.getEntityLiving()).func_175149_v()) {
            final IItemHandler inv = (IItemHandler)BaublesApi.getBaublesHandler((EntityPlayer)evt.getEntityLiving());
            for (int i = 0; i < inv.getSlots(); ++i) {
                final ItemStack stack = inv.getStackInSlot(i);
                if (!stack.func_190926_b() && stack.func_77973_b().getRegistryName().func_110624_b().equals("bloodarsenal")) {
                    ((ItemBauble)stack.func_77973_b()).onUnequipped(stack, evt.getEntityLiving());
                }
            }
        }
    }
    
    public ItemBauble(final String name, final BaubleType baubleType) {
        this.func_77655_b("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_77625_d(1);
        this.baubleType = baubleType;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (PlayerHelper.isFakePlayer(player)) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        final ItemStack toEquip = stack.func_77946_l();
        toEquip.func_190920_e(1);
        if (this.canEquip(toEquip, (EntityLivingBase)player) && !world.field_72995_K) {
            final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
            for (int i = 0; i < baubles.getSlots(); ++i) {
                if (baubles.isItemValidForSlot(i, toEquip, (EntityLivingBase)player)) {
                    final ItemStack stackInSlot = baubles.getStackInSlot(i);
                    if (stackInSlot.func_190926_b() || ((IBauble)stackInSlot.func_77973_b()).canUnequip(stackInSlot, (EntityLivingBase)player)) {
                        baubles.setStackInSlot(i, ItemStack.field_190927_a);
                        baubles.setStackInSlot(i, toEquip);
                        ((IBauble)toEquip.func_77973_b()).onEquipped(toEquip, (EntityLivingBase)player);
                        stack.func_190918_g(1);
                        if (!stackInSlot.func_190926_b()) {
                            ((IBauble)stackInSlot.func_77973_b()).onUnequipped(stackInSlot, (EntityLivingBase)player);
                            if (stack.func_190926_b()) {
                                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stackInSlot);
                            }
                            ItemHandlerHelper.giveItemToPlayer(player, stackInSlot);
                        }
                        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
                    }
                }
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return this.baubleType;
    }
    
    public void onWornTick(final ItemStack itemstack, final EntityLivingBase player) {
    }
    
    public void onEquipped(final ItemStack itemstack, final EntityLivingBase player) {
        if (player != null && !player.func_130014_f_().field_72995_K) {
            player.func_184185_a(SoundEvents.field_187716_o, 0.1f, 1.3f);
        }
    }
    
    public void onUnequipped(final ItemStack itemstack, final EntityLivingBase player) {
    }
    
    public boolean canEquip(final ItemStack itemstack, final EntityLivingBase player) {
        return true;
    }
    
    public boolean canUnequip(final ItemStack itemstack, final EntityLivingBase player) {
        return true;
    }
}
