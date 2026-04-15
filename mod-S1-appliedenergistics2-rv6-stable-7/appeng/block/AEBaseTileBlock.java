// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block;

import appeng.helpers.ICustomCollision;
import appeng.api.util.IOrientable;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.implementations.items.MemoryCardMessages;
import appeng.block.networking.BlockCableBus;
import appeng.api.implementations.items.IMemoryCard;
import com.google.common.collect.Lists;
import appeng.util.SettingsFrom;
import appeng.tile.storage.TileSkyChest;
import appeng.tile.networking.TileCableBus;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.util.AEColor;
import appeng.api.implementations.tiles.IColorableTile;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.EnumFacing;
import appeng.util.Platform;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nullable;
import appeng.tile.AEBaseInvTile;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import javax.annotation.Nonnull;
import appeng.tile.AEBaseTile;
import net.minecraft.block.ITileEntityProvider;

public abstract class AEBaseTileBlock extends AEBaseBlock implements ITileEntityProvider
{
    @Nonnull
    private Class<? extends AEBaseTile> tileEntityType;
    public static final UnlistedDirection FORWARD;
    public static final UnlistedDirection UP;
    
    public AEBaseTileBlock(final Material mat) {
        super(mat);
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (!(state instanceof IExtendedBlockState)) {
            return state;
        }
        final AEBaseTile tile = this.getTileEntity(world, pos);
        if (tile == null) {
            return state;
        }
        final IExtendedBlockState extState = (IExtendedBlockState)state;
        return (IBlockState)extState.withProperty((IUnlistedProperty)AEBaseTileBlock.FORWARD, (Object)tile.getForward()).withProperty((IUnlistedProperty)AEBaseTileBlock.UP, (Object)tile.getUp());
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, this.getAEStates(), new IUnlistedProperty[] { (IUnlistedProperty)AEBaseTileBlock.FORWARD, (IUnlistedProperty)AEBaseTileBlock.UP });
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    public void setTileEntity(final Class<? extends AEBaseTile> c) {
        this.tileEntityType = c;
        this.setInventory(AEBaseInvTile.class.isAssignableFrom(c));
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return this.hasBlockTileEntity();
    }
    
    private boolean hasBlockTileEntity() {
        return this.tileEntityType != null;
    }
    
    public Class<? extends AEBaseTile> getTileEntityClass() {
        return this.tileEntityType;
    }
    
    @Nullable
    public <T extends AEBaseTile> T getTileEntity(final IBlockAccess w, final int x, final int y, final int z) {
        return this.getTileEntity(w, new BlockPos(x, y, z));
    }
    
    @Nullable
    public <T extends AEBaseTile> T getTileEntity(final IBlockAccess w, final BlockPos pos) {
        if (!this.hasBlockTileEntity()) {
            return null;
        }
        final TileEntity te = w.func_175625_s(pos);
        if (this.tileEntityType.isInstance(te)) {
            return (T)te;
        }
        return null;
    }
    
    public final TileEntity func_149915_a(final World var1, final int var2) {
        if (this.hasBlockTileEntity()) {
            try {
                return (TileEntity)this.tileEntityType.newInstance();
            }
            catch (final InstantiationException e) {
                throw new IllegalStateException("Failed to create a new instance of an illegal class " + this.tileEntityType, e);
            }
            catch (final IllegalAccessException e2) {
                throw new IllegalStateException("Failed to create a new instance of " + this.tileEntityType + ", because lack of permissions", e2);
            }
        }
        return null;
    }
    
    public void func_180663_b(final World w, final BlockPos pos, final IBlockState state) {
        final AEBaseTile te = this.getTileEntity((IBlockAccess)w, pos);
        if (te != null) {
            final ArrayList<ItemStack> drops = new ArrayList<ItemStack>();
            if (te.dropItems()) {
                te.getDrops(w, pos, drops);
            }
            else {
                te.getNoDrops(w, pos, drops);
            }
            Platform.spawnDrops(w, pos, drops);
        }
        super.func_180663_b(w, pos, state);
    }
    
    @Override
    public final EnumFacing[] getValidRotations(final World w, final BlockPos pos) {
        final AEBaseTile obj = this.getTileEntity((IBlockAccess)w, pos);
        if (obj != null && obj.canBeRotated()) {
            return EnumFacing.field_82609_l;
        }
        return super.getValidRotations(w, pos);
    }
    
    public boolean recolorBlock(final World world, final BlockPos pos, final EnumFacing side, final EnumDyeColor color) {
        final TileEntity te = this.getTileEntity((IBlockAccess)world, pos);
        if (!(te instanceof IColorableTile)) {
            return super.recolorBlock(world, pos, side, color);
        }
        final IColorableTile ct = (IColorableTile)te;
        final AEColor c = ct.getColor();
        final AEColor newColor = AEColor.values()[color.func_176765_a()];
        if (c != newColor) {
            ct.recolourBlock(side, newColor, null);
            return true;
        }
        return false;
    }
    
    @Override
    public int func_180641_l(final IBlockState state, final World w, final BlockPos pos) {
        final TileEntity te = this.getTileEntity((IBlockAccess)w, pos);
        if (te instanceof AEBaseInvTile) {
            final AEBaseInvTile invTile = (AEBaseInvTile)te;
            if (invTile.getInternalInventory().getSlots() > 0) {
                return ItemHandlerHelper.calcRedstoneFromInventory(invTile.getInternalInventory());
            }
        }
        return 0;
    }
    
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int eventID, final int eventParam) {
        super.func_189539_a(state, worldIn, pos, eventID, eventParam);
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(eventID, eventParam);
    }
    
    public void func_180633_a(final World w, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack is) {
        if (is.func_82837_s()) {
            final TileEntity te = this.getTileEntity((IBlockAccess)w, pos);
            if (te instanceof AEBaseTile) {
                ((AEBaseTile)w.func_175625_s(pos)).setName(is.func_82833_r());
            }
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (player != null && !player.func_184586_b(hand).func_190926_b()) {
            final ItemStack heldItem = player.func_184586_b(hand);
            if (Platform.isWrench(player, heldItem, pos) && player.func_70093_af()) {
                final IBlockState blockState = world.func_180495_p(pos);
                final Block block = blockState.func_177230_c();
                if (block == null) {
                    return false;
                }
                final AEBaseTile tile = this.getTileEntity((IBlockAccess)world, pos);
                if (tile == null) {
                    return false;
                }
                if (tile instanceof TileCableBus || tile instanceof TileSkyChest) {
                    return false;
                }
                final ItemStack[] itemDropCandidates = Platform.getBlockDrops(world, pos);
                final ItemStack op = new ItemStack((Block)this);
                for (final ItemStack ol : itemDropCandidates) {
                    if (Platform.itemComparisons().isEqualItemType(ol, op)) {
                        final NBTTagCompound tag = tile.downloadSettings(SettingsFrom.DISMANTLE_ITEM);
                        if (tag != null) {
                            ol.func_77982_d(tag);
                        }
                    }
                }
                if (block.removedByPlayer(blockState, world, pos, player, false)) {
                    final List<ItemStack> itemsToDrop = Lists.newArrayList((Object[])itemDropCandidates);
                    Platform.spawnDrops(world, pos, itemsToDrop);
                    world.func_175698_g(pos);
                }
                return false;
            }
            else if (heldItem.func_77973_b() instanceof IMemoryCard && !(this instanceof BlockCableBus)) {
                final IMemoryCard memoryCard = (IMemoryCard)heldItem.func_77973_b();
                final AEBaseTile tileEntity = this.getTileEntity((IBlockAccess)world, pos);
                if (tileEntity == null) {
                    return false;
                }
                final String name = this.func_149739_a();
                if (player.func_70093_af()) {
                    final NBTTagCompound data = tileEntity.downloadSettings(SettingsFrom.MEMORY_CARD);
                    if (data != null) {
                        memoryCard.setMemoryCardContents(heldItem, name, data);
                        memoryCard.notifyUser(player, MemoryCardMessages.SETTINGS_SAVED);
                    }
                }
                else {
                    final String savedName = memoryCard.getSettingsName(heldItem);
                    final NBTTagCompound data2 = memoryCard.getData(heldItem);
                    if (this.func_149739_a().equals(savedName)) {
                        tileEntity.uploadSettings(SettingsFrom.MEMORY_CARD, data2);
                        memoryCard.notifyUser(player, MemoryCardMessages.SETTINGS_LOADED);
                    }
                    else {
                        memoryCard.notifyUser(player, MemoryCardMessages.INVALID_MACHINE);
                    }
                }
                return true;
            }
        }
        return this.onActivated(world, pos, player, hand, player.func_184586_b(hand), facing, hitX, hitY, hitZ);
    }
    
    public IOrientable getOrientable(final IBlockAccess w, final BlockPos pos) {
        return this.getTileEntity(w, pos);
    }
    
    public ICustomCollision getCustomCollision(final World w, final BlockPos pos) {
        final AEBaseTile te = this.getTileEntity((IBlockAccess)w, pos);
        if (te instanceof ICustomCollision) {
            return (ICustomCollision)te;
        }
        return super.getCustomCollision(w, pos);
    }
    
    static {
        FORWARD = new UnlistedDirection("forward");
        UP = new UnlistedDirection("up");
    }
}
