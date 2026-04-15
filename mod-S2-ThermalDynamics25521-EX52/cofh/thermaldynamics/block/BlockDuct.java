// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.block;

import net.minecraftforge.fml.common.FMLCommonHandler;
import cofh.thermaldynamics.duct.entity.TransportHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraft.util.ResourceLocation;
import cofh.thermaldynamics.duct.fluid.PacketFluid;
import cofh.core.network.PacketHandler;
import cofh.thermaldynamics.ThermalDynamics;
import cofh.thermaldynamics.duct.tiles.TileTransportDuct;
import cofh.thermaldynamics.duct.tiles.TileStructuralDuct;
import cofh.thermaldynamics.duct.tiles.TileDuctItem;
import cofh.thermaldynamics.duct.tiles.TileDuctFluid;
import cofh.thermaldynamics.duct.tiles.TileDuctEnergySuper;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.thermaldynamics.duct.tiles.TileDuctEnergy;
import cofh.core.block.BlockCore;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.thermaldynamics.render.DuctModelBakery;
import codechicken.lib.model.bakery.generation.IBakery;
import codechicken.lib.model.bakery.CCBakeryModel;
import codechicken.lib.model.bakery.ModelBakery;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.IBakedModel;
import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.model.DummyBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import java.util.Iterator;
import cofh.thermaldynamics.duct.tiles.DuctUnit;
import javax.annotation.Nonnull;
import java.util.Set;
import codechicken.lib.texture.TextureUtils;
import java.util.HashSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import codechicken.lib.render.particle.CustomParticleHandler;
import codechicken.lib.vec.Cuboid6;
import net.minecraft.client.particle.ParticleManager;
import cofh.thermaldynamics.proxy.ProxyClient;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.state.BlockFaceShape;
import codechicken.lib.raytracer.RayTracer;
import codechicken.lib.raytracer.IndexedCuboid6;
import java.util.LinkedList;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.EntityLivingBase;
import cofh.thermaldynamics.duct.attachments.cover.Cover;
import cofh.thermaldynamics.duct.Attachment;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.thermaldynamics.duct.entity.EntityTransport;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.DuctItem;
import cofh.thermaldynamics.duct.TDDucts;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import codechicken.lib.block.property.PropertyInteger;
import net.minecraftforge.fml.common.Optional;
import team.chisel.ctm.api.IFacade;
import codechicken.lib.model.bakery.IBakeryProvider;
import cofh.core.render.IModelRegister;
import cofh.api.block.IConfigGui;
import cofh.core.render.IBlockAppearance;

@Optional.Interface(iface = "team.chisel.ctm.api.IFacade", modid = "ctm-api")
public class BlockDuct extends BlockTDBase implements IBlockAppearance, IConfigGui, IModelRegister, IBakeryProvider, IFacade
{
    public static final PropertyInteger META;
    public static final ThreadLocal<BlockPos> IGNORE_RAY_TRACE;
    public int offset;
    
    public BlockDuct(final int offset) {
        super(Material.field_151592_s);
        this.func_149663_c("duct");
        this.func_149711_c(1.0f);
        this.func_149752_b(10.0f);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockDuct.META, (Comparable)0));
        this.offset = offset * 16;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockDuct.META });
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        for (int i = 0; i < 16; ++i) {
            if (TDDucts.isValid(i + this.offset)) {
                final Duct duct = TDDucts.getDuct(i + this.offset);
                if (duct instanceof DuctItem) {
                    items.add((Object)((DuctItem)duct).getVacuumItemStack());
                    items.add((Object)((DuctItem)duct).getDenseItemStack());
                }
                items.add((Object)duct.itemStack.func_77946_l());
            }
        }
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockDuct.META, (Comparable)meta);
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockDuct.META);
    }
    
    public int func_180651_a(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockDuct.META);
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        final int metadata = state.func_177230_c().func_176201_c(state);
        final Duct duct = TDDucts.getType(metadata + this.offset);
        return (TileEntity)duct.factory.createTileEntity(duct, world);
    }
    
    public void func_185477_a(final IBlockState state, final World world, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entity, final boolean b) {
        if (entity instanceof EntityTransport) {
            return;
        }
        final float min = this.getSize(state);
        final float max = 1.0f - min;
        AxisAlignedBB bb = new AxisAlignedBB((double)min, (double)min, (double)min, (double)max, (double)max, (double)max);
        func_185492_a(pos, entityBox, (List)collidingBoxes, bb);
        final TileGrid theTile = (TileGrid)world.func_175625_s(pos);
        if (theTile != null) {
            for (byte i = 0; i < 6; ++i) {
                final Attachment attachment = theTile.getAttachment(i);
                if (attachment != null) {
                    attachment.addCollisionBoxesToList(entityBox, collidingBoxes, entity);
                }
                final Cover cover = theTile.getCover(i);
                if (cover != null) {
                    cover.addCollisionBoxesToList(entityBox, collidingBoxes, entity);
                }
            }
            if (theTile.getVisualConnectionType(0).renderDuct) {
                bb = new AxisAlignedBB((double)min, 0.0, (double)min, (double)max, (double)max, (double)max);
                func_185492_a(pos, entityBox, (List)collidingBoxes, bb);
            }
            if (theTile.getVisualConnectionType(1).renderDuct) {
                bb = new AxisAlignedBB((double)min, (double)min, (double)min, (double)max, 1.0, (double)max);
                func_185492_a(pos, entityBox, (List)collidingBoxes, bb);
            }
            if (theTile.getVisualConnectionType(2).renderDuct) {
                bb = new AxisAlignedBB((double)min, (double)min, 0.0, (double)max, (double)max, (double)max);
                func_185492_a(pos, entityBox, (List)collidingBoxes, bb);
            }
            if (theTile.getVisualConnectionType(3).renderDuct) {
                bb = new AxisAlignedBB((double)min, (double)min, (double)min, (double)max, (double)max, 1.0);
                func_185492_a(pos, entityBox, (List)collidingBoxes, bb);
            }
            if (theTile.getVisualConnectionType(4).renderDuct) {
                bb = new AxisAlignedBB(0.0, (double)min, (double)min, (double)max, (double)max, (double)max);
                func_185492_a(pos, entityBox, (List)collidingBoxes, bb);
            }
            if (theTile.getVisualConnectionType(5).renderDuct) {
                bb = new AxisAlignedBB((double)min, (double)min, (double)min, 1.0, (double)max, (double)max);
                func_185492_a(pos, entityBox, (List)collidingBoxes, bb);
            }
        }
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase living, final ItemStack stack) {
        super.func_180633_a(world, pos, state, living, stack);
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileGrid) {
            ((TileGrid)tile).onPlacedBy(living, stack);
        }
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        if (side == null) {
            return false;
        }
        int s;
        if (side == EnumFacing.DOWN) {
            s = 2;
        }
        else if (side == EnumFacing.UP) {
            s = 5;
        }
        else if (side == EnumFacing.NORTH) {
            s = 3;
        }
        else {
            s = 4;
        }
        final TileGrid theTile = (TileGrid)world.func_175625_s(pos);
        return theTile != null && theTile.getAttachment(s ^ 0x1) != null && theTile.getAttachment(s ^ 0x1).shouldRSConnect();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return TDDucts.isValid(this.func_176201_c(state) + this.offset);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileGrid theTile = (TileGrid)world.func_175625_s(pos);
        return (theTile != null && (theTile.getCover(side.ordinal()) != null || (theTile.getAttachment(side.ordinal()) != null && theTile.getAttachment(side.ordinal()).makesSideSolid()))) || super.isSideSolid(base_state, world, pos, side);
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileGrid theTile = (TileGrid)world.func_175625_s(pos);
        if (theTile != null && theTile.getAttachment(side.ordinal() ^ 0x1) != null) {
            return theTile.getAttachment(side.ordinal() ^ 0x1).getRSOutput();
        }
        return 0;
    }
    
    public boolean getWeakChanges(final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final float min = this.getSize(state);
        final float max = 1.0f - min;
        return new AxisAlignedBB((double)min, (double)min, (double)min, (double)max, (double)max, (double)max);
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        if (target.subHit >= 14 && target.subHit < 20) {
            final TileGrid tileEntity = (TileGrid)world.func_175625_s(pos);
            final Attachment attachment = tileEntity.getAttachment(target.subHit - 14);
            if (attachment != null) {
                final ItemStack pickBlock = attachment.getPickBlock();
                if (pickBlock != null) {
                    return pickBlock;
                }
            }
        }
        if (target.subHit >= 20 && target.subHit < 26) {
            final TileGrid tileEntity = (TileGrid)world.func_175625_s(pos);
            final Cover cover = tileEntity.getCover(target.subHit - 20);
            if (cover != null) {
                final ItemStack pickBlock = cover.getPickBlock();
                if (pickBlock != null) {
                    return pickBlock;
                }
            }
        }
        return super.getPickBlock(state, target, world, pos, player);
    }
    
    public RayTraceResult func_180636_a(final IBlockState blockState, final World world, final BlockPos pos, final Vec3d start, final Vec3d end) {
        final BlockPos ignore_pos = BlockDuct.IGNORE_RAY_TRACE.get();
        if (ignore_pos != null && ignore_pos.equals((Object)pos)) {
            return null;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileGrid) {
            final List<IndexedCuboid6> cuboids = new LinkedList<IndexedCuboid6>();
            ((TileGrid)tile).addTraceableCuboids(cuboids);
            return (RayTraceResult)RayTracer.rayTraceCuboidsClosest(start, end, pos, (List)cuboids);
        }
        return null;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileGrid) {
            ((TileGrid)tileEntity).randomDisplayTick();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return ProxyClient.renderType;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addDestroyEffects(final World world, final BlockPos pos, final ParticleManager manager) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileGrid) {
            final IBlockState state = world.func_180495_p(pos);
            final TileGrid gridTile = (TileGrid)tileEntity;
            final Duct duct = gridTile.getDuctType();
            final float min = this.getSize(state);
            final float max = 1.0f - min;
            final Cuboid6 bb = new Cuboid6((double)min, (double)min, (double)min, (double)max, (double)max, (double)max).add(pos);
            CustomParticleHandler.addBlockDestroyEffects(world, bb, getAllParticleIcons(duct), manager);
            return true;
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addHitEffects(final IBlockState state, final World world, final RayTraceResult target, final ParticleManager manager) {
        if (target != null && target.field_72313_a == RayTraceResult.Type.BLOCK) {
            final TileEntity tileEntity = world.func_175625_s(target.func_178782_a());
            if (tileEntity instanceof TileGrid) {
                final TileGrid gridTile = (TileGrid)tileEntity;
                final Duct duct = gridTile.getDuctType();
                final float min = this.getSize(state);
                final float max = 1.0f - min;
                final Cuboid6 bb = new Cuboid6((double)min, (double)min, (double)min, (double)max, (double)max, (double)max).add(target.func_178782_a());
                final TextureAtlasSprite[] possiblities = getAllParticleIcons(duct);
                CustomParticleHandler.addBlockHitEffects(world, bb, target.field_178784_b, possiblities[world.field_73012_v.nextInt(possiblities.length)], manager);
                return true;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public static TextureAtlasSprite[] getAllParticleIcons(final Duct duct) {
        final Set<TextureAtlasSprite> sprites = new HashSet<TextureAtlasSprite>();
        if (duct.iconBaseTexture != null) {
            sprites.add(duct.iconBaseTexture);
        }
        if (duct.iconConnectionTexture != null) {
            sprites.add(duct.iconConnectionTexture);
        }
        if (duct.iconFluidTexture != null) {
            sprites.add(duct.iconFluidTexture);
        }
        if (duct.iconFrameTexture != null) {
            sprites.add(duct.iconFrameTexture);
        }
        if (duct.iconFrameBandTexture != null) {
            sprites.add(duct.iconFrameBandTexture);
        }
        if (duct.iconFrameFluidTexture != null) {
            sprites.add(duct.iconFrameFluidTexture);
        }
        if (sprites.isEmpty()) {
            sprites.add(TextureUtils.getMissingSprite());
        }
        return sprites.toArray(new TextureAtlasSprite[0]);
    }
    
    public IBlockState getVisualState(final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        if (side == null) {
            return world.func_180495_p(pos);
        }
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileGrid) {
            final Cover cover = ((TileGrid)tileEntity).getCover(side.ordinal());
            if (cover != null) {
                return cover.state;
            }
        }
        return world.func_180495_p(pos);
    }
    
    public boolean supportsVisualConnections() {
        return true;
    }
    
    @Nonnull
    @Optional.Method(modid = "ctm-api")
    public IBlockState getFacade(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nullable final EnumFacing side) {
        return this.getVisualState(world, pos, side);
    }
    
    public boolean openConfigGui(final World world, final BlockPos pos, final EnumFacing side, final EntityPlayer player) {
        final TileGrid tile = (TileGrid)world.func_175625_s(pos);
        if (tile instanceof IConfigGui) {
            return ((IConfigGui)tile).openConfigGui(world, pos, side, player);
        }
        if (tile != null) {
            int subHit = side.ordinal();
            if (world instanceof World) {
                final RayTraceResult rayTrace = RayTracer.retraceBlock(world, player, pos);
                if (rayTrace == null) {
                    return false;
                }
                if (subHit > 13 && subHit < 20) {
                    subHit = rayTrace.subHit - 14;
                }
            }
            if (subHit > 13 && subHit < 20) {
                final Attachment attachment = tile.getAttachment(subHit - 14);
                if (attachment instanceof IConfigGui) {
                    return ((IConfigGui)attachment).openConfigGui(world, pos, side, player);
                }
            }
            for (final DuctUnit ductUnit : tile.getDuctUnits()) {
                if (ductUnit instanceof IConfigGui) {
                    return ((IConfigGui)ductUnit).openConfigGui(world, pos, side, player);
                }
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockDuct.META }).func_178441_a());
        final ModelResourceLocation normalLocation = new ModelResourceLocation(this.getRegistryName(), "normal");
        ModelRegistryHelper.register(normalLocation, (IBakedModel)new DummyBakedModel());
        final ModelResourceLocation invLocation = new ModelResourceLocation(this.getRegistryName(), "inventory");
        ModelLoader.setCustomMeshDefinition(Item.func_150898_a((Block)this), stack -> invLocation);
        ModelBakery.registerItemKeyGenerator(ItemBlock.func_150898_a((Block)this), item -> {
            final StringBuilder builder = new StringBuilder(item.func_77973_b().getRegistryName() + "|" + item.func_77952_i());
            builder.append(",weight=").append(getWeight(item));
            return builder.toString();
        });
        ModelRegistryHelper.register(invLocation, (IBakedModel)new CCBakeryModel());
    }
    
    @SideOnly(Side.CLIENT)
    public IBakery getBakery() {
        return (IBakery)DuctModelBakery.INSTANCE;
    }
    
    public boolean preInit() {
        ForgeRegistries.BLOCKS.register(this.setRegistryName("duct_" + this.offset));
        ForgeRegistries.ITEMS.register(new ItemBlockDuct((BlockCore)this).setRegistryName("duct_" + this.offset));
        for (int i = 0; i < 16; ++i) {
            if (TDDucts.isValid(this.offset + i)) {
                TDDucts.getType(this.offset + i).itemStack = new ItemStack((Block)this, 1, i);
            }
        }
        GameRegistry.registerTileEntity((Class)TileDuctEnergy.Basic.class, "thermaldynamics:duct_energy_basic");
        GameRegistry.registerTileEntity((Class)TileDuctEnergy.Hardened.class, "thermaldynamics:duct_energy_hardened");
        GameRegistry.registerTileEntity((Class)TileDuctEnergy.Reinforced.class, "thermaldynamics:duct_energy_reinforced");
        GameRegistry.registerTileEntity((Class)TileDuctEnergy.Signalum.class, "thermaldynamics:duct_energy_signalum");
        GameRegistry.registerTileEntity((Class)TileDuctEnergy.Resonant.class, "thermaldynamics:duct_energy_resonant");
        GameRegistry.registerTileEntity((Class)TileDuctEnergySuper.class, "thermaldynamics:duct_energy_super");
        GameRegistry.registerTileEntity((Class)TileDuctFluid.Basic.Transparent.class, "thermaldynamics:duct_fluid_fragile_transparent");
        GameRegistry.registerTileEntity((Class)TileDuctFluid.Basic.Opaque.class, "thermaldynamics:duct_fluid_fragile_opaque");
        GameRegistry.registerTileEntity((Class)TileDuctFluid.Hardened.Transparent.class, "thermaldynamics:duct_fluid_hardened_transparent");
        GameRegistry.registerTileEntity((Class)TileDuctFluid.Hardened.Opaque.class, "thermaldynamics:duct_fluid_hardened_opaque");
        GameRegistry.registerTileEntity((Class)TileDuctFluid.Energy.Transparent.class, "thermaldynamics:duct_fluid_energy_transparent");
        GameRegistry.registerTileEntity((Class)TileDuctFluid.Energy.Opaque.class, "thermaldynamics:duct_fluid_energy_opaque");
        GameRegistry.registerTileEntity((Class)TileDuctFluid.Super.Transparent.class, "thermaldynamics:duct_fluid_super_transparent");
        GameRegistry.registerTileEntity((Class)TileDuctFluid.Super.Opaque.class, "thermaldynamics:duct_fluid_super_opaque");
        GameRegistry.registerTileEntity((Class)TileDuctItem.Basic.Transparent.class, "thermaldynamics:duct_item_transparent");
        GameRegistry.registerTileEntity((Class)TileDuctItem.Basic.Opaque.class, "thermaldynamics:duct_item_opaque");
        GameRegistry.registerTileEntity((Class)TileDuctItem.Fast.Transparent.class, "thermaldynamics:duct_item_fast_transparent");
        GameRegistry.registerTileEntity((Class)TileDuctItem.Fast.Opaque.class, "thermaldynamics:duct_item_fast_opaque");
        GameRegistry.registerTileEntity((Class)TileDuctItem.Energy.Transparent.class, "thermaldynamics:duct_item_energy_transparent");
        GameRegistry.registerTileEntity((Class)TileDuctItem.Energy.Opaque.class, "thermaldynamics:duct_item_energy_opaque");
        GameRegistry.registerTileEntity((Class)TileDuctItem.EnergyFast.Transparent.class, "thermaldynamics:duct_item_energy_fast_transparent");
        GameRegistry.registerTileEntity((Class)TileDuctItem.EnergyFast.Opaque.class, "thermaldynamics:duct_item_energy_fast_opaque");
        GameRegistry.registerTileEntity((Class)TileStructuralDuct.class, "thermaldynamics:duct_structure");
        GameRegistry.registerTileEntity((Class)TileTransportDuct.class, "thermaldynamics:duct_transport_basic");
        GameRegistry.registerTileEntity((Class)TileTransportDuct.LongRange.class, "thermaldynamics:duct_transport_long_range");
        GameRegistry.registerTileEntity((Class)TileTransportDuct.Linking.class, "thermaldynamics:duct_transport_linking");
        ThermalDynamics.proxy.addIModelRegister((IModelRegister)this);
        return true;
    }
    
    public boolean initialize() {
        if (this.offset != 0) {
            return false;
        }
        PacketHandler.INSTANCE.registerPacket((Class)PacketFluid.class);
        EntityRegistry.registerModEntity(new ResourceLocation("thermaldynamics:transport"), (Class)EntityTransport.class, "transport", 0, (Object)ThermalDynamics.instance, 64, 1, true);
        MinecraftForge.EVENT_BUS.register((Object)TransportHandler.INSTANCE);
        FMLCommonHandler.instance().bus().register((Object)TransportHandler.INSTANCE);
        this.addRecipes();
        return true;
    }
    
    private void addRecipes() {
    }
    
    public static byte getWeight(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            return 0;
        }
        return stack.func_77978_p().func_74771_c("DenseType");
    }
    
    public float getSize(final IBlockState state) {
        return TDDucts.getDuct(this.offset + this.func_176201_c(state)).isLargeTube() ? 0.05f : 0.3f;
    }
    
    static {
        META = new PropertyInteger("meta", 15);
        IGNORE_RAY_TRACE = new ThreadLocal<BlockPos>();
    }
    
    public enum ConnectionType
    {
        NONE(false), 
        STRUCTURE_CLEAN, 
        DUCT, 
        CLEAN_DUCT, 
        STRUCTURE_CONNECTION, 
        TILE_CONNECTION;
        
        private final boolean renderDuct;
        public static final ConnectionType[] VALUES;
        
        private ConnectionType() {
            this(true);
        }
        
        private ConnectionType(final boolean renderDuct) {
            this.renderDuct = renderDuct;
        }
        
        public static ConnectionType getPriority(final ConnectionType a, final ConnectionType b) {
            if (a.ordinal() < b.ordinal()) {
                return b;
            }
            return a;
        }
        
        public boolean renderDuct() {
            return this.renderDuct;
        }
        
        static {
            VALUES = values();
        }
    }
}
