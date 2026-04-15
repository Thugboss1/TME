// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import ic2.core.block.state.SkippedBooleanProperty;
import net.minecraft.block.properties.PropertyDirection;
import ic2.core.block.state.IIdProvider;
import net.minecraft.block.SoundType;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.tileentity.TileEntity;
import ic2.core.util.ConfigUtil;
import ic2.core.init.MainConfig;
import java.util.ArrayList;
import net.minecraft.world.Explosion;
import net.minecraft.item.EnumDyeColor;
import ic2.core.block.comp.ComparatorEmitter;
import ic2.core.block.comp.Redstone;
import ic2.core.block.comp.TileEntityComponent;
import ic2.core.block.comp.RedstoneEmitter;
import ic2.core.block.comp.BasicRedstoneComponent;
import net.minecraft.util.EnumHand;
import net.minecraft.block.state.BlockFaceShape;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.EnumPushReaction;
import ic2.core.util.ParticleUtil;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.entity.Entity;
import ic2.core.network.NetworkManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.WorldServer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import ic2.core.util.StackUtil;
import net.minecraft.world.World;
import java.util.Collections;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import ic2.core.block.state.Ic2BlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.BlockRenderLayer;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.ModelBakery;
import ic2.api.item.ITeBlockSpecialItem;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import com.google.common.collect.UnmodifiableIterator;
import java.util.IdentityHashMap;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import ic2.core.model.ModelUtil;
import ic2.core.util.Util;
import net.minecraftforge.fml.common.ModContainer;
import ic2.core.util.LogCategory;
import ic2.core.IC2;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import com.google.common.base.Function;
import java.util.function.Consumer;
import net.minecraftforge.fml.common.Loader;
import ic2.core.ref.MetaTeBlockProperty;
import net.minecraft.util.ResourceLocation;
import ic2.core.ref.TeBlock;
import net.minecraft.block.material.Material;
import java.util.Collection;
import ic2.core.ref.BlockName;
import java.lang.ref.WeakReference;
import ic2.core.item.block.ItemBlockTileEntity;
import net.minecraft.util.EnumFacing;
import ic2.core.block.state.MaterialProperty;
import ic2.core.ref.MetaTeBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraftforge.common.IPlantable;
import ic2.api.tile.IWrenchable;
import ic2.core.ref.IMultiBlock;

public final class BlockTileEntity extends BlockBase implements IMultiBlock<ITeBlock>, IWrenchable, IPlantable
{
    public final IProperty<MetaTeBlock> typeProperty;
    public final MaterialProperty materialProperty;
    public static final IProperty<EnumFacing> facingProperty;
    private static final ThreadLocal<IProperty<MetaTeBlock>> currentTypeProperty;
    private static final ThreadLocal<MaterialProperty> currentMaterialProperty;
    public static final IProperty<Boolean> transparentProperty;
    private final ItemBlockTileEntity item;
    private static final int removedTesToKeep = 4;
    private static final WeakReference<TileEntityBlock>[] removedTes;
    private static int nextRemovedTeIndex;
    
    static BlockTileEntity create(final BlockName name, final Collection<Material> materials) {
        final BlockTileEntity ret = create(name.name(), TeBlock.invalid.getIdentifier(), materials);
        name.setInstance(ret);
        return ret;
    }
    
    static BlockTileEntity create(final String name, final ResourceLocation identifier, final Collection<Material> materials) {
        BlockTileEntity.currentTypeProperty.set((IProperty<MetaTeBlock>)new MetaTeBlockProperty(identifier));
        BlockTileEntity.currentMaterialProperty.set(new MaterialProperty(materials));
        final BlockTileEntity ret = new BlockTileEntity(name, identifier);
        BlockTileEntity.currentMaterialProperty.remove();
        BlockTileEntity.currentTypeProperty.remove();
        return ret;
    }
    
    private BlockTileEntity(final String name, final ResourceLocation identifier) {
        super(null, TeBlockRegistry.getInfo(identifier).getDefaultMaterial());
        this.typeProperty = this.getTypeProperty();
        this.materialProperty = this.getMaterialProperty();
        final ModContainer ic2 = Loader.instance().activeModContainer();
        Loader.instance().getActiveModList().stream().filter(mod -> identifier.func_110624_b().equals(mod.getModId())).findFirst().ifPresent(Loader.instance()::setActiveModContainer);
        this.register(name, identifier, (java.util.function.Function<Block, Item>)new Function<Block, Item>() {
            public Item apply(final Block input) {
                return (Item)new ItemBlockTileEntity(input, identifier);
            }
        });
        Loader.instance().setActiveModContainer(ic2);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)this.materialProperty, (Comparable)MaterialProperty.WrappedMaterial.get(this.field_149764_J)).func_177226_a((IProperty)this.typeProperty, (Comparable)MetaTeBlockProperty.invalid).func_177226_a((IProperty)BlockTileEntity.facingProperty, (Comparable)EnumFacing.DOWN).func_177226_a((IProperty)BlockTileEntity.transparentProperty, (Comparable)Boolean.FALSE));
        this.item = (ItemBlockTileEntity)Item.func_150898_a((Block)this);
        IC2.log.debug(LogCategory.Block, "Successfully built BlockTileEntity for identity " + identifier + '.');
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels(final BlockName name) {
        final ModelResourceLocation invalidLocation = ModelUtil.getTEBlockModelLocation(Util.getName(BlockName.te.getInstance()), this.field_176227_L.func_177621_b().func_177226_a((IProperty)this.materialProperty, (Comparable)MaterialProperty.WrappedMaterial.get(this.field_149764_J)).func_177226_a((IProperty)this.typeProperty, (Comparable)MetaTeBlockProperty.invalid).func_177226_a((IProperty)BlockTileEntity.facingProperty, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)BlockTileEntity.transparentProperty, (Comparable)Boolean.FALSE));
        IC2.log.debug(LogCategory.Block, "Preparing to set models for " + this.item.identifier + '.');
        IC2.log.debug(LogCategory.Block, "Mapping " + this.func_176194_O().func_177619_a().size() + " states.");
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new IStateMapper() {
            public Map<IBlockState, ModelResourceLocation> func_178130_a(final Block block) {
                final Map<IBlockState, ModelResourceLocation> ret = new IdentityHashMap<IBlockState, ModelResourceLocation>();
                for (final IBlockState state : block.func_176194_O().func_177619_a()) {
                    final MetaTeBlock metaTeBlock = (MetaTeBlock)state.func_177229_b((IProperty)BlockTileEntity.this.typeProperty);
                    final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockTileEntity.facingProperty);
                    if (metaTeBlock.teBlock.getSupportedFacings().contains(facing) || (facing == EnumFacing.DOWN && metaTeBlock.teBlock.getSupportedFacings().isEmpty())) {
                        ret.put(state, ModelUtil.getTEBlockModelLocation(metaTeBlock.teBlock.getIdentifier(), state));
                    }
                    else {
                        ret.put(state, invalidLocation);
                    }
                }
                return ret;
            }
        });
        ModelLoader.setCustomMeshDefinition((Item)this.item, (ItemMeshDefinition)new ItemMeshDefinition() {
            public ModelResourceLocation func_178113_a(final ItemStack stack) {
                final ITeBlock teBlock = TeBlockRegistry.get(BlockTileEntity.this.item.identifier, stack.func_77952_i());
                if (teBlock == null) {
                    return invalidLocation;
                }
                if (teBlock instanceof ITeBlockSpecialItem && ((ITeBlockSpecialItem)teBlock).doesOverrideDefault(stack)) {
                    final ModelResourceLocation location = ((ITeBlockSpecialItem)teBlock).getModelLocation(stack);
                    return (location == null) ? invalidLocation : location;
                }
                final IBlockState state = BlockTileEntity.this.func_176223_P().func_177226_a((IProperty)BlockTileEntity.this.typeProperty, (Comparable)MetaTeBlockProperty.getState(teBlock)).func_177226_a((IProperty)BlockTileEntity.facingProperty, (Comparable)getItemFacing(teBlock));
                return ModelUtil.getTEBlockModelLocation(teBlock.getIdentifier(), state);
            }
        });
        final boolean checkSpecialModels = TeBlockRegistry.getInfo(this.item.identifier).hasSpecialModels();
        for (final MetaTeBlockProperty.MetaTePair block : MetaTeBlockProperty.getAllStates(this.item.identifier)) {
            if (block.hasItem()) {
                ModelResourceLocation model = checkSpecialModels ? this.getSpecialModel(block) : null;
                if (model == null) {
                    final IBlockState state = this.field_176227_L.func_177621_b().func_177226_a((IProperty)this.typeProperty, (Comparable)block.inactive).func_177226_a((IProperty)BlockTileEntity.facingProperty, (Comparable)getItemFacing(block.getBlock()));
                    model = ModelUtil.getTEBlockModelLocation(block.getIdentifier(), state);
                }
                assert model != null;
                ModelBakery.registerItemVariants((Item)this.item, new ResourceLocation[] { (ResourceLocation)model });
            }
            IC2.log.debug(LogCategory.Block, "Done item for " + this.item.identifier + ':' + block.getName() + '.');
        }
    }
    
    private static EnumFacing getItemFacing(final ITeBlock teBlock) {
        final Set<EnumFacing> supported = teBlock.getSupportedFacings();
        if (supported.contains(EnumFacing.NORTH)) {
            return EnumFacing.NORTH;
        }
        if (!supported.isEmpty()) {
            return supported.iterator().next();
        }
        return EnumFacing.DOWN;
    }
    
    @SideOnly(Side.CLIENT)
    private ModelResourceLocation getSpecialModel(final MetaTeBlockProperty.MetaTePair blockTextures) {
        assert blockTextures.getBlock() instanceof ITeBlockSpecialItem;
        final ITeBlockSpecialItem block = (ITeBlockSpecialItem)blockTextures.getBlock();
        final ItemStack stack = new ItemStack((Item)this.item, 1, blockTextures.getBlock().getId());
        return block.doesOverrideDefault(stack) ? block.getModelLocation(stack) : null;
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return state.func_177229_b((IProperty)BlockTileEntity.transparentProperty) ? (layer == BlockRenderLayer.CUTOUT) : (layer == BlockRenderLayer.SOLID);
    }
    
    public boolean func_149716_u() {
        return true;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new Ic2BlockState(this, (IProperty<?>[])new IProperty[] { this.getTypeProperty(), (IProperty)this.getMaterialProperty(), BlockTileEntity.facingProperty, BlockTileEntity.transparentProperty });
    }
    
    public int func_176201_c(final IBlockState state) {
        int ret = this.materialProperty.getId((MaterialProperty.WrappedMaterial)state.func_177229_b((IProperty)this.materialProperty));
        if (ret < 0 || ret >= 8) {
            throw new IllegalStateException("invalid material id: " + ret);
        }
        ret |= (state.func_177229_b((IProperty)BlockTileEntity.transparentProperty) ? 8 : 0);
        return ret;
    }
    
    public IBlockState func_176203_a(final int meta) {
        final boolean isTransparent = (meta & 0x8) != 0x0;
        final int materialId = meta & 0x7;
        return this.func_176223_P().func_177226_a((IProperty)this.materialProperty, (Comparable)this.materialProperty.getMaterial(materialId)).func_177226_a((IProperty)BlockTileEntity.transparentProperty, (Comparable)isTransparent);
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntityBlock te = getTe(world, pos);
        if (te == null) {
            return state;
        }
        return te.getBlockState();
    }
    
    @Override
    public String func_149739_a() {
        if (!this.isIC2()) {
            return this.item.identifier.func_110624_b() + '.' + this.item.identifier.func_110623_a();
        }
        return super.func_149739_a();
    }
    
    public void func_149666_a(final CreativeTabs tabs, final NonNullList<ItemStack> list) {
        final TeBlockRegistry.TeBlockInfo<?> info = TeBlockRegistry.getInfo(this.item.identifier);
        if (info.hasCreativeRegisterer()) {
            info.getCreativeRegisterer().addSubBlocks(list, this, this.item, tabs);
        }
        else if (tabs == IC2.tabIC2 || tabs == CreativeTabs.field_78027_g) {
            for (final ITeBlock type : info.getTeBlocks()) {
                if (type.hasItem()) {
                    list.add((Object)this.getItemStack(type));
                }
            }
        }
    }
    
    public Set<ITeBlock> getAllTypes() {
        return Collections.unmodifiableSet(TeBlockRegistry.getAll(this.item.identifier));
    }
    
    public ItemStack func_185473_a(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return StackUtil.emptyStack;
        }
        return te.getPickBlock(null, null);
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return StackUtil.emptyStack;
        }
        return te.getPickBlock(player, target);
    }
    
    @Override
    public IBlockState getState(final ITeBlock variant) {
        if (variant == null) {
            throw new IllegalArgumentException("invalid type: " + variant);
        }
        final Set<EnumFacing> supportedFacings = variant.getSupportedFacings();
        EnumFacing facing;
        if (supportedFacings.isEmpty()) {
            facing = EnumFacing.DOWN;
        }
        else if (supportedFacings.contains(EnumFacing.NORTH)) {
            facing = EnumFacing.NORTH;
        }
        else {
            facing = supportedFacings.iterator().next();
        }
        return this.func_176223_P().func_177226_a((IProperty)this.materialProperty, (Comparable)MaterialProperty.WrappedMaterial.get(variant.getMaterial())).func_177226_a((IProperty)this.typeProperty, (Comparable)MetaTeBlockProperty.getState(variant)).func_177226_a((IProperty)BlockTileEntity.facingProperty, (Comparable)facing).func_177226_a((IProperty)BlockTileEntity.transparentProperty, (Comparable)variant.isTransparent());
    }
    
    @Override
    public IBlockState getState(final String variant) {
        return this.getState(TeBlockRegistry.get(variant));
    }
    
    public ItemStack getItemStack(final ITeBlock type) {
        if (type == null) {
            throw new IllegalArgumentException("invalid type: null");
        }
        final int id = type.getId();
        if (id != -1) {
            return new ItemStack((Item)this.item, 1, id);
        }
        return null;
    }
    
    public ItemStack getItemStack(final String variant) {
        if (variant == null) {
            throw new IllegalArgumentException("Invalid ITeBlock type: null");
        }
        final ITeBlock type = TeBlockRegistry.get(variant);
        if (type == null) {
            throw new IllegalArgumentException("Invalid ITeBlock type: " + variant);
        }
        return this.getItemStack(type);
    }
    
    public String getVariant(final ItemStack stack) {
        if (stack == null) {
            throw new NullPointerException("null stack");
        }
        if (stack.func_77973_b() != this.item) {
            throw new IllegalArgumentException("The stack " + stack + " doesn't match " + this.item + " (" + this + ")");
        }
        final ITeBlock type = TeBlockRegistry.get(this.item.identifier, stack.func_77960_j());
        if (type == null) {
            throw new IllegalArgumentException("The stack " + stack + " doesn't reference any valid subtype");
        }
        return type.getName();
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return !(boolean)state.func_177229_b((IProperty)BlockTileEntity.transparentProperty);
    }
    
    public boolean canReplace(final World world, final BlockPos pos, final EnumFacing side, final ItemStack stack) {
        if (StackUtil.isEmpty(stack)) {
            return true;
        }
        if (stack.func_77973_b() != this.item) {
            return false;
        }
        final ITeBlock type = TeBlockRegistry.get(this.item.identifier, stack.func_77960_j());
        if (type == null) {
            return false;
        }
        final TeBlock.ITePlaceHandler handler = type.getPlaceHandler();
        return handler == null || handler.canReplace(world, pos, side, stack);
    }
    
    public boolean addLandingEffects(final IBlockState state, final WorldServer world, final BlockPos pos, final IBlockState state2, final EntityLivingBase entity, final int numberOfParticles) {
        if (world.field_72995_K) {
            throw new IllegalStateException();
        }
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return super.addLandingEffects(state, world, pos, state2, entity, numberOfParticles);
        }
        if (te.clientNeedsExtraModelInfo()) {
            IC2.network.get(true).initiateTeblockLandEffect((World)world, pos, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, numberOfParticles, te.teBlock);
        }
        else {
            IC2.network.get(true).initiateTeblockLandEffect((World)world, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, numberOfParticles, te.teBlock);
        }
        return true;
    }
    
    public boolean addRunningEffects(final IBlockState state, final World world, final BlockPos pos, final Entity entity) {
        if (world.field_72995_K) {
            return true;
        }
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return super.addRunningEffects(state, world, pos, entity);
        }
        if (te.clientNeedsExtraModelInfo()) {
            IC2.network.get(true).initiateTeblockRunEffect(world, pos, entity, te.teBlock);
        }
        else {
            IC2.network.get(true).initiateTeblockRunEffect(world, entity, te.teBlock);
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addHitEffects(final IBlockState state, final World world, final RayTraceResult target, final ParticleManager manager) {
        final BlockPos pos = target.func_178782_a();
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return super.addHitEffects(state, world, target, manager);
        }
        ParticleUtil.spawnBlockHitParticles(te, target.field_178784_b, te.clientNeedsExtraModelInfo());
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addDestroyEffects(final World world, final BlockPos pos, final ParticleManager manager) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te != null && te.clientNeedsExtraModelInfo()) {
            ParticleUtil.spawnBlockBreakParticles(te);
            return true;
        }
        return super.addDestroyEffects(world, pos, manager);
    }
    
    public Material func_149688_o(final IBlockState state) {
        return ((MaterialProperty.WrappedMaterial)state.func_177229_b((IProperty)this.materialProperty)).getMaterial();
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return this.func_149688_o(state).func_76230_c() && this.func_176223_P().func_185917_h();
    }
    
    public boolean func_176205_b(final IBlockAccess world, final BlockPos pos) {
        return !this.func_149688_o(world.func_180495_p(pos)).func_76230_c();
    }
    
    public boolean func_181623_g() {
        return super.func_181623_g();
    }
    
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return this.func_149688_o(state).func_186274_m();
    }
    
    public boolean func_149751_l(final IBlockState state) {
        return !this.func_149688_o(state).func_76228_b();
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return this.func_149688_o(state).func_151565_r();
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntityBlock te = getTe(world, pos);
        if (te == null) {
            return state;
        }
        return (IBlockState)te.getExtendedState((Ic2BlockState.Ic2BlockStateInstance)state);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return;
        }
        te.onPlaced(stack, placer, EnumFacing.UP);
    }
    
    public RayTraceResult func_180636_a(final IBlockState state, final World world, final BlockPos pos, final Vec3d start, final Vec3d end) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return super.func_180636_a(state, world, pos, start, end);
        }
        return te.collisionRayTrace(start, end);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntityBlock te = getTe(world, pos);
        if (te == null) {
            return super.func_185496_a(state, world, pos);
        }
        return te.getVisualBoundingBox();
    }
    
    public AxisAlignedBB func_180640_a(final IBlockState state, final World world, final BlockPos pos) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return super.func_180640_a(state, world, pos);
        }
        return te.getOutlineBoundingBox().func_186670_a(pos);
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntityBlock te = getTe(world, pos);
        if (te == null) {
            return super.func_180646_a(state, world, pos);
        }
        return te.getPhysicsBoundingBox();
    }
    
    public void func_185477_a(final IBlockState state, final World world, final BlockPos pos, final AxisAlignedBB mask, final List<AxisAlignedBB> list, final Entity collidingEntity, final boolean isActualState) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            super.func_185477_a(state, world, pos, mask, (List)list, collidingEntity, isActualState);
        }
        else {
            te.addCollisionBoxesToList(mask, list, collidingEntity);
        }
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return;
        }
        te.onEntityCollision(entity);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntityBlock te = getTe(world, pos);
        if (te == null) {
            return super.func_176225_a(state, world, pos, side);
        }
        return te.shouldSideBeRendered(side, pos.func_177972_a(side));
    }
    
    public boolean doesSideBlockRendering(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final TileEntityBlock te = getTe(world, pos);
        return te != null && te.doesSideBlockRendering(face);
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntityBlock te = getTe(world, pos);
        return te != null && te.isNormalCube();
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntityBlock te = getTe(world, pos);
        return te != null && te.isSideSolid(side);
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        final TileEntityBlock te = getTe(world, pos);
        if (te == null) {
            return super.func_193383_a(world, state, pos, face);
        }
        return te.getFaceShape(face);
    }
    
    public int getLightOpacity(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntityBlock te = getTe(world, pos);
        if (te == null) {
            return this.func_149717_k(state);
        }
        return te.getLightOpacity();
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntityBlock te = getTe(world, pos);
        if (te == null) {
            return 0;
        }
        return te.getLightValue();
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            return false;
        }
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        return te != null && te.onActivated(player, hand, side, hitX, hitY, hitZ);
    }
    
    public void func_180649_a(final World world, final BlockPos pos, final EntityPlayer player) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return;
        }
        te.onClicked(player);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block neighborBlock, final BlockPos neighborPos) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return;
        }
        te.onNeighborChange(neighborBlock, neighborPos);
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntityBlock te = getTe(world, pos);
        if (te == null) {
            return 0;
        }
        final BasicRedstoneComponent component = te.getComponent(RedstoneEmitter.class);
        return (component == null) ? 0 : component.getLevel();
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntityBlock te = getTe(world, pos);
        return te != null && (te.hasComponent(RedstoneEmitter.class) || te.hasComponent(Redstone.class));
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return 0;
        }
        final BasicRedstoneComponent component = te.getComponent(ComparatorEmitter.class);
        return (component == null) ? 0 : component.getLevel();
    }
    
    public boolean recolorBlock(final World world, final BlockPos pos, final EnumFacing side, final EnumDyeColor color) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        return te != null && te.recolor(side, color);
    }
    
    public void onBlockExploded(final World world, final BlockPos pos, final Explosion explosion) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te != null) {
            te.onExploded(explosion);
        }
        super.onBlockExploded(world, pos, explosion);
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te != null) {
            te.onBlockBreak();
        }
        super.func_180663_b(world, pos, state);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te != null) {
            if (!te.onRemovedByPlayer(player, willHarvest)) {
                return false;
            }
            if (willHarvest && !world.field_72995_K) {
                BlockTileEntity.removedTes[BlockTileEntity.nextRemovedTeIndex] = new WeakReference<TileEntityBlock>(te);
                BlockTileEntity.nextRemovedTeIndex = (BlockTileEntity.nextRemovedTeIndex + 1) % 4;
            }
        }
        return super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public float func_180647_a(final IBlockState state, final EntityPlayer player, final World world, final BlockPos pos) {
        float ret = super.func_180647_a(state, player, world, pos);
        if (!player.func_184823_b(state)) {
            final TileEntityBlock te = getTe((IBlockAccess)world, pos);
            if (te != null && te.teBlock.getHarvestTool() == TeBlock.HarvestTool.None) {
                ret *= 3.3333333f;
            }
        }
        return ret;
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        final boolean ret = super.canHarvestBlock(world, pos, player);
        if (ret) {
            return ret;
        }
        final TileEntityBlock te = getTe(world, pos);
        if (te == null) {
            return false;
        }
        switch (te.teBlock.getHarvestTool()) {
            case None: {
                return true;
            }
            case Wrench: {
                final ItemStack stack = player.func_184614_ca();
                if (!stack.func_190926_b()) {
                    final String tool = TeBlock.HarvestTool.Pickaxe.toolClass;
                    return stack.func_77973_b().getHarvestLevel(stack, tool, player, world.func_180495_p(pos)) >= TeBlock.HarvestTool.Pickaxe.level;
                }
                break;
            }
        }
        return false;
    }
    
    public String getHarvestTool(final IBlockState state) {
        if (state.func_177230_c() != this) {
            return null;
        }
        return ((MetaTeBlock)state.func_177229_b((IProperty)this.typeProperty)).teBlock.getHarvestTool().toolClass;
    }
    
    public int getHarvestLevel(final IBlockState state) {
        if (state.func_177230_c() != this) {
            return 0;
        }
        return ((MetaTeBlock)state.func_177229_b((IProperty)this.typeProperty)).teBlock.getHarvestTool().level;
    }
    
    public void getDrops(final NonNullList<ItemStack> list, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        list.addAll((Collection)this.getDrops(world, pos, state, fortune));
    }
    
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        TileEntityBlock te = getTe(world, pos);
        if (te == null) {
            final World realWorld = Util.getWorld(world);
            if ((realWorld != null && realWorld.field_72995_K) || (realWorld == null && !IC2.platform.isSimulating())) {
                return new ArrayList<ItemStack>();
            }
            int idx = BlockTileEntity.nextRemovedTeIndex;
            do {
                final int checkIdx = (idx + 4 - 1) % 4;
                final WeakReference<TileEntityBlock> ref = BlockTileEntity.removedTes[checkIdx];
                final TileEntityBlock cTe;
                if (ref != null && (cTe = ref.get()) != null && (realWorld == null || cTe.func_145831_w() == realWorld) && cTe.func_174877_v().equals((Object)pos)) {
                    te = cTe;
                    BlockTileEntity.removedTes[checkIdx] = null;
                    break;
                }
                idx = checkIdx;
            } while (idx != BlockTileEntity.nextRemovedTeIndex);
            if (te == null) {
                return new ArrayList<ItemStack>();
            }
        }
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        boolean wasWrench = ConfigUtil.getBool(MainConfig.get(), "balance/ignoreWrenchRequirement");
        if (!wasWrench) {
            final EntityPlayer player = this.harvesters.get();
            if (player != null) {
                final ItemStack stack = player.func_184614_ca();
                if (!stack.func_190926_b()) {
                    final String tool = TeBlock.HarvestTool.Wrench.toolClass;
                    wasWrench |= (stack.func_77973_b().getHarvestLevel(stack, tool, player, state) >= TeBlock.HarvestTool.Wrench.level);
                }
            }
        }
        ret.addAll(te.getSelfDrops(fortune, wasWrench));
        ret.addAll(te.getAuxDrops(fortune));
        return ret;
    }
    
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return 5.0f;
        }
        return te.getHardness();
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return 10.0f;
        }
        return te.getExplosionResistance(exploder, explosion);
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        final TileEntityBlock te = getTe(world, pos);
        return te == null || te.canEntityDestroy(entity);
    }
    
    @Override
    public EnumFacing getFacing(final World world, final BlockPos pos) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return EnumFacing.DOWN;
        }
        return te.getFacing();
    }
    
    @Override
    public boolean canSetFacing(final World world, final BlockPos pos, final EnumFacing newDirection, final EntityPlayer player) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        return te != null && te.canSetFacingWrench(newDirection, player);
    }
    
    @Override
    public boolean setFacing(final World world, final BlockPos pos, final EnumFacing newDirection, final EntityPlayer player) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        return te != null && te.setFacingWrench(newDirection, player);
    }
    
    @Override
    public boolean wrenchCanRemove(final World world, final BlockPos pos, final EntityPlayer player) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        return te != null && te.wrenchCanRemove(player);
    }
    
    @Override
    public List<ItemStack> getWrenchDrops(final World world, final BlockPos pos, final IBlockState state, final TileEntity te, final EntityPlayer player, final int fortune) {
        if (!(te instanceof TileEntityBlock)) {
            return Collections.emptyList();
        }
        return ((TileEntityBlock)te).getWrenchDrops(player, fortune);
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        final TileEntityBlock te = getTe(world, pos);
        if (te == null) {
            return TileEntityBlock.noCrop;
        }
        return te.getPlantType();
    }
    
    public SoundType getSoundType(final IBlockState state, final World world, final BlockPos pos, final Entity entity) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return super.getSoundType(state, world, pos, entity);
        }
        return te.getBlockSound(entity);
    }
    
    private static TileEntityBlock getTe(final IBlockAccess world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityBlock) {
            return (TileEntityBlock)te;
        }
        return null;
    }
    
    public IBlockState getPlant(final IBlockAccess world, final BlockPos pos) {
        return world.func_180495_p(pos);
    }
    
    public boolean rotateBlock(final World world, final BlockPos pos, final EnumFacing axis) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te != null) {
            final EnumFacing target = te.getFacing().func_176732_a(axis.func_176740_k());
            if (te.getSupportedFacings().contains(target) && te.getFacing() != target) {
                te.setFacing(target);
                return true;
            }
        }
        return false;
    }
    
    public EnumFacing[] getValidRotations(final World world, final BlockPos pos) {
        final TileEntityBlock te = getTe((IBlockAccess)world, pos);
        if (te == null) {
            return null;
        }
        final Set<EnumFacing> facings = te.getSupportedFacings();
        return (EnumFacing[])(facings.isEmpty() ? null : ((EnumFacing[])facings.toArray(new EnumFacing[facings.size()])));
    }
    
    public boolean isIC2() {
        return this.item.identifier == TeBlock.invalid.getIdentifier();
    }
    
    public ItemBlockTileEntity getItem() {
        return this.item;
    }
    
    public final IProperty<MetaTeBlock> getTypeProperty() {
        final IProperty<MetaTeBlock> ret = (IProperty<MetaTeBlock>)((this.typeProperty != null) ? this.typeProperty : ((IProperty)BlockTileEntity.currentTypeProperty.get()));
        assert ret != null : "The type property can't be obtained.";
        return ret;
    }
    
    public final MaterialProperty getMaterialProperty() {
        final MaterialProperty ret = (this.materialProperty != null) ? this.materialProperty : BlockTileEntity.currentMaterialProperty.get();
        assert ret != null : "The matieral property can't be obtained.";
        return ret;
    }
    
    static {
        facingProperty = (IProperty)PropertyDirection.func_177714_a("facing");
        currentTypeProperty = new UnstartingThreadLocal<IProperty<MetaTeBlock>>();
        currentMaterialProperty = new UnstartingThreadLocal<MaterialProperty>();
        transparentProperty = (IProperty)new SkippedBooleanProperty("transparent");
        removedTes = new WeakReference[4];
    }
}
