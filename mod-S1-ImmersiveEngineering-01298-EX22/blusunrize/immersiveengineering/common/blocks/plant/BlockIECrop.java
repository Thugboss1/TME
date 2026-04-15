// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.plant;

import net.minecraftforge.common.IPlantable;
import java.util.Random;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.NonNullList;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.block.IGrowable;
import net.minecraft.block.BlockBush;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;

public class BlockIECrop<E extends Enum<E> & BlockIEBase.IBlockEnum> extends BlockBush implements IGrowable, IEBlockInterfaces.IIEMetaBlock
{
    protected static IProperty[] tempProperties;
    protected static BlockRenderLayer currentRenderLayer;
    public final String name;
    public final PropertyEnum<E> property;
    public final E[] enumValues;
    static final AxisAlignedBB box0;
    static final AxisAlignedBB box1;
    static final AxisAlignedBB box2;
    
    public BlockIECrop(final String name, final PropertyEnum<E> mainProperty) {
        super(setTempProperties(Material.field_151585_k, mainProperty));
        this.name = name;
        this.property = mainProperty;
        this.enumValues = mainProperty.func_177699_b().getEnumConstants();
        this.func_180632_j(this.getInitDefaultState());
        this.func_149663_c("immersiveengineering." + name);
        this.func_149675_a(true);
        this.func_149647_a((CreativeTabs)null);
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_149649_H();
        IEContent.registeredIEBlocks.add((Block)this);
        IEContent.registeredIEItems.add((Item)new ItemBlock((Block)this));
    }
    
    public String getIEBlockName() {
        return this.name;
    }
    
    public Enum[] getMetaEnums() {
        return this.enumValues;
    }
    
    public IBlockState getInventoryState(final int meta) {
        final IBlockState state = this.field_176227_L.func_177621_b().func_177226_a((IProperty)this.property, (Comparable)this.enumValues[meta]);
        return state;
    }
    
    public IProperty getMetaProperty() {
        return (IProperty)this.property;
    }
    
    public boolean useCustomStateMapper() {
        return false;
    }
    
    public String getCustomStateMapping(final int meta, final boolean itemBlock) {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public StateMapperBase getCustomMapper() {
        return null;
    }
    
    public boolean appendPropertiesToState() {
        return true;
    }
    
    protected static Material setTempProperties(final Material material, final PropertyEnum<?> property) {
        (BlockIECrop.tempProperties = new IProperty[1])[0] = (IProperty)property;
        return material;
    }
    
    protected BlockStateContainer createNotTempBlockState() {
        final IProperty[] array = { (IProperty)this.property };
        return new BlockStateContainer((Block)this, array);
    }
    
    protected IBlockState getInitDefaultState() {
        final IBlockState state = this.field_176227_L.func_177621_b().func_177226_a((IProperty)this.property, (Comparable)this.enumValues[0]);
        return state;
    }
    
    public void onIEBlockPlacedBy(final World world, final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase placer, final ItemStack stack) {
    }
    
    protected BlockStateContainer func_180661_e() {
        return (this.property != null) ? this.createNotTempBlockState() : new BlockStateContainer((Block)this, BlockIECrop.tempProperties);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BlockIEBase.IBlockEnum)state.func_177229_b((IProperty)this.property)).getMeta();
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return state;
    }
    
    public IBlockState func_176203_a(final int meta) {
        final IBlockState state = this.func_176223_P().func_177226_a((IProperty)this.property, (Comparable)this.fromMeta(meta));
        return state;
    }
    
    protected E fromMeta(int meta) {
        if (meta < 0 || meta >= this.enumValues.length) {
            meta = 0;
        }
        return this.enumValues[meta];
    }
    
    public int getMinMeta(final int meta) {
        return (meta <= 4) ? 0 : 5;
    }
    
    public int getMaxMeta(final int meta) {
        return (meta <= 4) ? 4 : 5;
    }
    
    public boolean func_180671_f(final World world, final BlockPos pos, final IBlockState state) {
        boolean b = super.func_180671_f(world, pos, state);
        if (this.func_176201_c(state) == 5) {
            final IBlockState stateBelow = world.func_180495_p(pos.func_177982_a(0, -1, 0));
            b = (stateBelow.func_177230_c().equals(this) && this.func_176201_c(stateBelow) == this.getMaxMeta(0));
        }
        return b;
    }
    
    protected boolean func_185514_i(final IBlockState state) {
        return state.func_177230_c() == Blocks.field_150458_ak;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Crop;
    }
    
    public AxisAlignedBB func_180640_a(final IBlockState state, final World world, final BlockPos pos) {
        final int meta = this.func_176201_c(world.func_180495_p(pos));
        return (meta == 0) ? BlockIECrop.box0 : ((meta == 1) ? BlockIECrop.box1 : ((meta == 2) ? BlockIECrop.box2 : BlockIECrop.field_185505_j));
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final int meta = this.func_176201_c(state);
        if (meta >= 4) {
            for (int i = 0; i < 3 + fortune; ++i) {
                if (Utils.RAND.nextInt(8) <= meta) {
                    drops.add((Object)new ItemStack((Item)IEContent.itemMaterial, 1, 4));
                }
            }
            drops.add((Object)new ItemStack((Item)IEContent.itemSeeds, 1, 0));
        }
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos block) {
        super.onNeighborChange(world, pos, block);
        if (this.func_176201_c(world.func_180495_p(pos)) < this.getMaxMeta(0) && world instanceof World) {
            ((World)world).func_175685_c(pos.func_177982_a(0, 1, 0), (Block)this, true);
        }
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random random) {
        this.func_176475_e(world, pos, state);
        final int light = world.func_175699_k(pos);
        if (light >= 12) {
            int meta = this.func_176201_c(state);
            if (meta > 4) {
                return;
            }
            final float growth = this.getGrowthSpeed(world, pos, state, light);
            if (random.nextInt((int)(50.0f / growth) + 1) == 0) {
                if (this.getMaxMeta(meta) != meta) {
                    ++meta;
                    world.func_175656_a(pos, this.func_176203_a(meta));
                }
                if (meta > 3 && world.func_175623_d(pos.func_177982_a(0, 1, 0))) {
                    world.func_175656_a(pos.func_177982_a(0, 1, 0), this.func_176203_a(meta + 1));
                }
            }
        }
    }
    
    float getGrowthSpeed(final World world, final BlockPos pos, final IBlockState sate, final int light) {
        float growth = 0.125f * (light - 11);
        if (world.func_175710_j(pos)) {
            growth += 2.0f;
        }
        final IBlockState soil = world.func_180495_p(pos.func_177982_a(0, -1, 0));
        if (soil.func_177230_c().isFertile(world, pos.func_177982_a(0, -1, 0))) {
            growth *= 1.5f;
        }
        return 1.0f + growth;
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        final IBlockState soil = worldIn.func_180495_p(pos.func_177977_b());
        return super.func_176196_c(worldIn, pos) && soil.func_177230_c().canSustainPlant(soil, (IBlockAccess)worldIn, pos.func_177977_b(), EnumFacing.UP, (IPlantable)this);
    }
    
    public boolean func_176473_a(final World world, final BlockPos pos, final IBlockState state, final boolean isClient) {
        final int meta = this.func_176201_c(state);
        return meta < this.getMaxMeta(meta) || (meta == 4 && !world.func_180495_p(pos.func_177982_a(0, 1, 0)).func_177230_c().equals(this));
    }
    
    public boolean func_180670_a(final World world, final Random rand, final BlockPos pos, final IBlockState state) {
        final int meta = this.func_176201_c(state);
        return meta < this.getMaxMeta(meta) || (meta == 4 && !world.func_180495_p(pos.func_177982_a(0, 1, 0)).func_177230_c().equals(this));
    }
    
    public void func_176474_b(final World world, final Random rand, final BlockPos pos, final IBlockState state) {
        int meta = this.func_176201_c(state);
        if (meta < this.getMaxMeta(meta)) {
            final int span = this.getMaxMeta(meta) - meta;
            final int newMeta = meta + rand.nextInt(span) + 1;
            if (newMeta != meta) {
                world.func_175656_a(pos, this.func_176203_a(newMeta));
            }
            meta = newMeta;
        }
        if (meta == 4 && world.func_175623_d(pos.func_177982_a(0, 1, 0))) {
            world.func_175656_a(pos.func_177982_a(0, 1, 0), this.func_176203_a(meta + 1));
        }
    }
    
    static {
        box0 = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.375, 1.0);
        box1 = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.625, 1.0);
        box2 = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.875, 1.0);
    }
}
