// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.block;

import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public abstract class BlockCore extends Block
{
    protected String modName;
    protected String name;
    
    public BlockCore(final Material material, final String modName) {
        super(material);
        this.modName = modName;
    }
    
    public BlockCore(final Material material, final MapColor blockMapColor, final String modName) {
        super(material, blockMapColor);
        this.modName = modName;
    }
    
    public Block func_149663_c(String name) {
        this.name = name;
        name = this.modName + "." + name;
        return super.func_149663_c(name);
    }
    
    public String getUnlocalizedName(final ItemStack stack) {
        return this.func_149739_a();
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return EnumRarity.COMMON;
    }
}
