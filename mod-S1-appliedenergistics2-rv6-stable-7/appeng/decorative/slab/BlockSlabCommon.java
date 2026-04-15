// 
// Decompiled by Procyon v0.6.0
// 

package appeng.decorative.slab;

import net.minecraft.util.IStringSerializable;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.BlockSlab;

public abstract class BlockSlabCommon extends BlockSlab
{
    static final PropertyEnum<Variant> VARIANT;
    
    private BlockSlabCommon(final Block block) {
        super(block.func_149688_o(block.func_176223_P()));
        this.func_149711_c(block.func_176195_g(block.func_176223_P(), (World)null, (BlockPos)null));
        this.func_149752_b(block.func_149638_a((Entity)null) * 5.0f / 3.0f);
        IBlockState iblockstate = this.field_176227_L.func_177621_b();
        if (!this.func_176552_j()) {
            iblockstate = iblockstate.func_177226_a((IProperty)BlockSlabCommon.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM);
        }
        this.func_180632_j(iblockstate.func_177226_a((IProperty)BlockSlabCommon.VARIANT, (Comparable)Variant.DEFAULT));
        this.func_149647_a(CreativeTabs.field_78030_b);
        this.field_149783_u = true;
    }
    
    public IBlockState func_176203_a(final int meta) {
        IBlockState iblockstate = this.func_176223_P().func_177226_a((IProperty)BlockSlabCommon.VARIANT, (Comparable)Variant.DEFAULT);
        if (!this.func_176552_j()) {
            iblockstate = iblockstate.func_177226_a((IProperty)BlockSlabCommon.field_176554_a, (Comparable)(((meta & 0x8) == 0x0) ? BlockSlab.EnumBlockHalf.BOTTOM : BlockSlab.EnumBlockHalf.TOP));
        }
        return iblockstate;
    }
    
    public int func_176201_c(final IBlockState state) {
        int i = 0;
        if (!this.func_176552_j() && state.func_177229_b((IProperty)BlockSlabCommon.field_176554_a) == BlockSlab.EnumBlockHalf.TOP) {
            i |= 0x8;
        }
        return i;
    }
    
    protected BlockStateContainer func_180661_e() {
        return this.func_176552_j() ? new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockSlabCommon.VARIANT }) : new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockSlabCommon.field_176554_a, (IProperty)BlockSlabCommon.VARIANT });
    }
    
    @Nullable
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a((Block)this);
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
        return new ItemStack((Block)this, 1, 0);
    }
    
    public String func_150002_b(final int meta) {
        return this.func_149739_a();
    }
    
    public IProperty<?> func_176551_l() {
        return (IProperty<?>)BlockSlabCommon.VARIANT;
    }
    
    public Comparable<?> func_185674_a(final ItemStack stack) {
        return Variant.DEFAULT;
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)Variant.class);
    }
    
    public static class Double extends BlockSlabCommon
    {
        private final Block halfSlabBlock;
        
        public Double(final Block halfSlabBlock, final Block block) {
            super(block, null);
            this.halfSlabBlock = halfSlabBlock;
        }
        
        public boolean func_176552_j() {
            return true;
        }
        
        @Nullable
        @Override
        public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
            return Item.func_150898_a(this.halfSlabBlock);
        }
        
        @Override
        public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
            return new ItemStack(this.halfSlabBlock, 1, 0);
        }
    }
    
    public static class Half extends BlockSlabCommon
    {
        public Half(final Block block) {
            super(block, null);
        }
        
        public boolean func_176552_j() {
            return false;
        }
    }
    
    public enum Variant implements IStringSerializable
    {
        DEFAULT;
        
        public String func_176610_l() {
            return "default";
        }
    }
}
