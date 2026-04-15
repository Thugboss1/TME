// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import com.rwtema.extrautils2.backend.model.PassthruModelItemBlock;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.EnumRarity;
import net.minecraft.client.gui.FontRenderer;
import com.rwtema.extrautils2.backend.model.PassthruModelBlock;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.rwtema.extrautils2.achievements.AchievementHelper;
import net.minecraft.util.EnumHand;
import net.minecraft.util.Rotation;
import com.rwtema.extrautils2.backend.model.Transforms;
import com.rwtema.extrautils2.backend.model.MutableModel;
import net.minecraft.nbt.NBTTagCompound;
import com.google.common.collect.Lists;
import java.util.Optional;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Random;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import java.util.Iterator;
import com.rwtema.extrautils2.backend.model.Box;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.state.BlockStateContainer;
import com.rwtema.extrautils2.backend.model.XUBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.utils.blockaccess.BlockAccessSingle;
import com.rwtema.extrautils2.backend.model.BoxModel;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.tile.XUTile;
import java.util.List;
import com.rwtema.extrautils2.compatibility.BlockCompat;

public abstract class XUBlock extends BlockCompat implements IRegisterItemColors
{
    public static final List<XUBlock> blocks;
    public XUBlockStateCreator xuBlockState;
    public XUItemBlock itemBlock;
    protected ThreadLocal<XUTile> droppingTileEntity;
    private boolean hasTile;
    private boolean finishedCreating;
    
    public XUBlock() {
        this(Material.field_151576_e);
    }
    
    public XUBlock(final Material materialIn) {
        this(materialIn, materialIn.func_151565_r());
    }
    
    public XUBlock(final Material materialIn, final MapColor color) {
        super(materialIn, color);
        this.droppingTileEntity = new ThreadLocal<XUTile>();
        this.finishedCreating = true;
        this.func_149647_a(ExtraUtils2.creativeTabExtraUtils);
        this.func_149711_c(1.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setBlockState((XUBlockStateCreator)this.field_176227_L);
        ExtraUtils2.proxy.registerBlock(this);
        XUBlock.blocks.add(this);
    }
    
    public static <T extends Comparable<T>> T getPropertySafe(final World world, final BlockPos pos, final IProperty<T> property, final T _default) {
        final IBlockState blockState = world.func_180495_p(pos);
        if (blockState.func_177228_b().containsKey((Object)property)) {
            return (T)blockState.func_177229_b((IProperty)property);
        }
        return _default;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return super.isSideSolid(base_state, world, pos, side);
    }
    
    @Override
    public boolean causesDownwardCurrent(final IBlockAccess worldIn, @Nonnull final BlockPos pos, final EnumFacing side) {
        return this.getWorldModel(worldIn, pos, null).isFullCube();
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return this.finishedCreating && this.getGenericWorldModel(state).isFullCube();
    }
    
    @Nonnull
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator(this);
    }
    
    public void setBlockName(final String s) {
        this.func_149663_c(s);
    }
    
    @Nonnull
    public abstract BoxModel getWorldModel(final IBlockAccess p0, final BlockPos p1, @Nullable final IBlockState p2);
    
    public BoxModel getGenericWorldModel(final IBlockState state) {
        final BlockAccessSingle blockAccessSingle = (BlockAccessSingle)BlockAccessSingle.cache.getUnchecked((Object)state);
        return this.getWorldModel((IBlockAccess)blockAccessSingle, BlockAccessSingle.CENTER, state);
    }
    
    @SideOnly(Side.CLIENT)
    public BoxModel getRenderModel(final IBlockAccess world, final BlockPos pos, @Nullable final IBlockState state) {
        return this.getWorldModel(world, pos, state);
    }
    
    public boolean canRenderInLayer(final IBlockState state, @Nonnull final BlockRenderLayer layer) {
        return super.canRenderInLayer(state, layer);
    }
    
    public boolean func_149637_q(final IBlockState state) {
        return this.getGenericWorldModel(state).isFullCube();
    }
    
    public boolean func_149721_r(final IBlockState state) {
        return this.getGenericWorldModel(state).isFullCube();
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return this.getGenericWorldModel(state).isFullCube();
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return this.getGenericWorldModel(state).isFullCube();
    }
    
    @Override
    public void getSubBlocksBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> list) {
        if (this.xuBlockState.mainBlock == this) {
            for (int i = 0; i < this.xuBlockState.dropmeta2state.length; ++i) {
                list.add(new ItemStack(itemIn, 1, i));
            }
        }
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return false;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te instanceof XUTile) {
            return ((XUTile)te).getComparatorLevel();
        }
        return 0;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public abstract BoxModel getInventoryModel(@Nullable final ItemStack p0);
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public IBlockState getExtendedState(@Nonnull final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final BoxModel worldModel = this.getRenderModel(world, pos, state);
        ((XUBlockState)state).load(worldModel);
        return state;
    }
    
    @Nonnull
    public BlockStateContainer func_176194_O() {
        return this.xuBlockState;
    }
    
    public void setBlockState(final XUBlockStateCreator creator) {
        this.xuBlockState = creator;
        boolean hasTile = false;
        for (final IBlockState iBlockState : this.xuBlockState.func_177619_a()) {
            if (this.hasTileEntity(iBlockState)) {
                hasTile = true;
                break;
            }
        }
        this.hasTile = hasTile;
        if (this.itemBlock != null) {
            this.itemBlock.func_77627_a(this.xuBlockState.dropmeta2state.length > 1);
        }
        this.func_180632_j((IBlockState)creator.defaultState);
    }
    
    @Override
    public void addCollisionBoxToListBase(final IBlockState state, @Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final AxisAlignedBB entityBox, @Nonnull final List<AxisAlignedBB> collidingBoxes, final Entity entityIn) {
        final BoxModel models = this.getWorldModel((IBlockAccess)worldIn, pos, state);
        if (models.isEmpty()) {
            return;
        }
        for (final Box b : models) {
            if (b.noCollide) {
                continue;
            }
            final AxisAlignedBB aabb = new AxisAlignedBB((double)(pos.func_177958_n() + b.minX), (double)(pos.func_177956_o() + b.minY), (double)(pos.func_177952_p() + b.minZ), (double)(pos.func_177958_n() + b.maxX), (double)(pos.func_177956_o() + b.maxY), (double)(pos.func_177952_p() + b.maxZ));
            if (!entityBox.func_72326_a(aabb)) {
                continue;
            }
            collidingBoxes.add(aabb);
        }
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final AxisAlignedBB aabb = this.getWorldModel(source, pos, state).getAABB(false);
        return (aabb != null) ? aabb : XUBlock.field_185505_j;
    }
    
    public RayTraceResult func_180636_a(final IBlockState blockState, @Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final Vec3d start, @Nonnull final Vec3d end) {
        final BoxModel worldModel = this.getWorldModel((IBlockAccess)worldIn, pos, blockState);
        if (worldModel.overrideBounds != null) {
            return super.func_180636_a(blockState, worldIn, pos, start, end);
        }
        RayTraceResult result = null;
        for (final Box box : worldModel) {
            final RayTraceResult r = this.func_185503_a(pos, start, end, box.toAABB());
            if (r != null && (result == null || start.func_72438_d(r.field_72307_f) < start.func_72438_d(result.field_72307_f))) {
                result = r;
                result.subHit = box.tint;
            }
        }
        return result;
    }
    
    @Nonnull
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.xuOnBlockPlacedBase(worldIn, pos, facing, hitX, hitY, hitZ, meta, placer);
    }
    
    @Nonnull
    public IBlockState xuOnBlockPlacedBase(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return (IBlockState)this.xuBlockState.getStateFromDropMeta(meta);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.xuBlockState.getDropMetaFromState(state);
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.xuBlockState.getStateFromMeta(meta);
    }
    
    public int func_176201_c(final IBlockState state) {
        return this.xuBlockState.getMetaFromState(state);
    }
    
    protected ItemStack func_180643_i(@Nonnull final IBlockState state) {
        final Item item = Item.func_150898_a((Block)this.xuBlockState.mainBlock);
        if (item == StackHelper.nullItem()) {
            return StackHelper.empty();
        }
        if (item.func_77614_k()) {
            return new ItemStack(item, 1, this.xuBlockState.getDropMetaFromState(state));
        }
        return new ItemStack(item);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a((Block)this.xuBlockState.mainBlock);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerTextures() {
    }
    
    public void postTextureRegister() {
    }
    
    public XUTile getTile(final IBlockAccess world, final BlockPos pos) {
        if (this.hasTile) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof XUTile) {
                return (XUTile)tile;
            }
            if (tile != null && world.func_180495_p(pos).func_177230_c() == this) {
                tile.func_145843_s();
            }
        }
        return null;
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final XUTile checkTile;
        if (this.hasTile && (checkTile = this.getTile((IBlockAccess)worldIn, pos)) != null) {
            checkTile.onBlockPlacedBy(worldIn, pos, state, placer, stack, this);
        }
    }
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        if (this.hasTile) {
            final TileEntity te = world.func_175625_s(pos);
            if (te != null) {
                final Optional<ItemStack> stack = ((XUTile)te).getPickBlock(player, target);
                if (stack != null) {
                    return stack.orElse(StackHelper.empty());
                }
            }
        }
        return super.getPickBlock(state, target, world, pos, player);
    }
    
    public void func_180657_a(@Nonnull final World worldIn, final EntityPlayer player, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final TileEntity te, final ItemStack stack) {
        if (this.hasTile && te instanceof XUTile) {
            final XUTile xuTile = (XUTile)te;
            if (xuTile.harvestBlock(worldIn, player, pos, this, state)) {
                return;
            }
            this.droppingTileEntity.set(xuTile);
            super.func_180657_a(worldIn, player, pos, state, te, stack);
            this.droppingTileEntity.set(null);
        }
        else {
            super.func_180657_a(worldIn, player, pos, state, te, stack);
        }
    }
    
    @Nonnull
    @Override
    public List<ItemStack> getDrops(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final int fortune) {
        if (this.hasTile && this.hasTileEntity(state)) {
            XUTile xuTile = this.droppingTileEntity.get();
            if (xuTile == null) {
                final TileEntity te = world.func_175625_s(pos);
                if (te instanceof XUTile) {
                    xuTile = (XUTile)te;
                }
            }
            if (xuTile != null) {
                final NBTTagCompound saveInfo = xuTile.getSaveInfo();
                if (saveInfo != null) {
                    final Item item = Item.func_150898_a((Block)this.xuBlockState.mainBlock);
                    if (item != null) {
                        final ItemStack stack = new ItemStack(item, 1, this.func_180651_a(state));
                        stack.func_77982_d(saveInfo);
                        return Lists.newArrayList((Object[])new ItemStack[] { stack });
                    }
                }
            }
        }
        return super.getDrops(world, pos, state, fortune);
    }
    
    @Override
    public void neighborChangedBase(final IBlockState state, final World worldIn, final BlockPos pos, final Block neighborBlock) {
        final XUTile checkTile;
        if (this.hasTile && this.hasTileEntity(state) && (checkTile = this.getTile((IBlockAccess)worldIn, pos)) != null) {
            checkTile.onNeighborBlockChange(worldIn, pos, state, neighborBlock);
        }
    }
    
    public void func_180663_b(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final XUTile checkTile;
        if (this.hasTile && (checkTile = this.getTile((IBlockAccess)worldIn, pos)) != null) {
            checkTile.breakBlock(worldIn, pos, state);
        }
    }
    
    public void clearCaches() {
    }
    
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
    }
    
    @SideOnly(Side.CLIENT)
    public void addInventoryQuads(final MutableModel result, final ItemStack stack) {
        final BoxModel inventoryModel = this.getInventoryModel(stack);
        inventoryModel.loadIntoMutable(result, null);
    }
    
    @SideOnly(Side.CLIENT)
    public MutableModel createInventoryMutableModel() {
        return new MutableModel(Transforms.blockTransforms);
    }
    
    @Nonnull
    public AxisAlignedBB func_180640_a(final IBlockState state, @Nonnull final World world, @Nonnull final BlockPos pos) {
        return this.getWorldModel((IBlockAccess)world, pos, state).getAABB(pos, false);
    }
    
    public <T extends Comparable<T>> T getMyPropertySafe(final World world, final BlockPos pos, final IProperty<T> property) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == this) {
            return (T)state.func_177229_b((IProperty)property);
        }
        return (T)this.func_176223_P().func_177229_b((IProperty)property);
    }
    
    @Nonnull
    public IBlockState func_176221_a(@Nonnull final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        IBlockState newState = state;
        for (final IMetaProperty hiddenProperty : this.xuBlockState.hiddenProperties) {
            newState = newState.func_177226_a((IProperty)hiddenProperty, (Comparable)hiddenProperty.calculateValue(worldIn, pos, state));
        }
        return newState;
    }
    
    @Nonnull
    public IBlockState func_185499_a(@Nonnull final IBlockState state, final Rotation rot) {
        for (final IProperty prop : state.func_177228_b().keySet()) {
            if (prop.func_177701_a().equals("facing") || prop.func_177701_a().equals("rotation")) {
                final IProperty<EnumFacing> propFacing = (IProperty<EnumFacing>)prop;
                final EnumFacing value = (EnumFacing)state.func_177229_b((IProperty)propFacing);
                final EnumFacing facing = rot.func_185831_a(value);
                return state.func_177226_a((IProperty)propFacing, (Comparable)facing);
            }
        }
        return state;
    }
    
    @Override
    public boolean onBlockActivatedBase(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final XUTile checkTile;
        return this.hasTile && this.hasTileEntity(state) && (checkTile = this.getTile((IBlockAccess)worldIn, pos)) != null && checkTile.onBlockActivated(worldIn, pos, state, playerIn, hand, heldItem, side, hitX, hitY, hitZ);
    }
    
    public boolean func_176205_b(final IBlockAccess worldIn, final BlockPos pos) {
        return super.func_176205_b(worldIn, pos) || this.getWorldModel(worldIn, pos, null).getPassable();
    }
    
    public void onCreated(final ItemStack stack, final World worldIn, final EntityPlayer playerIn) {
        AchievementHelper.checkForPotentialAwards(playerIn, stack);
    }
    
    public boolean getHasSubtypes() {
        return this.xuBlockState.dropmeta2state.length > 1;
    }
    
    @SideOnly(Side.CLIENT)
    public PassthruModelBlock createPassthruModel(final IBlockState state, final ModelResourceLocation location) {
        return new PassthruModelBlock(this, state, location);
    }
    
    @SideOnly(Side.CLIENT)
    public FontRenderer getFontRenderer(final ItemStack stack) {
        return null;
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return null;
    }
    
    public EnumActionResult hasEffect(final ItemStack stack) {
        return EnumActionResult.PASS;
    }
    
    public XUBlockState getStateFromItemStack(@Nullable final ItemStack item) {
        if (StackHelper.isNull(item)) {
            return this.xuBlockState.defaultState;
        }
        return this.xuBlockState.getStateFromDropMeta(item.func_77952_i());
    }
    
    public boolean canReplaceBase(final World p_176193_1_, final BlockPos p_176193_2_, final EnumFacing p_176193_3_, final ItemStack p_176193_4_) {
        return this.func_176198_a(p_176193_1_, p_176193_2_, p_176193_3_);
    }
    
    public String getSuffix(final ItemStack stack) {
        return this.xuBlockState.getStateFromItemStack(stack).dropName;
    }
    
    public boolean allowOverride() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public IBakedModel createItemBlockPassThruModel(final XUItemBlock item) {
        return (IBakedModel)new PassthruModelItemBlock(item);
    }
    
    @Nonnull
    public String getOverrideStackDisplayName(final ItemStack stack, final String name) {
        return name;
    }
    
    @SideOnly(Side.CLIENT)
    public MutableModel recreateNewInstance(final MutableModel result) {
        return this.createInventoryMutableModel();
    }
    
    static {
        blocks = Lists.newArrayList();
    }
}
