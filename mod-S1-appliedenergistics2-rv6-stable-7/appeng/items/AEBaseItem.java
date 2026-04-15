// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items;

import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public abstract class AEBaseItem extends Item
{
    public AEBaseItem() {
        this.setNoRepair();
    }
    
    public String toString() {
        final String regName = (this.getRegistryName() != null) ? this.getRegistryName().func_110623_a() : "unregistered";
        return this.getClass().getSimpleName() + "[" + regName + "]";
    }
    
    @SideOnly(Side.CLIENT)
    public final void func_77624_a(final ItemStack stack, final World world, final List lines, final ITooltipFlag advancedTooltips) {
        this.addCheckedInformation(stack, world, lines, advancedTooltips);
    }
    
    public final void func_150895_a(final CreativeTabs creativeTab, final NonNullList<ItemStack> itemStacks) {
        if (this.func_194125_a(creativeTab)) {
            this.getCheckedSubItems(creativeTab, itemStacks);
        }
    }
    
    public boolean isBookEnchantable(final ItemStack itemstack1, final ItemStack itemstack2) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    protected void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        super.func_77624_a(stack, world, (List)lines, advancedTooltips);
    }
    
    protected void getCheckedSubItems(final CreativeTabs creativeTab, final NonNullList<ItemStack> itemStacks) {
        super.func_150895_a(creativeTab, (NonNullList)itemStacks);
    }
}
