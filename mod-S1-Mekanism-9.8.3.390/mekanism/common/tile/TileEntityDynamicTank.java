// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.multiblock.SynchronizedData;
import mekanism.common.multiblock.MultiblockCache;
import mekanism.common.multiblock.UpdateProtocol;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.InventoryUtils;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import mekanism.api.Coord4D;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.TileUtils;
import mekanism.api.TileNetworkList;
import mekanism.common.multiblock.MultiblockManager;
import mekanism.common.content.tank.TankUpdateProtocol;
import mekanism.common.content.tank.TankCache;
import mekanism.common.block.BlockBasic;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.Mekanism;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.FluidContainerUtils;
import java.util.Iterator;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.HashSet;
import java.util.Set;
import mekanism.common.base.IFluidContainerManager;
import mekanism.common.content.tank.SynchronizedTankData;

public class TileEntityDynamicTank extends TileEntityMultiblock<SynchronizedTankData> implements IFluidContainerManager
{
    protected static final int[] SLOTS;
    public Set<SynchronizedTankData.ValveData> valveViewing;
    public int clientCapacity;
    public float prevScale;
    
    public TileEntityDynamicTank() {
        super("DynamicTank");
        this.valveViewing = new HashSet<SynchronizedTankData.ValveData>();
    }
    
    public TileEntityDynamicTank(final String name) {
        super(name);
        this.valveViewing = new HashSet<SynchronizedTankData.ValveData>();
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(TileEntityDynamicTank.SLOTS.length, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.field_145850_b.field_72995_K) {
            if (this.clientHasStructure && this.isRendering) {
                if (this.structure != null) {
                    final float targetScale = ((((SynchronizedTankData)this.structure).fluidStored != null) ? ((SynchronizedTankData)this.structure).fluidStored.amount : 0) / (float)this.clientCapacity;
                    if (Math.abs(this.prevScale - targetScale) > 0.01) {
                        this.prevScale = (9.0f * this.prevScale + targetScale) / 10.0f;
                    }
                }
            }
            else {
                for (final SynchronizedTankData.ValveData data : this.valveViewing) {
                    final TileEntityDynamicTank tileEntity = (TileEntityDynamicTank)data.location.getTileEntity((IBlockAccess)this.field_145850_b);
                    if (tileEntity != null) {
                        tileEntity.clientHasStructure = false;
                    }
                }
                this.valveViewing.clear();
            }
        }
        else if (this.structure != null) {
            if (((SynchronizedTankData)this.structure).fluidStored != null && ((SynchronizedTankData)this.structure).fluidStored.amount <= 0) {
                ((SynchronizedTankData)this.structure).fluidStored = null;
                this.func_70296_d();
            }
            if (this.isRendering) {
                boolean needsValveUpdate = false;
                for (final SynchronizedTankData.ValveData data2 : ((SynchronizedTankData)this.structure).valves) {
                    if (data2.activeTicks > 0) {
                        final SynchronizedTankData.ValveData valveData = data2;
                        --valveData.activeTicks;
                    }
                    if (data2.activeTicks > 0 != data2.prevActive) {
                        needsValveUpdate = true;
                    }
                    data2.prevActive = (data2.activeTicks > 0);
                }
                if (needsValveUpdate || ((SynchronizedTankData)this.structure).needsRenderUpdate()) {
                    this.sendPacketToRenderer();
                }
                ((SynchronizedTankData)this.structure).prevFluid = ((((SynchronizedTankData)this.structure).fluidStored != null) ? ((SynchronizedTankData)this.structure).fluidStored.copy() : null);
                this.manageInventory();
            }
        }
    }
    
    public void manageInventory() {
        final int needed = ((SynchronizedTankData)this.structure).volume * 64000 - ((((SynchronizedTankData)this.structure).fluidStored != null) ? ((SynchronizedTankData)this.structure).fluidStored.amount : 0);
        if (FluidContainerUtils.isFluidContainer((ItemStack)((SynchronizedTankData)this.structure).inventory.get(0))) {
            ((SynchronizedTankData)this.structure).fluidStored = FluidContainerUtils.handleContainerItem(this, ((SynchronizedTankData)this.structure).inventory, ((SynchronizedTankData)this.structure).editMode, ((SynchronizedTankData)this.structure).fluidStored, needed, 0, 1, null);
            Mekanism.packetHandler.sendUpdatePacket(this);
        }
    }
    
    @Override
    public boolean onActivate(final EntityPlayer player, final EnumHand hand, final ItemStack stack) {
        if (!player.func_70093_af() && this.structure != null) {
            if (!BlockBasic.manageInventory(player, this, hand, stack)) {
                Mekanism.packetHandler.sendUpdatePacket(this);
                player.openGui((Object)Mekanism.instance, 18, this.field_145850_b, this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p());
            }
            else {
                player.field_71071_by.func_70296_d();
                this.sendPacketToRenderer();
            }
            return true;
        }
        return false;
    }
    
    @Override
    protected SynchronizedTankData getNewStructure() {
        return new SynchronizedTankData();
    }
    
    @Override
    public TankCache getNewCache() {
        return new TankCache();
    }
    
    @Override
    protected TankUpdateProtocol getProtocol() {
        return new TankUpdateProtocol(this);
    }
    
    @Override
    public MultiblockManager<SynchronizedTankData> getManager() {
        return Mekanism.tankManager;
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        if (this.structure != null) {
            data.add((Object)(((SynchronizedTankData)this.structure).volume * 64000));
            data.add((Object)((SynchronizedTankData)this.structure).editMode.ordinal());
            TileUtils.addFluidStack(data, ((SynchronizedTankData)this.structure).fluidStored);
            if (this.isRendering) {
                final Set<SynchronizedTankData.ValveData> toSend = new HashSet<SynchronizedTankData.ValveData>();
                for (final SynchronizedTankData.ValveData valveData : ((SynchronizedTankData)this.structure).valves) {
                    if (valveData.activeTicks > 0) {
                        toSend.add(valveData);
                    }
                }
                data.add((Object)toSend.size());
                for (final SynchronizedTankData.ValveData valveData : toSend) {
                    valveData.location.write(data);
                    data.add((Object)valveData.side);
                }
            }
        }
        return data;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient() && this.clientHasStructure) {
            this.clientCapacity = dataStream.readInt();
            ((SynchronizedTankData)this.structure).editMode = FluidContainerUtils.ContainerEditMode.values()[dataStream.readInt()];
            ((SynchronizedTankData)this.structure).fluidStored = TileUtils.readFluidStack(dataStream);
            if (this.isRendering) {
                final int size = dataStream.readInt();
                this.valveViewing.clear();
                for (int i = 0; i < size; ++i) {
                    final SynchronizedTankData.ValveData data = new SynchronizedTankData.ValveData();
                    data.location = Coord4D.read(dataStream);
                    data.side = EnumFacing.func_82600_a(dataStream.readInt());
                    this.valveViewing.add(data);
                    final TileEntityDynamicTank tileEntity = (TileEntityDynamicTank)data.location.getTileEntity((IBlockAccess)this.field_145850_b);
                    if (tileEntity != null) {
                        tileEntity.clientHasStructure = true;
                    }
                }
            }
        }
    }
    
    public int getScaledFluidLevel(final long i) {
        if (this.clientCapacity == 0 || ((SynchronizedTankData)this.structure).fluidStored == null) {
            return 0;
        }
        return (int)(((SynchronizedTankData)this.structure).fluidStored.amount * i / this.clientCapacity);
    }
    
    @Override
    public FluidContainerUtils.ContainerEditMode getContainerEditMode() {
        if (this.structure != null) {
            return ((SynchronizedTankData)this.structure).editMode;
        }
        return FluidContainerUtils.ContainerEditMode.BOTH;
    }
    
    @Override
    public void setContainerEditMode(final FluidContainerUtils.ContainerEditMode mode) {
        if (this.structure == null) {
            return;
        }
        ((SynchronizedTankData)this.structure).editMode = mode;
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
