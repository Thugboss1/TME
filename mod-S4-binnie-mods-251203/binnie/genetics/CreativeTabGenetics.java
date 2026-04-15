// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics;

import binnie.genetics.item.GeneticsItems;
import net.minecraft.item.ItemStack;
import binnie.core.util.I18N;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.creativetab.CreativeTabs;

public class CreativeTabGenetics extends CreativeTabs
{
    public static final CreativeTabs INSTANCE;
    
    public CreativeTabGenetics() {
        super("Genetics");
    }
    
    @SideOnly(Side.CLIENT)
    public String func_78024_c() {
        return this.func_78013_b();
    }
    
    @SideOnly(Side.CLIENT)
    public String func_78013_b() {
        return I18N.localise("genetics.tab.genetics");
    }
    
    @SideOnly(Side.CLIENT)
    public ItemStack func_78016_d() {
        return GeneticsItems.EMPTY_SERUM.get(1);
    }
    
    static {
        INSTANCE = new CreativeTabGenetics();
    }
}
