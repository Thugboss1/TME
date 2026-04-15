// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class CreativeTab extends CreativeTabs
{
    private ItemStack icon;
    
    public CreativeTab(final String label, final ItemStack backupIcon) {
        super(label);
        this.icon = backupIcon;
    }
    
    public void setDisplayIcon(final ItemStack displayIcon) {
        if (!displayIcon.func_190926_b()) {
            this.icon = displayIcon;
        }
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public ItemStack func_151244_d() {
        return this.icon;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public ItemStack func_78016_d() {
        return this.icon;
    }
}
