// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.enchantment.EnchantmentFrostWalker;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSigilFrost extends ItemSigilToggleableBase
{
    public ItemSigilFrost() {
        super("frost", 100);
    }
    
    @Override
    public void onSigilUpdate(final ItemStack stack, final World world, final EntityPlayer player, final int itemSlot, final boolean isSelected) {
        if (PlayerHelper.isFakePlayer(player)) {
            return;
        }
        EnchantmentFrostWalker.func_185266_a((EntityLivingBase)player, world, player.func_180425_c(), 1);
    }
}
