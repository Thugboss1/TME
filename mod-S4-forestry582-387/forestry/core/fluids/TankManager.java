// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.fluids;

import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.capability.FluidTankPropertiesWrapper;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import forestry.core.tiles.IRenderableTile;
import net.minecraftforge.fluids.capability.templates.EmptyFluidHandler;
import forestry.core.network.IForestryPacketClient;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketTankLevelUpdate;
import java.util.Collections;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IContainerListener;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import forestry.core.utils.NBTUtilForestry;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.IFluidTank;
import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import com.google.common.collect.HashBasedTable;
import java.util.ArrayList;
import forestry.core.render.EnumTankLevel;
import javax.annotation.Nullable;
import forestry.core.tiles.ILiquidTankTile;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.inventory.Container;
import com.google.common.collect.Table;
import java.util.List;
import forestry.api.core.INbtReadable;
import forestry.api.core.INbtWritable;
import forestry.core.network.IStreamable;

public class TankManager implements ITankManager, ITankUpdateHandler, IStreamable, INbtWritable, INbtReadable
{
    private final List<StandardTank> tanks;
    private final Table<Container, Integer, FluidStack> prevFluidStacks;
    @Nullable
    private final ILiquidTankTile tile;
    private final List<EnumTankLevel> tankLevels;
    
    public TankManager() {
        this.tanks = new ArrayList<StandardTank>();
        this.prevFluidStacks = (Table<Container, Integer, FluidStack>)HashBasedTable.create();
        this.tankLevels = new ArrayList<EnumTankLevel>();
        this.tile = null;
    }
    
    public TankManager(final ILiquidTankTile tile, final StandardTank... tanks) {
        this.tanks = new ArrayList<StandardTank>();
        this.prevFluidStacks = (Table<Container, Integer, FluidStack>)HashBasedTable.create();
        this.tankLevels = new ArrayList<EnumTankLevel>();
        this.tile = tile;
        this.addAll(Arrays.asList(tanks));
    }
    
    public final boolean addAll(final Collection<? extends StandardTank> collection) {
        boolean addedAll = true;
        for (final StandardTank tank : collection) {
            addedAll &= this.add(tank);
        }
        return addedAll;
    }
    
    public boolean add(final StandardTank tank) {
        final boolean added = this.tanks.add(tank);
        final int index = this.tanks.indexOf(tank);
        tank.setTankUpdateHandler(this);
        tank.setTankIndex(index);
        this.tankLevels.add(EnumTankLevel.rateTankLevel((IFluidTank)tank));
        return added;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound data) {
        final NBTTagList tagList = new NBTTagList();
        for (byte slot = 0; slot < this.tanks.size(); ++slot) {
            final StandardTank tank = this.tanks.get(slot);
            if (tank.getFluid() != null) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74774_a("tank", slot);
                tank.writeToNBT(tag);
                tagList.func_74742_a((NBTBase)tag);
            }
        }
        data.func_74782_a("tanks", (NBTBase)tagList);
        return data;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        final NBTUtilForestry.NBTList<NBTTagCompound> tagList = NBTUtilForestry.getNBTList(data, "tanks", NBTUtilForestry.EnumNBTType.COMPOUND);
        for (final NBTTagCompound tag : tagList) {
            final int slot = tag.func_74771_c("tank");
            if (slot >= 0 && slot < this.tanks.size()) {
                final StandardTank tank = this.tanks.get(slot);
                tank.readFromNBT(tag);
                this.updateTankLevels(tank, false);
            }
        }
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        for (final StandardTank tank : this.tanks) {
            tank.writeData(data);
        }
    }
    
    @Override
    public void readData(final PacketBufferForestry data) throws IOException {
        for (final StandardTank tank : this.tanks) {
            tank.readData(data);
        }
    }
    
    @Override
    public void containerAdded(final Container container, final IContainerListener player) {
        if (!(player instanceof EntityPlayerMP)) {
            return;
        }
        final List<IContainerListener> crafters = Collections.singletonList(player);
        for (final StandardTank tank : this.tanks) {
            this.sendTankUpdate(container, crafters, tank);
        }
    }
    
    @Override
    public void containerRemoved(final Container container) {
        for (final StandardTank tank : this.tanks) {
            this.prevFluidStacks.remove((Object)container, (Object)tank.getTankIndex());
        }
    }
    
    @Override
    public void sendTankUpdate(final Container container, final List<IContainerListener> crafters) {
        for (final StandardTank tank : this.tanks) {
            this.sendTankUpdate(container, crafters, tank.getTankIndex());
        }
    }
    
    private void sendTankUpdate(final Container container, final List<IContainerListener> crafters, final int tankIndex) {
        final StandardTank tank = this.tanks.get(tankIndex);
        if (tank == null) {
            return;
        }
        final FluidStack fluidStack = tank.getFluid();
        final FluidStack prev = (FluidStack)this.prevFluidStacks.get((Object)container, (Object)tankIndex);
        if (FluidHelper.areFluidStacksEqual(fluidStack, prev)) {
            return;
        }
        this.sendTankUpdate(container, crafters, tank);
    }
    
    private void sendTankUpdate(final Container container, final Iterable<IContainerListener> crafters, final StandardTank tank) {
        if (this.tile != null) {
            final int tankIndex = tank.getTankIndex();
            final FluidStack fluid = tank.getFluid();
            final IForestryPacketClient packet = new PacketTankLevelUpdate(this.tile, tankIndex, fluid);
            for (final IContainerListener crafter : crafters) {
                if (crafter instanceof EntityPlayerMP) {
                    NetworkUtil.sendToPlayer(packet, (EntityPlayer)crafter);
                }
            }
            if (fluid == null) {
                this.prevFluidStacks.remove((Object)container, (Object)tankIndex);
            }
            else {
                this.prevFluidStacks.put((Object)container, (Object)tankIndex, (Object)fluid.copy());
            }
        }
    }
    
    @Override
    public void processTankUpdate(final int tankIndex, @Nullable final FluidStack contents) {
        if (tankIndex < 0 || tankIndex > this.tanks.size()) {
            return;
        }
        final StandardTank tank = this.tanks.get(tankIndex);
        tank.setFluid(contents);
    }
    
    @Override
    public IFluidTank getTank(final int tankIndex) {
        return (IFluidTank)this.tanks.get(tankIndex);
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        for (final StandardTank tank : this.tanks) {
            if (tankAcceptsFluid(tank, resource)) {
                return this.fill(tank.getTankIndex(), resource, doFill);
            }
        }
        return EmptyFluidHandler.INSTANCE.fill(resource, doFill);
    }
    
    public int fill(final int tankIndex, final FluidStack resource, final boolean doFill) {
        if (tankIndex < 0 || tankIndex >= this.tanks.size()) {
            return 0;
        }
        final StandardTank tank = this.tanks.get(tankIndex);
        if (!tank.canFill()) {
            return 0;
        }
        return tank.fill(resource, doFill);
    }
    
    @Override
    public void updateTankLevels(final StandardTank tank) {
        this.updateTankLevels(tank, true);
    }
    
    private void updateTankLevels(final StandardTank tank, final boolean sendUpdate) {
        if (!(this.tile instanceof IRenderableTile)) {
            return;
        }
        final int tankIndex = tank.getTankIndex();
        final EnumTankLevel tankLevel = EnumTankLevel.rateTankLevel((IFluidTank)tank);
        if (tankLevel != this.tankLevels.get(tankIndex)) {
            this.tankLevels.set(tankIndex, tankLevel);
            if (sendUpdate) {
                final PacketTankLevelUpdate tankLevelUpdate = new PacketTankLevelUpdate(this.tile, tankIndex, tank.getFluid());
                NetworkUtil.sendNetworkPacket(tankLevelUpdate, this.tile.getCoordinates(), this.tile.getWorldObj());
            }
        }
    }
    
    @Nullable
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        for (final StandardTank tank : this.tanks) {
            if (tankCanDrain(tank)) {
                return this.drain(tank.getTankIndex(), maxDrain, doDrain);
            }
        }
        return EmptyFluidHandler.INSTANCE.drain(maxDrain, doDrain);
    }
    
    @Nullable
    public FluidStack drain(final int tankIndex, final int maxDrain, final boolean doDrain) {
        if (tankIndex < 0 || tankIndex >= this.tanks.size()) {
            return null;
        }
        final StandardTank tank = this.tanks.get(tankIndex);
        if (!tank.canDrain()) {
            return null;
        }
        return tank.drain(maxDrain, doDrain);
    }
    
    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
        for (final StandardTank tank : this.tanks) {
            if (tankCanDrainFluid(tank, resource)) {
                return this.drain(tank.getTankIndex(), resource.amount, doDrain);
            }
        }
        return null;
    }
    
    public IFluidTankProperties[] getTankProperties() {
        final IFluidTankProperties[] properties = new IFluidTankProperties[this.tanks.size()];
        for (int i = 0; i < this.tanks.size(); ++i) {
            properties[i] = (IFluidTankProperties)new FluidTankPropertiesWrapper((FluidTank)this.tanks.get(i));
        }
        return properties;
    }
    
    public FluidTankInfo getTankInfo(final int tankIndex) {
        return this.tanks.get(tankIndex).getInfo();
    }
    
    @Nullable
    public FluidStack getFluid(final int tankIndex) {
        return this.tanks.get(tankIndex).getFluid();
    }
    
    public int getFluidAmount(final int tankIndex) {
        return this.tanks.get(tankIndex).getFluidAmount();
    }
    
    @Override
    public boolean canFillFluidType(final FluidStack fluidStack) {
        for (final StandardTank tank : this.tanks) {
            if (tank.canFillFluidType(fluidStack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean canDrainFluidType(final FluidStack fluidStack) {
        for (final StandardTank tank : this.tanks) {
            if (tank.canDrainFluidType(fluidStack)) {
                return true;
            }
        }
        return false;
    }
    
    private static boolean tankAcceptsFluid(final StandardTank tank, final FluidStack fluidStack) {
        return tank.canFill() && tank.fill(fluidStack, false) > 0;
    }
    
    private static boolean tankCanDrain(final StandardTank tank) {
        if (!tank.canDrain()) {
            return false;
        }
        final FluidStack drained = tank.drain(1, false);
        return drained != null && drained.amount > 0;
    }
    
    private static boolean tankCanDrainFluid(final StandardTank tank, final FluidStack fluidStack) {
        return Fluids.areEqual(tank.getFluidType(), fluidStack) && tankCanDrain(tank);
    }
}
