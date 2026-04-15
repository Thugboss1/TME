// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStairs;
import net.minecraft.util.IStringSerializable;

public class BlockStairsEnum<T extends Enum<T> & IStringSerializable & BlockEnumBase.IEnumMeta> extends BlockStairs
{
    private T value;
    
    public <B extends Block & IBlockEnum<T>> BlockStairsEnum(final B block, final T value) {
        super(block.func_176223_P().func_177226_a((IProperty)((IBlockEnum<Enum>)block).getMappingProperty(), (Comparable)value));
        this.value = value;
        this.field_149783_u = true;
        this.func_149647_a((CreativeTabs)Ceramics.tab);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (this.value.shouldDisplay()) {
            list.add((Object)new ItemStack((Block)this));
        }
    }
}
