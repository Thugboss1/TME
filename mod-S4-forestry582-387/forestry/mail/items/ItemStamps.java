// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.items;

import net.minecraft.item.Item;
import forestry.api.mail.EnumPostage;
import net.minecraft.item.ItemStack;
import forestry.core.CreativeTabForestry;
import forestry.api.mail.IStamps;
import forestry.core.items.ItemOverlay;

public class ItemStamps extends ItemOverlay implements IStamps
{
    public ItemStamps() {
        super(CreativeTabForestry.tabForestry, EnumStampDefinition.VALUES);
    }
    
    @Override
    public EnumPostage getPostage(final ItemStack itemstack) {
        if (itemstack.func_77973_b() != this) {
            return EnumPostage.P_0;
        }
        if (itemstack.func_77952_i() < 0 || itemstack.func_77952_i() >= EnumStampDefinition.VALUES.length) {
            return EnumPostage.P_0;
        }
        return EnumStampDefinition.VALUES[itemstack.func_77952_i()].getPostage();
    }
    
    public ItemStack get(final EnumStampDefinition stampInfo, final int amount) {
        return new ItemStack((Item)this, amount, stampInfo.ordinal());
    }
}
