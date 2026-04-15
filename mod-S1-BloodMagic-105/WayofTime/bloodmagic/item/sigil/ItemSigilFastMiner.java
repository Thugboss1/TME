// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import java.util.Iterator;
import java.util.List;
import net.minecraft.util.DamageSource;
import WayofTime.bloodmagic.util.DamageSourceBloodMagic;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSigilFastMiner extends ItemSigilToggleableBase
{
    public ItemSigilFastMiner() {
        super("fast_miner", 100);
    }
    
    @Override
    public void onSigilUpdate(final ItemStack stack, final World world, final EntityPlayer player, final int itemSlot, final boolean isSelected) {
        if (PlayerHelper.isFakePlayer(player)) {
            return;
        }
        player.func_70690_d(new PotionEffect(MobEffects.field_76422_e, 2, 1, true, false));
    }
    
    @Override
    public boolean performArrayEffect(final World world, final BlockPos pos) {
        final double radius = 10.0;
        final int ticks = 600;
        final int potionPotency = 2;
        final AxisAlignedBB bb = new AxisAlignedBB(pos).func_186662_g(radius);
        final List<EntityPlayer> playerList = world.func_72872_a((Class)EntityPlayer.class, bb);
        for (final EntityPlayer player : playerList) {
            if (!player.func_70644_a(MobEffects.field_76422_e) || (player.func_70644_a(MobEffects.field_76422_e) && player.func_70660_b(MobEffects.field_76422_e).func_76458_c() < potionPotency)) {
                player.func_70690_d(new PotionEffect(MobEffects.field_76422_e, ticks, potionPotency));
                if (player.field_71075_bZ.field_75098_d) {
                    continue;
                }
                player.field_70172_ad = 0;
                player.func_70097_a((DamageSource)DamageSourceBloodMagic.INSTANCE, 1.0f);
            }
        }
        return false;
    }
    
    @Override
    public boolean hasArrayEffect() {
        return true;
    }
}
