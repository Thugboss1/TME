// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.networking;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.Platform;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.material.Material;
import appeng.helpers.AEGlassMaterial;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.PropertyInteger;
import appeng.block.AEBaseTileBlock;

public class BlockEnergyCell extends AEBaseTileBlock
{
    public static final PropertyInteger ENERGY_STORAGE;
    
    @Override
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockEnergyCell.ENERGY_STORAGE);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockEnergyCell.ENERGY_STORAGE, (Comparable)Math.min(7, Math.max(0, meta)));
    }
    
    public BlockEnergyCell() {
        super(AEGlassMaterial.INSTANCE);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tabs, final NonNullList<ItemStack> itemStacks) {
        super.func_149666_a(tabs, (NonNullList)itemStacks);
        final ItemStack charged = new ItemStack((Block)this, 1);
        final NBTTagCompound tag = Platform.openNbtData(charged);
        tag.func_74780_a("internalCurrentPower", this.getMaxPower());
        tag.func_74780_a("internalMaxPower", this.getMaxPower());
        itemStacks.add((Object)charged);
    }
    
    public double getMaxPower() {
        return 200000.0;
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockEnergyCell.ENERGY_STORAGE };
    }
    
    static {
        ENERGY_STORAGE = PropertyInteger.func_177719_a("fullness", 0, 7);
    }
}
