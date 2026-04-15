// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.fluids.capability.IFluidHandler;
import java.util.Collection;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import blusunrize.immersiveengineering.api.ApiUtils;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.ChatUtils;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.api.IEEnums;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.util.Utils;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import java.util.List;
import java.util.Optional;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorageAdvanced;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;

public abstract class TileEntityMultiblockMetal<T extends TileEntityMultiblockMetal<T, R>, R extends IMultiblockRecipe> extends TileEntityMultiblockPart<T> implements IIEInventory, EnergyHelper.IIEInternalFluxHandler, IEBlockInterfaces.IHammerInteraction, IEBlockInterfaces.IMirrorAble, IEBlockInterfaces.IProcessTile, IEBlockInterfaces.IComparatorOverride
{
    public final FluxStorageAdvanced energyStorage;
    protected final boolean hasRedstoneControl;
    protected final MultiblockHandler.IMultiblock mutliblockInstance;
    protected boolean redstoneControlInverted;
    public Optional<Boolean> computerOn;
    EnergyHelper.IEForgeEnergyWrapper wrapper;
    public List<MultiblockProcess<R>> processQueue;
    public int tickedProcesses;
    
    public TileEntityMultiblockMetal(final MultiblockHandler.IMultiblock mutliblockInstance, final int[] structureDimensions, final int energyCapacity, final boolean redstoneControl) {
        super(structureDimensions);
        this.redstoneControlInverted = false;
        this.computerOn = Optional.empty();
        this.wrapper = new EnergyHelper.IEForgeEnergyWrapper(this, null);
        this.processQueue = new ArrayList<MultiblockProcess<R>>();
        this.tickedProcesses = 0;
        this.energyStorage = new FluxStorageAdvanced(energyCapacity);
        this.hasRedstoneControl = redstoneControl;
        this.mutliblockInstance = mutliblockInstance;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.energyStorage.readFromNBT(nbt);
        this.redstoneControlInverted = nbt.func_74767_n("redstoneControlInverted");
        final NBTTagList processNBT = nbt.func_150295_c("processQueue", 10);
        this.processQueue.clear();
        for (int i = 0; i < processNBT.func_74745_c(); ++i) {
            final NBTTagCompound tag = processNBT.func_150305_b(i);
            final IMultiblockRecipe recipe = this.readRecipeFromNBT(tag);
            if (recipe != null) {
                final int processTick = tag.func_74762_e("process_processTick");
                final MultiblockProcess process = this.loadProcessFromNBT(tag);
                if (process != null) {
                    process.processTick = processTick;
                    this.processQueue.add(process);
                }
            }
        }
        if (nbt.func_150297_b("computerOn", 1) && Loader.isModLoaded("opencomputers")) {
            final byte cOn = nbt.func_74771_c("computerOn");
            switch (cOn) {
                case 0: {
                    this.computerOn = Optional.of(false);
                    break;
                }
                case 1: {
                    this.computerOn = Optional.of(true);
                    break;
                }
                case 2: {
                    this.computerOn = Optional.empty();
                    break;
                }
            }
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        this.energyStorage.writeToNBT(nbt);
        nbt.func_74757_a("redstoneControlInverted", this.redstoneControlInverted);
        final NBTTagList processNBT = new NBTTagList();
        for (final MultiblockProcess process : this.processQueue) {
            processNBT.func_74742_a((NBTBase)this.writeProcessToNBT(process));
        }
        nbt.func_74782_a("processQueue", (NBTBase)processNBT);
        if (this.computerOn.isPresent()) {
            nbt.func_74757_a("computerOn", (boolean)this.computerOn.get());
        }
        else {
            nbt.func_74774_a("computerOn", (byte)2);
        }
    }
    
    protected abstract R readRecipeFromNBT(final NBTTagCompound p0);
    
    protected MultiblockProcess loadProcessFromNBT(final NBTTagCompound tag) {
        final IMultiblockRecipe recipe = this.readRecipeFromNBT(tag);
        if (recipe == null) {
            return null;
        }
        if (this.isInWorldProcessingMachine()) {
            return new MultiblockProcessInWorld(recipe, tag.func_74760_g("process_transformationPoint"), Utils.loadItemStacksFromNBT(tag.func_74781_a("process_inputItem")));
        }
        return new MultiblockProcessInMachine(recipe, tag.func_74759_k("process_inputSlots")).setInputTanks(tag.func_74759_k("process_inputTanks"));
    }
    
    protected NBTTagCompound writeProcessToNBT(final MultiblockProcess process) {
        final NBTTagCompound tag = process.recipe.writeToNBT(new NBTTagCompound());
        tag.func_74768_a("process_processTick", process.processTick);
        process.writeExtraDataToNBT(tag);
        return tag;
    }
    
    public abstract int[] getEnergyPos();
    
    public boolean isEnergyPos() {
        for (final int i : this.getEnergyPos()) {
            if (this.field_174879_c == i) {
                return true;
            }
        }
        return false;
    }
    
    @Nonnull
    @Override
    public FluxStorage getFluxStorage() {
        final T master = this.master();
        if (master != null) {
            return master.energyStorage;
        }
        return this.energyStorage;
    }
    
    @Nonnull
    public IEEnums.SideConfig getEnergySideConfig(final EnumFacing facing) {
        return (this.formed && this.isEnergyPos()) ? IEEnums.SideConfig.INPUT : IEEnums.SideConfig.NONE;
    }
    
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        if (this.formed && this.isEnergyPos()) {
            return this.wrapper;
        }
        return null;
    }
    
    @Override
    public void postEnergyTransferUpdate(final int energy, final boolean simulate) {
        if (!simulate) {
            this.updateMasterBlock(null, energy != 0);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        if (!this.isDummy()) {
            final BlockPos nullPos = this.getBlockPosForPos(0);
            return new AxisAlignedBB(nullPos, nullPos.func_177967_a(this.facing, this.structureDimensions[1]).func_177967_a(this.mirrored ? this.facing.func_176735_f() : this.facing.func_176746_e(), this.structureDimensions[2]).func_177981_b(this.structureDimensions[0]));
        }
        return super.getRenderBoundingBox();
    }
    
    public abstract int[] getRedstonePos();
    
    public boolean isRedstonePos() {
        if (!this.hasRedstoneControl || this.getRedstonePos() == null) {
            return false;
        }
        for (final int i : this.getRedstonePos()) {
            if (this.field_174879_c == i) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int getComparatorInputOverride() {
        if (!this.isRedstonePos()) {
            return 0;
        }
        final TileEntityMultiblockMetal master = this.master();
        if (master == null) {
            return 0;
        }
        return Utils.calcRedstoneFromInventory(master);
    }
    
    @Override
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        if (this.isRedstonePos()) {
            final TileEntityMultiblockMetal<T, R> master = this.master();
            master.redstoneControlInverted = !master.redstoneControlInverted;
            ChatUtils.sendServerNoSpamMessages(player, (ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.rsControl." + (master.redstoneControlInverted ? "invertedOn" : "invertedOff"), new Object[0]));
            this.updateMasterBlock(null, true);
            return true;
        }
        return false;
    }
    
    public boolean isRSDisabled() {
        if (this.computerOn.isPresent()) {
            return !this.computerOn.get();
        }
        final int[] rsPositions = this.getRedstonePos();
        if (rsPositions == null || rsPositions.length < 1) {
            return false;
        }
        for (final int rsPos : rsPositions) {
            final T tile = this.getTileForPos(rsPos);
            if (tile != null) {
                final boolean b = this.field_145850_b.func_175687_A(tile.func_174877_v()) > 0;
                return this.redstoneControlInverted != b;
            }
        }
        return false;
    }
    
    @Nullable
    public T getTileForPos(final int targetPos) {
        final BlockPos target = this.getBlockPosForPos(targetPos);
        final TileEntity tile = Utils.getExistingTileEntity(this.field_145850_b, target);
        if (this.getClass().isInstance(tile)) {
            return (T)tile;
        }
        return null;
    }
    
    @Override
    public ItemStack getOriginalBlock() {
        if (this.field_174879_c < 0) {
            return ItemStack.field_190927_a;
        }
        ItemStack s = ItemStack.field_190927_a;
        try {
            final int blocksPerLevel = this.structureDimensions[1] * this.structureDimensions[2];
            final int h = this.field_174879_c / blocksPerLevel;
            final int l = this.field_174879_c % blocksPerLevel / this.structureDimensions[2];
            final int w = this.field_174879_c % this.structureDimensions[2];
            s = this.mutliblockInstance.getStructureManual()[h][l][w];
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return s.func_77946_l();
    }
    
    @Override
    public boolean getIsMirrored() {
        return this.mirrored;
    }
    
    public IEProperties.PropertyBoolInverted getBoolProperty(final Class<? extends IEBlockInterfaces.IUsesBooleanProperty> inf) {
        return IEProperties.BOOLEANS[0];
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        this.tickedProcesses = 0;
        if (this.field_145850_b.field_72995_K || this.isDummy() || this.isRSDisabled()) {
            return;
        }
        final int max = this.getMaxProcessPerTick();
        int i = 0;
        final Iterator<MultiblockProcess<R>> processIterator = this.processQueue.iterator();
        this.tickedProcesses = 0;
        while (processIterator.hasNext() && i++ < max) {
            final MultiblockProcess<R> process = processIterator.next();
            if (process.canProcess(this)) {
                process.doProcessTick(this);
                ++this.tickedProcesses;
                this.updateMasterBlock(null, true);
            }
            if (process.clearProcess) {
                processIterator.remove();
            }
        }
    }
    
    public abstract IFluidTank[] getInternalTanks();
    
    public abstract R findRecipeForInsertion(final ItemStack p0);
    
    public abstract int[] getOutputSlots();
    
    public abstract int[] getOutputTanks();
    
    public abstract boolean additionalCanProcessCheck(final MultiblockProcess<R> p0);
    
    public abstract void doProcessOutput(final ItemStack p0);
    
    public abstract void doProcessFluidOutput(final FluidStack p0);
    
    public abstract void onProcessFinish(final MultiblockProcess<R> p0);
    
    public abstract int getMaxProcessPerTick();
    
    public abstract int getProcessQueueMaxLength();
    
    public abstract float getMinProcessDistance(final MultiblockProcess<R> p0);
    
    public abstract boolean isInWorldProcessingMachine();
    
    public boolean addProcessToQueue(final MultiblockProcess<R> process, final boolean simulate) {
        return this.addProcessToQueue(process, simulate, false);
    }
    
    public boolean addProcessToQueue(final MultiblockProcess<R> process, final boolean simulate, final boolean addToPrevious) {
        if (addToPrevious && process instanceof MultiblockProcessInWorld) {
            for (final MultiblockProcess<R> curr : this.processQueue) {
                if (curr instanceof MultiblockProcessInWorld && process.recipe.equals(curr.recipe)) {
                    final MultiblockProcessInWorld p = (MultiblockProcessInWorld)curr;
                    boolean canStack = true;
                    for (final ItemStack old : p.inputItems) {
                        for (final ItemStack in : ((MultiblockProcessInWorld)process).inputItems) {
                            if (OreDictionary.itemMatches(old, in, true) && Utils.compareItemNBT(old, in) && old.func_190916_E() + in.func_190916_E() > old.func_77976_d()) {
                                canStack = false;
                                break;
                            }
                        }
                        if (!canStack) {
                            break;
                        }
                    }
                    if (canStack) {
                        if (!simulate) {
                            for (final ItemStack old : p.inputItems) {
                                for (final ItemStack in : ((MultiblockProcessInWorld)process).inputItems) {
                                    if (OreDictionary.itemMatches(old, in, true) && Utils.compareItemNBT(old, in)) {
                                        old.func_190917_f(in.func_190916_E());
                                        break;
                                    }
                                }
                            }
                        }
                        return true;
                    }
                    continue;
                }
            }
        }
        if (this.getProcessQueueMaxLength() >= 0 && this.processQueue.size() >= this.getProcessQueueMaxLength()) {
            return false;
        }
        float dist = 1.0f;
        MultiblockProcess<R> p2 = null;
        if (this.processQueue.size() > 0) {
            p2 = this.processQueue.get(this.processQueue.size() - 1);
            if (p2 != null) {
                dist = p2.processTick / (float)p2.maxTicks;
            }
        }
        if (p2 != null && dist < this.getMinProcessDistance(p2)) {
            return false;
        }
        if (!simulate) {
            this.processQueue.add(process);
        }
        return true;
    }
    
    @Override
    public int[] getCurrentProcessesStep() {
        final T master = this.master();
        if (master != this && master != null) {
            return master.getCurrentProcessesStep();
        }
        final int[] ia = new int[this.processQueue.size()];
        for (int i = 0; i < ia.length; ++i) {
            ia[i] = this.processQueue.get(i).processTick;
        }
        return ia;
    }
    
    @Override
    public int[] getCurrentProcessesMax() {
        final T master = this.master();
        if (master != this && master != null) {
            return master.getCurrentProcessesMax();
        }
        final int[] ia = new int[this.processQueue.size()];
        for (int i = 0; i < ia.length; ++i) {
            ia[i] = this.processQueue.get(i).maxTicks;
        }
        return ia;
    }
    
    public boolean shouldRenderAsActive() {
        return this.getEnergyStored(null) > 0 && !this.isRSDisabled() && !this.processQueue.isEmpty();
    }
    
    public abstract static class MultiblockProcess<R extends IMultiblockRecipe>
    {
        public R recipe;
        public int processTick;
        public int maxTicks;
        public int energyPerTick;
        public boolean clearProcess;
        
        public MultiblockProcess(final R recipe) {
            this.clearProcess = false;
            this.recipe = recipe;
            this.processTick = 0;
            this.maxTicks = this.recipe.getTotalProcessTime();
            this.energyPerTick = this.recipe.getTotalProcessEnergy() / this.maxTicks;
        }
        
        protected List<ItemStack> getRecipeItemOutputs(final TileEntityMultiblockMetal multiblock) {
            return (List<ItemStack>)this.recipe.getActualItemOutputs(multiblock);
        }
        
        protected List<FluidStack> getRecipeFluidOutputs(final TileEntityMultiblockMetal multiblock) {
            return this.recipe.getActualFluidOutputs(multiblock);
        }
        
        public boolean canProcess(final TileEntityMultiblockMetal multiblock) {
            if (multiblock.energyStorage.extractEnergy(this.energyPerTick, true) == this.energyPerTick) {
                final List<ItemStack> outputs = (List<ItemStack>)this.recipe.getItemOutputs();
                if (outputs != null && !outputs.isEmpty()) {
                    final int[] outputSlots = multiblock.getOutputSlots();
                    for (final ItemStack output : outputs) {
                        if (!output.func_190926_b()) {
                            boolean canOutput = false;
                            if (outputSlots == null) {
                                canOutput = true;
                            }
                            else {
                                for (final int iOutputSlot : outputSlots) {
                                    final ItemStack s = (ItemStack)multiblock.getInventory().get(iOutputSlot);
                                    if (s.func_190926_b() || (ItemHandlerHelper.canItemStacksStack(s, output) && s.func_190916_E() + output.func_190916_E() <= multiblock.getSlotLimit(iOutputSlot))) {
                                        canOutput = true;
                                        break;
                                    }
                                }
                            }
                            if (!canOutput) {
                                return false;
                            }
                            continue;
                        }
                    }
                }
                final List<FluidStack> fluidOutputs = this.recipe.getFluidOutputs();
                if (fluidOutputs != null && !fluidOutputs.isEmpty()) {
                    final IFluidTank[] tanks = multiblock.getInternalTanks();
                    final int[] outputTanks = multiblock.getOutputTanks();
                    for (final FluidStack output2 : fluidOutputs) {
                        if (output2 != null && output2.amount > 0) {
                            boolean canOutput2 = false;
                            if (tanks == null || outputTanks == null) {
                                canOutput2 = true;
                            }
                            else {
                                for (final int iOutputTank : outputTanks) {
                                    if (iOutputTank >= 0 && iOutputTank < tanks.length && tanks[iOutputTank] != null && tanks[iOutputTank].fill(output2, false) == output2.amount) {
                                        canOutput2 = true;
                                        break;
                                    }
                                }
                            }
                            if (!canOutput2) {
                                return false;
                            }
                            continue;
                        }
                    }
                }
                return multiblock.additionalCanProcessCheck(this);
            }
            return false;
        }
        
        public void doProcessTick(final TileEntityMultiblockMetal multiblock) {
            int energyExtracted = this.energyPerTick;
            int ticksAdded = 1;
            if (this.recipe.getMultipleProcessTicks() > 1) {
                int averageInsertion = multiblock.energyStorage.getAverageInsertion();
                averageInsertion = multiblock.energyStorage.extractEnergy(averageInsertion, true);
                if (averageInsertion > energyExtracted) {
                    int possibleTicks;
                    if (this.energyPerTick > 0) {
                        possibleTicks = Math.min(averageInsertion / this.energyPerTick, Math.min(this.recipe.getMultipleProcessTicks(), this.maxTicks - this.processTick));
                    }
                    else {
                        possibleTicks = Math.min(this.recipe.getMultipleProcessTicks(), this.maxTicks - this.processTick);
                    }
                    if (possibleTicks > 1) {
                        ticksAdded = possibleTicks;
                        energyExtracted *= ticksAdded;
                    }
                }
            }
            multiblock.energyStorage.extractEnergy(energyExtracted, false);
            this.processTick += ticksAdded;
            if (this.processTick >= this.maxTicks) {
                this.processFinish(multiblock);
            }
        }
        
        protected void processFinish(final TileEntityMultiblockMetal multiblock) {
            final List<ItemStack> outputs = this.getRecipeItemOutputs(multiblock);
            if (outputs != null && !outputs.isEmpty()) {
                final int[] outputSlots = multiblock.getOutputSlots();
                for (final ItemStack output : outputs) {
                    if (!output.func_190926_b()) {
                        if (outputSlots == null || multiblock.getInventory() == null) {
                            multiblock.doProcessOutput(output.func_77946_l());
                        }
                        else {
                            for (final int iOutputSlot : outputSlots) {
                                final ItemStack s = (ItemStack)multiblock.getInventory().get(iOutputSlot);
                                if (s.func_190926_b()) {
                                    multiblock.getInventory().set(iOutputSlot, (Object)output.func_77946_l());
                                    break;
                                }
                                if (ItemHandlerHelper.canItemStacksStack(s, output) && s.func_190916_E() + output.func_190916_E() <= multiblock.getSlotLimit(iOutputSlot)) {
                                    ((ItemStack)multiblock.getInventory().get(iOutputSlot)).func_190917_f(output.func_190916_E());
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            final List<FluidStack> fluidOutputs = this.getRecipeFluidOutputs(multiblock);
            if (fluidOutputs != null && !fluidOutputs.isEmpty()) {
                final IFluidTank[] tanks = multiblock.getInternalTanks();
                final int[] outputTanks = multiblock.getOutputTanks();
                for (final FluidStack output2 : fluidOutputs) {
                    if (output2 != null && output2.amount > 0) {
                        if (tanks == null || outputTanks == null) {
                            multiblock.doProcessFluidOutput(output2);
                        }
                        else {
                            for (final int iOutputTank : outputTanks) {
                                if (iOutputTank >= 0 && iOutputTank < tanks.length && tanks[iOutputTank] != null && tanks[iOutputTank].fill(output2, false) == output2.amount) {
                                    tanks[iOutputTank].fill(output2, true);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            multiblock.onProcessFinish(this);
            this.clearProcess = true;
        }
        
        protected abstract void writeExtraDataToNBT(final NBTTagCompound p0);
    }
    
    public static class MultiblockProcessInMachine<R extends IMultiblockRecipe> extends MultiblockProcess<R>
    {
        protected int[] inputSlots;
        protected int[] inputAmounts;
        protected int[] inputTanks;
        
        public MultiblockProcessInMachine(final R recipe, final int... inputSlots) {
            super(recipe);
            this.inputSlots = new int[0];
            this.inputAmounts = null;
            this.inputTanks = new int[0];
            this.inputSlots = inputSlots;
        }
        
        public MultiblockProcessInMachine setInputTanks(final int... inputTanks) {
            this.inputTanks = inputTanks;
            return this;
        }
        
        public MultiblockProcessInMachine setInputAmounts(final int... inputAmounts) {
            this.inputAmounts = inputAmounts;
            return this;
        }
        
        public int[] getInputSlots() {
            return this.inputSlots;
        }
        
        @Nullable
        public int[] getInputAmounts() {
            return this.inputAmounts;
        }
        
        public int[] getInputTanks() {
            return this.inputTanks;
        }
        
        protected List<IngredientStack> getRecipeItemInputs(final TileEntityMultiblockMetal multiblock) {
            return this.recipe.getItemInputs();
        }
        
        protected List<FluidStack> getRecipeFluidInputs(final TileEntityMultiblockMetal multiblock) {
            return this.recipe.getFluidInputs();
        }
        
        @Override
        public void doProcessTick(final TileEntityMultiblockMetal multiblock) {
            final NonNullList<ItemStack> inv = multiblock.getInventory();
            if (this.recipe.shouldCheckItemAvailability() && this.recipe.getItemInputs() != null && inv != null) {
                final NonNullList<ItemStack> query = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.inputSlots.length, (Object)ItemStack.field_190927_a);
                for (int i = 0; i < this.inputSlots.length; ++i) {
                    if (this.inputSlots[i] >= 0 && this.inputSlots[i] < inv.size()) {
                        query.set(i, multiblock.getInventory().get(this.inputSlots[i]));
                    }
                }
                if (!ApiUtils.stacksMatchIngredientList(this.recipe.getItemInputs(), query)) {
                    this.clearProcess = true;
                    return;
                }
            }
            super.doProcessTick(multiblock);
        }
        
        @Override
        protected void processFinish(final TileEntityMultiblockMetal multiblock) {
            super.processFinish(multiblock);
            final NonNullList<ItemStack> inv = multiblock.getInventory();
            final List<IngredientStack> itemInputList = this.getRecipeItemInputs(multiblock);
            if (inv != null && this.inputSlots != null && itemInputList != null) {
                if (this.inputAmounts != null && this.inputSlots.length == this.inputAmounts.length) {
                    for (int i = 0; i < this.inputSlots.length; ++i) {
                        if (this.inputAmounts[i] > 0) {
                            ((ItemStack)inv.get(this.inputSlots[i])).func_190918_g(this.inputAmounts[i]);
                        }
                    }
                }
                else {
                    for (final IngredientStack ingr : new ArrayList<IngredientStack>(itemInputList)) {
                        int ingrSize = ingr.inputSize;
                        for (final int slot : this.inputSlots) {
                            if (!((ItemStack)inv.get(slot)).func_190926_b() && ingr.matchesItemStackIgnoringSize((ItemStack)inv.get(slot))) {
                                final int taken = Math.min(((ItemStack)inv.get(slot)).func_190916_E(), ingrSize);
                                ((ItemStack)inv.get(slot)).func_190918_g(taken);
                                if (((ItemStack)inv.get(slot)).func_190916_E() <= 0) {
                                    inv.set(slot, (Object)ItemStack.field_190927_a);
                                }
                                if ((ingrSize -= taken) <= 0) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            final IFluidTank[] tanks = multiblock.getInternalTanks();
            final List<FluidStack> fluidInputList = this.getRecipeFluidInputs(multiblock);
            if (tanks != null && this.inputTanks != null && fluidInputList != null) {
                for (final FluidStack ingr2 : new ArrayList<FluidStack>(fluidInputList)) {
                    int ingrSize2 = ingr2.amount;
                    for (final int tank : this.inputTanks) {
                        if (tanks[tank] != null) {
                            if (tanks[tank] instanceof IFluidHandler && ((IFluidHandler)tanks[tank]).drain(ingr2, false) != null) {
                                final FluidStack taken2 = ((IFluidHandler)tanks[tank]).drain(ingr2, true);
                                if ((ingrSize2 -= taken2.amount) <= 0) {
                                    break;
                                }
                            }
                            else if (tanks[tank].getFluid() != null && tanks[tank].getFluid().isFluidEqual(ingr2)) {
                                final int taken3 = Math.min(tanks[tank].getFluidAmount(), ingrSize2);
                                tanks[tank].drain(taken3, true);
                                if ((ingrSize2 -= taken3) <= 0) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        
        @Override
        protected void writeExtraDataToNBT(final NBTTagCompound nbt) {
            if (this.inputSlots != null) {
                nbt.func_74783_a("process_inputSlots", this.inputSlots);
            }
            if (this.inputAmounts != null) {
                nbt.func_74783_a("process_inputAmounts", this.inputAmounts);
            }
            if (this.inputTanks != null) {
                nbt.func_74783_a("process_inputTanks", this.inputTanks);
            }
        }
    }
    
    public static class MultiblockProcessInWorld<R extends IMultiblockRecipe> extends MultiblockProcess<R>
    {
        public List<ItemStack> inputItems;
        protected float transformationPoint;
        
        public MultiblockProcessInWorld(final R recipe, final float transformationPoint, final NonNullList<ItemStack> inputItem) {
            super(recipe);
            this.inputItems = new ArrayList<ItemStack>(inputItem.size());
            for (final ItemStack s : inputItem) {
                this.inputItems.add(s);
            }
            this.transformationPoint = transformationPoint;
        }
        
        public List<ItemStack> getDisplayItem() {
            if (this.processTick / (float)this.maxTicks > this.transformationPoint) {
                final List<ItemStack> list = (List<ItemStack>)this.recipe.getItemOutputs();
                if (!list.isEmpty()) {
                    return list;
                }
            }
            return this.inputItems;
        }
        
        @Override
        protected void writeExtraDataToNBT(final NBTTagCompound nbt) {
            nbt.func_74782_a("process_inputItem", (NBTBase)Utils.writeInventory(this.inputItems));
            nbt.func_74776_a("process_transformationPoint", this.transformationPoint);
        }
        
        @Override
        protected void processFinish(final TileEntityMultiblockMetal multiblock) {
            super.processFinish(multiblock);
            int size = -1;
            for (final ItemStack inputItem : this.inputItems) {
                for (final IngredientStack s : this.recipe.getItemInputs()) {
                    if (s.matchesItemStackIgnoringSize(inputItem)) {
                        size = s.inputSize;
                        break;
                    }
                }
                if (size > 0 && inputItem.func_190916_E() > size) {
                    inputItem.func_77979_a(size);
                    this.processTick = 0;
                    this.clearProcess = false;
                }
            }
        }
    }
    
    public static class MultiblockInventoryHandler_DirectProcessing implements IItemHandlerModifiable
    {
        TileEntityMultiblockMetal multiblock;
        float transformationPoint;
        boolean doProcessStacking;
        
        public MultiblockInventoryHandler_DirectProcessing(final TileEntityMultiblockMetal multiblock) {
            this.transformationPoint = 0.5f;
            this.doProcessStacking = false;
            this.multiblock = multiblock;
        }
        
        public MultiblockInventoryHandler_DirectProcessing setTransformationPoint(final float point) {
            this.transformationPoint = point;
            return this;
        }
        
        public MultiblockInventoryHandler_DirectProcessing setProcessStacking(final boolean stacking) {
            this.doProcessStacking = stacking;
            return this;
        }
        
        public int getSlots() {
            return 1;
        }
        
        public ItemStack getStackInSlot(final int slot) {
            return ItemStack.field_190927_a;
        }
        
        public ItemStack insertItem(final int slot, ItemStack stack, final boolean simulate) {
            stack = stack.func_77946_l();
            final IMultiblockRecipe recipe = this.multiblock.findRecipeForInsertion(stack);
            if (recipe == null) {
                return stack;
            }
            final ItemStack displayStack = recipe.getDisplayStack(stack);
            if (this.multiblock.addProcessToQueue(new MultiblockProcessInWorld<IMultiblockRecipe>(recipe, this.transformationPoint, Utils.createNonNullItemStackListFromItemStack(displayStack)), simulate, this.doProcessStacking)) {
                this.multiblock.func_70296_d();
                this.multiblock.markContainingBlockForUpdate(null);
                stack.func_190918_g(displayStack.func_190916_E());
                if (stack.func_190916_E() <= 0) {
                    stack = ItemStack.field_190927_a;
                }
            }
            return stack;
        }
        
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            return ItemStack.field_190927_a;
        }
        
        public int getSlotLimit(final int slot) {
            return 64;
        }
        
        public void setStackInSlot(final int slot, final ItemStack stack) {
        }
    }
}
