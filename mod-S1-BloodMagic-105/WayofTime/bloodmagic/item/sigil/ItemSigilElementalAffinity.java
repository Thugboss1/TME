// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSigilElementalAffinity extends ItemSigilToggleableBase
{
    public ItemSigilElementalAffinity() {
        super("elemental_affinity", 200);
    }
    
    @Override
    public void onSigilUpdate(final ItemStack stack, final World world, final EntityPlayer player, final int itemSlot, final boolean isSelected) {
        if (PlayerHelper.isFakePlayer(player)) {
            return;
        }
        player.field_70143_R = 0.0f;
        player.func_70066_B();
        player.func_70690_d(new PotionEffect(MobEffects.field_76426_n, 2, 1, true, false));
        player.func_70690_d(new PotionEffect(MobEffects.field_76427_o, 2, 0, true, false));
    }
}
