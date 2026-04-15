// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks;

import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nullable;
import flaxbeard.immersivepetroleum.common.CommonProxy;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.properties.PropertyDirection;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.block.properties.IProperty;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraft.client.Minecraft;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import blusunrize.immersiveengineering.common.util.inventory.IEInventoryHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.block.ITileEntityProvider;

public abstract class BlockIPTileProvider<E extends Enum<E> & IBlockEnum> extends BlockIPBase<E> implements ITileEntityProvider, IEBlockInterfaces.IColouredBlock
{
    private boolean hasColours;
    
    public BlockIPTileProvider(final String name, final Material material, final PropertyEnum<E> mainProperty, final Class<? extends ItemBlockIPBase> itemBlock, final Object... additionalProperties) {
        super(name, material, mainProperty, itemBlock, additionalProperties);
        this.hasColours = false;
    }
    
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        return super.getDrops(world, pos, state, fortune);
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null && (!(tile instanceof IEBlockInterfaces.ITileDrop) || !((IEBlockInterfaces.ITileDrop)tile).preventInventoryDrop()) && tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)) {
            final IItemHandler h = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
            if (h instanceof IEInventoryHandler) {
                for (int i = 0; i < h.getSlots(); ++i) {
                    if (h.getStackInSlot(i) != null) {
                        func_180635_a(world, pos, h.getStackInSlot(i));
                        ((IEInventoryHandler)h).setStackInSlot(i, (ItemStack)null);
                    }
                }
            }
        }
        if (tile instanceof IEBlockInterfaces.IHasDummyBlocks) {
            ((IEBlockInterfaces.IHasDummyBlocks)tile).breakDummies(pos, state);
        }
        if (tile instanceof IImmersiveConnectable && (!world.field_72995_K || !Minecraft.func_71410_x().func_71356_B())) {
            ImmersiveNetHandler.INSTANCE.clearAllConnectionsFor(Utils.toCC((Object)tile), world, !world.field_72995_K && world.func_82736_K().func_82766_b("doTileDrops"));
        }
        super.func_180663_b(world, pos, state);
        world.func_175713_t(pos);
    }
    
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity tile, final ItemStack stack) {
        if (tile instanceof IEBlockInterfaces.ITileDrop) {
            final ItemStack s = ((IEBlockInterfaces.ITileDrop)tile).getTileDrop(player, state);
            if (!s.func_190926_b()) {
                func_180635_a(world, pos, s);
                return;
            }
        }
        if (tile instanceof IEBlockInterfaces.IAdditionalDrops) {
            final Collection<ItemStack> stacks = ((IEBlockInterfaces.IAdditionalDrops)tile).getExtraDrops(player, state);
            if (stacks != null && !stacks.isEmpty()) {
                for (final ItemStack s2 : stacks) {
                    if (!s2.func_190926_b()) {
                        func_180635_a(world, pos, s2);
                    }
                }
            }
        }
        super.func_180657_a(world, player, pos, state, tile, stack);
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IEBlockInterfaces.IEntityProof) {
            return ((IEBlockInterfaces.IEntityProof)tile).canEntityDestroy(entity);
        }
        return super.canEntityDestroy(state, world, pos, entity);
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IEBlockInterfaces.ITileDrop) {
            final ItemStack s = ((IEBlockInterfaces.ITileDrop)tile).getTileDrop(player, world.func_180495_p(pos));
            if (!s.func_190926_b()) {
                return s;
            }
        }
        final Item item = Item.func_150898_a((Block)this);
        return (item == Items.field_190931_a) ? ItemStack.field_190927_a : new ItemStack(item, 1, this.func_180651_a(world.func_180495_p(pos)));
    }
    
    @Override
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int eventID, final int eventParam) {
        super.func_189539_a(state, worldIn, pos, eventID, eventParam);
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(eventID, eventParam);
    }
    
    protected EnumFacing getDefaultFacing() {
        return EnumFacing.NORTH;
    }
    
    @Override
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.func_176221_a(state, world, pos);
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IEBlockInterfaces.IAttachedIntegerProperies) {
            for (final String s : ((IEBlockInterfaces.IAttachedIntegerProperies)tile).getIntPropertyNames()) {
                state = this.applyProperty(state, (net.minecraft.block.properties.IProperty<Comparable>)((IEBlockInterfaces.IAttachedIntegerProperies)tile).getIntProperty(s), ((IEBlockInterfaces.IAttachedIntegerProperies)tile).getIntPropertyValue(s));
            }
        }
        if (tile instanceof IEBlockInterfaces.IDirectionalTile && (state.func_177227_a().contains(IEProperties.FACING_ALL) || state.func_177227_a().contains(IEProperties.FACING_HORIZONTAL))) {
            final PropertyDirection prop = state.func_177227_a().contains(IEProperties.FACING_HORIZONTAL) ? IEProperties.FACING_HORIZONTAL : IEProperties.FACING_ALL;
            state = this.applyProperty(state, (net.minecraft.block.properties.IProperty<Comparable>)prop, ((IEBlockInterfaces.IDirectionalTile)tile).getFacing());
        }
        else if (state.func_177227_a().contains(IEProperties.FACING_HORIZONTAL)) {
            state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)this.getDefaultFacing());
        }
        else if (state.func_177227_a().contains(IEProperties.FACING_ALL)) {
            state = state.func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)this.getDefaultFacing());
        }
        if (tile instanceof IEBlockInterfaces.IActiveState) {
            final IProperty boolProp = (IProperty)((IEBlockInterfaces.IActiveState)tile).getBoolProperty((Class)IEBlockInterfaces.IActiveState.class);
            if (state.func_177227_a().contains(boolProp)) {
                state = this.applyProperty(state, (net.minecraft.block.properties.IProperty<Comparable>)boolProp, ((IEBlockInterfaces.IActiveState)tile).getIsActive());
            }
        }
        if (tile instanceof IEBlockInterfaces.IDualState) {
            final IProperty boolProp = (IProperty)((IEBlockInterfaces.IDualState)tile).getBoolProperty((Class)IEBlockInterfaces.IDualState.class);
            if (state.func_177227_a().contains(boolProp)) {
                state = this.applyProperty(state, (net.minecraft.block.properties.IProperty<Comparable>)boolProp, ((IEBlockInterfaces.IDualState)tile).getIsSecondState());
            }
        }
        if (tile instanceof TileEntityMultiblockPart) {
            state = this.applyProperty(state, (net.minecraft.block.properties.IProperty<Comparable>)IEProperties.MULTIBLOCKSLAVE, ((TileEntityMultiblockPart)tile).isDummy());
        }
        else if (tile instanceof IEBlockInterfaces.IHasDummyBlocks) {
            state = this.applyProperty(state, (net.minecraft.block.properties.IProperty<Comparable>)IEProperties.MULTIBLOCKSLAVE, ((IEBlockInterfaces.IHasDummyBlocks)tile).isDummy());
        }
        if (tile instanceof IEBlockInterfaces.IMirrorAble) {
            state = this.applyProperty(state, (net.minecraft.block.properties.IProperty<Comparable>)((IEBlockInterfaces.IMirrorAble)tile).getBoolProperty((Class)IEBlockInterfaces.IMirrorAble.class), ((IEBlockInterfaces.IMirrorAble)tile).getIsMirrored());
        }
        return state;
    }
    
    public boolean rotateBlock(final World world, final BlockPos pos, final EnumFacing axis) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IEBlockInterfaces.IDirectionalTile) {
            if (!((IEBlockInterfaces.IDirectionalTile)tile).canRotate(axis)) {
                return false;
            }
            IBlockState state = world.func_180495_p(pos);
            if (state.func_177227_a().contains(IEProperties.FACING_ALL) || state.func_177227_a().contains(IEProperties.FACING_HORIZONTAL)) {
                final PropertyDirection prop = state.func_177227_a().contains(IEProperties.FACING_HORIZONTAL) ? IEProperties.FACING_HORIZONTAL : IEProperties.FACING_ALL;
                EnumFacing f = ((IEBlockInterfaces.IDirectionalTile)tile).getFacing();
                final int limit = ((IEBlockInterfaces.IDirectionalTile)tile).getFacingLimitation();
                if (limit == 0) {
                    f = EnumFacing.field_82609_l[(f.ordinal() + 1) % EnumFacing.field_82609_l.length];
                }
                else if (limit == 1) {
                    f = ((axis.func_176743_c() == EnumFacing.AxisDirection.POSITIVE) ? f.func_176732_a(axis.func_176740_k()).func_176734_d() : f.func_176732_a(axis.func_176740_k()));
                }
                else if (limit == 2 || limit == 5) {
                    f = ((axis.func_176743_c() == EnumFacing.AxisDirection.POSITIVE) ? f.func_176746_e() : f.func_176735_f());
                }
                if (f != ((IEBlockInterfaces.IDirectionalTile)tile).getFacing()) {
                    final EnumFacing old = ((IEBlockInterfaces.IDirectionalTile)tile).getFacing();
                    ((IEBlockInterfaces.IDirectionalTile)tile).setFacing(f);
                    ((IEBlockInterfaces.IDirectionalTile)tile).afterRotation(old, f);
                    state = this.applyProperty(state, (net.minecraft.block.properties.IProperty<Comparable>)prop, ((IEBlockInterfaces.IDirectionalTile)tile).getFacing());
                    world.func_175656_a(pos, state.func_177231_a((IProperty)prop));
                }
            }
        }
        return false;
    }
    
    public IBlockState getExtendedState(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.getExtendedState(state, world, pos);
        if (state instanceof IExtendedBlockState) {
            IExtendedBlockState extended = (IExtendedBlockState)state;
            final TileEntity te = world.func_175625_s(pos);
            if (te != null) {
                if (te instanceof IEBlockInterfaces.IConfigurableSides) {
                    for (int i = 0; i < 6; ++i) {
                        if (extended.getUnlistedNames().contains(IEProperties.SIDECONFIG[i])) {
                            extended = extended.withProperty((IUnlistedProperty)IEProperties.SIDECONFIG[i], (Object)((IEBlockInterfaces.IConfigurableSides)te).getSideConfig(i));
                        }
                    }
                }
                if (te instanceof IEBlockInterfaces.IAdvancedHasObjProperty) {
                    extended = extended.withProperty(Properties.AnimationProperty, (Object)((IEBlockInterfaces.IAdvancedHasObjProperty)te).getOBJState());
                }
                else if (te instanceof IEBlockInterfaces.IHasObjProperty) {
                    extended = extended.withProperty(Properties.AnimationProperty, (Object)new OBJModel.OBJState((List)((IEBlockInterfaces.IHasObjProperty)te).compileDisplayList(), true));
                }
                if (te instanceof IEBlockInterfaces.IDynamicTexture) {
                    extended = extended.withProperty(IEProperties.OBJ_TEXTURE_REMAP, (Object)((IEBlockInterfaces.IDynamicTexture)te).getTextureReplacements());
                }
                if (te instanceof IOBJModelCallback) {
                    extended = extended.withProperty(IOBJModelCallback.PROPERTY, (Object)te);
                }
                if (te.hasCapability(CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
                    extended = extended.withProperty(CapabilityShader.BLOCKSTATE_PROPERTY, te.getCapability(CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null));
                }
                if (te instanceof IEBlockInterfaces.IPropertyPassthrough && ((IExtendedBlockState)state).getUnlistedNames().contains(IEProperties.TILEENTITY_PASSTHROUGH)) {
                    extended = extended.withProperty(IEProperties.TILEENTITY_PASSTHROUGH, (Object)te);
                }
                if (te instanceof TileEntityImmersiveConnectable && ((IExtendedBlockState)state).getUnlistedNames().contains(IEProperties.CONNECTIONS)) {
                    extended = extended.withProperty((IUnlistedProperty)IEProperties.CONNECTIONS, (Object)((TileEntityImmersiveConnectable)te).genConnBlockstate());
                }
            }
            state = (IBlockState)extended;
        }
        return state;
    }
    
    @Override
    public void onIEBlockPlacedBy(final World world, final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IEBlockInterfaces.IDirectionalTile) {
            final EnumFacing f = ((IEBlockInterfaces.IDirectionalTile)tile).getFacingForPlacement(placer, pos, side, hitX, hitY, hitZ);
            ((IEBlockInterfaces.IDirectionalTile)tile).setFacing(f);
            if (tile instanceof IEBlockInterfaces.IAdvancedDirectionalTile) {
                ((IEBlockInterfaces.IAdvancedDirectionalTile)tile).onDirectionalPlacement(side, hitX, hitY, hitZ, placer);
            }
        }
        if (tile instanceof IEBlockInterfaces.IHasDummyBlocks) {
            ((IEBlockInterfaces.IHasDummyBlocks)tile).placeDummies(pos, state, side, hitX, hitY, hitZ);
        }
        if (tile instanceof IEBlockInterfaces.ITileDrop) {
            ((IEBlockInterfaces.ITileDrop)tile).readOnPlacement(placer, stack);
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack heldItem = player.func_184586_b(hand);
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IEBlockInterfaces.IConfigurableSides && Utils.isHammer(heldItem) && !world.field_72995_K) {
            final int iSide = player.func_70093_af() ? side.func_176734_d().ordinal() : side.ordinal();
            if (((IEBlockInterfaces.IConfigurableSides)tile).toggleSide(iSide, player)) {
                return true;
            }
        }
        if (tile instanceof IEBlockInterfaces.IDirectionalTile && Utils.isHammer(heldItem) && ((IEBlockInterfaces.IDirectionalTile)tile).canHammerRotate(side, hitX, hitY, hitZ, (EntityLivingBase)player) && !world.field_72995_K) {
            EnumFacing f = ((IEBlockInterfaces.IDirectionalTile)tile).getFacing();
            final int limit = ((IEBlockInterfaces.IDirectionalTile)tile).getFacingLimitation();
            if (limit == 0) {
                f = EnumFacing.field_82609_l[(f.ordinal() + 1) % EnumFacing.field_82609_l.length];
            }
            else if (limit == 1) {
                f = (player.func_70093_af() ? f.func_176732_a(side.func_176740_k()).func_176734_d() : f.func_176732_a(side.func_176740_k()));
            }
            else if (limit == 2 || limit == 5) {
                f = (player.func_70093_af() ? f.func_176735_f() : f.func_176746_e());
            }
            ((IEBlockInterfaces.IDirectionalTile)tile).setFacing(f);
            tile.func_70296_d();
            world.func_184138_a(pos, state, state, 3);
            world.func_175641_c(tile.func_174877_v(), tile.func_145838_q(), 255, 0);
            return true;
        }
        if (tile instanceof IEBlockInterfaces.IHammerInteraction && Utils.isHammer(heldItem) && !world.field_72995_K) {
            final boolean b = ((IEBlockInterfaces.IHammerInteraction)tile).hammerUseSide(side, player, hitX, hitY, hitZ);
            if (b) {
                return b;
            }
        }
        if (tile instanceof IEBlockInterfaces.IPlayerInteraction) {
            final boolean b = ((IEBlockInterfaces.IPlayerInteraction)tile).interact(side, player, hand, heldItem, hitX, hitY, hitZ);
            if (b) {
                return b;
            }
        }
        if (tile instanceof IEBlockInterfaces.IGuiTile && hand == EnumHand.MAIN_HAND && !player.func_70093_af()) {
            final TileEntity master = ((IEBlockInterfaces.IGuiTile)tile).getGuiMaster();
            if (((IEBlockInterfaces.IGuiTile)tile).canOpenGui(player)) {
                if (!world.field_72995_K && master != null) {
                    CommonProxy.openGuiForTile(player, master);
                }
                return true;
            }
        }
        return false;
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos neighbor) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof IEBlockInterfaces.INeighbourChangeTile && !tile.func_145831_w().field_72995_K) {
            ((IEBlockInterfaces.INeighbourChangeTile)tile).onNeighborBlockChange(pos);
        }
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof IEBlockInterfaces.ILightValue) {
            return ((IEBlockInterfaces.ILightValue)te).getLightValue();
        }
        return 0;
    }
    
    public BlockIPTileProvider setHasColours() {
        this.hasColours = true;
        return this;
    }
    
    public boolean hasCustomBlockColours() {
        return this.hasColours;
    }
    
    public int getRenderColour(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        if (worldIn != null && pos != null) {
            final TileEntity tile = worldIn.func_175625_s(pos);
            if (tile instanceof IEBlockInterfaces.IColouredTile) {
                return ((IEBlockInterfaces.IColouredTile)tile).getRenderColour(tintIndex);
            }
        }
        return 16777215;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (world.func_180495_p(pos).func_177230_c() != this) {
            return BlockIPTileProvider.field_185505_j;
        }
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof IEBlockInterfaces.IBlockBounds) {
            final float[] bounds = ((IEBlockInterfaces.IBlockBounds)te).getBlockBounds();
            if (bounds != null) {
                return new AxisAlignedBB((double)bounds[0], (double)bounds[1], (double)bounds[2], (double)bounds[3], (double)bounds[4], (double)bounds[5]);
            }
        }
        return super.func_185496_a(state, world, pos);
    }
    
    public void func_185477_a(final IBlockState state, final World world, final BlockPos pos, final AxisAlignedBB mask, final List<AxisAlignedBB> list, @Nullable final Entity ent, final boolean p_185477_7_) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof IEBlockInterfaces.IAdvancedCollisionBounds) {
            final List<AxisAlignedBB> bounds = ((IEBlockInterfaces.IAdvancedCollisionBounds)te).getAdvancedColisionBounds();
            if (bounds != null && !bounds.isEmpty()) {
                for (final AxisAlignedBB aabb : bounds) {
                    if (aabb != null && mask.func_72326_a(aabb)) {
                        list.add(aabb);
                    }
                }
                return;
            }
        }
        super.func_185477_a(state, world, pos, mask, (List)list, ent, p_185477_7_);
    }
    
    public RayTraceResult func_180636_a(final IBlockState state, final World world, final BlockPos pos, final Vec3d start, final Vec3d end) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof IEBlockInterfaces.IAdvancedSelectionBounds) {
            final List<AxisAlignedBB> list = ((IEBlockInterfaces.IAdvancedSelectionBounds)te).getAdvancedSelectionBounds();
            if (list != null && !list.isEmpty()) {
                for (final AxisAlignedBB aabb : list) {
                    final RayTraceResult mop = this.func_185503_a(pos, start, end, aabb.func_72317_d((double)(-pos.func_177958_n()), (double)(-pos.func_177956_o()), (double)(-pos.func_177952_p())));
                    if (mop != null) {
                        return mop;
                    }
                }
                return null;
            }
        }
        return super.func_180636_a(state, world, pos, start, end);
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof IEBlockInterfaces.IComparatorOverride) {
            return ((IEBlockInterfaces.IComparatorOverride)te).getComparatorInputOverride();
        }
        return 0;
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof IEBlockInterfaces.IRedstoneOutput) {
            return ((IEBlockInterfaces.IRedstoneOutput)te).getWeakRSOutput(blockState, side);
        }
        return 0;
    }
    
    public int func_176211_b(final IBlockState blockState, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof IEBlockInterfaces.IRedstoneOutput) {
            return ((IEBlockInterfaces.IRedstoneOutput)te).getStrongRSOutput(blockState, side);
        }
        return 0;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        return te instanceof IEBlockInterfaces.IRedstoneOutput && ((IEBlockInterfaces.IRedstoneOutput)te).canConnectRedstone(state, side);
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityIEBase) {
            ((TileEntityIEBase)te).onEntityCollision(world, entity);
        }
    }
}
