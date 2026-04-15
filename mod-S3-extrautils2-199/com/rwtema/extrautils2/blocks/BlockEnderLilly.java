// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.block.properties.PropertyBool;
import com.google.common.collect.Sets;
import net.minecraft.block.state.BlockStateContainer;
import com.google.common.collect.Lists;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import com.rwtema.extrautils2.backend.model.Transforms;
import com.rwtema.extrautils2.backend.model.MutableModel;
import net.minecraft.init.Items;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import java.util.Iterator;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.model.Box;
import com.rwtema.extrautils2.backend.model.BoxModel;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nonnull;
import java.util.Random;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.IMetaProperty;
import net.minecraft.block.state.IBlockState;
import java.util.HashSet;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.block.IGrowable;
import net.minecraftforge.common.IPlantable;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockEnderLilly extends XUBlockStatic implements IPlantable, IGrowable
{
    public static final EnumPlantType ender;
    public static final PropertyInteger GROWTH_STATE;
    public static final HashSet<IBlockState> end_stone_states;
    public static final IMetaProperty<Boolean> READY_TO_GROW;
    static float[] size_w;
    static float[] size_h;
    public final IBlockState FULLY_GROWN_STATE;
    
    public BlockEnderLilly() {
        super(Material.field_151585_k);
        this.func_149675_a(true);
        this.func_149711_c(0.0f);
        this.FULLY_GROWN_STATE = this.func_176223_P().func_177226_a((IProperty)BlockEnderLilly.GROWTH_STATE, (Comparable)7);
    }
    
    public static boolean isReadyToGrow(final World worldIn, final BlockPos pos, final int metadata) {
        if (metadata >= 7) {
            return false;
        }
        final long period = isEndStoneBlock((IBlockAccess)worldIn, pos) ? 17000L : 57000L;
        final long midPeriod = worldIn.func_72820_D() % (2L * period);
        return metadata % 2 == 0 == midPeriod <= period;
    }
    
    public static boolean isEndStoneBlock(final IBlockAccess worldIn, final BlockPos pos) {
        return BlockEnderLilly.end_stone_states.contains(worldIn.func_180495_p(pos.func_177977_b()));
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        final int i = (int)state.func_177229_b((IProperty)BlockEnderLilly.GROWTH_STATE);
        if (!isReadyToGrow(worldIn, pos, i)) {
            return;
        }
        if (rand.nextInt(isEndStoneBlock((IBlockAccess)worldIn, pos) ? 2 : 40) != 0) {
            return;
        }
        worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockEnderLilly.GROWTH_STATE, (Comparable)(i + 1)), 2);
    }
    
    public void func_176474_b(@Nonnull final World worldIn, @Nonnull final Random rand, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        int i = (int)state.func_177229_b((IProperty)BlockEnderLilly.GROWTH_STATE);
        i += MathHelper.func_76136_a(worldIn.field_73012_v, 2, 5);
        if (i >= 7) {
            i = 7;
            if (worldIn.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150450_ax) {
                worldIn.func_175656_a(pos.func_177977_b(), Blocks.field_150439_ay.func_176223_P());
            }
        }
        worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockEnderLilly.GROWTH_STATE, (Comparable)i), 2);
    }
    
    @Nonnull
    protected XUBlockStateCreator createBlockState() {
        return XUBlockStateCreator.builder(this).addWorldProperties((IProperty)BlockEnderLilly.GROWTH_STATE).addMetaProperty(BlockEnderLilly.READY_TO_GROW).build();
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final int value = (int)state.func_177229_b((IProperty)BlockEnderLilly.GROWTH_STATE);
        final BoxModel boxes = BoxModel.crossBoxModel().setTexture("plants/ender_lilly_stage_" + value);
        for (final Box box : boxes) {
            box.noCollide = true;
            box.setLayer(BlockRenderLayer.CUTOUT);
        }
        boxes.overrideBounds = new Box(0.5f - BlockEnderLilly.size_w[value], 0.0f, 0.5f - BlockEnderLilly.size_w[value], 0.5f + BlockEnderLilly.size_w[value], BlockEnderLilly.size_h[value], 0.5f + BlockEnderLilly.size_w[value]);
        return boxes;
    }
    
    public boolean func_176473_a(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final boolean isClient) {
        return (int)state.func_177229_b((IProperty)BlockEnderLilly.GROWTH_STATE) < 7;
    }
    
    public boolean func_180670_a(@Nonnull final World worldIn, @Nonnull final Random rand, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        return false;
    }
    
    public void neighborChangedBase(final IBlockState state, final World worldIn, final BlockPos pos, final Block neighborBlock) {
        if (!this.validLocation(worldIn, pos)) {
            this.func_176226_b(worldIn, pos, state, 0);
            worldIn.func_175698_g(pos);
            return;
        }
        super.neighborChangedBase(state, worldIn, pos, neighborBlock);
    }
    
    public boolean canReplaceBase(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final EnumFacing side, final ItemStack stack) {
        return this.validLocation(worldIn, pos) && super.canReplaceBase(worldIn, pos, side, stack);
    }
    
    public boolean func_176198_a(final World worldIn, final BlockPos pos, final EnumFacing side) {
        return super.func_176198_a(worldIn, pos, side) && this.validLocation(worldIn, pos);
    }
    
    @Nonnull
    public List<ItemStack> getDrops(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final int fortune) {
        final List<ItemStack> drops = super.getDrops(world, pos, state, fortune);
        if (state == this.FULLY_GROWN_STATE) {
            this.addAdditionalDrops(world, pos, fortune, drops, (world instanceof World) ? ((World)world).field_73012_v : BlockEnderLilly.RANDOM);
        }
        return drops;
    }
    
    protected List<ItemStack> addAdditionalDrops(final IBlockAccess world, final BlockPos pos, final int fortune, final List<ItemStack> drops, final Random random) {
        drops.add(new ItemStack(Items.field_151079_bi, 1));
        if (isEndStoneBlock(world, pos) && random.nextInt(20) <= 1 + fortune) {
            drops.add(new ItemStack((Block)this, 1));
        }
        return drops;
    }
    
    public boolean validLocation(final World world, final BlockPos pos) {
        final Block block = world.func_180495_p(pos.func_177977_b()).func_177230_c();
        return isEndStoneBlock((IBlockAccess)world, pos) || block == Blocks.field_150346_d || block == Blocks.field_150349_c;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return BlockEnderLilly.ender;
    }
    
    public IBlockState getPlant(final IBlockAccess world, final BlockPos pos) {
        if (world == null || pos == null) {
            return this.func_176223_P();
        }
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() != this) {
            return this.func_176223_P();
        }
        return state;
    }
    
    @SideOnly(Side.CLIENT)
    public MutableModel createInventoryMutableModel() {
        return new PassthruModelItem.ModelLayer(Transforms.itemTransforms);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        super.registerTextures();
        Textures.register("plants/ender_lilly_seed");
    }
    
    @SideOnly(Side.CLIENT)
    public void addInventoryQuads(final MutableModel result, final ItemStack stack) {
        final PassthruModelItem.ModelLayer layer = (PassthruModelItem.ModelLayer)result;
        layer.clear();
        layer.addSprite((TextureAtlasSprite)Textures.sprites.get((Object)"plants/ender_lilly_seed"));
    }
    
    public void func_180655_c(final IBlockState state, final World worldIn, final BlockPos pos, final Random rand) {
        if ((int)state.func_177229_b((IProperty)BlockEnderLilly.GROWTH_STATE) != 7 || rand.nextInt(5) != 0) {
            return;
        }
        final int ddx = rand.nextInt(2) * 2 - 1;
        final int ddz = rand.nextInt(2) * 2 - 1;
        final double dx = rand.nextFloat() * 1.0f * ddx;
        final double dy = (rand.nextFloat() - 0.5) * 0.125;
        final double dz = rand.nextFloat() * 1.0f * ddz;
        final double x = pos.func_177958_n() + 0.5 + 0.25 * ddx;
        final double y = pos.func_177956_o() + rand.nextFloat();
        final double z = pos.func_177952_p() + 0.5 + 0.25 * ddz;
        worldIn.func_175688_a(EnumParticleTypes.PORTAL, x, y, z, dx, dy, dz, new int[0]);
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        if ((int)state.func_177229_b((IProperty)BlockEnderLilly.GROWTH_STATE) >= 3) {
            if (entityIn instanceof EntityItem) {
                final ItemStack item = ((EntityItem)entityIn).func_92059_d();
                if (StackHelper.isNonNull(item) && (item.func_77973_b() == Items.field_151079_bi || item.func_77973_b() == Item.func_150898_a((Block)this))) {
                    return;
                }
                if (worldIn.field_72995_K) {
                    worldIn.func_175688_a(EnumParticleTypes.CRIT, entityIn.field_70165_t, entityIn.field_70163_u, entityIn.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
                }
            }
            if (entityIn instanceof EntityEnderman) {
                return;
            }
            entityIn.func_70097_a(DamageSource.field_76367_g, 0.1f);
        }
    }
    
    public boolean onBlockActivatedBase(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (state != this.FULLY_GROWN_STATE) {
            return false;
        }
        if (worldIn.field_72995_K) {
            return true;
        }
        worldIn.func_175656_a(pos, this.func_176223_P());
        final List<ItemStack> drops = this.addAdditionalDrops((IBlockAccess)worldIn, pos, EnchantmentHelper.func_185284_a(Enchantments.field_185308_t, (EntityLivingBase)playerIn), Lists.newArrayList(), worldIn.field_73012_v);
        for (final ItemStack drop : drops) {
            func_180635_a(worldIn, pos, drop);
        }
        return true;
    }
    
    static {
        ender = EnumPlantType.getPlantType("ender");
        GROWTH_STATE = PropertyInteger.func_177719_a("growth", 0, 7);
        end_stone_states = Sets.newHashSet((Iterable)Blocks.field_150377_bs.func_176194_O().func_177619_a());
        READY_TO_GROW = new IMetaProperty.Wrap<Boolean>((IProperty)PropertyBool.func_177716_a("ready_to_grow"), Boolean.valueOf(false)) {
            @Override
            public Boolean calculateValue(final IBlockAccess worldIn, final BlockPos pos, final IBlockState originalState) {
                final int i = (int)originalState.func_177229_b((IProperty)BlockEnderLilly.GROWTH_STATE);
                World world;
                if (worldIn instanceof World) {
                    world = (World)worldIn;
                }
                else {
                    if (!ExtraUtils2.proxy.isClientSide()) {
                        return false;
                    }
                    world = ExtraUtils2.proxy.getClientWorld();
                }
                return BlockEnderLilly.isReadyToGrow(world, pos, i);
            }
        };
        BlockEnderLilly.size_w = new float[] { 0.125f, 0.1875f, 0.25f, 0.375f, 0.5f, 0.5f, 0.5f, 0.5f };
        BlockEnderLilly.size_h = new float[] { 0.25f, 0.4375f, 0.4375f, 0.5f, 0.6875f, 0.75f, 0.75f, 0.875f };
    }
}
