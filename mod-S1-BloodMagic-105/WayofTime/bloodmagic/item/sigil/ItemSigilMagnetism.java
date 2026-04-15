// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSigilMagnetism extends ItemSigilToggleableBase
{
    public ItemSigilMagnetism() {
        super("magnetism", 50);
    }
    
    @Override
    public void onSigilUpdate(final ItemStack stack, final World world, final EntityPlayer player, final int itemSlot, final boolean isSelected) {
        if (PlayerHelper.isFakePlayer(player)) {
            return;
        }
        final int range = 5;
        final int verticalRange = 5;
        final float posX = (float)Math.round(player.field_70165_t);
        final float posY = (float)(player.field_70163_u - player.func_70047_e());
        final float posZ = (float)Math.round(player.field_70161_v);
        final List<EntityItem> entities = player.func_130014_f_().func_72872_a((Class)EntityItem.class, new AxisAlignedBB((double)(posX - 0.5f), (double)(posY - 0.5f), (double)(posZ - 0.5f), (double)(posX + 0.5f), (double)(posY + 0.5f), (double)(posZ + 0.5f)).func_72314_b((double)range, (double)verticalRange, (double)range));
        final List<EntityXPOrb> xpOrbs = player.func_130014_f_().func_72872_a((Class)EntityXPOrb.class, new AxisAlignedBB((double)(posX - 0.5f), (double)(posY - 0.5f), (double)(posZ - 0.5f), (double)(posX + 0.5f), (double)(posY + 0.5f), (double)(posZ + 0.5f)).func_72314_b((double)range, (double)verticalRange, (double)range));
        for (final EntityItem entity : entities) {
            if (entity != null && !world.field_72995_K && !entity.field_70128_L) {
                entity.func_70100_b_(player);
            }
        }
        for (final EntityXPOrb xpOrb : xpOrbs) {
            if (xpOrb != null && !world.field_72995_K) {
                xpOrb.func_70100_b_(player);
            }
        }
    }
}
