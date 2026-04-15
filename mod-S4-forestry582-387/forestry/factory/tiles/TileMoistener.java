// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.tiles;

import forestry.core.fluids.ITankManager;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.factory.gui.ContainerMoistener;
import forestry.factory.gui.GuiMoistener;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;
import net.minecraftforge.fluids.IFluidTank;
import forestry.core.render.TankRenderInfo;
import java.util.Iterator;
import forestry.core.utils.ItemStackUtil;
import java.util.ArrayList;
import forestry.factory.recipes.MoistenerRecipeManager;
import forestry.core.utils.InventoryUtil;
import forestry.api.core.IErrorLogic;
import forestry.api.fuels.MoistenerFuel;
import forestry.api.fuels.FuelManager;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fluids.capability.IFluidHandler;
import forestry.core.fluids.FluidHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.fluids.StandardTank;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import forestry.core.inventory.IInventoryAdapter;
import forestry.factory.inventory.InventoryMoistener;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import forestry.api.recipes.IMoistenerRecipe;
import forestry.core.fluids.TankManager;
import forestry.core.fluids.FilteredTank;
import forestry.core.tiles.IRenderableTile;
import forestry.core.tiles.ILiquidTankTile;
import net.minecraft.inventory.ISidedInventory;
import forestry.core.tiles.TileBase;

public class TileMoistener extends TileBase implements ISidedInventory, ILiquidTankTile, IRenderableTile
{
    private final FilteredTank resourceTank;
    private final TankManager tankManager;
    @Nullable
    private IMoistenerRecipe currentRecipe;
    private int burnTime;
    private int totalTime;
    private int productionTime;
    private int timePerItem;
    @Nullable
    private ItemStack currentProduct;
    @Nullable
    private ItemStack pendingProduct;
    
    public TileMoistener() {
        this.burnTime = 0;
        this.totalTime = 0;
        this.productionTime = 0;
        this.timePerItem = 0;
        this.setInternalInventory(new InventoryMoistener(this));
        this.resourceTank = new FilteredTank(10000).setFilters(FluidRegistry.WATER);
        this.tankManager = new TankManager(this, new StandardTank[] { this.resourceTank });
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        nbttagcompound.func_74768_a("BurnTime", this.burnTime);
        nbttagcompound.func_74768_a("TotalTime", this.totalTime);
        nbttagcompound.func_74768_a("ProductionTime", this.productionTime);
        this.tankManager.writeToNBT(nbttagcompound);
        if (this.pendingProduct != null) {
            final NBTTagCompound nbttagcompoundP = new NBTTagCompound();
            this.pendingProduct.func_77955_b(nbttagcompoundP);
            nbttagcompound.func_74782_a("PendingProduct", (NBTBase)nbttagcompoundP);
        }
        if (this.currentProduct != null) {
            final NBTTagCompound nbttagcompoundP = new NBTTagCompound();
            this.currentProduct.func_77955_b(nbttagcompoundP);
            nbttagcompound.func_74782_a("CurrentProduct", (NBTBase)nbttagcompoundP);
        }
        return nbttagcompound;
    }
    
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.burnTime = nbttagcompound.func_74762_e("BurnTime");
        this.totalTime = nbttagcompound.func_74762_e("TotalTime");
        this.productionTime = nbttagcompound.func_74762_e("ProductionTime");
        this.tankManager.readFromNBT(nbttagcompound);
        if (nbttagcompound.func_74764_b("PendingProduct")) {
            final NBTTagCompound nbttagcompoundP = nbttagcompound.func_74775_l("PendingProduct");
            this.pendingProduct = new ItemStack(nbttagcompoundP);
        }
        if (nbttagcompound.func_74764_b("CurrentProduct")) {
            final NBTTagCompound nbttagcompoundP = nbttagcompound.func_74775_l("CurrentProduct");
            this.currentProduct = new ItemStack(nbttagcompoundP);
        }
        this.checkRecipe();
    }
    
    public void writeData(final PacketBufferForestry data) {
        super.writeData(data);
        this.tankManager.writeData(data);
    }
    
    @SideOnly(Side.CLIENT)
    public void readData(final PacketBufferForestry data) throws IOException {
        super.readData(data);
        this.tankManager.readData(data);
    }
    
    public void updateServerSide() {
        if (this.updateOnInterval(20)) {
            FluidHelper.drainContainers((IFluidHandler)this.tankManager, (IInventory)this, 10);
        }
        final int lightvalue = this.field_145850_b.func_175671_l(this.func_174877_v().func_177984_a());
        final IErrorLogic errorLogic = this.getErrorLogic();
        final boolean gloomy = lightvalue <= 11;
        if (errorLogic.setCondition(!gloomy, EnumErrorCode.NOT_DARK)) {
            return;
        }
        int speed;
        if (lightvalue >= 9) {
            speed = 1;
        }
        else if (lightvalue >= 7) {
            speed = 2;
        }
        else if (lightvalue >= 5) {
            speed = 3;
        }
        else {
            speed = 4;
        }
        if (this.burnTime > 0 && this.pendingProduct == null) {
            final boolean hasLiquid = this.resourceTank.getFluidAmount() > 0;
            if (errorLogic.setCondition(!hasLiquid, EnumErrorCode.NO_RESOURCE_LIQUID)) {
                return;
            }
            this.checkRecipe();
            if (this.currentRecipe == null) {
                return;
            }
            this.resourceTank.drain(1, true);
            this.burnTime -= speed;
            this.productionTime -= speed;
            if (this.productionTime <= 0) {
                this.pendingProduct = this.currentProduct;
                this.func_70298_a(11, 1);
                this.resetRecipe();
                this.tryAddPending();
            }
        }
        else if (this.pendingProduct != null) {
            this.tryAddPending();
        }
        else if (this.rotateWorkingSlot()) {
            this.checkRecipe();
            if (this.func_70301_a(9).func_190926_b()) {
                return;
            }
            if (FuelManager.moistenerResource.containsKey(this.func_70301_a(9))) {
                final MoistenerFuel res = FuelManager.moistenerResource.get(this.func_70301_a(9));
                final int moistenerValue = res.getMoistenerValue();
                this.totalTime = moistenerValue;
                this.burnTime = moistenerValue;
            }
        }
        else {
            this.rotateReservoir();
        }
        errorLogic.setCondition(this.currentRecipe == null, EnumErrorCode.NO_RECIPE);
    }
    
    private boolean tryAddPending() {
        if (this.pendingProduct == null) {
            return false;
        }
        final boolean added = InventoryUtil.tryAddStack((IInventory)this, this.pendingProduct, 10, 1, true);
        this.getErrorLogic().setCondition(!added, EnumErrorCode.NO_SPACE_INVENTORY);
        if (added) {
            this.pendingProduct = null;
        }
        return added;
    }
    
    public void checkRecipe() {
        final IMoistenerRecipe sameRec = MoistenerRecipeManager.findMatchingRecipe(this.getInternalInventory().func_70301_a(11));
        if (this.currentRecipe != sameRec) {
            this.currentRecipe = sameRec;
            this.resetRecipe();
        }
        this.getErrorLogic().setCondition(this.currentRecipe == null, EnumErrorCode.NO_RECIPE);
    }
    
    private void resetRecipe() {
        if (this.currentRecipe == null) {
            this.currentProduct = null;
            this.productionTime = 0;
            this.timePerItem = 0;
        }
        else {
            this.currentProduct = this.currentRecipe.getProduct();
            this.productionTime = this.currentRecipe.getTimePerItem();
            this.timePerItem = this.currentRecipe.getTimePerItem();
        }
    }
    
    private int getFreeSlot(final ItemStack deposit, final int startSlot, final int endSlot, final boolean emptyOnly) {
        int slot = -1;
        for (int i = startSlot; i < endSlot; ++i) {
            final ItemStack slotStack = this.func_70301_a(i);
            if (slotStack.func_190926_b()) {
                if (slot < 0) {
                    slot = i;
                }
            }
            else if (!emptyOnly) {
                if (slotStack.func_77969_a(deposit)) {
                    if (slotStack.func_190916_E() < slotStack.func_77976_d()) {
                        slot = i;
                    }
                }
            }
        }
        return slot;
    }
    
    private int getFreeStashSlot(final ItemStack deposit, final boolean emptyOnly) {
        return this.getFreeSlot(deposit, 0, 6, emptyOnly);
    }
    
    private int getFreeReservoirSlot(final ItemStack deposit) {
        return this.getFreeSlot(deposit, 6, 9, false);
    }
    
    private int getNextResourceSlot(final int startSlot, final int endSlot) {
        int stage = -1;
        int resourceSlot = -1;
        final IInventoryAdapter inventory = this.getInternalInventory();
        for (int i = startSlot; i < endSlot; ++i) {
            final ItemStack slotStack = inventory.func_70301_a(i);
            if (!slotStack.func_190926_b()) {
                if (FuelManager.moistenerResource.containsKey(slotStack)) {
                    final MoistenerFuel res = FuelManager.moistenerResource.get(slotStack);
                    if (stage < 0 || res.getStage() < stage) {
                        stage = res.getStage();
                        resourceSlot = i;
                    }
                }
            }
        }
        return resourceSlot;
    }
    
    private boolean rotateWorkingSlot() {
        final IErrorLogic errorLogic = this.getErrorLogic();
        if (!this.func_70301_a(9).func_190926_b()) {
            ItemStack deposit;
            if (FuelManager.moistenerResource.containsKey(this.func_70301_a(9))) {
                final MoistenerFuel res = FuelManager.moistenerResource.get(this.func_70301_a(9));
                deposit = res.getProduct().func_77946_l();
            }
            else {
                deposit = this.func_70301_a(9).func_77946_l();
            }
            final int targetSlot = this.getFreeReservoirSlot(deposit);
            if (errorLogic.setCondition(targetSlot < 0, EnumErrorCode.NO_SPACE_INVENTORY)) {
                return false;
            }
            if (this.func_70301_a(targetSlot).func_190926_b()) {
                this.func_70299_a(targetSlot, deposit);
            }
            else {
                this.func_70301_a(targetSlot).func_190917_f(1);
            }
            this.func_70298_a(9, 1);
        }
        if (!this.func_70301_a(9).func_190926_b()) {
            return true;
        }
        final int resourceSlot = this.getNextResourceSlot(6, 9);
        if (errorLogic.setCondition(resourceSlot < 0, EnumErrorCode.NO_RESOURCE)) {
            return false;
        }
        this.func_70299_a(9, this.func_70298_a(resourceSlot, 1));
        return true;
    }
    
    private void rotateReservoir() {
        final ArrayList<Integer> slotsToShift = new ArrayList<Integer>();
        for (int i = 6; i < 9; ++i) {
            if (!this.func_70301_a(i).func_190926_b()) {
                if (!FuelManager.moistenerResource.containsKey(this.func_70301_a(i))) {
                    slotsToShift.add(i);
                }
            }
        }
        int shiftedSlots = 0;
        for (final int slot : slotsToShift) {
            final ItemStack slotStack = this.func_70301_a(slot);
            final int targetSlot = this.getFreeStashSlot(slotStack, true);
            if (targetSlot < 0) {
                continue;
            }
            this.func_70299_a(targetSlot, slotStack);
            this.func_70299_a(slot, ItemStack.field_190927_a);
            ++shiftedSlots;
        }
        for (int j = 0; j < (slotsToShift.isEmpty() ? 2 : shiftedSlots); ++j) {
            final int resourceSlot = this.getNextResourceSlot(0, 6);
            if (resourceSlot < 0) {
                break;
            }
            final int targetSlot2 = this.getFreeReservoirSlot(this.func_70301_a(resourceSlot));
            if (targetSlot2 < 0) {
                break;
            }
            if (this.func_70301_a(targetSlot2).func_190926_b()) {
                this.func_70299_a(targetSlot2, this.func_70301_a(resourceSlot));
                this.func_70299_a(resourceSlot, ItemStack.field_190927_a);
            }
            else {
                ItemStackUtil.mergeStacks(this.func_70301_a(resourceSlot), this.func_70301_a(targetSlot2));
            }
        }
    }
    
    public boolean isWorking() {
        return this.burnTime > 0 && this.resourceTank.getFluidAmount() > 0;
    }
    
    public boolean hasFuelMin(final float percentage) {
        int max = 0;
        int avail = 0;
        final IInventoryAdapter inventory = this.getInternalInventory();
        for (int i = 0; i < 6; ++i) {
            if (inventory.func_70301_a(i).func_190926_b()) {
                max += 64;
            }
            else if (FuelManager.moistenerResource.containsKey(inventory.func_70301_a(i))) {
                final MoistenerFuel res = FuelManager.moistenerResource.get(inventory.func_70301_a(i));
                if (res.getItem().func_77969_a(inventory.func_70301_a(i))) {
                    max += 64;
                    avail += inventory.func_70301_a(i).func_190916_E();
                }
            }
        }
        return avail / (float)max > percentage;
    }
    
    public boolean hasResourcesMin(final float percentage) {
        final IInventoryAdapter inventory = this.getInternalInventory();
        return !inventory.func_70301_a(11).func_190926_b() && inventory.func_70301_a(11).func_190916_E() / (float)inventory.func_70301_a(11).func_77976_d() > percentage;
    }
    
    public boolean isProducing() {
        return this.productionTime > 0;
    }
    
    public int getProductionProgressScaled(final int i) {
        if (this.timePerItem == 0) {
            return 0;
        }
        return this.productionTime * i / this.timePerItem;
    }
    
    public int getConsumptionProgressScaled(final int i) {
        if (this.totalTime == 0) {
            return 0;
        }
        return this.burnTime * i / this.totalTime;
    }
    
    public int getResourceScaled(final int i) {
        return this.resourceTank.getFluidAmount() * i / 10000;
    }
    
    public TankRenderInfo getResourceTankInfo() {
        return new TankRenderInfo((IFluidTank)this.resourceTank);
    }
    
    public TankRenderInfo getProductTankInfo() {
        return TankRenderInfo.EMPTY;
    }
    
    public TankManager getTankManager() {
        return this.tankManager;
    }
    
    public void getGUINetworkData(final int i, final int j) {
        switch (i) {
            case 0: {
                this.burnTime = j;
                break;
            }
            case 1: {
                this.totalTime = j;
                break;
            }
            case 2: {
                this.productionTime = j;
                break;
            }
            case 3: {
                this.timePerItem = j;
                break;
            }
        }
    }
    
    public void sendGUINetworkData(final Container container, final IContainerListener iCrafting) {
        iCrafting.func_71112_a(container, 0, this.burnTime);
        iCrafting.func_71112_a(container, 1, this.totalTime);
        iCrafting.func_71112_a(container, 2, this.productionTime);
        iCrafting.func_71112_a(container, 3, this.timePerItem);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiMoistener(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerMoistener(player.field_71071_by, this);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.tankManager);
        }
        return super.getCapability(capability, facing);
    }
}
