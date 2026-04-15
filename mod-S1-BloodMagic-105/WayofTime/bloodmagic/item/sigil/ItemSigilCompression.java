// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import WayofTime.bloodmagic.compress.CompressionRegistry;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSigilCompression extends ItemSigilToggleableBase
{
    public ItemSigilCompression() {
        super("compression", 200);
    }
    
    @Override
    public void onSigilUpdate(final ItemStack stack, final World world, final EntityPlayer player, final int itemSlot, final boolean isSelected) {
        if (PlayerHelper.isFakePlayer(player)) {
            return;
        }
        final ItemStack compressedStack = CompressionRegistry.compressInventory((ItemStack[])player.field_71071_by.field_70462_a.toArray((Object[])new ItemStack[player.field_71071_by.field_70462_a.size()]), world);
        if (compressedStack != null) {
            final EntityItem entityItem = new EntityItem(world, player.field_70165_t, player.field_70163_u, player.field_70161_v, compressedStack);
            world.func_72838_d((Entity)entityItem);
        }
    }
}
