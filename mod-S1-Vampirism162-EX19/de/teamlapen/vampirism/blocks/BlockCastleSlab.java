// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.Block;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.BlockSlab;

public abstract class BlockCastleSlab extends BlockSlab
{
    public static final PropertyBool SEAMLESS;
    public static final PropertyEnum<EnumType> VARIANT;
    private static final String regName = "castle_slab";
    
    public BlockCastleSlab() {
        super(Material.field_151576_e);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
        IBlockState iblockstate = this.field_176227_L.func_177621_b();
        if (this.func_176552_j()) {
            iblockstate = iblockstate.func_177226_a((IProperty)BlockCastleSlab.SEAMLESS, (Comparable)Boolean.FALSE);
        }
        else {
            iblockstate = iblockstate.func_177226_a((IProperty)BlockCastleSlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM);
        }
        this.func_180632_j(iblockstate.func_177226_a((IProperty)BlockCastleSlab.VARIANT, (Comparable)EnumType.DARK_BRICK));
        this.func_149647_a(VampirismMod.creativeTab);
        this.setRegistryName("vampirism", "castle_slab" + (this.func_176552_j() ? "_double" : ""));
        this.func_149663_c("vampirism.castle_slab");
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((EnumType)state.func_177229_b((IProperty)BlockCastleSlab.VARIANT)).getMetadata();
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, final IBlockState state) {
        return new ItemStack((Block)ModBlocks.castle_slab, 1, ((EnumType)state.func_177229_b((IProperty)BlockCastleSlab.VARIANT)).getMetadata());
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a((Block)ModBlocks.castle_slab);
    }
    
    public int func_176201_c(final IBlockState state) {
        int i = 0;
        i |= ((EnumType)state.func_177229_b((IProperty)BlockCastleSlab.VARIANT)).getMetadata();
        if (this.func_176552_j()) {
            if (state.func_177229_b((IProperty)BlockCastleSlab.SEAMLESS)) {
                i |= 0x8;
            }
        }
        else if (state.func_177229_b((IProperty)BlockCastleSlab.field_176554_a) == BlockSlab.EnumBlockHalf.TOP) {
            i |= 0x8;
        }
        return i;
    }
    
    public IBlockState func_176203_a(final int meta) {
        IBlockState iblockstate = this.func_176223_P().func_177226_a((IProperty)BlockCastleSlab.VARIANT, (Comparable)EnumType.byMetadata(meta & 0x7));
        if (this.func_176552_j()) {
            iblockstate = iblockstate.func_177226_a((IProperty)BlockCastleSlab.SEAMLESS, (Comparable)((meta & 0x8) != 0x0));
        }
        else {
            iblockstate = iblockstate.func_177226_a((IProperty)BlockCastleSlab.field_176554_a, (Comparable)(((meta & 0x8) == 0x0) ? BlockSlab.EnumBlockHalf.BOTTOM : BlockSlab.EnumBlockHalf.TOP));
        }
        return iblockstate;
    }
    
    public void func_149666_a(final CreativeTabs itemIn, final NonNullList<ItemStack> items) {
        for (final EnumType blockstoneslab$enumtype : EnumType.values()) {
            items.add((Object)new ItemStack((Block)this, 1, blockstoneslab$enumtype.getMetadata()));
        }
    }
    
    public Comparable<?> func_185674_a(final ItemStack stack) {
        return EnumType.byMetadata(stack.func_77960_j() & 0x7);
    }
    
    public String func_150002_b(final int meta) {
        return super.func_149739_a() + "." + EnumType.byMetadata(meta).getUnlocalizedName();
    }
    
    public IProperty<?> func_176551_l() {
        return (IProperty<?>)BlockCastleSlab.VARIANT;
    }
    
    protected BlockStateContainer func_180661_e() {
        return this.func_176552_j() ? new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockCastleSlab.SEAMLESS, (IProperty)BlockCastleSlab.VARIANT }) : new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockCastleSlab.field_176554_a, (IProperty)BlockCastleSlab.VARIANT });
    }
    
    static {
        SEAMLESS = PropertyBool.func_177716_a("seamless");
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)EnumType.class);
    }
    
    public enum EnumType implements IStringSerializable
    {
        DARK_BRICK(0, "dark_brick"), 
        PURPLE_BRICK(1, "purple_brick"), 
        DARK_STONE(2, "dark_stone");
        
        private static final EnumType[] META_LOOKUP;
        private final int meta;
        private final String name;
        private final String unlocalizedName;
        
        public static EnumType byMetadata(int meta) {
            if (meta < 0 || meta >= EnumType.META_LOOKUP.length) {
                meta = 0;
            }
            return EnumType.META_LOOKUP[meta];
        }
        
        private EnumType(final int metaIn, final String nameIn) {
            this.meta = metaIn;
            this.name = nameIn;
            this.unlocalizedName = nameIn;
        }
        
        public int getMetadata() {
            return this.meta;
        }
        
        public String func_176610_l() {
            return this.name;
        }
        
        public String getUnlocalizedName() {
            return this.unlocalizedName;
        }
        
        static {
            META_LOOKUP = new EnumType[values().length];
            for (final EnumType blockstone$enumtype : values()) {
                EnumType.META_LOOKUP[blockstone$enumtype.getMetadata()] = blockstone$enumtype;
            }
        }
    }
    
    public static class Single extends BlockCastleSlab
    {
        public boolean func_176552_j() {
            return false;
        }
    }
    
    public static class Double extends BlockCastleSlab
    {
        public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
            return BlockFaceShape.SOLID;
        }
        
        public boolean func_176552_j() {
            return true;
        }
    }
}
