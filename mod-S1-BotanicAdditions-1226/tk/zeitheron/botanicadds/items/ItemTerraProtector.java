// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.items;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import baubles.api.cap.IBaublesItemHandler;
import baubles.api.BaublesApi;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Mod;
import vazkii.botania.api.mana.IManaUsingItem;
import baubles.api.IBauble;
import net.minecraft.item.Item;

@Mod.EventBusSubscriber
public class ItemTerraProtector extends Item implements IBauble, IManaUsingItem
{
    public ItemTerraProtector() {
        this.func_77655_b("terra_protector");
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.AMULET;
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        if (!(player instanceof EntityPlayerMP)) {
            return;
        }
        final EntityPlayerMP mp = (EntityPlayerMP)player;
        final NBTTagCompound shield = stack.func_190925_c("Shield");
        int heat = shield.func_74762_e("Heat");
        if (heat > 0) {
            shield.func_74768_a("Heat", --heat);
        }
        int LastUpdate = shield.func_74762_e("LastUpdate");
        if (LastUpdate > 0) {
            shield.func_74768_a("LastUpdate", --LastUpdate);
        }
        int charge = shield.func_74762_e("Charge");
        if (charge < 100000) {
            charge += ManaItemHandler.requestMana(stack, (EntityPlayer)mp, 100000 - charge, true);
        }
        int def = shield.func_74762_e("Defense");
        if (def < 100) {
            final int times = heat / 10;
            if (shield.func_74762_e("LastUpdate") <= 0) {
                ++def;
                shield.func_74768_a("Defense", def);
                shield.func_74768_a("LastUpdate", times);
            }
        }
        shield.func_74768_a("Charge", charge);
    }
    
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = false)
    public static void handleDamage(final LivingAttackEvent e) {
        if (e.getEntityLiving() instanceof EntityPlayer) {
            final IBaublesItemHandler h = BaublesApi.getBaublesHandler((EntityPlayer)e.getEntityLiving());
            for (final int i : BaubleType.AMULET.getValidSlots()) {
                final ItemStack stack = h.getStackInSlot(i);
                if (!e.isCanceled() && !stack.func_190926_b() && stack.func_77973_b() instanceof ItemTerraProtector) {
                    final NBTTagCompound shield = stack.func_190925_c("Shield");
                    int def = shield.func_74762_e("Defense");
                    if (def > 0) {
                        final int take = Math.min(10, (int)Math.cbrt(1.0f + e.getAmount()));
                        def = Math.max(0, def - take);
                        shield.func_74768_a("Defense", def);
                        shield.func_74768_a("Heat", Math.min(1000, shield.func_74762_e("Heat") + 20 * take));
                        e.setCanceled(true);
                    }
                }
            }
        }
    }
}
