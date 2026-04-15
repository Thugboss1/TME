// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.multiblock;

import forestry.core.fluids.ITankManager;
import com.google.common.base.MoreObjects;
import net.minecraft.block.state.IBlockState;
import forestry.api.circuits.CircuitSocketType;
import forestry.api.circuits.ICircuitSocketType;
import forestry.farming.FarmRegistry;
import com.google.common.base.Preconditions;
import forestry.api.farming.IFarmInventory;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.utils.PlayerUtil;
import forestry.api.farming.IFarmable;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.farming.IFarmHousing;
import forestry.core.config.Config;
import forestry.api.core.IErrorLogic;
import java.util.Comparator;
import java.util.Collection;
import java.util.Collections;
import java.util.Arrays;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.api.circuits.ICircuitBoard;
import forestry.api.circuits.ChipsetManager;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.util.math.BlockPos;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import forestry.core.multiblock.IMultiblockControllerInternal;
import forestry.farming.tiles.TileFarmPlain;
import java.util.Iterator;
import forestry.core.multiblock.MultiblockValidationException;
import forestry.core.utils.Translator;
import forestry.farming.tiles.TileFarmGearbox;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.multiblock.IMultiblockComponent;
import forestry.core.inventory.FakeInventoryAdapter;
import forestry.core.inventory.IInventoryAdapter;
import forestry.farming.gui.IFarmLedgerDelegate;
import forestry.core.tiles.IClimatised;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import forestry.core.fluids.FilteredTank;
import java.util.HashSet;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.EnumMap;
import forestry.core.multiblock.IMultiblockSizeLimits;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3i;
import forestry.core.fluids.StandardTank;
import forestry.core.fluids.TankManager;
import forestry.core.inventory.InventoryAdapter;
import forestry.api.farming.IFarmListener;
import java.util.Set;
import forestry.api.multiblock.IFarmComponent;
import forestry.farming.FarmHelper;
import net.minecraft.item.ItemStack;
import java.util.Stack;
import forestry.api.farming.ICrop;
import javax.annotation.Nullable;
import forestry.api.farming.IFarmLogic;
import forestry.farming.FarmTarget;
import java.util.List;
import forestry.api.farming.FarmDirection;
import java.util.Map;
import forestry.core.tiles.ILiquidTankTile;
import forestry.core.multiblock.RectangularMultiblockControllerBase;

public class FarmController extends RectangularMultiblockControllerBase implements IFarmControllerInternal, ILiquidTankTile
{
    private final Map<FarmDirection, List<FarmTarget>> targets;
    private int allowedExtent;
    @Nullable
    private IFarmLogic harvestProvider;
    private final List<ICrop> pendingCrops;
    private final Stack<ItemStack> pendingProduce;
    private FarmHelper.Stage stage;
    private final Map<IFarmComponent.Active, Integer> farmActiveComponents;
    private final Set<IFarmListener> farmListeners;
    private final Map<FarmDirection, IFarmLogic> farmLogics;
    private final InventoryAdapter sockets;
    private final InventoryFarm inventory;
    private final TankManager tankManager;
    private final StandardTank resourceTank;
    private final FarmHydrationManager hydrationManager;
    private final FarmFertilizerManager fertilizerManager;
    private int noPowerTime;
    private int farmWorkTicks;
    @Nullable
    private Vec3i offset;
    @Nullable
    private Vec3i area;
    
    public FarmController(final World world) {
        super(world, FarmMultiblockSizeLimits.instance);
        this.targets = new EnumMap<FarmDirection, List<FarmTarget>>(FarmDirection.class);
        this.allowedExtent = 0;
        this.pendingCrops = new LinkedList<ICrop>();
        this.pendingProduce = new Stack<ItemStack>();
        this.stage = FarmHelper.Stage.CULTIVATE;
        this.farmActiveComponents = new HashMap<IFarmComponent.Active, Integer>();
        this.farmListeners = new HashSet<IFarmListener>();
        this.farmLogics = new EnumMap<FarmDirection, IFarmLogic>(FarmDirection.class);
        this.noPowerTime = 0;
        this.farmWorkTicks = 0;
        this.resourceTank = new FilteredTank(10000).setFilters(FluidRegistry.WATER);
        this.tankManager = new TankManager(this, new StandardTank[] { this.resourceTank });
        this.inventory = new InventoryFarm(this);
        this.sockets = new InventoryAdapter(1, "sockets");
        this.hydrationManager = new FarmHydrationManager(this);
        this.fertilizerManager = new FarmFertilizerManager();
        this.refreshFarmLogics();
    }
    
    @Override
    public IFarmLedgerDelegate getFarmLedgerDelegate() {
        return this.hydrationManager;
    }
    
    @Override
    public IInventoryAdapter getInternalInventory() {
        if (this.isAssembled()) {
            return this.inventory;
        }
        return FakeInventoryAdapter.instance();
    }
    
    @Override
    public TankManager getTankManager() {
        return this.tankManager;
    }
    
    public void onAttachedPartWithMultiblockData(final IMultiblockComponent part, final NBTTagCompound data) {
        this.readFromNBT(data);
    }
    
    @Override
    protected void onBlockAdded(final IMultiblockComponent newPart) {
        if (newPart instanceof IFarmComponent.Listener) {
            final IFarmComponent.Listener listenerPart = (IFarmComponent.Listener)newPart;
            this.farmListeners.add(listenerPart.getFarmListener());
        }
        if (newPart instanceof IFarmComponent.Active) {
            this.farmActiveComponents.put((IFarmComponent.Active)newPart, this.world.field_73012_v.nextInt(256));
        }
    }
    
    @Override
    protected void onBlockRemoved(final IMultiblockComponent oldPart) {
        if (oldPart instanceof IFarmComponent.Listener) {
            final IFarmComponent.Listener listenerPart = (IFarmComponent.Listener)oldPart;
            this.farmListeners.remove(listenerPart.getFarmListener());
        }
        if (oldPart instanceof IFarmComponent.Active) {
            this.farmActiveComponents.remove(oldPart);
        }
    }
    
    @Override
    protected void isMachineWhole() throws MultiblockValidationException {
        super.isMachineWhole();
        boolean hasGearbox = false;
        for (final IMultiblockComponent part : this.connectedParts) {
            if (part instanceof TileFarmGearbox) {
                hasGearbox = true;
                break;
            }
        }
        if (!hasGearbox) {
            throw new MultiblockValidationException(Translator.translateToLocal("for.multiblock.farm.error.needGearbox"));
        }
    }
    
    @Override
    protected void onMachineDisassembled() {
        super.onMachineDisassembled();
        this.targets.clear();
    }
    
    public void isGoodForExteriorLevel(final IMultiblockComponent part, final int level) throws MultiblockValidationException {
        if (level == 2 && !(part instanceof TileFarmPlain)) {
            throw new MultiblockValidationException(Translator.translateToLocal("for.multiblock.farm.error.needPlainBand"));
        }
    }
    
    public void isGoodForInterior(final IMultiblockComponent part) throws MultiblockValidationException {
        if (!(part instanceof TileFarmPlain)) {
            throw new MultiblockValidationException(Translator.translateToLocal("for.multiblock.farm.error.needPlainInterior"));
        }
    }
    
    public void onAssimilate(final IMultiblockControllerInternal assimilated) {
    }
    
    @Override
    public void onAssimilated(final IMultiblockControllerInternal assimilator) {
    }
    
    @Override
    protected boolean updateServer(final int tickCount) {
        this.hydrationManager.updateServer(this.world, this.getTopCenterCoord());
        if (this.updateOnInterval(20)) {
            this.inventory.drainCan(this.tankManager);
        }
        boolean hasPower = false;
        for (final Map.Entry<IFarmComponent.Active, Integer> entry : this.farmActiveComponents.entrySet()) {
            final IFarmComponent.Active farmComponent = entry.getKey();
            if (farmComponent instanceof TileFarmGearbox) {
                hasPower |= (((TileFarmGearbox)farmComponent).getEnergyManager().getEnergyStored() > 0);
            }
            final int tickOffset = entry.getValue();
            farmComponent.updateServer(tickCount + tickOffset);
        }
        if (hasPower) {
            this.noPowerTime = 0;
            this.getErrorLogic().setCondition(false, EnumErrorCode.NO_POWER);
        }
        else if (this.noPowerTime <= 4) {
            ++this.noPowerTime;
        }
        else {
            this.getErrorLogic().setCondition(true, EnumErrorCode.NO_POWER);
        }
        return true;
    }
    
    @Override
    protected void updateClient(final int tickCount) {
        for (final Map.Entry<IFarmComponent.Active, Integer> entry : this.farmActiveComponents.entrySet()) {
            final IFarmComponent.Active farmComponent = entry.getKey();
            final int tickOffset = entry.getValue();
            farmComponent.updateClient(tickCount + tickOffset);
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound data) {
        data = super.writeToNBT(data);
        this.sockets.writeToNBT(data);
        this.hydrationManager.writeToNBT(data);
        this.tankManager.writeToNBT(data);
        this.fertilizerManager.writeToNBT(data);
        this.inventory.writeToNBT(data);
        return data;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.sockets.readFromNBT(data);
        this.hydrationManager.readFromNBT(data);
        this.tankManager.readFromNBT(data);
        this.fertilizerManager.readFromNBT(data);
        this.inventory.readFromNBT(data);
        this.refreshFarmLogics();
    }
    
    @Override
    public void formatDescriptionPacket(final NBTTagCompound data) {
        this.sockets.writeToNBT(data);
        this.hydrationManager.writeToNBT(data);
        this.tankManager.writeToNBT(data);
        this.fertilizerManager.writeToNBT(data);
    }
    
    @Override
    public void decodeDescriptionPacket(final NBTTagCompound data) {
        this.sockets.readFromNBT(data);
        this.hydrationManager.readFromNBT(data);
        this.tankManager.readFromNBT(data);
        this.fertilizerManager.readFromNBT(data);
        this.refreshFarmLogics();
    }
    
    @Override
    public BlockPos getCoordinates() {
        return this.getReferenceCoord();
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        this.tankManager.writeData(data);
        this.hydrationManager.writeData(data);
        this.fertilizerManager.writeData(data);
        this.sockets.writeData(data);
    }
    
    @Override
    public void readGuiData(final PacketBufferForestry data) throws IOException {
        this.tankManager.readData(data);
        this.hydrationManager.readData(data);
        this.fertilizerManager.readData(data);
        this.sockets.readData(data);
        this.refreshFarmLogics();
    }
    
    private void refreshFarmLogics() {
        for (final FarmDirection direction : FarmDirection.values()) {
            this.resetFarmLogic(direction);
        }
        final ItemStack chip = this.sockets.func_70301_a(0);
        if (!chip.func_190926_b()) {
            final ICircuitBoard chipset = ChipsetManager.circuitRegistry.getCircuitBoard(chip);
            if (chipset != null) {
                chipset.onLoad(this);
            }
        }
    }
    
    @Override
    public EnumTemperature getTemperature() {
        final BlockPos coords = this.getReferenceCoord();
        return EnumTemperature.getFromBiome(this.world.func_180494_b(coords), coords);
    }
    
    @Override
    public EnumHumidity getHumidity() {
        return EnumHumidity.getFromValue(this.getExactHumidity());
    }
    
    @Override
    public float getExactTemperature() {
        final BlockPos coords = this.getReferenceCoord();
        return this.world.func_180494_b(coords).func_180626_a(coords);
    }
    
    @Override
    public float getExactHumidity() {
        final BlockPos coords = this.getReferenceCoord();
        return this.world.func_180494_b(coords).func_76727_i();
    }
    
    public BlockPos getCoords() {
        return this.getCenterCoord();
    }
    
    public Vec3i getOffset() {
        if (this.offset == null) {
            final Vec3i area = this.getArea();
            this.offset = new Vec3i(-area.func_177958_n() / 2, -2, -area.func_177952_p() / 2);
        }
        return this.offset;
    }
    
    public Vec3i getArea() {
        if (this.area == null) {
            this.area = new Vec3i(7 + this.allowedExtent * 2, 13, 7 + this.allowedExtent * 2);
        }
        return this.area;
    }
    
    @Override
    public String getUnlocalizedType() {
        return "for.multiblock.farm.type";
    }
    
    public boolean doWork() {
        ++this.farmWorkTicks;
        if (this.targets.isEmpty() || this.farmWorkTicks % 20 == 0) {
            this.setUpFarmlandTargets();
        }
        final IErrorLogic errorLogic = this.getErrorLogic();
        if (!this.pendingProduce.isEmpty()) {
            final boolean added = this.inventory.tryAddPendingProduce(this.pendingProduce);
            errorLogic.setCondition(!added, EnumErrorCode.NO_SPACE_INVENTORY);
            return added;
        }
        final boolean hasFertilizer = this.fertilizerManager.maintainFertilizer(this.inventory);
        if (errorLogic.setCondition(!hasFertilizer, EnumErrorCode.NO_FERTILIZER)) {
            return false;
        }
        if (this.pendingCrops.isEmpty() || this.harvestProvider == null) {
            FarmHelper.FarmWorkStatus farmWorkStatus = new FarmHelper.FarmWorkStatus();
            final List<FarmDirection> farmDirections = Arrays.asList(FarmDirection.values());
            Collections.shuffle(farmDirections, this.world.field_73012_v);
            for (final FarmDirection farmSide : farmDirections) {
                final IFarmLogic logic = this.getFarmLogic(farmSide);
                if (this.collectWindfall(logic)) {
                    farmWorkStatus.didWork = true;
                }
                final List<FarmTarget> farmTargets = this.targets.get(farmSide);
                if (this.stage == FarmHelper.Stage.HARVEST) {
                    final Collection<ICrop> harvested = FarmHelper.harvestTargets(this.world, farmTargets, logic, this.farmListeners);
                    farmWorkStatus.didWork = !harvested.isEmpty();
                    if (!harvested.isEmpty()) {
                        this.pendingCrops.addAll(harvested);
                        this.pendingCrops.sort(FarmHelper.TopDownICropComparator.INSTANCE);
                        this.harvestProvider = logic;
                    }
                }
                else if (this.stage == FarmHelper.Stage.CULTIVATE) {
                    farmWorkStatus = this.cultivateTargets(farmWorkStatus, farmTargets, logic, farmSide);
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
            return farmWorkStatus.didWork;
        }
        final ICrop first = this.pendingCrops.get(0);
        if (this.cullCrop(first, this.harvestProvider)) {
            this.pendingCrops.remove(0);
            return true;
        }
        return false;
    }
    
    private void setUpFarmlandTargets() {
        final BlockPos targetStart = this.getCoords();
        final BlockPos max = this.getMaximumCoord();
        final BlockPos min = this.getMinimumCoord();
        final int sizeNorthSouth = Math.abs(max.func_177952_p() - min.func_177952_p()) + 1;
        final int sizeEastWest = Math.abs(max.func_177958_n() - min.func_177958_n()) + 1;
        this.allowedExtent = Math.max(sizeNorthSouth, sizeEastWest) * Config.farmSize + 1;
        FarmHelper.createTargets(this.world, this, this.targets, targetStart, this.allowedExtent, sizeNorthSouth, sizeEastWest, min, max);
        FarmHelper.setExtents(this.world, this, this.targets);
    }
    
    private FarmHelper.FarmWorkStatus cultivateTargets(final FarmHelper.FarmWorkStatus farmWorkStatus, final List<FarmTarget> farmTargets, final IFarmLogic logic, final FarmDirection farmSide) {
        boolean hasFarmland = false;
        for (final FarmTarget target : farmTargets) {
            if (target.getExtent() > 0) {
                hasFarmland = true;
                farmWorkStatus.hasFarmland = true;
                break;
            }
        }
        if (hasFarmland && !FarmHelper.isCycleCanceledByListeners(logic, farmSide, this.farmListeners)) {
            final float hydrationModifier = this.hydrationManager.getHydrationModifier();
            final int fertilizerConsumption = Math.round(logic.getFertilizerConsumption() * Config.fertilizerModifier);
            final int liquidConsumption = logic.getWaterConsumption(hydrationModifier);
            final FluidStack liquid = new FluidStack(FluidRegistry.WATER, liquidConsumption);
            for (final FarmTarget target2 : farmTargets) {
                if (!this.fertilizerManager.hasFertilizer(this.inventory, fertilizerConsumption)) {
                    farmWorkStatus.hasFertilizer = false;
                }
                else if (liquid.amount > 0 && !this.hasLiquid(liquid)) {
                    farmWorkStatus.hasLiquid = false;
                }
                else {
                    if (!FarmHelper.cultivateTarget(this.world, this, target2, logic, this.farmListeners)) {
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
    
    private boolean collectWindfall(final IFarmLogic logic) {
        final NonNullList<ItemStack> collected = logic.collect(this.world, this);
        if (collected.isEmpty()) {
            return false;
        }
        for (final IFarmListener listener : this.farmListeners) {
            listener.hasCollected(collected, logic);
        }
        for (final ItemStack produce : collected) {
            this.inventory.addProduce(produce);
            this.pendingProduce.push(produce);
        }
        return true;
    }
    
    private boolean cullCrop(final ICrop crop, final IFarmLogic provider) {
        for (final IFarmListener listener : this.farmListeners) {
            if (listener.beforeCropHarvest(crop)) {
                return true;
            }
        }
        final int fertilizerConsumption = Math.round(provider.getFertilizerConsumption() * Config.fertilizerModifier);
        final IErrorLogic errorLogic = this.getErrorLogic();
        final Boolean hasFertilizer = this.fertilizerManager.hasFertilizer(this.inventory, fertilizerConsumption);
        if (errorLogic.setCondition(!hasFertilizer, EnumErrorCode.NO_FERTILIZER)) {
            return false;
        }
        final float hydrationModifier = this.hydrationManager.getHydrationModifier();
        final int waterConsumption = provider.getWaterConsumption(hydrationModifier);
        final FluidStack requiredLiquid = new FluidStack(FluidRegistry.WATER, waterConsumption);
        final boolean hasLiquid = requiredLiquid.amount == 0 || this.hasLiquid(requiredLiquid);
        if (errorLogic.setCondition(!hasLiquid, EnumErrorCode.NO_LIQUID_FARM)) {
            return false;
        }
        final NonNullList<ItemStack> harvested = crop.harvest();
        if (harvested != null) {
            this.fertilizerManager.removeFertilizer(this.inventory, fertilizerConsumption);
            this.removeLiquid(requiredLiquid);
            for (final IFarmListener listener2 : this.farmListeners) {
                listener2.afterCropHarvest(harvested, crop);
            }
            this.inventory.stowHarvest((Iterable<ItemStack>)harvested, this.pendingProduce);
        }
        return true;
    }
    
    public int getStoredFertilizerScaled(final int scale) {
        return this.fertilizerManager.getStoredFertilizerScaled(this.inventory, scale);
    }
    
    public boolean hasLiquid(final FluidStack liquid) {
        final FluidStack drained = this.resourceTank.drainInternal(liquid, false);
        return liquid.isFluidStackIdentical(drained);
    }
    
    public void removeLiquid(final FluidStack liquid) {
        this.resourceTank.drain(liquid.amount, true);
    }
    
    public boolean plantGermling(final IFarmable germling, final World world, final BlockPos pos) {
        final EntityPlayer player = PlayerUtil.getFakePlayer(world, this.getOwnerHandler().getOwner());
        return player != null && this.inventory.plantGermling(germling, player, pos);
    }
    
    public IFarmInventory getFarmInventory() {
        return this.inventory;
    }
    
    public void setFarmLogic(final FarmDirection direction, final IFarmLogic logic) {
        Preconditions.checkNotNull((Object)direction);
        Preconditions.checkNotNull((Object)logic, (Object)"logic must not be null");
        this.farmLogics.put(direction, logic);
    }
    
    public void resetFarmLogic(final FarmDirection direction) {
        this.setFarmLogic(direction, FarmRegistry.getInstance().getProperties("farmArboreal").getLogic(false));
    }
    
    public IFarmLogic getFarmLogic(final FarmDirection direction) {
        return this.farmLogics.get(direction);
    }
    
    @Override
    public int getSocketCount() {
        return this.sockets.func_70302_i_();
    }
    
    @Override
    public ItemStack getSocket(final int slot) {
        return this.sockets.func_70301_a(slot);
    }
    
    @Override
    public void setSocket(final int slot, final ItemStack stack) {
        if (ChipsetManager.circuitRegistry.isChipset(stack) || stack.func_190926_b()) {
            if (!this.sockets.func_70301_a(slot).func_190926_b() && ChipsetManager.circuitRegistry.isChipset(this.sockets.func_70301_a(slot))) {
                final ICircuitBoard chipset = ChipsetManager.circuitRegistry.getCircuitBoard(this.sockets.func_70301_a(slot));
                if (chipset != null) {
                    chipset.onRemoval(this);
                }
            }
            this.sockets.func_70299_a(slot, stack);
            this.refreshFarmLogics();
            if (!stack.func_190926_b()) {
                final ICircuitBoard chipset = ChipsetManager.circuitRegistry.getCircuitBoard(stack);
                if (chipset != null) {
                    chipset.onInsertion(this);
                }
            }
        }
    }
    
    @Override
    public ICircuitSocketType getSocketType() {
        return CircuitSocketType.FARM;
    }
    
    public boolean canPlantSoil(final boolean manual) {
        return true;
    }
    
    public boolean isValidPlatform(final World world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        return FarmHelper.bricks.contains((Object)blockState.func_177230_c());
    }
    
    public boolean isSquare() {
        return Config.squareFarms;
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("stage", (Object)this.stage).add("logic", (Object)this.farmLogics.toString()).toString();
    }
}
