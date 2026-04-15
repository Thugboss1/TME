// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.constants;

import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public enum EnumCompanionTalent
{
    INVENTORY(Item.func_150898_a(Blocks.field_150462_ai)), 
    ARMOR((Item)Items.field_151030_Z), 
    SWORD(Items.field_151048_u), 
    RANGED((Item)Items.field_151031_f), 
    ACROBATS((Item)Items.field_151021_T), 
    INTEL(Items.field_151122_aG);
    
    public ItemStack item;
    
    private EnumCompanionTalent(final Item item) {
        this.item = new ItemStack(item);
    }
}
