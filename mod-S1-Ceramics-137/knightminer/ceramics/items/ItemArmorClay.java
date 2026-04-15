// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.items;

import net.minecraft.item.Item;
import knightminer.ceramics.library.Config;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;

public class ItemArmorClay extends ItemArmor
{
    public ItemArmorClay(final EntityEquipmentSlot slot) {
        super(Ceramics.clayArmor, 0, slot);
        this.func_77637_a((CreativeTabs)Ceramics.tab);
    }
    
    @SideOnly(Side.CLIENT)
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        if (slot == EntityEquipmentSlot.LEGS) {
            return "ceramics:textures/models/armor/clay_leggings.png";
        }
        return "ceramics:textures/models/armor/clay.png";
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (Config.armorEnabled && this.func_194125_a(tab)) {
            subItems.add((Object)new ItemStack((Item)this));
        }
    }
}
