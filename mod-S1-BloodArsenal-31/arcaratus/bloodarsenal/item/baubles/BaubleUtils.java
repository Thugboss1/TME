// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.baubles;

import baubles.api.cap.IBaublesItemHandler;
import baubles.api.BaublesApi;
import net.minecraft.item.ItemStack;
import baubles.api.IBauble;
import net.minecraft.entity.player.EntityPlayer;

public class BaubleUtils
{
    public static ItemStack getBaubleStackInPlayer(final EntityPlayer player, final IBauble baubleThing) {
        if (player == null || baubleThing == null) {
            return null;
        }
        final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
        for (int i = 0; i < baubles.getSlots(); ++i) {
            final ItemStack bauble = baubles.getStackInSlot(i);
            if (bauble.func_77973_b() == baubleThing) {
                return bauble;
            }
        }
        return ItemStack.field_190927_a;
    }
}
