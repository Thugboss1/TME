// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import java.util.Locale;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;

public class ItemSteelArmor extends ItemArmor
{
    public static ItemArmor.ArmorMaterial mat;
    
    public ItemSteelArmor(final EntityEquipmentSlot type) {
        super(ItemSteelArmor.mat, 0, type);
        final String name = "steel_armor_" + type.func_188450_d().toLowerCase(Locale.ENGLISH);
        this.func_77655_b("immersiveengineering." + name);
        this.func_77637_a(ImmersiveEngineering.creativeTab);
        this.func_77625_d(1);
        IEContent.registeredIEItems.add((Item)this);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final EntityEquipmentSlot slot, final String type) {
        return "immersiveengineering:textures/models/armor_steel" + ((slot == EntityEquipmentSlot.LEGS) ? "_legs" : "") + ".png";
    }
    
    public boolean func_82789_a(final ItemStack itemToRepair, final ItemStack stack) {
        return Utils.compareToOreName(stack, "ingotSteel") || Utils.compareToOreName(stack, "plateSteel");
    }
}
