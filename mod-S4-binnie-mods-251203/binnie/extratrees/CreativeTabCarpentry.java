// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees;

import binnie.core.Mods;
import net.minecraft.item.ItemStack;
import binnie.core.util.I18N;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.creativetab.CreativeTabs;

public class CreativeTabCarpentry extends CreativeTabs
{
    public static final CreativeTabs INSTANCE;
    
    public CreativeTabCarpentry() {
        super("Carpentry");
    }
    
    @SideOnly(Side.CLIENT)
    public String func_78024_c() {
        return this.func_78013_b();
    }
    
    @SideOnly(Side.CLIENT)
    public String func_78013_b() {
        return I18N.localise("extratrees.tab.carpentry");
    }
    
    @SideOnly(Side.CLIENT)
    public ItemStack func_78016_d() {
        return new ItemStack(Mods.Forestry.block("carpenter"));
    }
    
    static {
        INSTANCE = new CreativeTabCarpentry();
    }
}
