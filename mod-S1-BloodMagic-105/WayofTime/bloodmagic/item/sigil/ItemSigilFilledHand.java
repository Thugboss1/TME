// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import WayofTime.bloodmagic.util.handler.event.GenericHandler;
import java.util.Map;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSigilFilledHand extends ItemSigilToggleableBase
{
    public ItemSigilFilledHand() {
        super("hand", 100);
    }
    
    @Override
    public void onSigilUpdate(final ItemStack stack, final World world, final EntityPlayer player, final int itemSlot, final boolean isSelected) {
        if (PlayerHelper.isFakePlayer(player)) {
            return;
        }
        GenericHandler.filledHandMapMap.get(world).put(player, 4);
    }
}
