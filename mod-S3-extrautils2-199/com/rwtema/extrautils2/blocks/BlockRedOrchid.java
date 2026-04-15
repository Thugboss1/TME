// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.block.state.BlockStateContainer;
import com.rwtema.extrautils2.utils.Lang;
import com.google.common.collect.Lists;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import com.rwtema.extrautils2.backend.model.Transforms;
import com.rwtema.extrautils2.backend.model.MutableModel;
import com.rwtema.extrautils2.utils.helpers.ItemStackHelper;
import net.minecraft.init.Items;
import java.util.List;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import java.util.Iterator;
import net.minecraft.util.BlockRenderLayer;
import com.rwtema.extrautils2.backend.model.Box;
import com.rwtema.extrautils2.backend.model.BoxModel;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nonnull;
import net.minecraft.init.Blocks;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import java.util.HashSet;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.IGrowable;
import net.minecraftforge.common.IPlantable;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockRedOrchid extends XUBlockStatic implements IPlantable, IGrowable
{
    public static final PropertyInteger GROWTH_STATE;
    static float[] size_w;
    static float[] size_h;
    public final IBlockState FULLY_GROWN_STATE;
    EnumPlantType redstone;
    HashSet<IBlockState> validStates;
    
    public BlockRedOrchid() {
        super(Material.field_151585_k);
        this.redstone = EnumPlantType.getPlantType("Redstone");
        this.validStates = null;
        this.func_149675_a(true);
        this.func_149711_c(0.0f);
        this.FULLY_GROWN_STATE = this.func_176223_P().func_177226_a((IProperty)BlockRedOrchid.GROWTH_STATE, (Comparable)6);
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        final int i = (int)state.func_177229_b((IProperty)BlockRedOrchid.GROWTH_STATE);
        if (i >= 6 || rand.nextInt(3) != 0) {
            return;
        }
        worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockRedOrchid.GROWTH_STATE, (Comparable)(i + 1)), 2);
        if (i + 1 == 6 && worldIn.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150450_ax) {
            worldIn.func_175656_a(pos.func_177977_b(), Blocks.field_150439_ay.func_176223_P());
        }
    }
    
    public void func_176474_b(@Nonnull final World worldIn, @Nonnull final Random rand, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        int i = (int)state.func_177229_b((IProperty)BlockRedOrchid.GROWTH_STATE);
        i += MathHelper.func_76136_a(worldIn.field_73012_v, 2, 5);
        if (i >= 6) {
            i = 6;
            if (worldIn.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150450_ax) {
                worldIn.func_175656_a(pos.func_177977_b(), Blocks.field_150439_ay.func_176223_P());
            }
        }
        worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockRedOrchid.GROWTH_STATE, (Comparable)i), 2);
    }
    
    @Nonnull
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator(this, (IProperty<?>[])new IProperty[] { (IProperty)BlockRedOrchid.GROWTH_STATE });
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final int value = (int)state.func_177229_b((IProperty)BlockRedOrchid.GROWTH_STATE);
        final BoxModel boxes = BoxModel.crossBoxModel().setTexture("plants/redorchid_" + value);
        boxes.addBoxI(0, 0, 0, 16, 0, 16, "plants/redorchid_base_" + value).setInvisible(61);
        for (final Box box : boxes) {
            box.noCollide = true;
            box.setLayer(BlockRenderLayer.CUTOUT);
        }
        boxes.overrideBounds = new Box(0.5f - BlockRedOrchid.size_w[value], 0.0f, 0.5f - BlockRedOrchid.size_w[value], 0.5f + BlockRedOrchid.size_w[value], BlockRedOrchid.size_h[value], 0.5f + BlockRedOrchid.size_w[value]);
        return boxes;
    }
    
    public boolean func_176473_a(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final boolean isClient) {
        return (int)state.func_177229_b((IProperty)BlockRedOrchid.GROWTH_STATE) < 6;
    }
    
    public boolean func_180670_a(@Nonnull final World worldIn, @Nonnull final Random rand, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        return true;
    }
    
    public void neighborChangedBase(final IBlockState state, final World worldIn, final BlockPos pos, final Block neighborBlock) {
        if (!this.validLocation(worldIn, pos)) {
            this.func_176226_b(worldIn, pos, state, 0);
            worldIn.func_175698_g(pos);
            return;
        }
        super.neighborChangedBase(state, worldIn, pos, neighborBlock);
        if (state == this.FULLY_GROWN_STATE && worldIn.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150450_ax) {
            worldIn.func_175656_a(pos.func_177977_b(), Blocks.field_150439_ay.func_176223_P());
        }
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
            this.addAdditionalDrops(fortune, drops, (world instanceof World) ? ((World)world).field_73012_v : BlockRedOrchid.RANDOM);
        }
        return drops;
    }
    
    protected List<ItemStack> addAdditionalDrops(final int fortune, final List<ItemStack> drops, final Random random) {
        for (int n = 1 + random.nextInt(1 + fortune), i = 0; i < n; ++i) {
            drops.add(new ItemStack(Items.field_151137_ax, 1));
        }
        final int k = random.nextInt(3 + fortune) - random.nextInt(10);
        if (k > 0) {
            for (int j = 0; j < k; ++j) {
                drops.add(new ItemStack((Block)this, 1));
            }
        }
        return drops;
    }
    
    public boolean validLocation(final World world, final BlockPos pos) {
        if (this.validStates == null) {
            (this.validStates = new HashSet<IBlockState>()).add(Blocks.field_150450_ax.func_176223_P());
            this.validStates.add(Blocks.field_150439_ay.func_176223_P());
            ItemStackHelper.addBlockStates("oreRedstone", this.validStates);
        }
        return this.validStates.contains(world.func_180495_p(pos.func_177977_b()));
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return this.redstone;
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
        Textures.register("plants/redorchid_seeds");
    }
    
    @SideOnly(Side.CLIENT)
    public void addInventoryQuads(final MutableModel result, final ItemStack stack) {
        final PassthruModelItem.ModelLayer layer = (PassthruModelItem.ModelLayer)result;
        layer.clear();
        layer.addSprite((TextureAtlasSprite)Textures.sprites.get((Object)"plants/redorchid_seeds"));
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World worldIn, final BlockPos pos, final Random rand) {
        if ((int)state.func_177229_b((IProperty)BlockRedOrchid.GROWTH_STATE) != 6) {
            return;
        }
        final AxisAlignedBB bb = this.func_180640_a(state, worldIn, pos);
        for (int i = 0; i < 2; ++i) {
            final double x = MathHelper.func_82716_a(rand, bb.field_72340_a, bb.field_72336_d);
            final double y = MathHelper.func_82716_a(rand, bb.field_72338_b, bb.field_72337_e);
            final double z = MathHelper.func_82716_a(rand, bb.field_72339_c, bb.field_72334_f);
            worldIn.func_175688_a(EnumParticleTypes.REDSTONE, x, y, z, 0.0, 0.0, 0.0, new int[0]);
        }
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return (blockState == this.FULLY_GROWN_STATE) ? 15 : 0;
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return state == this.FULLY_GROWN_STATE;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return state == this.FULLY_GROWN_STATE;
    }
    
    public boolean onBlockActivatedBase(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (state != this.FULLY_GROWN_STATE) {
            return false;
        }
        worldIn.func_175656_a(pos, this.func_176223_P());
        if (worldIn.field_72995_K) {
            return true;
        }
        final List<ItemStack> drops = this.addAdditionalDrops(EnchantmentHelper.func_185284_a(Enchantments.field_185308_t, (EntityLivingBase)playerIn), Lists.newArrayList(), worldIn.field_73012_v);
        for (final ItemStack drop : drops) {
            func_180635_a(worldIn, pos, drop);
        }
        return true;
    }
    
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        tooltip.add(Lang.translatePrefix("Plant on redstone ore."));
    }
    
    static {
        GROWTH_STATE = PropertyInteger.func_177719_a("growth", 0, 6);
        BlockRedOrchid.size_w = new float[] { 0.0625f, 0.0625f, 0.125f, 0.1875f, 0.1875f, 0.25f, 0.3125f };
        BlockRedOrchid.size_h = new float[] { 0.3125f, 0.5f, 0.5625f, 0.6875f, 0.75f, 0.8125f, 1.0f };
    }
}
