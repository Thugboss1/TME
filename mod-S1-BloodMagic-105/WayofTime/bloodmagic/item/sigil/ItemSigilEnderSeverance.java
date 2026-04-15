// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import java.util.Iterator;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSigilEnderSeverance extends ItemSigilToggleableBase
{
    public ItemSigilEnderSeverance() {
        super("ender_severance", 200);
    }
    
    @Override
    public void onSigilUpdate(final ItemStack stack, final World world, final EntityPlayer player, final int itemSlot, final boolean isSelected) {
        if (PlayerHelper.isFakePlayer(player)) {
            return;
        }
        final List<Entity> entityList = world.func_72872_a((Class)Entity.class, new AxisAlignedBB(player.field_70165_t - 4.5, player.field_70163_u - 4.5, player.field_70161_v - 4.5, player.field_70165_t + 4.5, player.field_70163_u + 4.5, player.field_70161_v + 4.5));
        for (final Entity entity : entityList) {
            if (entity instanceof EntityEnderman) {
                ((EntityEnderman)entity).func_70690_d(new PotionEffect(RegistrarBloodMagic.PLANAR_BINDING, 40, 0));
            }
        }
    }
}
