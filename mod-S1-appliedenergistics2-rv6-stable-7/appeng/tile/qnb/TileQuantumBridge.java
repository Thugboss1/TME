// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.qnb;

import appeng.api.util.DimensionalCoord;
import appeng.api.util.WorldCoord;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.me.GridAccessException;
import appeng.util.Platform;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import appeng.me.cluster.IAECluster;
import net.minecraft.block.Block;
import java.util.Optional;
import appeng.api.definitions.IBlockDefinition;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.AEApi;
import net.minecraftforge.items.wrapper.EmptyHandler;
import net.minecraft.item.ItemStack;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import appeng.api.networking.GridFlags;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import appeng.util.inv.IAEAppEngInventory;
import appeng.me.cluster.implementations.QuantumCluster;
import appeng.me.cluster.implementations.QuantumCalculator;
import appeng.tile.inventory.AppEngInternalInventory;
import net.minecraft.util.ITickable;
import appeng.me.cluster.IAEMultiBlock;
import appeng.tile.grid.AENetworkInvTile;

public class TileQuantumBridge extends AENetworkInvTile implements IAEMultiBlock, ITickable
{
    private final byte corner = 16;
    private final AppEngInternalInventory internalInventory;
    private final byte hasSingularity = 32;
    private final byte powered = 64;
    private final QuantumCalculator calc;
    private byte constructed;
    private QuantumCluster cluster;
    private boolean updateStatus;
    
    public TileQuantumBridge() {
        this.internalInventory = new AppEngInternalInventory(this, 1, 1);
        this.calc = new QuantumCalculator(this);
        this.constructed = -1;
        this.updateStatus = false;
        this.getProxy().setValidSides(EnumSet.noneOf(EnumFacing.class));
        this.getProxy().setFlags(GridFlags.DENSE_CAPACITY);
        this.getProxy().setIdlePowerUsage(22.0);
    }
    
    public void func_73660_a() {
        if (this.updateStatus) {
            this.updateStatus = false;
            if (this.cluster != null) {
                this.cluster.updateStatus(true);
            }
            this.markForUpdate();
        }
    }
    
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        int out = this.constructed;
        if (!this.internalInventory.getStackInSlot(0).func_190926_b() && this.constructed != -1) {
            final int n = out;
            this.getClass();
            out = (n | 0x20);
        }
        if (this.getProxy().isActive() && this.constructed != -1) {
            final int n2 = out;
            this.getClass();
            out = (n2 | 0x40);
        }
        data.writeByte((int)(byte)out);
    }
    
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final int oldValue = this.constructed;
        this.constructed = data.readByte();
        return this.constructed != oldValue || c;
    }
    
    public IItemHandler getInternalInventory() {
        return (IItemHandler)this.internalInventory;
    }
    
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removed, final ItemStack added) {
        if (this.cluster != null) {
            this.cluster.updateStatus(true);
        }
    }
    
    protected IItemHandler getItemHandlerForSide(final EnumFacing side) {
        if (this.isCenter()) {
            return (IItemHandler)this.internalInventory;
        }
        return EmptyHandler.INSTANCE;
    }
    
    private boolean isCenter() {
        return AEApi.instance().definitions().blocks().quantumLink().maybeBlock().map(link -> this.func_145838_q() == link).orElse(false);
    }
    
    @MENetworkEventSubscribe
    public void onPowerStatusChange(final MENetworkPowerStatusChange c) {
        this.updateStatus = true;
    }
    
    @Override
    public void onChunkUnload() {
        this.disconnect(false);
        super.onChunkUnload();
    }
    
    @Override
    public void onReady() {
        super.onReady();
        final IBlockDefinition quantumRing = AEApi.instance().definitions().blocks().quantumRing();
        final Optional<Block> maybeLinkBlock = quantumRing.maybeBlock();
        final Optional<ItemStack> maybeLinkStack = quantumRing.maybeStack(1);
        final boolean isPresent = maybeLinkBlock.isPresent() && maybeLinkStack.isPresent();
        if (isPresent && this.func_145838_q() == maybeLinkBlock.get()) {
            final ItemStack linkStack = maybeLinkStack.get();
            this.getProxy().setVisualRepresentation(linkStack);
        }
    }
    
    @Override
    public void func_145843_s() {
        this.disconnect(false);
        super.func_145843_s();
    }
    
    @Override
    public void disconnect(final boolean affectWorld) {
        if (this.cluster != null) {
            if (!affectWorld) {
                this.cluster.setUpdateStatus(false);
            }
            this.cluster.destroy();
        }
        this.cluster = null;
        if (affectWorld) {
            this.getProxy().setValidSides(EnumSet.noneOf(EnumFacing.class));
        }
    }
    
    @Override
    public IAECluster getCluster() {
        return this.cluster;
    }
    
    @Override
    public boolean isValid() {
        return !this.func_145837_r();
    }
    
    public void updateStatus(final QuantumCluster c, final byte flags, final boolean affectWorld) {
        this.cluster = c;
        if (affectWorld) {
            if (this.constructed != flags) {
                this.constructed = flags;
                this.markForUpdate();
            }
            if (this.isCorner() || this.isCenter()) {
                final EnumSet<EnumFacing> sides = EnumSet.noneOf(EnumFacing.class);
                for (final EnumFacing dir : this.getAdjacentQuantumBridges()) {
                    sides.add(dir);
                }
                this.getProxy().setValidSides(sides);
            }
            else {
                this.getProxy().setValidSides(EnumSet.allOf(EnumFacing.class));
            }
        }
    }
    
    public boolean isCorner() {
        return (this.constructed & this.getCorner()) == this.getCorner() && this.constructed != -1;
    }
    
    public EnumSet<EnumFacing> getAdjacentQuantumBridges() {
        final EnumSet<EnumFacing> set = EnumSet.noneOf(EnumFacing.class);
        for (final EnumFacing d : EnumFacing.values()) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(d));
            if (te instanceof TileQuantumBridge) {
                set.add(d);
            }
        }
        return set;
    }
    
    public long getQEFrequency() {
        final ItemStack is = this.internalInventory.getStackInSlot(0);
        if (!is.func_190926_b()) {
            final NBTTagCompound c = is.func_77978_p();
            if (c != null) {
                return c.func_74763_f("freq");
            }
        }
        return 0L;
    }
    
    public boolean isPowered() {
        if (Platform.isClient()) {
            final byte constructed = this.constructed;
            this.getClass();
            final int n = constructed & 0x40;
            this.getClass();
            return n == 64 && this.constructed != -1;
        }
        try {
            return this.getProxy().getEnergy().isNetworkPowered();
        }
        catch (final GridAccessException ex) {
            return false;
        }
    }
    
    public boolean isFormed() {
        return this.constructed != -1;
    }
    
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.DENSE_SMART;
    }
    
    public void neighborUpdate() {
        this.calc.calculateMultiblock(this.field_145850_b, this.getLocation());
    }
    
    public DimensionalCoord getLocation() {
        return new DimensionalCoord(this);
    }
    
    public boolean hasQES() {
        if (this.constructed == -1) {
            return false;
        }
        final byte constructed = this.constructed;
        this.getClass();
        final int n = constructed & 0x20;
        this.getClass();
        return n == 32;
    }
    
    public void breakCluster() {
        if (this.cluster != null) {
            this.cluster.destroy();
        }
    }
    
    public byte getCorner() {
        this.getClass();
        return 16;
    }
}
