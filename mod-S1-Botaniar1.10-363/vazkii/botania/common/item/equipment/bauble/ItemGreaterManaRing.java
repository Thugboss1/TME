// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraft.item.ItemStack;

public class ItemGreaterManaRing extends ItemManaRing
{
    private static final int MAX_MANA = 2000000;
    
    public ItemGreaterManaRing() {
        super("manaRingGreater");
    }
    
    @Override
    public int getMaxMana(final ItemStack stack) {
        return 2000000;
    }
}
