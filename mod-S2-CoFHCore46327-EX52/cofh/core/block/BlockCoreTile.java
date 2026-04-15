// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.block;

import cofh.core.util.helpers.StringHelper;
import net.minecraft.util.text.TextComponentTranslation;
import cofh.redstoneflux.api.IEnergyReceiver;
import cofh.api.tileentity.ITileInfo;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import java.util.ArrayList;
import cofh.redstoneflux.api.IEnergyHandler;
import cofh.core.util.helpers.ReconfigurableHelper;
import cofh.core.util.helpers.AugmentHelper;
import cofh.api.core.IAugmentable;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.math.RayTraceResult;
import java.util.Collection;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.block.Block;
import com.mojang.authlib.GameProfile;
import cofh.api.item.IPlacementUtilItem;
import net.minecraft.util.EnumFacing;
import cofh.api.tileentity.IReconfigurableFacing;
import cofh.core.util.helpers.RedstoneControlHelper;
import cofh.api.tileentity.IRedstoneControl;
import net.minecraft.command.ICommandSender;
import cofh.core.util.helpers.SecurityHelper;
import cofh.api.core.ISecurable;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.CoreUtils;
import net.minecraft.inventory.IInventory;
import cofh.api.tileentity.IInventoryRetainer;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import cofh.api.block.IDismantleable;
import cofh.api.block.IBlockInfo;
import cofh.core.util.core.IInitializer;

public abstract class BlockCoreTile extends BlockCore implements IInitializer, IBlockInfo, IDismantleable
{
    public BlockCoreTile(final Material material, final String modName) {
        super(material, modName);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileCore) {
            return ((TileCore)tile).getExtendedState(state, world, pos);
        }
        return state;
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileCore) {
            ((TileCore)tile).blockBroken();
        }
        if (!(tile instanceof IInventoryRetainer) || !((IInventoryRetainer)tile).retainInventory()) {
            if (tile instanceof IInventory) {
                final IInventory inv = (IInventory)tile;
                for (int i = 0; i < inv.func_70302_i_(); ++i) {
                    CoreUtils.dropItemStackIntoWorldWithVelocity(inv.func_70301_a(i), world, pos);
                }
            }
        }
        if (tile != null) {
            world.func_175713_t(pos);
        }
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return willHarvest || super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack stack) {
        super.func_180657_a(world, player, pos, state, te, stack);
        world.func_175698_g(pos);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tile = world.func_175625_s(pos);
        if (ServerHelper.isServerWorld(world) && tile instanceof ISecurable && SecurityHelper.isSecure(stack)) {
            final GameProfile stackOwner = SecurityHelper.getOwner(stack);
            if (!((ISecurable)tile).setOwner(stackOwner)) {
                if (placer instanceof ICommandSender) {
                    ((ISecurable)tile).setOwnerName(placer.func_70005_c_());
                }
            }
            ((ISecurable)tile).setAccess(SecurityHelper.getAccess(stack));
        }
        if (tile instanceof IRedstoneControl && RedstoneControlHelper.hasRSControl(stack)) {
            ((IRedstoneControl)tile).setControl(RedstoneControlHelper.getControl(stack));
        }
        if (tile instanceof IReconfigurableFacing) {
            final IReconfigurableFacing reconfig = (IReconfigurableFacing)tile;
            final EnumFacing facing = reconfig.allowYAxisFacing() ? EnumFacing.func_190914_a(pos, placer) : placer.func_174811_aO().func_176734_d();
            reconfig.setFacing(facing.ordinal(), placer.func_70093_af());
        }
        if (tile instanceof TileCore) {
            ((TileCore)tile).blockPlaced();
        }
        if (ServerHelper.isServerWorld(world)) {
            final ItemStack offhand = placer.func_184592_cb();
            if (!offhand.func_190926_b() && offhand.func_77973_b() instanceof IPlacementUtilItem) {
                ((IPlacementUtilItem)offhand.func_77973_b()).onBlockPlacement(offhand, world, pos, state, (EntityPlayer)placer);
            }
        }
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileCore) {
            ((TileCore)tile).onNeighborBlockChange();
        }
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos neighbor) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileCore) {
            ((TileCore)tile).onNeighborTileChange(neighbor);
        }
    }
    
    public float func_180647_a(final IBlockState state, final EntityPlayer player, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof ISecurable && !((ISecurable)tile).canPlayerAccess(player)) {
            return -1.0f;
        }
        return super.func_180647_a(state, player, world, pos);
    }
    
    public int func_180641_l(final IBlockState blockState, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        return (tile instanceof TileCore && tile.func_145830_o()) ? ((TileCore)tile).getComparatorInputOverride() : 0;
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        return (tile instanceof TileCore && tile.func_145830_o()) ? ((TileCore)tile).getLightValue() : super.getLightValue(state, world, pos);
    }
    
    public boolean canCreatureSpawn(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_189539_a(final IBlockState state, final World world, final BlockPos pos, final int id, final int param) {
        final TileEntity tile = world.func_175625_s(pos);
        return tile != null && tile.func_145842_c(id, param);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        drops.addAll((Collection)this.dropDelegate(this.getItemStackTag(world, pos), world, pos, fortune));
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final Item item = Item.func_150898_a((Block)this);
        if (item == Items.field_190931_a) {
            return ItemStack.field_190927_a;
        }
        final int bMeta = state.func_177230_c().func_176201_c(state);
        final ItemStack retStack = new ItemStack(item, 1, bMeta);
        retStack.func_77982_d(this.getItemStackTag((IBlockAccess)world, pos));
        return retStack;
    }
    
    public NBTTagCompound getItemStackTag(final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        NBTTagCompound retTag = new NBTTagCompound();
        if (tile instanceof TileNameable && !((TileNameable)tile).customName.isEmpty()) {
            retTag = ItemHelper.setItemStackTagName(retTag, ((TileNameable)tile).customName);
        }
        if (tile instanceof TileAugmentableSecure) {
            retTag.func_74757_a("Creative", ((TileAugmentableSecure)tile).isCreative);
            retTag.func_74774_a("Level", (byte)((TileAugmentableSecure)tile).getLevel());
            if (((TileAugmentableSecure)tile).isSecured()) {
                retTag = SecurityHelper.setItemStackTagSecure(retTag, (ISecurable)tile);
            }
        }
        if (tile instanceof IAugmentable) {
            retTag = AugmentHelper.setItemStackTagAugments(retTag, (IAugmentable)tile);
        }
        if (tile instanceof IRedstoneControl) {
            retTag = RedstoneControlHelper.setItemStackTagRS(retTag, (IRedstoneControl)tile);
        }
        if (tile instanceof TileReconfigurable) {
            retTag = ReconfigurableHelper.setItemStackTagReconfig(retTag, (TileReconfigurable)tile);
        }
        if (tile instanceof IEnergyHandler) {
            retTag.func_74768_a("Energy", ((IEnergyHandler)tile).getEnergyStored((EnumFacing)null));
        }
        return retTag;
    }
    
    public ArrayList<ItemStack> dropDelegate(final NBTTagCompound nbt, final IBlockAccess world, final BlockPos pos, final int fortune) {
        final IBlockState state = world.func_180495_p(pos);
        final int meta = state.func_177230_c().func_176201_c(state);
        final ItemStack dropBlock = new ItemStack((Block)this, 1, meta);
        if (nbt != null) {
            dropBlock.func_77982_d(nbt);
        }
        final ArrayList<ItemStack> ret = new ArrayList<ItemStack>();
        ret.add(dropBlock);
        return ret;
    }
    
    public ArrayList<ItemStack> dismantleDelegate(final NBTTagCompound nbt, final World world, final BlockPos pos, final EntityPlayer player, final boolean returnDrops, final boolean simulate) {
        final TileEntity tile = world.func_175625_s(pos);
        final IBlockState state = world.func_180495_p(pos);
        final int meta = state.func_177230_c().func_176201_c(state);
        final ArrayList<ItemStack> ret = new ArrayList<ItemStack>();
        if (state.func_177230_c() != this) {
            return ret;
        }
        final ItemStack dropBlock = new ItemStack((Block)this, 1, meta);
        if (nbt != null) {
            dropBlock.func_77982_d(nbt);
        }
        if (!simulate) {
            if (tile instanceof TileCore) {
                ((TileCore)tile).blockDismantled();
            }
            world.func_175698_g(pos);
            if (!returnDrops) {
                final float f = 0.3f;
                final double x2 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
                final double y2 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
                final double z2 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
                final EntityItem dropEntity = new EntityItem(world, pos.func_177958_n() + x2, pos.func_177956_o() + y2, pos.func_177952_p() + z2, dropBlock);
                dropEntity.func_174867_a(10);
                if (tile instanceof ISecurable && !((ISecurable)tile).getAccess().isPublic()) {
                    dropEntity.func_145797_a(player.func_70005_c_());
                }
                world.func_72838_d((Entity)dropEntity);
                if (player != null) {
                    CoreUtils.dismantleLog(player.func_70005_c_(), state.func_177230_c(), meta, pos);
                }
            }
        }
        ret.add(dropBlock);
        return ret;
    }
    
    @Override
    public void getBlockInfo(final List<ITextComponent> info, final IBlockAccess world, final BlockPos pos, final EnumFacing side, final EntityPlayer player, final boolean debug) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof ITileInfo) {
            ((ITileInfo)tile).getTileInfo(info, side, player, debug);
        }
        else if (tile instanceof IEnergyReceiver) {
            final IEnergyReceiver rec = (IEnergyReceiver)tile;
            if (rec.getMaxEnergyStored(side) <= 0) {
                return;
            }
            info.add(new TextComponentTranslation("info.cofh.energy", new Object[0]).func_150258_a(": " + StringHelper.formatNumber(rec.getEnergyStored(side)) + "/" + StringHelper.formatNumber(rec.getMaxEnergyStored(side)) + " RF"));
        }
    }
    
    @Override
    public ArrayList<ItemStack> dismantleBlock(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final boolean returnDrops) {
        return this.dismantleDelegate(this.getItemStackTag((IBlockAccess)world, pos), world, pos, player, returnDrops, false);
    }
    
    @Override
    public boolean canDismantle(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof ISecurable) {
            return ((ISecurable)tile).canPlayerAccess(player);
        }
        return !(tile instanceof TileCore) || ((TileCore)tile).canPlayerDismantle(player);
    }
    
    @Override
    public boolean preInit() {
        return false;
    }
    
    @Override
    public boolean initialize() {
        return false;
    }
}
