// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.tiles;

import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.core.fluids.ITankManager;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.farming.gui.IFarmLedgerDelegate;
import forestry.cultivation.gui.ContainerPlanter;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.cultivation.gui.GuiPlanter;
import net.minecraft.client.gui.inventory.GuiContainer;
import forestry.core.utils.VectUtil;
import forestry.api.farming.IFarmInventory;
import forestry.core.owner.IOwnerHandler;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.utils.PlayerUtil;
import net.minecraft.world.World;
import forestry.api.farming.IFarmable;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;
import forestry.core.config.Config;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import forestry.api.core.IErrorLogic;
import java.util.Comparator;
import java.util.Collection;
import forestry.api.farming.IFarmListener;
import java.util.Collections;
import java.util.Arrays;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import forestry.farming.multiblock.IFarmInventoryInternal;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import forestry.core.fluids.FilteredTank;
import forestry.core.inventory.IInventoryAdapter;
import java.util.LinkedList;
import java.util.EnumMap;
import forestry.farming.FarmRegistry;
import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3i;
import forestry.api.farming.IFarmLogic;
import forestry.farming.FarmHelper;
import forestry.core.owner.OwnerHandler;
import forestry.core.fluids.StandardTank;
import forestry.core.fluids.TankManager;
import forestry.cultivation.inventory.InventoryPlanter;
import forestry.farming.multiblock.FarmFertilizerManager;
import forestry.farming.multiblock.FarmHydrationManager;
import forestry.api.farming.ICrop;
import net.minecraft.item.ItemStack;
import java.util.Stack;
import forestry.farming.FarmTarget;
import java.util.List;
import forestry.api.farming.FarmDirection;
import java.util.Map;
import forestry.core.network.IStreamableGui;
import forestry.core.owner.IOwnedTile;
import forestry.core.tiles.ILiquidTankTile;
import forestry.core.tiles.IClimatised;
import forestry.api.farming.IFarmHousing;
import forestry.core.tiles.TilePowered;

public abstract class TilePlanter extends TilePowered implements IFarmHousing, IClimatised, ILiquidTankTile, IOwnedTile, IStreamableGui
{
    private final Map<FarmDirection, List<FarmTarget>> targets;
    private final Stack<ItemStack> pendingProduce;
    private final List<ICrop> pendingCrops;
    private final String identifier;
    private final FarmHydrationManager hydrationManager;
    private final FarmFertilizerManager fertilizerManager;
    private final InventoryPlanter inventory;
    private final TankManager tankManager;
    private final StandardTank resourceTank;
    private final OwnerHandler ownerHandler;
    private int platformHeight;
    private FarmHelper.Stage stage;
    private boolean isManual;
    private IFarmLogic logic;
    @Nullable
    private Vec3i offset;
    @Nullable
    private Vec3i area;
    
    public void setManual(final boolean manual) {
        this.isManual = manual;
        this.logic = FarmRegistry.getInstance().getProperties(this.identifier).getLogic(manual);
    }
    
    protected TilePlanter(final String identifier) {
        super(150, 1500);
        this.targets = new EnumMap<FarmDirection, List<FarmTarget>>(FarmDirection.class);
        this.pendingProduce = new Stack<ItemStack>();
        this.pendingCrops = new LinkedList<ICrop>();
        this.ownerHandler = new OwnerHandler();
        this.platformHeight = -1;
        this.stage = FarmHelper.Stage.CULTIVATE;
        this.identifier = identifier;
        this.setManual(false);
        this.setInternalInventory(this.inventory = new InventoryPlanter(this));
        this.hydrationManager = new FarmHydrationManager(this);
        this.fertilizerManager = new FarmFertilizerManager();
        this.resourceTank = new FilteredTank(10000).setFilters(FluidRegistry.WATER);
        this.tankManager = new TankManager(this, new StandardTank[] { this.resourceTank });
        this.setEnergyPerWorkCycle(10);
        this.setTicksPerWorkCycle(2);
    }
    
    public void func_174878_a(final BlockPos posIn) {
        super.func_174878_a(posIn);
        this.platformHeight = posIn.func_177956_o() - 2;
    }
    
    @Override
    public boolean hasWork() {
        return true;
    }
    
    @Override
    protected void updateServerSide() {
        super.updateServerSide();
        this.hydrationManager.updateServer(this.field_145850_b, this.getCoords());
        if (this.updateOnInterval(20)) {
            this.inventory.drainCan(this.tankManager);
        }
    }
    
    @Override
    protected boolean workCycle() {
        if (this.targets.isEmpty() || this.updateOnInterval(10)) {
            this.setUpFarmlandTargets();
        }
        final IErrorLogic errorLogic = this.getErrorLogic();
        final boolean hasFertilizer = this.fertilizerManager.maintainFertilizer(this.inventory);
        if (errorLogic.setCondition(!hasFertilizer, EnumErrorCode.NO_FERTILIZER)) {
            return false;
        }
        if (!this.pendingProduce.isEmpty()) {
            final boolean added = this.inventory.tryAddPendingProduce(this.pendingProduce);
            errorLogic.setCondition(!added, EnumErrorCode.NO_SPACE_INVENTORY);
            return added;
        }
        if (this.pendingCrops.isEmpty()) {
            FarmHelper.FarmWorkStatus farmWorkStatus = new FarmHelper.FarmWorkStatus();
            final List<FarmDirection> farmDirections = Arrays.asList(FarmDirection.values());
            Collections.shuffle(farmDirections, this.field_145850_b.field_73012_v);
            for (final FarmDirection farmSide : farmDirections) {
                final IFarmLogic logic = this.getFarmLogic(farmSide);
                if (this.collectWindfall()) {
                    farmWorkStatus.didWork = true;
                }
                final List<FarmTarget> farmTargets = this.targets.get(farmSide);
                if (this.stage == FarmHelper.Stage.HARVEST) {
                    final Collection<ICrop> harvested = FarmHelper.harvestTargets(this.field_145850_b, farmTargets, logic, (Iterable<IFarmListener>)Collections.emptySet());
                    farmWorkStatus.didWork = !harvested.isEmpty();
                    if (!harvested.isEmpty()) {
                        this.pendingCrops.addAll(harvested);
                        this.pendingCrops.sort(FarmHelper.TopDownICropComparator.INSTANCE);
                    }
                }
                else if (this.stage == FarmHelper.Stage.CULTIVATE) {
                    farmWorkStatus = this.cultivateTargets(farmWorkStatus, farmTargets, farmSide);
                }
                if (farmWorkStatus.didWork) {
                    break;
                }
            }
            if (this.stage == FarmHelper.Stage.CULTIVATE) {
                errorLogic.setCondition(!farmWorkStatus.hasFarmland, EnumErrorCode.NO_FARMLAND);
                errorLogic.setCondition(!farmWorkStatus.hasFertilizer, EnumErrorCode.NO_FERTILIZER);
                errorLogic.setCondition(!farmWorkStatus.hasLiquid, EnumErrorCode.NO_LIQUID_FARM);
            }
            this.stage = this.stage.next();
            return false;
        }
        final ICrop first = this.pendingCrops.get(0);
        if (this.cullCrop(first)) {
            this.pendingCrops.remove(0);
            return true;
        }
        return false;
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound data) {
        data = super.func_189515_b(data);
        this.hydrationManager.writeToNBT(data);
        this.tankManager.writeToNBT(data);
        this.fertilizerManager.writeToNBT(data);
        this.ownerHandler.writeToNBT(data);
        data.func_74757_a("isManual", this.isManual);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.hydrationManager.readFromNBT(data);
        this.tankManager.readFromNBT(data);
        this.fertilizerManager.readFromNBT(data);
        this.ownerHandler.readFromNBT(data);
        this.setManual(data.func_74767_n("isManual"));
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        this.tankManager.writeData(data);
        this.hydrationManager.writeData(data);
        this.fertilizerManager.writeData(data);
    }
    
    @Override
    public void readGuiData(final PacketBufferForestry data) throws IOException {
        this.tankManager.readData(data);
        this.hydrationManager.readData(data);
        this.fertilizerManager.readData(data);
    }
    
    private void setUpFarmlandTargets() {
        final BlockPos targetStart = this.getCoords();
        BlockPos minPos = this.field_174879_c;
        BlockPos maxPos = this.field_174879_c;
        int size = 1;
        int extend = Config.planterExtend;
        if (Config.ringFarms) {
            final int ringSize = Config.ringSize;
            minPos = this.field_174879_c.func_177982_a(-ringSize, 0, -ringSize);
            maxPos = this.field_174879_c.func_177982_a(ringSize, 0, ringSize);
            size = 1 + ringSize * 2;
            --extend;
        }
        FarmHelper.createTargets(this.field_145850_b, this, this.targets, targetStart, extend, size, size, minPos, maxPos);
        FarmHelper.setExtents(this.field_145850_b, this, this.targets);
    }
    
    private boolean cullCrop(final ICrop crop) {
        final int fertilizerConsumption = Math.round(this.logic.getFertilizerConsumption() * Config.fertilizerModifier * 2.0f);
        final IErrorLogic errorLogic = this.getErrorLogic();
        final Boolean hasFertilizer = this.fertilizerManager.hasFertilizer(this.inventory, fertilizerConsumption);
        if (errorLogic.setCondition(!hasFertilizer, EnumErrorCode.NO_FERTILIZER)) {
            return false;
        }
        final float hydrationModifier = this.hydrationManager.getHydrationModifier();
        final int waterConsumption = this.logic.getWaterConsumption(hydrationModifier);
        final FluidStack requiredLiquid = new FluidStack(FluidRegistry.WATER, waterConsumption);
        final boolean hasLiquid = requiredLiquid.amount == 0 || this.hasLiquid(requiredLiquid);
        if (errorLogic.setCondition(!hasLiquid, EnumErrorCode.NO_LIQUID_FARM)) {
            return false;
        }
        final NonNullList<ItemStack> harvested = crop.harvest();
        if (harvested != null) {
            this.fertilizerManager.removeFertilizer(this.inventory, fertilizerConsumption);
            this.removeLiquid(requiredLiquid);
            this.inventory.stowHarvest((Iterable<ItemStack>)harvested, this.pendingProduce);
        }
        return true;
    }
    
    private boolean collectWindfall() {
        final NonNullList<ItemStack> collected = this.logic.collect(this.field_145850_b, this);
        if (collected.isEmpty()) {
            return false;
        }
        for (final ItemStack produce : collected) {
            this.inventory.addProduce(produce);
            this.pendingProduce.push(produce);
        }
        return true;
    }
    
    private FarmHelper.FarmWorkStatus cultivateTargets(final FarmHelper.FarmWorkStatus farmWorkStatus, final List<FarmTarget> farmTargets, final FarmDirection farmSide) {
        boolean hasFarmland = false;
        for (final FarmTarget target : farmTargets) {
            if (target.getExtent() > 0) {
                hasFarmland = true;
                farmWorkStatus.hasFarmland = true;
                break;
            }
        }
        if (hasFarmland && !FarmHelper.isCycleCanceledByListeners(this.logic, farmSide, (Iterable<IFarmListener>)Collections.emptySet())) {
            final float hydrationModifier = this.hydrationManager.getHydrationModifier();
            final int fertilizerConsumption = Math.round(this.logic.getFertilizerConsumption() * Config.fertilizerModifier * 2.0f);
            final int liquidConsumption = this.logic.getWaterConsumption(hydrationModifier);
            final FluidStack liquid = new FluidStack(FluidRegistry.WATER, liquidConsumption);
            for (final FarmTarget target2 : farmTargets) {
                if (!this.fertilizerManager.hasFertilizer(this.inventory, fertilizerConsumption)) {
                    farmWorkStatus.hasFertilizer = false;
                }
                else if (liquid.amount > 0 && !this.hasLiquid(liquid)) {
                    farmWorkStatus.hasLiquid = false;
                }
                else {
                    if (!FarmHelper.cultivateTarget(this.field_145850_b, this, target2, this.logic, (Iterable<IFarmListener>)Collections.emptySet())) {
                        continue;
                    }
                    this.fertilizerManager.removeFertilizer(this.inventory, fertilizerConsumption);
                    this.removeLiquid(liquid);
                    farmWorkStatus.didWork = true;
                }
            }
        }
        return farmWorkStatus;
    }
    
    @Override
    public BlockPos getCoords() {
        return this.field_174879_c;
    }
    
    @Override
    public Vec3i getArea() {
        if (this.area == null) {
            int basisArea = 5;
            if (Config.ringFarms) {
                basisArea = basisArea + 1 + Config.ringSize * 2;
            }
            this.area = new Vec3i(basisArea + Config.planterExtend, 13, basisArea + Config.planterExtend);
        }
        return this.area;
    }
    
    @Override
    public Vec3i getOffset() {
        if (this.offset == null) {
            final Vec3i area = this.getArea();
            this.offset = new Vec3i(-area.func_177958_n() / 2, -2, -area.func_177952_p() / 2);
        }
        return this.offset;
    }
    
    @Override
    public boolean doWork() {
        return false;
    }
    
    @Override
    public boolean hasLiquid(final FluidStack liquid) {
        final FluidStack drained = this.resourceTank.drainInternal(liquid, false);
        return liquid.isFluidStackIdentical(drained);
    }
    
    @Override
    public void removeLiquid(final FluidStack liquid) {
        this.resourceTank.drain(liquid.amount, true);
    }
    
    @Override
    public boolean plantGermling(final IFarmable germling, final World world, final BlockPos pos) {
        final EntityPlayer player = PlayerUtil.getFakePlayer(world, this.getOwnerHandler().getOwner());
        return player != null && this.inventory.plantGermling(germling, player, pos);
    }
    
    @Override
    public IOwnerHandler getOwnerHandler() {
        return this.ownerHandler;
    }
    
    @Override
    public boolean plantGermling(final IFarmable farmable, final World world, final BlockPos pos, final FarmDirection direction) {
        final EntityPlayer player = PlayerUtil.getFakePlayer(world, this.getOwnerHandler().getOwner());
        return player != null && this.inventory.plantGermling(farmable, player, pos, direction);
    }
    
    @Override
    public boolean isValidPlatform(final World world, final BlockPos pos) {
        return pos.func_177956_o() == this.platformHeight;
    }
    
    @Override
    public boolean isSquare() {
        return true;
    }
    
    @Override
    public boolean canPlantSoil(final boolean manual) {
        return !this.isManual;
    }
    
    @Override
    public IFarmInventory getFarmInventory() {
        return this.inventory;
    }
    
    @Override
    public void setFarmLogic(final FarmDirection direction, final IFarmLogic logic) {
    }
    
    @Override
    public void resetFarmLogic(final FarmDirection direction) {
    }
    
    @Override
    public IFarmLogic getFarmLogic(final FarmDirection direction) {
        return this.getFarmLogic();
    }
    
    public IFarmLogic getFarmLogic() {
        return this.logic;
    }
    
    @Override
    public int getStoredFertilizerScaled(final int scale) {
        return this.fertilizerManager.getStoredFertilizerScaled(this.inventory, scale);
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        this.targets.clear();
    }
    
    @Override
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound data = super.func_189517_E_();
        this.hydrationManager.writeToNBT(data);
        this.tankManager.writeToNBT(data);
        this.fertilizerManager.writeToNBT(data);
        return data;
    }
    
    protected final BlockPos translateWithOffset(final BlockPos pos, final FarmDirection farmDirection, final int step) {
        return VectUtil.scale(farmDirection.getFacing().func_176730_m(), (float)step).func_177971_a((Vec3i)pos);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiPlanter(this, player.field_71071_by);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerPlanter(this, player.field_71071_by);
    }
    
    public IFarmLedgerDelegate getFarmLedgerDelegate() {
        return this.hydrationManager;
    }
    
    @Override
    public EnumTemperature getTemperature() {
        return EnumTemperature.getFromValue(this.getExactTemperature());
    }
    
    @Override
    public EnumHumidity getHumidity() {
        return EnumHumidity.getFromValue(this.getExactHumidity());
    }
    
    @Override
    public float getExactTemperature() {
        final BlockPos coords = this.getCoordinates();
        return this.field_145850_b.func_180494_b(coords).func_180626_a(coords);
    }
    
    @Override
    public float getExactHumidity() {
        final BlockPos coords = this.getCoordinates();
        return this.field_145850_b.func_180494_b(coords).func_76727_i();
    }
    
    @Override
    public ITankManager getTankManager() {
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
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.getTankManager());
        }
        return super.getCapability(capability, facing);
    }
    
    protected NonNullList<ItemStack> createList(final ItemStack... stacks) {
        return (NonNullList<ItemStack>)NonNullList.func_193580_a((Object)ItemStack.field_190927_a, (Object[])stacks);
    }
    
    public abstract NonNullList<ItemStack> createGermlingStacks();
    
    public abstract NonNullList<ItemStack> createResourceStacks();
    
    public abstract NonNullList<ItemStack> createProductionStacks();
}
