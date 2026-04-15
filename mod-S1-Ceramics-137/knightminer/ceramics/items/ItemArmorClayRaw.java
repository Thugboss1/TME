// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.items;

import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;

public class ItemArmorClayRaw extends ItemArmor
{
    public ItemArmorClayRaw(final EntityEquipmentSlot slot) {
        super(Ceramics.clayArmorRaw, 0, slot);
        this.func_77656_e(1);
        this.func_77637_a((CreativeTabs)Ceramics.tab);
    }
    
    @SideOnly(Side.CLIENT)
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        if (slot == EntityEquipmentSlot.LEGS) {
            return "ceramics:textures/models/armor/clay_raw_leggings.png";
        }
        return "ceramics:textures/models/armor/clay_raw.png";
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
    }
}
