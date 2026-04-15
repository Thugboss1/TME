// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import net.minecraft.block.Block;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.state.IBlockState;
import knightminer.ceramics.tileentity.TileBarrel;
import knightminer.ceramics.library.Config;
import knightminer.ceramics.tileentity.TileBarrelExtension;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class BlockBarrelPorcelain extends BlockBarrelStained
{
    public BlockBarrelPorcelain(final boolean extension) {
        super(extension);
    }
    
    @Override
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        if (this.isExtension(this.func_176203_a(meta))) {
            return new TileBarrelExtension();
        }
        return new TileBarrel(1000 * Config.barrelPorcelainCapacity);
    }
    
    @Override
    public boolean isValidExtension(final IBlockState state) {
        return state.func_177230_c() == Ceramics.porcelainBarrelExtension;
    }
    
    @Override
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (Config.porcelainEnabled && Config.barrelEnabled) {
            for (final EnumDyeColor enumdyecolor : EnumDyeColor.values()) {
                list.add((Object)new ItemStack((Block)this, 1, enumdyecolor.func_176765_a()));
            }
        }
    }
}
