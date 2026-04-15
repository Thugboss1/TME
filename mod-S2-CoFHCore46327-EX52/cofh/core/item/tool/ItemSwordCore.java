// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item.tool;

import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemSword;

public class ItemSwordCore extends ItemSword
{
    protected String repairIngot;
    protected boolean showInCreative;
    
    public ItemSwordCore(final Item.ToolMaterial toolMaterial) {
        super(toolMaterial);
        this.repairIngot = "";
        this.showInCreative = true;
    }
    
    public ItemSwordCore setRepairIngot(final String repairIngot) {
        this.repairIngot = repairIngot;
        return this;
    }
    
    public ItemSwordCore setShowInCreative(final boolean showInCreative) {
        this.showInCreative = showInCreative;
        return this;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab) && this.showInCreative) {
            items.add((Object)new ItemStack((Item)this, 1, 0));
        }
    }
    
    public boolean func_82789_a(final ItemStack itemToRepair, final ItemStack stack) {
        return ItemHelper.isOreNameEqual(stack, this.repairIngot);
    }
}
