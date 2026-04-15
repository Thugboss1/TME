// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.library;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class CreativeTab extends CreativeTabs
{
    private ItemStack icon;
    
    public CreativeTab(final String label, final ItemStack icon) {
        super(label);
        this.icon = icon;
    }
    
    public void setIcon(final ItemStack icon) {
        if (icon != null && icon.func_77973_b() != null) {
            this.icon = icon;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public ItemStack func_151244_d() {
        return this.icon;
    }
    
    public ItemStack func_78016_d() {
        return this.icon;
    }
}
