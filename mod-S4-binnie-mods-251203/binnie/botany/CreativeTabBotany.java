// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import binnie.core.util.I18N;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.creativetab.CreativeTabs;

public class CreativeTabBotany extends CreativeTabs
{
    public static final CreativeTabs INSTANCE;
    
    public CreativeTabBotany() {
        super("Botany");
    }
    
    @SideOnly(Side.CLIENT)
    public String func_78024_c() {
        return this.func_78013_b();
    }
    
    @SideOnly(Side.CLIENT)
    public String func_78013_b() {
        return I18N.localise("botany.tab.botany");
    }
    
    @SideOnly(Side.CLIENT)
    public ItemStack func_78016_d() {
        return new ItemStack((Block)Blocks.field_150328_O, 1, 5);
    }
    
    static {
        INSTANCE = new CreativeTabBotany();
    }
}
