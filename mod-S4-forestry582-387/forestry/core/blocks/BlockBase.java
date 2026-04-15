// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import forestry.api.core.ITextureManager;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.util.Rotation;
import net.minecraft.util.Mirror;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import forestry.core.render.MachineStateMapper;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import com.mojang.authlib.GameProfile;
import forestry.core.owner.IOwnerHandler;
import forestry.core.owner.IOwnedTile;
import net.minecraft.entity.EntityLivingBase;
import forestry.core.circuits.ISocketable;
import forestry.core.tiles.TileForestry;
import forestry.core.utils.InventoryUtil;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidUtil;
import forestry.core.tiles.TileUtil;
import forestry.core.tiles.TileBase;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import forestry.core.render.MachineParticleCallback;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import forestry.core.render.ParticleHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.PropertyEnum;
import forestry.api.core.IStateMapperRegister;
import forestry.api.core.ISpriteRegister;
import forestry.api.core.IItemModelRegister;
import net.minecraft.util.IStringSerializable;

public class BlockBase<P extends Enum<P> & IBlockType & IStringSerializable> extends BlockForestry implements IItemModelRegister, ISpriteRegister, IStateMapperRegister, IBlockRotatable
{
    public static final PropertyEnum<EnumFacing> FACING;
    private final boolean hasTESR;
    private final boolean hasCustom;
    public final P blockType;
    private final ParticleHelper.Callback particleCallback;
    
    public BlockBase(final P blockType, final Material material) {
        super(material);
        this.blockType = blockType;
        blockType.getMachineProperties().setBlock(this);
        this.hasTESR = (blockType instanceof IBlockTypeTesr);
        this.hasCustom = (blockType instanceof IBlockTypeCustom);
        this.field_149786_r = ((!this.hasTESR && !this.hasCustom) ? 255 : 0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBase.FACING, (Comparable)EnumFacing.NORTH));
        this.particleCallback = new MachineParticleCallback<Object>(this, blockType);
    }
    
    public BlockBase(final P blockType) {
        this(blockType, Material.field_151573_f);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return !this.hasTESR && !this.hasCustom;
    }
    
    public boolean func_149721_r(final IBlockState state) {
        return !this.hasTESR && !this.hasCustom;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        if (this.hasTESR) {
            return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
        }
        return EnumBlockRenderType.MODEL;
    }
    
    private IMachineProperties getDefinition() {
        return this.blockType.getMachineProperties();
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        final IMachineProperties definition = this.getDefinition();
        return definition.getBoundingBox(worldIn, pos, blockState);
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB func_180640_a(final IBlockState state, final World worldIn, final BlockPos pos) {
        final IMachineProperties definition = this.getDefinition();
        return definition.getBoundingBox((IBlockAccess)worldIn, pos, state).func_186670_a(pos);
    }
    
    public RayTraceResult func_180636_a(final IBlockState blockState, final World worldIn, final BlockPos pos, final Vec3d start, final Vec3d end) {
        final IMachineProperties definition = this.getDefinition();
        return definition.collisionRayTrace(worldIn, pos, blockState, start, end);
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        return this.getDefinition().createTileEntity();
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileBase tile = TileUtil.getTile((IBlockAccess)worldIn, pos, TileBase.class);
        if (tile == null || !TileUtil.isUsableByPlayer(playerIn, tile)) {
            return false;
        }
        final ItemStack heldItem = playerIn.func_184586_b(hand);
        if (!playerIn.func_70093_af() && FluidUtil.interactWithFluidHandler(playerIn, hand, worldIn, pos, facing)) {
            return true;
        }
        if (!worldIn.field_72995_K) {
            tile.openGui(playerIn, heldItem);
        }
        return true;
    }
    
    @Override
    public void rotateAfterPlacement(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        final IBlockState state = world.func_180495_p(pos);
        final EnumFacing facing = this.getPlacementRotation(player, world, pos, side);
        world.func_175656_a(pos, state.func_177226_a((IProperty)BlockBase.FACING, (Comparable)facing));
    }
    
    protected EnumFacing getPlacementRotation(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        final int l = MathHelper.func_76128_c(player.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
        if (l == 1) {
            return EnumFacing.EAST;
        }
        if (l == 2) {
            return EnumFacing.SOUTH;
        }
        if (l == 3) {
            return EnumFacing.WEST;
        }
        return EnumFacing.NORTH;
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        if (world.field_72995_K) {
            return;
        }
        final TileEntity tile = TileUtil.getTile((IBlockAccess)world, pos);
        if (tile instanceof IInventory) {
            final IInventory inventory = (IInventory)tile;
            InventoryUtil.dropInventory(inventory, world, pos);
        }
        if (tile instanceof TileForestry) {
            ((TileForestry)tile).onRemoval();
        }
        if (tile instanceof ISocketable) {
            InventoryUtil.dropSockets((ISocketable)tile, tile.func_145831_w(), tile.func_174877_v());
        }
        super.func_180663_b(world, pos, state);
    }
    
    @Override
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        if (world.field_72995_K) {
            return;
        }
        if (placer instanceof EntityPlayer) {
            TileUtil.actOnTile((IBlockAccess)world, pos, IOwnedTile.class, tile -> {
                final IOwnerHandler ownerHandler = tile.getOwnerHandler();
                final EntityPlayer player = (EntityPlayer)placer;
                final GameProfile gameProfile = player.func_146103_bH();
                ownerHandler.setOwner(gameProfile);
            });
        }
    }
    
    public void init() {
        this.blockType.getMachineProperties().registerTileEntity();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModel(final Item item, final IModelManager manager) {
        this.blockType.getMachineProperties().registerModel(item, manager);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerStateMapper() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new MachineStateMapper(this.blockType));
    }
    
    public boolean func_149686_d(final IBlockState state) {
        final IMachineProperties definition = this.getDefinition();
        return definition.isFullCube(state);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBase.FACING });
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBase.FACING, (Comparable)EnumFacing.func_82600_a(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockBase.FACING)).func_176745_a();
    }
    
    public BlockStateContainer func_176194_O() {
        return this.field_176227_L;
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirrorIn) {
        return super.func_185471_a(state, mirrorIn);
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockBase.FACING);
        return state.func_177226_a((IProperty)BlockBase.FACING, (Comparable)rot.func_185831_a(facing));
    }
    
    public boolean func_149710_n(final IBlockState state) {
        return this.hasTESR;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addHitEffects(final IBlockState state, final World world, final RayTraceResult target, final ParticleManager effectRenderer) {
        return this.blockType.getMachineProperties() instanceof IMachinePropertiesTesr && ParticleHelper.addBlockHitEffects(world, target.func_178782_a(), target.field_178784_b, effectRenderer, this.particleCallback);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addDestroyEffects(final World world, final BlockPos pos, final ParticleManager effectRenderer) {
        if (this.blockType.getMachineProperties() instanceof IMachinePropertiesTesr) {
            final IBlockState blockState = world.func_180495_p(pos);
            return ParticleHelper.addDestroyEffects(world, this, blockState, pos, effectRenderer, this.particleCallback);
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerSprites(final ITextureManager manager) {
        final IMachineProperties<?> machineProperties = this.blockType.getMachineProperties();
        if (machineProperties instanceof IMachinePropertiesTesr) {
            final TextureMap textureMapBlocks = Minecraft.func_71410_x().func_147117_R();
            final String particleTextureLocation = ((IMachinePropertiesTesr)machineProperties).getParticleTextureLocation();
            textureMapBlocks.func_174942_a(new ResourceLocation(particleTextureLocation));
        }
    }
    
    static {
        FACING = PropertyEnum.func_177706_a("facing", (Class)EnumFacing.class, (Enum[])new EnumFacing[] { EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.DOWN, EnumFacing.UP });
    }
}
