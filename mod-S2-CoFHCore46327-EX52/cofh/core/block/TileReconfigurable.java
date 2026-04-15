// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.block;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.BlockHelper;
import cofh.core.util.helpers.ReconfigurableHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import cofh.core.render.ISidedTexture;
import net.minecraft.inventory.ISidedInventory;
import cofh.api.tileentity.IReconfigurableSides;
import cofh.api.tileentity.IReconfigurableFacing;

public abstract class TileReconfigurable extends TileInventory implements IReconfigurableFacing, IReconfigurableSides, ISidedInventory, ISidedTexture
{
    protected SideConfig sideConfig;
    protected SlotConfig slotConfig;
    protected byte facing;
    public byte[] sideCache;
    public int[] allSlots;
    
    public TileReconfigurable() {
        this.facing = 3;
        this.sideCache = new byte[] { 0, 0, 0, 0, 0, 0 };
        this.allSlots = new int[0];
    }
    
    protected boolean readPortableTagInternal(final EntityPlayer player, final NBTTagCompound tag) {
        final int storedFacing = ReconfigurableHelper.getFacingFromNBT(tag);
        final byte[] storedSideCache = ReconfigurableHelper.getSideCacheFromNBT(tag, this.getDefaultSides());
        this.sideCache[0] = storedSideCache[0];
        this.sideCache[1] = storedSideCache[1];
        this.sideCache[this.facing] = storedSideCache[storedFacing];
        this.sideCache[BlockHelper.getLeftSide(this.facing)] = storedSideCache[BlockHelper.getLeftSide(storedFacing)];
        this.sideCache[BlockHelper.getRightSide(this.facing)] = storedSideCache[BlockHelper.getRightSide(storedFacing)];
        this.sideCache[BlockHelper.getOppositeSide(this.facing)] = storedSideCache[BlockHelper.getOppositeSide(storedFacing)];
        for (int i = 0; i < 6; ++i) {
            if (this.sideCache[i] >= this.getNumConfig(i)) {
                this.sideCache[i] = 0;
            }
        }
        if (this.hasAutoInput) {
            this.enableAutoInput = tag.func_74767_n("EnableIn");
        }
        if (this.hasAutoOutput) {
            this.enableAutoOutput = tag.func_74767_n("EnableOut");
        }
        if (this.hasRedstoneControl) {
            super.readPortableTagInternal(player, tag);
        }
        return true;
    }
    
    protected boolean writePortableTagInternal(final EntityPlayer player, final NBTTagCompound tag) {
        ReconfigurableHelper.setItemStackTagReconfig(tag, this);
        tag.func_74757_a("EnableIn", this.enableAutoInput);
        tag.func_74757_a("EnableOut", this.enableAutoOutput);
        return super.writePortableTagInternal(player, tag);
    }
    
    public boolean onWrench(final EntityPlayer player, final EnumFacing side) {
        return this.rotateBlock();
    }
    
    public byte[] getDefaultSides() {
        return this.sideConfig.defaultSides.clone();
    }
    
    public void setDefaultSides() {
        this.sideCache = this.getDefaultSides();
    }
    
    public void createAllSlots(final int size) {
        this.allSlots = new int[size];
        for (int i = 0; i < size; ++i) {
            this.allSlots[i] = i;
        }
    }
    
    public final boolean hasSideType(final int type) {
        for (int i = 0; i < 6; ++i) {
            if (this.sideConfig.sideTypes[this.sideCache[i]] == type) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.facing = ReconfigurableHelper.getFacingFromNBT(nbt);
        this.sideCache = ReconfigurableHelper.getSideCacheFromNBT(nbt, this.getDefaultSides());
        for (int i = 0; i < 6; ++i) {
            if (this.sideCache[i] >= this.getNumConfig(i)) {
                this.sideCache[i] = 0;
            }
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74774_a("Facing", this.facing);
        nbt.func_74773_a("SideCache", this.sideCache);
        return nbt;
    }
    
    public PacketBase getConfigPacket() {
        final PacketBase payload = super.getConfigPacket();
        payload.addByteArray(this.sideCache);
        return payload;
    }
    
    protected void handleConfigPacket(final PacketBase payload) {
        super.handleConfigPacket(payload);
        payload.getByteArray(this.sideCache);
        for (int i = 0; i < 6; ++i) {
            if (this.sideCache[i] >= this.getNumConfig(i)) {
                this.sideCache[i] = 0;
            }
        }
        this.callBlockUpdate();
        this.callNeighborTileChange();
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addByteArray(this.sideCache);
        payload.addByte(this.facing);
        return payload;
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        payload.getByteArray(this.sideCache);
        for (int i = 0; i < 6; ++i) {
            if (this.sideCache[i] >= this.getNumConfig(i)) {
                this.sideCache[i] = 0;
            }
        }
        this.facing = payload.getByte();
        this.callNeighborTileChange();
    }
    
    @Override
    public final int getFacing() {
        return this.facing;
    }
    
    @Override
    public boolean allowYAxisFacing() {
        return false;
    }
    
    @Override
    public boolean rotateBlock() {
        if (this.allowYAxisFacing()) {
            final byte[] tempCache = new byte[6];
            switch (this.facing) {
                case 0: {
                    for (int i = 0; i < 6; ++i) {
                        tempCache[i] = this.sideCache[BlockHelper.INVERT_AROUND_X[i]];
                    }
                    break;
                }
                case 1: {
                    for (int i = 0; i < 6; ++i) {
                        tempCache[i] = this.sideCache[BlockHelper.ROTATE_CLOCK_X[i]];
                    }
                    break;
                }
                case 2: {
                    for (int i = 0; i < 6; ++i) {
                        tempCache[i] = this.sideCache[BlockHelper.INVERT_AROUND_Y[i]];
                    }
                    break;
                }
                case 3: {
                    for (int i = 0; i < 6; ++i) {
                        tempCache[i] = this.sideCache[BlockHelper.ROTATE_CLOCK_Y[i]];
                    }
                    break;
                }
                case 4: {
                    for (int i = 0; i < 6; ++i) {
                        tempCache[i] = this.sideCache[BlockHelper.INVERT_AROUND_Z[i]];
                    }
                    break;
                }
                case 5: {
                    for (int i = 0; i < 6; ++i) {
                        tempCache[i] = this.sideCache[BlockHelper.ROTATE_CLOCK_Z[i]];
                    }
                    break;
                }
            }
            this.sideCache = tempCache.clone();
            ++this.facing;
            this.facing %= 6;
            this.markChunkDirty();
            this.sendTilePacket(Side.CLIENT);
            return true;
        }
        final byte[] tempCache = new byte[6];
        for (int i = 0; i < 6; ++i) {
            tempCache[i] = this.sideCache[BlockHelper.ROTATE_CLOCK_Y[i]];
        }
        this.sideCache = tempCache.clone();
        this.facing = BlockHelper.SIDE_LEFT[this.facing];
        this.markChunkDirty();
        this.sendTilePacket(Side.CLIENT);
        return true;
    }
    
    @Override
    public boolean setFacing(final int side, final boolean alternate) {
        if (side < 0 || side > 5) {
            return false;
        }
        if (!this.allowYAxisFacing() && side < 2) {
            return false;
        }
        this.facing = (byte)side;
        this.markChunkDirty();
        this.sendTilePacket(Side.CLIENT);
        return true;
    }
    
    @Override
    public boolean decrSide(final int side) {
        if (side == this.facing) {
            return false;
        }
        final byte[] sideCache = this.sideCache;
        sideCache[side] += (byte)(this.getNumConfig(side) - 1);
        final byte[] sideCache2 = this.sideCache;
        sideCache2[side] %= (byte)this.getNumConfig(side);
        this.sendConfigPacket();
        return true;
    }
    
    @Override
    public boolean incrSide(final int side) {
        if (side == this.facing) {
            return false;
        }
        final byte[] sideCache = this.sideCache;
        ++sideCache[side];
        final byte[] sideCache2 = this.sideCache;
        sideCache2[side] %= (byte)this.getNumConfig(side);
        this.sendConfigPacket();
        return true;
    }
    
    @Override
    public boolean setSide(final int side, final int config) {
        if (side == this.facing || this.sideCache[side] == config || config >= this.getNumConfig(side)) {
            return false;
        }
        this.sideCache[side] = (byte)config;
        this.sendConfigPacket();
        return true;
    }
    
    @Override
    public boolean resetSides() {
        boolean update = false;
        for (int i = 0; i < 6; ++i) {
            if (this.sideCache[i] > 0) {
                this.sideCache[i] = 0;
                update = true;
            }
        }
        if (update) {
            this.sendConfigPacket();
        }
        return update;
    }
    
    @Override
    public int getNumConfig(final int side) {
        return this.sideConfig.numConfig;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        if (side == null) {
            return this.allSlots;
        }
        return this.sideConfig.slotGroups[this.sideCache[side.ordinal()]];
    }
    
    public boolean func_180462_a(final int slot, final ItemStack stack, final EnumFacing side) {
        return side == null || (SideConfig.allowInsertion(this.sideConfig.sideTypes[this.sideCache[side.ordinal()]]) && this.slotConfig.allowInsertionSlot[slot] && this.func_94041_b(slot, stack));
    }
    
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing side) {
        return side == null || (SideConfig.allowExtraction(this.sideConfig.sideTypes[this.sideCache[side.ordinal()]]) && (this.sideConfig.sideTypes[this.sideCache[side.ordinal()]] == 7 || this.slotConfig.allowExtractionSlot[slot]));
    }
    
    public abstract TextureAtlasSprite getTexture(final int p0, final int p1);
}
