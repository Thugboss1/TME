// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraftforge.common.capabilities.Capability;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import java.util.Optional;
import java.util.Iterator;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.block.properties.IProperty;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.utils.helpers.ItemStackHelper;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.backend.model.BoxModel;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.util.ITickable;
import com.rwtema.extrautils2.tile.TilePower;

public class TileTransferHolder extends TilePower implements ITickable, IPipe, IDynamicHandler
{
    final Grocket[] grockets;
    public BoxModel worldModel;
    IBlockState centerPipe;
    
    public TileTransferHolder() {
        this.grockets = new Grocket[6];
        this.centerPipe = null;
    }
    
    @Nullable
    public static IBlockState getCenterPipeState(final byte b) {
        return (b == -1) ? null : BlockTransferPipe.stateBuilder.meta2states[b];
    }
    
    public void addGrocket(final EntityPlayer player, final Grocket grocket, final EnumFacing facing) {
        this.loadGrocket(grocket, facing.ordinal());
        if (player != null) {
            grocket.onPlaced(player);
        }
        grocket.validate();
        this.markForUpdate();
    }
    
    public void loadGrocket(final Grocket grocket, final int ordinal) {
        this.grockets[ordinal] = grocket;
        grocket.holder = this;
        grocket.side = EnumFacing.values()[ordinal];
    }
    
    public void func_73660_a() {
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return;
        }
        boolean shouldStay = this.centerPipe != null;
        for (final Grocket grocket : this.grockets) {
            if (grocket != null) {
                grocket.func_73660_a();
                shouldStay = true;
            }
        }
        if (!shouldStay) {
            this.field_145850_b.func_175698_g(this.field_174879_c);
        }
    }
    
    protected Iterable<ItemStack> getDropHandler() {
        return null;
    }
    
    @Override
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final RayTraceResult rayTrace = PlayerHelper.rayTrace(playerIn);
        if (rayTrace == null) {
            return false;
        }
        int subHit = rayTrace.subHit;
        if (subHit < 6) {
            if (!ItemStackHelper.holdingWrench(playerIn)) {
                return false;
            }
            if (subHit < 0) {
                subHit = side.ordinal();
            }
            final EnumFacing facing = EnumFacing.values()[subHit];
            final BlockPos offset = pos.func_177972_a(facing);
            if (!TransferHelper.isInputtingPipe((IBlockAccess)worldIn, offset, facing.func_176734_d()) && !TransferHelper.hasValidCapability((IBlockAccess)worldIn, offset, facing.func_176734_d())) {
                return false;
            }
            this.centerPipe = this.centerPipe.func_177231_a((IProperty)BlockTransferPipe.SIDE_BLOCKED.get(facing));
            this.markForUpdate();
            return true;
        }
        else {
            subHit %= 6;
            final Grocket grocket = this.grockets[subHit];
            if (grocket == null) {
                return false;
            }
            if (ItemStackHelper.holdingWrench(playerIn) && playerIn.func_70093_af()) {
                grocket.invalidate();
                for (final ItemStack itemStack : grocket.getDrops()) {
                    if (StackHelper.isNonNull(itemStack)) {
                        Block.func_180635_a(worldIn, pos, itemStack);
                    }
                }
                this.grockets[subHit] = null;
                for (final Grocket g : this.grockets) {
                    if (g != null) {
                        this.markForUpdate();
                        return true;
                    }
                }
                IBlockState centerPipe = this.centerPipe;
                if (centerPipe == null) {
                    centerPipe = Blocks.field_150350_a.func_176223_P();
                }
                worldIn.func_175656_a(pos, centerPipe);
                return true;
            }
            return grocket.onActivated(playerIn, side, hitX, hitY, hitZ);
        }
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    public Optional<ItemStack> getPickBlock(final EntityPlayer player, final RayTraceResult target) {
        if (player == null) {
            return null;
        }
        final RayTraceResult rayTrace = PlayerHelper.rayTrace(player);
        if (rayTrace == null) {
            return Optional.empty();
        }
        int subHit = rayTrace.subHit;
        if (subHit < 6) {
            return Optional.of(XU2Entries.pipe.newStack());
        }
        subHit %= 6;
        final Grocket grocket = this.grockets[subHit];
        if (grocket == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(grocket.getBaseDrop());
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74774_a("CenterPipeState", this.getCenterPipeIndex());
        for (int i = 0; i < 6; ++i) {
            final Grocket grocket = this.grockets[i];
            final NBTTagCompound subTag = new NBTTagCompound();
            if (grocket != null) {
                grocket.writeToNBT(subTag);
                nbt.func_74768_a("Type_" + i, grocket.getType().ordinal());
                nbt.func_74782_a("Grocket_" + i, (NBTBase)subTag);
            }
        }
        return nbt;
    }
    
    public byte getCenterPipeIndex() {
        return (byte)((this.centerPipe == null) ? -1 : ((byte)BlockTransferPipe.stateBuilder.states2meta.get((Object)this.centerPipe)));
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        final byte b = nbt.func_74771_c("CenterPipeState");
        this.centerPipe = getCenterPipeState(b);
        for (int i = 0; i < 6; ++i) {
            final String key = "Grocket_" + i;
            if (nbt.func_150297_b(key, 10)) {
                final String typeKey = "Type_" + i;
                final int type = nbt.func_150297_b(typeKey, 3) ? nbt.func_74762_e(typeKey) : nbt.func_74762_e("Type");
                if (type < 0 || type >= GrocketType.values().length) {
                    this.grockets[i] = null;
                }
                else {
                    final NBTTagCompound tag = nbt.func_74775_l(key);
                    final Grocket grocket = GrocketType.values()[type].create();
                    this.loadGrocket(grocket, i);
                    grocket.readFromNBT(tag);
                }
            }
            else {
                this.grockets[i] = null;
            }
        }
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        super.addToDescriptionPacket(packet);
        packet.writeByte(this.getCenterPipeIndex());
        int mask = 0;
        for (int i = 0; i < 6; ++i) {
            if (this.grockets[i] != null) {
                mask |= 1 << i;
            }
        }
        packet.writeByte(mask);
        for (final Grocket grocket : this.grockets) {
            if (grocket != null) {
                packet.writeInt(grocket.getType().ordinal());
            }
        }
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        if (facing == null) {
            return false;
        }
        final Grocket grocket = this.grockets[facing.ordinal()];
        return grocket != null && grocket.getCapability(capability) != null;
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (facing == null) {
            return null;
        }
        final Grocket grocket = this.grockets[facing.ordinal()];
        return (grocket != null) ? grocket.getCapability(capability) : null;
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        if (!this.field_145850_b.field_72995_K) {
            return;
        }
        super.handleDescriptionPacket(packet);
        this.centerPipe = getCenterPipeState(packet.readByte());
        final int mask = packet.readUnsignedByte();
        for (int i = 0; i < 6; ++i) {
            if ((mask & 1 << i) != 0x0) {
                this.loadGrocket(GrocketType.values()[packet.readInt()].create(), i);
            }
            else {
                this.grockets[i] = null;
            }
        }
        this.markForUpdate();
    }
    
    public boolean canInput(final IBlockAccess world, final BlockPos pos, final EnumFacing dir) {
        return this.centerPipe != null;
    }
    
    public boolean canOutput(final IBlockAccess world, final BlockPos pos, final EnumFacing dir, final IBuffer buffer) {
        if (this.centerPipe != null && BlockTransferPipe.isUnblocked(this.centerPipe, dir)) {
            final Grocket grocket = this.grockets[dir.ordinal()];
            if (grocket != null) {
                if (grocket.blockPipeConnection()) {
                    return false;
                }
                if (buffer != null && grocket.shouldBlock(buffer)) {
                    return false;
                }
            }
            return TransferHelper.isInputtingPipe(world, pos.func_177972_a(dir), dir.func_176734_d());
        }
        return false;
    }
    
    public boolean canOutputTile(final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        if (this.centerPipe == null || !BlockTransferPipe.isUnblocked(this.centerPipe, side)) {
            return false;
        }
        final TileEntity tileEntity = world.func_175625_s(pos.func_177972_a(side));
        final Grocket grocket = this.grockets[side.ordinal()];
        if (grocket != null && grocket.blockTileConnection()) {
            return false;
        }
        for (final CapGetter<?> cap : CapGetter.caps) {
            if (grocket != null && grocket.hasInterface(tileEntity, cap)) {
                return true;
            }
        }
        if (tileEntity == null) {
            return false;
        }
        for (final CapGetter<?> cap : CapGetter.caps) {
            if (cap.hasInterface((ICapabilityProvider)tileEntity, side.func_176734_d())) {
                return true;
            }
        }
        return false;
    }
    
    public <T> boolean hasCapability(final IBlockAccess world, final BlockPos pos, final EnumFacing side, final CapGetter<T> capability) {
        if (this.centerPipe == null || !BlockTransferPipe.isUnblocked(this.centerPipe, side)) {
            return false;
        }
        final TileEntity tileEntity = world.func_175625_s(pos.func_177972_a(side));
        final Grocket grocket = this.grockets[side.ordinal()];
        if (grocket != null) {
            return grocket.hasInterface(tileEntity, capability);
        }
        return tileEntity != null && capability.hasInterface((ICapabilityProvider)tileEntity, side.func_176734_d());
    }
    
    public <T> T getCapability(final IBlockAccess world, final BlockPos pos, final EnumFacing side, final CapGetter<T> capability) {
        if (this.centerPipe == null || !BlockTransferPipe.isUnblocked(this.centerPipe, side)) {
            return null;
        }
        final TileEntity tileEntity = world.func_175625_s(pos.func_177972_a(side));
        if (tileEntity == null) {
            return null;
        }
        final Grocket grocket = this.grockets[side.ordinal()];
        if (grocket == null) {
            return capability.getInterface((ICapabilityProvider)tileEntity, side.func_176734_d());
        }
        if (grocket.blockTileConnection()) {
            return null;
        }
        return grocket.getInterface(tileEntity, capability);
    }
    
    public boolean shouldTileConnectionShowNozzle(final IBlockAccess world, final BlockPos pos, final EnumFacing facing) {
        final Grocket grocket = this.grockets[facing.ordinal()];
        return grocket == null || grocket.shouldPipeHaveNozzle(facing);
    }
    
    public boolean mayHavePriorities() {
        for (final Grocket grocket : this.grockets) {
            if (grocket != null && grocket.getPriority() != GrocketPipeFilter.Priority.NORMAL) {
                return true;
            }
        }
        return false;
    }
    
    public GrocketPipeFilter.Priority getPriority(final IBlockAccess world, final BlockPos pos, final EnumFacing facing) {
        final Grocket grocket = this.grockets[facing.ordinal()];
        if (grocket == null) {
            return GrocketPipeFilter.Priority.NORMAL;
        }
        return grocket.getPriority();
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        for (final Grocket grocket : this.grockets) {
            if (grocket != null) {
                grocket.invalidate();
            }
        }
    }
    
    @Override
    public void onChunkUnload() {
        super.onChunkUnload();
        for (final Grocket grocket : this.grockets) {
            if (grocket != null) {
                grocket.invalidate();
            }
        }
    }
    
    @Override
    public void onLoad() {
        super.onLoad();
        for (final Grocket grocket : this.grockets) {
            if (grocket != null) {
                grocket.validate();
            }
        }
    }
    
    public void openGui(final EntityPlayer player, final Grocket grocket) {
        this.openGui(player, grocket.side);
    }
    
    public void openGui(final EntityPlayer player, final EnumFacing side) {
        this.openGUI(player, side.ordinal());
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (ID < 0 || ID >= 6) {
            return null;
        }
        final Grocket grocket = this.grockets[ID];
        if (grocket instanceof IDynamicHandler) {
            return ((IDynamicHandler)grocket).getDynamicContainer(ID, player, world, x, y, z);
        }
        return null;
    }
    
    public float getPower() {
        float t = Float.NaN;
        for (final Grocket grocket : this.grockets) {
            if (grocket != null) {
                final float power = grocket.getPower();
                if (!Float.isNaN(power)) {
                    if (Float.isNaN(t)) {
                        t = 0.0f;
                    }
                    t += power;
                }
            }
        }
        return t;
    }
}
