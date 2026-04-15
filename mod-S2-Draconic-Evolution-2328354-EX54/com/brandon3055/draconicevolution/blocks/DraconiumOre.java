// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import net.minecraft.util.IStringSerializable;
import net.minecraft.init.Blocks;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.item.Item;
import net.minecraft.util.math.MathHelper;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class DraconiumOre extends BlockBCore
{
    public static PropertyEnum<EnumType> ORE_TYPE;
    
    public DraconiumOre() {
        super(Material.field_151576_e);
        this.setHarvestLevel("pickaxe", 3);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)DraconiumOre.ORE_TYPE, (Comparable)EnumType.NORMAL));
        this.addName(0, "draconium_ore_normal");
        this.addName(1, "draconium_ore_nether");
        this.addName(2, "draconium_ore_end");
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final EnumType enumType : EnumType.values()) {
            list.add((Object)new ItemStack((Block)this, 1, enumType.getMeta()));
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)DraconiumOre.ORE_TYPE });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumType)state.func_177229_b((IProperty)DraconiumOre.ORE_TYPE)).getMeta();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)DraconiumOre.ORE_TYPE, (Comparable)EnumType.byMetadata(meta));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return super.func_176221_a(state, worldIn, pos);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        world.func_175656_a(pos, state.func_177226_a((IProperty)DraconiumOre.ORE_TYPE, (Comparable)EnumType.byMetadata(stack.func_77952_i())));
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, ((EnumType)world.func_180495_p(pos).func_177229_b((IProperty)DraconiumOre.ORE_TYPE)).getMeta());
    }
    
    public ItemStack func_185473_a(final World world, final BlockPos pos, final IBlockState state) {
        return new ItemStack((Block)this, 1, ((EnumType)world.func_180495_p(pos).func_177229_b((IProperty)DraconiumOre.ORE_TYPE)).getMeta());
    }
    
    public int getExpDrop(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int fortune) {
        final Random rand = (world instanceof World) ? ((World)world).field_73012_v : new Random();
        return MathHelper.func_76136_a(rand, 3, 7) * fortune;
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return DEFeatures.draconiumDust;
    }
    
    public int quantityDropped(final IBlockState state, final int fortune, final Random random) {
        return 2 + random.nextInt(2 + fortune * 2);
    }
    
    public static IBlockState getEnd() {
        if (ModFeatureParser.isEnabled((Object)DEFeatures.draconiumOre)) {
            return DEFeatures.draconiumOre.func_176223_P().func_177226_a((IProperty)DraconiumOre.ORE_TYPE, (Comparable)EnumType.END);
        }
        return Blocks.field_150377_bs.func_176223_P();
    }
    
    public static IBlockState getNether() {
        if (ModFeatureParser.isEnabled((Object)DEFeatures.draconiumOre)) {
            return DEFeatures.draconiumOre.func_176223_P().func_177226_a((IProperty)DraconiumOre.ORE_TYPE, (Comparable)EnumType.NETHER);
        }
        return Blocks.field_150424_aL.func_176223_P();
    }
    
    static {
        DraconiumOre.ORE_TYPE = (PropertyEnum<EnumType>)PropertyEnum.func_177709_a("type", (Class)EnumType.class);
    }
    
    public enum EnumType implements IStringSerializable
    {
        NORMAL(0, "normal"), 
        NETHER(1, "nether"), 
        END(2, "end");
        
        private static final EnumType[] META_LOOKUP;
        private final int meta;
        private final String name;
        
        private EnumType(final int meta, final String name) {
            this.meta = meta;
            this.name = name;
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public static EnumType byMetadata(int meta) {
            if (meta < 0 || meta >= EnumType.META_LOOKUP.length) {
                meta = 0;
            }
            return EnumType.META_LOOKUP[meta];
        }
        
        public String func_176610_l() {
            return this.name;
        }
        
        static {
            META_LOOKUP = new EnumType[values().length];
            for (final EnumType type : values()) {
                EnumType.META_LOOKUP[type.getMeta()] = type;
            }
        }
    }
}
