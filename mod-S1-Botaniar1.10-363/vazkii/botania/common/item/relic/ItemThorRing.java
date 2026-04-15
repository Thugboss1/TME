// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.relic;

import net.minecraftforge.items.IItemHandler;
import vazkii.botania.common.item.ModItems;
import baubles.api.BaublesApi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;

public class ItemThorRing extends ItemRelicBauble
{
    public ItemThorRing() {
        super("thorRing");
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
    
    @Override
    public ResourceLocation getAdvancement() {
        return new ResourceLocation("botania", "challenge/thor_ring");
    }
    
    public static ItemStack getThorRing(final EntityPlayer player) {
        final IItemHandler baubles = (IItemHandler)BaublesApi.getBaublesHandler(player);
        final int slot = BaublesApi.isBaubleEquipped(player, ModItems.thorRing);
        if (slot < 0) {
            return ItemStack.field_190927_a;
        }
        return baubles.getStackInSlot(slot);
    }
}
