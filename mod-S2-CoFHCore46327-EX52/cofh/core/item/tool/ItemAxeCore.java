// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item.tool;

import cofh.core.init.CoreEnchantments;
import net.minecraft.init.Items;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import java.util.Collection;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.Item;
import cofh.core.item.IEnchantableItem;

public class ItemAxeCore extends ItemToolCore implements IEnchantableItem
{
    public ItemAxeCore(final Item.ToolMaterial toolMaterial) {
        super(3.0f, -3.2f, toolMaterial);
        this.addToolClass("axe");
        this.field_150914_c.addAll((Collection)ItemAxe.field_150917_c);
        this.effectiveMaterials.add((Object)Material.field_151575_d);
        this.effectiveMaterials.add((Object)Material.field_151585_k);
        this.effectiveMaterials.add((Object)Material.field_151582_l);
        this.effectiveMaterials.add((Object)Material.field_151570_A);
        this.effectiveMaterials.add((Object)Material.field_151572_C);
        if (this.harvestLevel > 0) {
            this.field_77865_bY = 8.0f;
            this.field_185065_c = -3.3f + 0.1f * this.harvestLevel;
        }
        else {
            this.field_77865_bY = 6.0f;
            this.field_185065_c = -3.2f + 0.1f * (int)(this.field_77864_a / 5.0f);
        }
    }
    
    public boolean canDisableShield(final ItemStack stack, final ItemStack shield, final EntityLivingBase entity, final EntityLivingBase attacker) {
        return true;
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return enchantment.field_77351_y.func_77557_a(stack.func_77973_b()) || enchantment.func_92089_a(new ItemStack(Items.field_151036_c));
    }
    
    @Override
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return enchantment == CoreEnchantments.leech || enchantment == CoreEnchantments.vorpal;
    }
}
