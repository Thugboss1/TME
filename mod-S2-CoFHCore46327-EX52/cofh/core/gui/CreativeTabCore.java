// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public class CreativeTabCore extends CreativeTabs
{
    private final String modName;
    private final String label;
    
    public CreativeTabCore(final String modName) {
        this(modName, "");
    }
    
    public CreativeTabCore(final String modName, final String label) {
        super(modName + label);
        this.modName = modName;
        this.label = label;
    }
    
    @SideOnly(Side.CLIENT)
    public ItemStack func_151244_d() {
        return this.func_78016_d();
    }
    
    @SideOnly(Side.CLIENT)
    public ItemStack func_78016_d() {
        return ItemStack.field_190927_a;
    }
    
    @SideOnly(Side.CLIENT)
    public String func_78013_b() {
        return this.modName + ".creativeTab" + this.label;
    }
}
