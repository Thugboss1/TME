// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import forestry.core.fluids.ITankManager;
import forestry.core.gui.ContainerAnalyzer;
import net.minecraft.inventory.Container;
import forestry.core.gui.GuiAnalyzer;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.core.config.Config;
import forestry.core.utils.GeneticsUtil;
import forestry.api.arboriculture.TreeManager;
import forestry.modules.ModuleHelper;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraftforge.fluids.FluidStack;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketItemStackDisplay;
import forestry.core.utils.InventoryUtil;
import net.minecraftforge.fluids.capability.IFluidHandler;
import forestry.core.fluids.FluidHelper;
import forestry.api.genetics.AlleleManager;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.inventory.wrappers.InventoryMapper;
import forestry.core.fluids.StandardTank;
import forestry.core.fluids.Fluids;
import net.minecraftforge.fluids.Fluid;
import forestry.core.inventory.IInventoryAdapter;
import forestry.core.inventory.InventoryAnalyzer;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import forestry.api.genetics.IIndividual;
import net.minecraft.inventory.IInventory;
import forestry.core.fluids.TankManager;
import forestry.core.fluids.FilteredTank;
import net.minecraft.inventory.ISidedInventory;

public class TileAnalyzer extends TilePowered implements ISidedInventory, ILiquidTankTile, IItemStackDisplay
{
    private static final int TIME_TO_ANALYZE = 125;
    private static final int HONEY_REQUIRED = 100;
    private final FilteredTank resourceTank;
    private final TankManager tankManager;
    private final IInventory invInput;
    private final IInventory invOutput;
    @Nullable
    private IIndividual specimenToAnalyze;
    private ItemStack individualOnDisplayClient;
    
    public TileAnalyzer() {
        super(800, 5000);
        this.individualOnDisplayClient = ItemStack.field_190927_a;
        this.setInternalInventory(new InventoryAnalyzer(this));
        this.resourceTank = new FilteredTank(10000).setFilters(Fluids.FOR_HONEY.getFluid());
        this.tankManager = new TankManager(this, new StandardTank[] { this.resourceTank });
        this.invInput = (IInventory)new InventoryMapper((IInventory)this.getInternalInventory(), 2, 6);
        this.invOutput = (IInventory)new InventoryMapper((IInventory)this.getInternalInventory(), 8, 4);
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.tankManager.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.tankManager.readFromNBT(nbttagcompound);
        final ItemStack stackToAnalyze = this.func_70301_a(0);
        if (!stackToAnalyze.func_190926_b()) {
            this.specimenToAnalyze = AlleleManager.alleleRegistry.getIndividual(stackToAnalyze);
        }
    }
    
    @Override
    protected void updateServerSide() {
        super.updateServerSide();
        if (this.updateOnInterval(20)) {
            FluidHelper.drainContainers((IFluidHandler)this.tankManager, (IInventory)this, 1);
        }
    }
    
    public boolean workCycle() {
        final ItemStack stackToAnalyze = this.func_70301_a(0);
        if (stackToAnalyze.func_190926_b() || this.specimenToAnalyze == null) {
            return false;
        }
        if (!this.specimenToAnalyze.isAnalyzed()) {
            final FluidStack drained = this.resourceTank.drain(100, false);
            if (drained == null || drained.amount != 100) {
                return false;
            }
            this.resourceTank.drain(100, true);
            this.specimenToAnalyze.analyze();
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            this.specimenToAnalyze.writeToNBT(nbttagcompound);
            stackToAnalyze.func_77982_d(nbttagcompound);
        }
        final boolean added = InventoryUtil.tryAddStack(this.invOutput, stackToAnalyze, true);
        if (!added) {
            return false;
        }
        this.func_70299_a(0, ItemStack.field_190927_a);
        final PacketItemStackDisplay packet = new PacketItemStackDisplay((T)this, this.getIndividualOnDisplay());
        NetworkUtil.sendNetworkPacket(packet, this.field_174879_c, this.field_145850_b);
        return true;
    }
    
    @Nullable
    private Integer getInputSlotIndex() {
        for (int slotIndex = 0; slotIndex < this.invInput.func_70302_i_(); ++slotIndex) {
            final ItemStack inputStack = this.invInput.func_70301_a(slotIndex);
            if (AlleleManager.alleleRegistry.isIndividual(inputStack)) {
                return slotIndex;
            }
        }
        return null;
    }
    
    public void writeData(final PacketBufferForestry data) {
        super.writeData(data);
        final ItemStack displayStack = this.getIndividualOnDisplay();
        data.func_150788_a(displayStack);
        this.tankManager.writeData(data);
    }
    
    @SideOnly(Side.CLIENT)
    public void readData(final PacketBufferForestry data) throws IOException {
        super.readData(data);
        this.individualOnDisplayClient = data.func_150791_c();
        this.tankManager.readData(data);
    }
    
    public void handleItemStackForDisplay(final ItemStack itemStack) {
        if (!ItemStack.func_77989_b(itemStack, this.individualOnDisplayClient)) {
            this.individualOnDisplayClient = itemStack;
            this.field_145850_b.func_175704_b(this.func_174877_v(), this.func_174877_v());
        }
    }
    
    @Override
    public boolean hasWork() {
        this.moveSpecimenToAnalyzeSlot();
        final ItemStack specimen = this.func_70301_a(0);
        final boolean hasSpecimen = !specimen.func_190926_b();
        boolean hasResource = true;
        boolean hasSpace = true;
        if (hasSpecimen) {
            hasSpace = InventoryUtil.tryAddStack(this.invOutput, specimen, true, false);
            if (this.specimenToAnalyze != null && !this.specimenToAnalyze.isAnalyzed()) {
                final FluidStack drained = this.resourceTank.drain(100, false);
                hasResource = (drained != null && drained.amount == 100);
            }
        }
        this.getErrorLogic().setCondition(!hasSpecimen, EnumErrorCode.NO_SPECIMEN);
        this.getErrorLogic().setCondition(!hasResource, EnumErrorCode.NO_RESOURCE_LIQUID);
        this.getErrorLogic().setCondition(!hasSpace, EnumErrorCode.NO_SPACE_INVENTORY);
        return hasSpecimen && hasResource && hasSpace;
    }
    
    private void moveSpecimenToAnalyzeSlot() {
        if (!this.func_70301_a(0).func_190926_b()) {
            return;
        }
        final Integer slotIndex = this.getInputSlotIndex();
        if (slotIndex == null) {
            return;
        }
        ItemStack inputStack = this.invInput.func_70301_a((int)slotIndex);
        if (inputStack.func_190926_b()) {
            return;
        }
        if (ModuleHelper.isEnabled("arboriculture") && !TreeManager.treeRoot.isMember(inputStack)) {
            inputStack = GeneticsUtil.convertToGeneticEquivalent(inputStack);
        }
        this.specimenToAnalyze = AlleleManager.alleleRegistry.getIndividual(inputStack);
        if (this.specimenToAnalyze == null) {
            return;
        }
        this.func_70299_a(0, inputStack);
        this.invInput.func_70299_a((int)slotIndex, ItemStack.field_190927_a);
        if (this.specimenToAnalyze.isAnalyzed()) {
            this.setTicksPerWorkCycle(1);
            this.setEnergyPerWorkCycle(0);
        }
        else {
            this.setTicksPerWorkCycle(125);
            this.setEnergyPerWorkCycle(Config.analyzerEnergyPerWork);
        }
        final PacketItemStackDisplay packet = new PacketItemStackDisplay((T)this, this.getIndividualOnDisplay());
        NetworkUtil.sendNetworkPacket(packet, this.field_174879_c, this.field_145850_b);
    }
    
    public ItemStack getIndividualOnDisplay() {
        if (this.field_145850_b.field_72995_K) {
            return this.individualOnDisplayClient;
        }
        return this.func_70301_a(0);
    }
    
    public TankManager getTankManager() {
        return this.tankManager;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    @Nullable
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.tankManager);
        }
        return super.getCapability(capability, facing);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiAnalyzer(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerAnalyzer(player.field_71071_by, this);
    }
}
