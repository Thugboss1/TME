// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.InventoryUtils;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import mekanism.api.TileNetworkList;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.security.SecurityData;
import mekanism.common.network.PacketSecurityUpdate;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import mekanism.common.util.MekanismUtils;
import mekanism.common.Mekanism;
import mekanism.common.frequency.FrequencyManager;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.frequency.Frequency;
import mekanism.common.security.ISecurityTile;
import mekanism.common.security.ISecurityItem;
import mekanism.common.security.IOwnerItem;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.security.SecurityFrequency;
import java.util.UUID;
import mekanism.common.base.IBoundingBlock;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

public class TileEntitySecurityDesk extends TileEntityContainerBlock implements IBoundingBlock
{
    private static final int[] SLOTS;
    public UUID ownerUUID;
    public String clientOwner;
    public SecurityFrequency frequency;
    
    public TileEntitySecurityDesk() {
        super("SecurityDesk");
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(TileEntitySecurityDesk.SLOTS.length, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.ownerUUID != null && this.frequency != null) {
                if (!((ItemStack)this.inventory.get(0)).func_190926_b() && ((ItemStack)this.inventory.get(0)).func_77973_b() instanceof IOwnerItem) {
                    final IOwnerItem item = (IOwnerItem)((ItemStack)this.inventory.get(0)).func_77973_b();
                    if (item.hasOwner((ItemStack)this.inventory.get(0)) && item.getOwnerUUID((ItemStack)this.inventory.get(0)) != null && item.getOwnerUUID((ItemStack)this.inventory.get(0)).equals(this.ownerUUID)) {
                        item.setOwnerUUID((ItemStack)this.inventory.get(0), null);
                        if (item instanceof ISecurityItem && ((ISecurityItem)item).hasSecurity((ItemStack)this.inventory.get(0))) {
                            ((ISecurityItem)item).setSecurity((ItemStack)this.inventory.get(0), ISecurityTile.SecurityMode.PUBLIC);
                        }
                    }
                }
                if (!((ItemStack)this.inventory.get(1)).func_190926_b() && ((ItemStack)this.inventory.get(1)).func_77973_b() instanceof IOwnerItem) {
                    final IOwnerItem item = (IOwnerItem)((ItemStack)this.inventory.get(1)).func_77973_b();
                    if (item.hasOwner((ItemStack)this.inventory.get(1))) {
                        if (item.getOwnerUUID((ItemStack)this.inventory.get(1)) == null) {
                            item.setOwnerUUID((ItemStack)this.inventory.get(1), this.ownerUUID);
                        }
                        if (item.getOwnerUUID((ItemStack)this.inventory.get(1)).equals(this.ownerUUID) && item instanceof ISecurityItem && ((ISecurityItem)item).hasSecurity((ItemStack)this.inventory.get(1))) {
                            ((ISecurityItem)item).setSecurity((ItemStack)this.inventory.get(1), this.frequency.securityMode);
                        }
                    }
                }
            }
            if (this.frequency == null && this.ownerUUID != null) {
                this.setFrequency(this.ownerUUID);
            }
            final FrequencyManager manager = this.getManager(this.frequency);
            if (manager != null) {
                if (this.frequency != null && !this.frequency.valid) {
                    this.frequency = (SecurityFrequency)manager.validateFrequency(this.ownerUUID, Coord4D.get(this), this.frequency);
                }
                if (this.frequency != null) {
                    this.frequency = (SecurityFrequency)manager.update(Coord4D.get(this), this.frequency);
                }
            }
            else {
                this.frequency = null;
            }
        }
    }
    
    public FrequencyManager getManager(final Frequency freq) {
        if (this.ownerUUID == null || freq == null) {
            return null;
        }
        return Mekanism.securityFrequencies;
    }
    
    public void setFrequency(final UUID owner) {
        final FrequencyManager manager = Mekanism.securityFrequencies;
        manager.deactivate(Coord4D.get(this));
        for (final Frequency freq : manager.getFrequencies()) {
            if (freq.ownerUUID.equals(owner)) {
                this.frequency = (SecurityFrequency)freq;
                this.frequency.activeCoords.add(Coord4D.get(this));
                return;
            }
        }
        final Frequency freq2 = new SecurityFrequency(owner).setPublic(true);
        freq2.activeCoords.add(Coord4D.get(this));
        manager.addFrequency(freq2);
        this.frequency = (SecurityFrequency)freq2;
        MekanismUtils.saveChunk(this);
        this.func_70296_d();
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            final int type = dataStream.readInt();
            if (type == 0) {
                if (this.frequency != null) {
                    this.frequency.trusted.add(PacketHandler.readString(dataStream));
                }
            }
            else if (type == 1) {
                if (this.frequency != null) {
                    this.frequency.trusted.remove(PacketHandler.readString(dataStream));
                }
            }
            else if (type == 2) {
                if (this.frequency != null) {
                    this.frequency.override = !this.frequency.override;
                    Mekanism.packetHandler.sendToAll((IMessage)new PacketSecurityUpdate.SecurityUpdateMessage(PacketSecurityUpdate.SecurityPacket.UPDATE, this.ownerUUID, new SecurityData(this.frequency)));
                }
            }
            else if (type == 3 && this.frequency != null) {
                this.frequency.securityMode = ISecurityTile.SecurityMode.values()[dataStream.readInt()];
                Mekanism.packetHandler.sendToAll((IMessage)new PacketSecurityUpdate.SecurityUpdateMessage(PacketSecurityUpdate.SecurityPacket.UPDATE, this.ownerUUID, new SecurityData(this.frequency)));
            }
            MekanismUtils.saveChunk(this);
            return;
        }
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            if (dataStream.readBoolean()) {
                this.clientOwner = PacketHandler.readString(dataStream);
                this.ownerUUID = PacketHandler.readUUID(dataStream);
            }
            else {
                this.clientOwner = null;
                this.ownerUUID = null;
            }
            if (dataStream.readBoolean()) {
                this.frequency = new SecurityFrequency(dataStream);
            }
            else {
                this.frequency = null;
            }
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        if (nbtTags.func_74764_b("ownerUUID")) {
            this.ownerUUID = UUID.fromString(nbtTags.func_74779_i("ownerUUID"));
        }
        if (nbtTags.func_74764_b("frequency")) {
            this.frequency = new SecurityFrequency(nbtTags.func_74775_l("frequency"));
            this.frequency.valid = false;
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        if (this.ownerUUID != null) {
            nbtTags.func_74778_a("ownerUUID", this.ownerUUID.toString());
        }
        if (this.frequency != null) {
            final NBTTagCompound frequencyTag = new NBTTagCompound();
            this.frequency.write(frequencyTag);
            nbtTags.func_74782_a("frequency", (NBTBase)frequencyTag);
        }
        return nbtTags;
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        if (this.ownerUUID != null) {
            data.add((Object)true);
            data.add((Object)MekanismUtils.getLastKnownUsername(this.ownerUUID));
            data.add((Object)this.ownerUUID.getMostSignificantBits());
            data.add((Object)this.ownerUUID.getLeastSignificantBits());
        }
        else {
            data.add((Object)false);
        }
        if (this.frequency != null) {
            data.add((Object)true);
            this.frequency.write(data);
        }
        else {
            data.add((Object)false);
        }
        return data;
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        if (!this.field_145850_b.field_72995_K && this.frequency != null) {
            final FrequencyManager manager = this.getManager(this.frequency);
            if (manager != null) {
                manager.deactivate(Coord4D.get(this));
            }
        }
    }
    
    @Override
    public void onPlace() {
        MekanismUtils.makeBoundingBlock(this.field_145850_b, this.func_174877_v().func_177984_a(), Coord4D.get(this));
    }
    
    @Override
    public void onBreak() {
        this.field_145850_b.func_175698_g(this.func_174877_v().func_177984_a());
        this.field_145850_b.func_175698_g(this.func_174877_v());
    }
    
    @Override
    public Frequency getFrequency(final FrequencyManager manager) {
        if (manager == Mekanism.securityFrequencies) {
            return this.frequency;
        }
        return null;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntitySecurityDesk.INFINITE_EXTENT_AABB;
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return InventoryUtils.EMPTY;
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.isCapabilityDisabled(capability, side);
    }
    
    static {
        SLOTS = new int[] { 0, 1 };
    }
}
