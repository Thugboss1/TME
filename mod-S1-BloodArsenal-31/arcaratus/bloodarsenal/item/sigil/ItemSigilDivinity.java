// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.sigil;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.Item;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraft.item.EnumRarity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import arcaratus.bloodarsenal.ConfigHandler;

public class ItemSigilDivinity extends ItemSigilBaseToggleable
{
    public ItemSigilDivinity() {
        super("divinity", ConfigHandler.values.sigilDivinityCost);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public void onSigilUpdate(final ItemStack stack, final World world, final EntityPlayer player, final int itemSlot, final boolean isSelected) {
        if (PlayerHelper.isFakePlayer(player)) {
            return;
        }
        player.field_70143_R = 0.0f;
        player.func_70690_d(new PotionEffect(MobEffects.field_76444_x, 2, 4, true, false));
        player.func_70606_j(player.func_110138_aP());
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.EPIC;
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onDamaged(final LivingAttackEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            if (BloodArsenalUtils.isSigilInInvAndActive(player, (Item)this) && event.isCancelable()) {
                event.setCanceled(true);
            }
        }
    }
}
