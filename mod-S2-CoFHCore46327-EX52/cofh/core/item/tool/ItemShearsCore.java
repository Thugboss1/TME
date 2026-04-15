// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item.tool;

import cofh.core.util.helpers.ItemHelper;
import net.minecraft.init.Items;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemShears;

public class ItemShearsCore extends ItemShears
{
    protected String repairIngot;
    protected Item.ToolMaterial toolMaterial;
    protected boolean showInCreative;
    
    public ItemShearsCore(final Item.ToolMaterial toolMaterial) {
        this.repairIngot = "";
        this.showInCreative = true;
        this.toolMaterial = toolMaterial;
        this.func_77656_e(toolMaterial.func_77997_a() - 12);
    }
    
    public ItemShearsCore setRepairIngot(final String repairIngot) {
        this.repairIngot = repairIngot;
        return this;
    }
    
    public ItemShearsCore setShowInCreative(final boolean showInCreative) {
        this.showInCreative = showInCreative;
        return this;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab) && this.showInCreative) {
            items.add((Object)new ItemStack((Item)this, 1, 0));
        }
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return enchantment.field_77351_y.func_77557_a(stack.func_77973_b()) || enchantment.func_92089_a(new ItemStack((Item)Items.field_151097_aZ));
    }
    
    public boolean func_82789_a(final ItemStack itemToRepair, final ItemStack stack) {
        return ItemHelper.isOreNameEqual(stack, this.repairIngot);
    }
}
