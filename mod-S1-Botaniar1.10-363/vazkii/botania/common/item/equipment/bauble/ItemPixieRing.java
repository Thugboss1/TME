// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IPixieSpawner;

public class ItemPixieRing extends ItemBauble implements IPixieSpawner
{
    public ItemPixieRing() {
        super("pixieRing");
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
    
    @Override
    public float getPixieChance(final ItemStack stack) {
        return 0.25f;
    }
}
