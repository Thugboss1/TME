// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import net.minecraft.nbt.NBTBase;
import java.util.HashMap;
import net.minecraftforge.common.util.INBTSerializable;
import com.rwtema.extrautils2.tile.TileAdvInteractor;
import com.rwtema.extrautils2.gui.backend.WidgetEnergyStorage;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.gui.backend.WidgetProgressArrowTimer;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.gui.backend.WidgetFluidBase;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.backend.model.Textures;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import com.rwtema.extrautils2.gui.backend.WidgetBase;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.minecraftforge.energy.IEnergyStorage;
import com.google.common.collect.Iterables;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import java.util.Optional;
import net.minecraft.util.math.RayTraceResult;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.entity.player.EntityPlayer;
import gnu.trove.map.TObjectFloatMap;
import com.rwtema.extrautils2.api.machine.MachineSlot;
import gnu.trove.map.TObjectIntMap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.api.machine.MachineRegistry;
import org.apache.commons.lang3.Validate;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.extrautils2.itemhandler.ConcatItemHandler;
import com.rwtema.extrautils2.itemhandler.IItemHandlerModifiableCompat;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import com.rwtema.extrautils2.itemhandler.ItemStackHandlerBase;
import java.util.List;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.capability.templates.EmptyFluidHandler;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.templates.FluidHandlerConcatenate;
import com.rwtema.extrautils2.fluids.FluidTankBase;
import com.rwtema.extrautils2.power.IPower;
import com.rwtema.extrautils2.power.PowerManager;
import java.util.EnumSet;
import com.rwtema.extrautils2.transfernodes.Upgrade;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.fluids.capability.IFluidHandler;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerUpgrades;
import com.rwtema.extrautils2.api.machine.Machine;
import com.rwtema.extrautils2.power.energy.XUEnergyStorage;
import com.rwtema.extrautils2.tile.RedstoneState;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.api.machine.IMachineRecipe;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import java.util.Map;
import com.rwtema.extrautils2.power.IPowerSubType;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.util.ITickable;
import com.rwtema.extrautils2.tile.TilePower;

public abstract class TileMachine extends TilePower implements ITickable, IDynamicHandler, IPowerSubType
{
    public static final int SHAPE = 0;
    static final int ROLLBACK_INTERVAL = 20;
    public Map<MachineSlotFluid, FluidStack> fluidInputMap;
    public Map<MachineSlotItem, ItemStack> itemInputMap;
    public IMachineRecipe curRecipe;
    public int totalTime;
    public int energyOutput;
    public NBTSerializable.NBTEnum<RedstoneState> redstone_state;
    public NBTSerializable.NBTBoolean powered;
    public NBTSerializable.Int pulses;
    int trackEnergy;
    protected XUEnergyStorage storage;
    String type;
    ComponentHandler<ItemStack> savedItems;
    ComponentHandler<FluidStack> savedFluids;
    Machine machine;
    float processTime;
    float speed;
    private boolean recalc;
    public SingleStackHandlerUpgrades upgrades;
    IFluidHandler fluidHandlerOutputs;
    IFluidHandler fluidHandlerInputs;
    IItemHandlerModifiable itemHandlerOutputs;
    IItemHandlerModifiable itemHandlerInputs;
    private IItemHandler itemHandlerPublic;
    private IFluidHandler fluidHandlerPublic;
    private boolean processing;
    private int processingCooldown;
    
    public TileMachine() {
        this.redstone_state = this.registerNBT("redstone", new NBTSerializable.NBTEnum<RedstoneState>(RedstoneState.OPERATE_ALWAYS));
        this.powered = this.registerNBT("powered", new NBTSerializable.NBTBoolean());
        this.pulses = this.registerNBT("pulses", new NBTSerializable.Int());
        this.storage = new XUEnergyStorage(Integer.MAX_VALUE) {
            public int receiveEnergy(final int maxReceive, final boolean simulate) {
                if (simulate) {
                    return super.receiveEnergy(maxReceive, true);
                }
                final int energy = super.receiveEnergy(maxReceive, false);
                final TileMachine this$0 = TileMachine.this;
                this$0.trackEnergy += energy;
                return energy;
            }
            
            public int extractEnergy(final int maxExtract, final boolean simulate) {
                if (simulate) {
                    return super.extractEnergy(maxExtract, true);
                }
                final int energy = super.extractEnergy(maxExtract, false);
                final TileMachine this$0 = TileMachine.this;
                this$0.trackEnergy += energy;
                return energy;
            }
        };
        this.savedItems = this.registerNBT("items", new ComponentHandler<ItemStack>() {
            @Override
            protected NBTTagCompound serialize(final ItemStack value) {
                return value.serializeNBT();
            }
            
            @Override
            protected ItemStack deserialize(final NBTTagCompound tag) {
                return StackHelper.loadFromNBT(tag);
            }
        });
        this.savedFluids = this.registerNBT("fluids", new ComponentHandler<FluidStack>() {
            @Override
            protected NBTTagCompound serialize(final FluidStack value) {
                return value.writeToNBT(new NBTTagCompound());
            }
            
            @Override
            protected FluidStack deserialize(final NBTTagCompound tag) {
                return FluidStack.loadFluidStackFromNBT(tag);
            }
        });
        this.speed = -1.0f;
        this.recalc = true;
        this.upgrades = this.registerNBT("upgrades", new SingleStackHandlerUpgrades((EnumSet)EnumSet.of(Upgrade.SPEED)) {
            @Override
            protected void onContentsChanged() {
                TileMachine.this.recalc = true;
                TileMachine.this.func_70296_d();
                PowerManager.instance.markDirty(TileMachine.this);
            }
        });
        this.fluidHandlerOutputs = (IFluidHandler)new IFluidHandler() {
            FluidTankBase[] tanks;
            FluidHandlerConcatenate tankConcatenate;
            IFluidTankProperties[] properties;
            
            @Nonnull
            public IFluidHandler getTankConcatenate() {
                if (TileMachine.this.machine == null) {
                    return (IFluidHandler)EmptyFluidHandler.INSTANCE;
                }
                if (this.tankConcatenate == null) {
                    this.tankConcatenate = new FluidHandlerConcatenate((IFluidHandler[])this.getTanks());
                }
                return (IFluidHandler)this.tankConcatenate;
            }
            
            @Nonnull
            public FluidTankBase[] getTanks() {
                if (TileMachine.this.machine == null) {
                    return new FluidTankBase[0];
                }
                if (this.tanks == null) {
                    this.tanks = new FluidTankBase[TileMachine.this.machine.fluidOutputs.size()];
                    final List<MachineSlotFluid> fluidOutputs = (List<MachineSlotFluid>)TileMachine.this.machine.fluidOutputs;
                    for (int i = 0; i < fluidOutputs.size(); ++i) {
                        final MachineSlotFluid fluidOutput = fluidOutputs.get(i);
                        this.tanks[i] = new FluidTankBase() {
                            @Nullable
                            @Override
                            public FluidStack getFluid() {
                                return TileMachine.this.savedFluids.contents.get(fluidOutput.name);
                            }
                            
                            @Override
                            public void setFluid(@Nullable final FluidStack fluid) {
                                if (fluid != null) {
                                    TileMachine.this.savedFluids.contents.put(fluidOutput.name, fluid);
                                }
                                else {
                                    TileMachine.this.savedFluids.contents.remove(fluidOutput.name);
                                }
                                TileMachine.this.recalc = true;
                            }
                            
                            @Override
                            public int getCapacity() {
                                return fluidOutput.stackCapacity;
                            }
                            
                            @Override
                            public boolean canFillFluidType(final FluidStack fluid) {
                                return false;
                            }
                            
                            @Override
                            public boolean canDrainFluidType(final FluidStack fluid) {
                                return true;
                            }
                        };
                    }
                }
                return this.tanks;
            }
            
            @Nonnull
            public IFluidTankProperties[] getTankProperties() {
                if (TileMachine.this.machine == null) {
                    return new IFluidTankProperties[0];
                }
                if (this.properties == null) {
                    this.properties = new IFluidTankProperties[TileMachine.this.machine.fluidOutputs.size()];
                    final FluidTankBase[] tanks = this.getTanks();
                    for (int i = 0; i < tanks.length; ++i) {
                        this.properties[i] = tanks[i].getTankProperties()[0];
                    }
                }
                return this.properties;
            }
            
            public int fill(final FluidStack resource, final boolean doFill) {
                return 0;
            }
            
            @Nullable
            public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                return this.getTankConcatenate().drain(resource, doDrain);
            }
            
            @Nullable
            public FluidStack drain(final int maxDrain, final boolean doDrain) {
                return this.getTankConcatenate().drain(maxDrain, doDrain);
            }
        };
        this.fluidHandlerInputs = (IFluidHandler)new IFluidHandler() {
            FluidTankBase[] tanks;
            FluidHandlerConcatenate tankConcatenate;
            IFluidTankProperties[] properties;
            
            public IFluidHandler getTankConcatenate() {
                if (TileMachine.this.machine == null) {
                    return (IFluidHandler)EmptyFluidHandler.INSTANCE;
                }
                if (this.tankConcatenate == null) {
                    this.tankConcatenate = new FluidHandlerConcatenate((IFluidHandler[])this.getTanks());
                }
                return (IFluidHandler)this.tankConcatenate;
            }
            
            public FluidTankBase[] getTanks() {
                if (TileMachine.this.machine == null) {
                    return new FluidTankBase[0];
                }
                if (this.tanks == null) {
                    this.tanks = new FluidTankBase[TileMachine.this.machine.fluidInputs.size()];
                    final List<MachineSlotFluid> fluidInputs = (List<MachineSlotFluid>)TileMachine.this.machine.fluidInputs;
                    for (int i = 0; i < fluidInputs.size(); ++i) {
                        final MachineSlotFluid fluidInput = fluidInputs.get(i);
                        final int finalI = i;
                        this.tanks[i] = new FluidTankBase() {
                            @Nullable
                            @Override
                            public FluidStack getFluid() {
                                return TileMachine.this.savedFluids.contents.get(fluidInput.name);
                            }
                            
                            @Override
                            public void setFluid(@Nullable final FluidStack fluid) {
                                if (fluid != null) {
                                    TileMachine.this.savedFluids.contents.put(fluidInput.name, fluid);
                                }
                                else {
                                    TileMachine.this.savedFluids.contents.remove(fluidInput.name);
                                }
                                TileMachine.this.recalc = true;
                            }
                            
                            @Override
                            public int getCapacity() {
                                return fluidInput.stackCapacity;
                            }
                            
                            @Override
                            public boolean canFillFluidType(final FluidStack fluid) {
                                return fluidInput.matchesFluidInput(fluid) && TileMachine.this.isValidFluidInput(finalI, fluid);
                            }
                            
                            @Override
                            public boolean canDrainFluidType(final FluidStack fluid) {
                                return !fluidInput.matchesFluidInput(fluid) || !TileMachine.this.isValidFluidInput(finalI, fluid);
                            }
                        };
                    }
                }
                return this.tanks;
            }
            
            @Nonnull
            public IFluidTankProperties[] getTankProperties() {
                if (TileMachine.this.machine == null) {
                    return new IFluidTankProperties[0];
                }
                if (this.properties == null) {
                    this.properties = new IFluidTankProperties[TileMachine.this.machine.fluidInputs.size()];
                    final List<MachineSlotFluid> fluidInputs = (List<MachineSlotFluid>)TileMachine.this.machine.fluidInputs;
                    final FluidTankBase[] tanks = this.getTanks();
                    for (int i = 0; i < fluidInputs.size(); ++i) {
                        this.properties[i] = tanks[i].getTankProperties()[0];
                    }
                }
                return this.properties;
            }
            
            public int fill(final FluidStack resource, final boolean doFill) {
                return this.getTankConcatenate().fill(resource, doFill);
            }
            
            @Nullable
            public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                return this.getTankConcatenate().drain(resource, doDrain);
            }
            
            @Nullable
            public FluidStack drain(final int maxDrain, final boolean doDrain) {
                return this.getTankConcatenate().drain(maxDrain, doDrain);
            }
        };
        this.itemHandlerOutputs = (IItemHandlerModifiable)new ItemStackHandlerBase() {
            @ItemStackNonNull
            @Override
            public ItemStack getStack(final int slot) {
                if (slot < 0) {
                    return StackHelper.empty();
                }
                final Machine machine = TileMachine.this.machine;
                if (machine == null || slot >= machine.itemOutputs.size()) {
                    return StackHelper.empty();
                }
                final MachineSlotItem slotItem = (MachineSlotItem)machine.itemOutputs.get(slot);
                final String name = slotItem.name;
                return StackHelper.safeCopy(TileMachine.this.savedItems.contents.getOrDefault(name, StackHelper.empty()));
            }
            
            @Override
            public void setStack(final int slot, final ItemStack stack) {
                if (slot < 0) {
                    return;
                }
                final Machine machine = TileMachine.this.machine;
                if (machine == null || slot >= machine.itemOutputs.size()) {
                    return;
                }
                TileMachine.this.recalc = true;
                final MachineSlotItem slotItem = (MachineSlotItem)machine.itemOutputs.get(slot);
                final String name = slotItem.name;
                if (StackHelper.isNull(stack)) {
                    TileMachine.this.savedItems.contents.remove(name);
                }
                else {
                    TileMachine.this.savedItems.contents.put(name, stack);
                }
            }
            
            @Override
            protected void onContentsChanged(final int slot) {
                TileMachine.this.func_70296_d();
                TileMachine.this.recalc = true;
            }
            
            @ItemStackNonNull
            @Override
            public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
                return stack;
            }
            
            @Override
            public int getSlots() {
                final Machine machine = TileMachine.this.machine;
                if (machine == null) {
                    return 0;
                }
                return machine.itemOutputs.size();
            }
        };
        this.itemHandlerInputs = (IItemHandlerModifiable)new ItemStackHandlerBase() {
            @ItemStackNonNull
            @Override
            public ItemStack getStack(final int slot) {
                if (slot < 0) {
                    return StackHelper.empty();
                }
                final Machine machine = TileMachine.this.machine;
                if (machine == null || slot >= machine.itemInputs.size()) {
                    return StackHelper.empty();
                }
                final MachineSlotItem slotItem = (MachineSlotItem)machine.itemInputs.get(slot);
                final String name = slotItem.name;
                return StackHelper.safeCopy(TileMachine.this.savedItems.contents.getOrDefault(name, StackHelper.empty()));
            }
            
            @Override
            public void setStack(final int slot, final ItemStack stack) {
                if (slot < 0) {
                    return;
                }
                final Machine machine = TileMachine.this.machine;
                if (machine == null || slot >= machine.itemInputs.size()) {
                    return;
                }
                TileMachine.this.recalc = true;
                final MachineSlotItem slotItem = (MachineSlotItem)machine.itemInputs.get(slot);
                final String name = slotItem.name;
                if (StackHelper.isNull(stack)) {
                    TileMachine.this.savedItems.contents.remove(name);
                }
                else {
                    TileMachine.this.savedItems.contents.put(name, stack);
                }
            }
            
            @Override
            protected void onContentsChanged(final int slot) {
                TileMachine.this.func_70296_d();
                TileMachine.this.recalc = true;
            }
            
            @Override
            public int getSlots() {
                final Machine machine = TileMachine.this.machine;
                if (machine == null) {
                    return 0;
                }
                return machine.itemInputs.size();
            }
            
            @Override
            protected int getStackLimit(final int slot, final ItemStack stack) {
                if (!TileMachine.this.isValidItemInput(slot, stack)) {
                    return 0;
                }
                return Math.min(((MachineSlotItem)TileMachine.this.machine.itemInputs.get(slot)).stackCapacity, stack.func_77976_d());
            }
        };
        this.itemHandlerPublic = ConcatItemHandler.concatNonNull((IItemHandler)new IItemHandlerModifiableCompat() {
            @Override
            public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
                TileMachine.this.itemHandlerInputs.setStackInSlot(slot, stack);
                TileMachine.this.recalc = true;
            }
            
            public int getSlots() {
                return TileMachine.this.itemHandlerInputs.getSlots();
            }
            
            @ItemStackNonNull
            public ItemStack getStackInSlot(final int slot) {
                return TileMachine.this.itemHandlerInputs.getStackInSlot(slot);
            }
            
            @ItemStackNonNull
            public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
                if (!simulate) {
                    TileMachine.this.recalc = true;
                }
                return TileMachine.this.itemHandlerInputs.insertItem(slot, stack, simulate);
            }
            
            @ItemStackNonNull
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                if (amount == 0) {
                    return StackHelper.empty();
                }
                if (!simulate) {
                    TileMachine.this.recalc = true;
                }
                final ItemStack stack = TileMachine.this.itemHandlerInputs.getStackInSlot(slot);
                if (StackHelper.isNull(stack) || TileMachine.this.isValidItemInput(slot, stack)) {
                    return StackHelper.empty();
                }
                return TileMachine.this.itemHandlerInputs.extractItem(slot, amount, simulate);
            }
        }, (IItemHandler)this.itemHandlerOutputs);
        this.fluidHandlerPublic = (IFluidHandler)new FluidHandlerConcatenate(new IFluidHandler[] { this.fluidHandlerInputs, this.fluidHandlerOutputs });
        this.processingCooldown = 0;
    }
    
    public void onNeighborBlockChange(final World worldIn, final BlockPos pos, final IBlockState state, final Block neighborBlock) {
        final boolean wasPowered = this.powered.value;
        final boolean newPower = worldIn.func_175687_A(pos) > 0;
        if (newPower != wasPowered && (this.powered.value = newPower) && this.redstone_state.value == RedstoneState.OPERATE_REDSTONE_PULSE) {
            final NBTSerializable.Int pulses = this.pulses;
            ++pulses.value;
        }
    }
    
    @Nullable
    public IFluidHandler getFluidHandler(final EnumFacing facing) {
        return this.fluidHandlerPublic;
    }
    
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return this.itemHandlerPublic;
    }
    
    public boolean isValidFluidInput(final int slot, final FluidStack stack) {
        if (this.machine == null || slot >= this.machine.fluidInputs.size()) {
            return false;
        }
        final MachineSlotFluid slotFluid = (MachineSlotFluid)this.machine.fluidInputs.get(slot);
        this.buildInputMaps();
        for (final IMachineRecipe recipe : this.machine.recipes_registry) {
            if (recipe.allowInputFluid(slotFluid, stack, this.itemInputMap, this.fluidInputMap)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isValidItemInput(final int slot, final ItemStack stack) {
        if (this.machine == null || slot >= this.machine.itemInputs.size()) {
            return false;
        }
        final MachineSlotItem slotItem = (MachineSlotItem)this.machine.itemInputs.get(slot);
        this.buildInputMaps();
        for (final IMachineRecipe recipe : this.machine.recipes_registry) {
            if (recipe.allowInputItem(slotItem, stack, this.itemInputMap, this.fluidInputMap)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onBlockPlacedBy(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack, final XUBlock xuBlock) {
        super.onBlockPlacedBy(worldIn, pos, state, placer, stack, xuBlock);
        this.type = "blank";
        if (StackHelper.isNonNull(stack) && stack.func_77942_o()) {
            this.type = ((NBTTagCompound)Validate.notNull((Object)stack.func_77978_p())).func_74779_i("Type");
        }
        this.machine = MachineRegistry.getMachine(this.type);
        this.storage.setCapacity((this.machine == null) ? 0 : this.machine.energyBufferSize);
        this.storage.setMaxTransfer((this.machine == null) ? 0 : this.machine.energyBufferSize);
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        packet.writeString(this.type);
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, @Nonnull final IBlockState oldState, @Nonnull final IBlockState newSate) {
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        final String s = packet.readString();
        if (this.type == null || !this.type.equals(s)) {
            this.type = s;
            this.machine = MachineRegistry.getMachine(this.type);
            this.field_145850_b.func_147458_c(this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p(), this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p());
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound nbt = super.func_189515_b(compound);
        if (this.type != null) {
            nbt.func_74778_a("Type", this.type);
        }
        nbt.func_74768_a("Energy", this.storage.getEnergyStored());
        nbt.func_74776_a("ProcessTime", this.processTime);
        nbt.func_74757_a("Processing", this.processing);
        return nbt;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        this.storage.setCapacity(Integer.MAX_VALUE);
        super.func_145839_a(nbt);
        this.type = nbt.func_74779_i("Type");
        this.machine = MachineRegistry.getMachine(this.type);
        this.storage.setCapacity((this.machine == null) ? 0 : this.machine.energyBufferSize);
        this.storage.setCapacity((this.machine == null) ? 0 : this.machine.energyBufferSize);
        this.storage.setEnergyStored(nbt.func_74762_e("Energy"));
        this.processTime = nbt.func_74760_g("ProcessTime");
        this.processing = nbt.func_74767_n("Processing");
    }
    
    public void setActive() {
        this.processingCooldown = 100;
        if (!this.processing) {
            this.field_145850_b.func_180501_a(this.field_174879_c, this.getBlockState().func_177226_a((IProperty)BlockMachine.ACTIVE, (Comparable)true), 2);
        }
        this.processing = true;
    }
    
    public void setInactive() {
        this.processing = false;
    }
    
    public void func_73660_a() {
        final Machine machine = this.machine;
        if (machine == null) {
            return;
        }
        if (this.speed == -1.0f || this.field_145850_b.func_82737_E() % 100L == 0L) {
            this.speed = machine.getSpeed(this.field_145850_b, this.field_174879_c, this);
        }
        if (this.field_145850_b.field_72995_K) {
            machine.clientTick(this, (boolean)this.getBlockState().func_177229_b((IProperty)BlockMachine.ACTIVE));
            return;
        }
        if (!this.processing && this.processingCooldown > 0) {
            --this.processingCooldown;
            if (this.processingCooldown == 0) {
                this.field_145850_b.func_180501_a(this.field_174879_c, this.getBlockState().func_177226_a((IProperty)BlockMachine.ACTIVE, (Comparable)false), 2);
            }
        }
        this.process();
    }
    
    public abstract void process();
    
    public void processRecipeInput() {
        if (this.recalc) {
            this.recalc = false;
            this.buildInputMaps();
            final IMachineRecipe prevRecipe = this.curRecipe;
            this.curRecipe = null;
        Label_0037:
            for (final IMachineRecipe recipe : this.machine.recipes_registry) {
                if (recipe.matches(this.itemInputMap, this.fluidInputMap)) {
                    final Map<MachineSlotItem, ItemStack> itemOutputs = recipe.getItemOutputs(this.itemInputMap, this.fluidInputMap);
                    final Map<MachineSlotFluid, FluidStack> fluidOutputs = recipe.getFluidOutputs(this.itemInputMap, this.fluidInputMap);
                    for (final MachineSlotItem slot : this.machine.itemOutputs) {
                        final ItemStack stack = itemOutputs.getOrDefault(slot, StackHelper.empty());
                        if (StackHelper.isNonNull(stack)) {
                            final ItemStack curStack = this.savedItems.contents.get(slot.name);
                            if (!StackHelper.isNonNull(curStack)) {
                                continue;
                            }
                            if (!ItemHandlerHelper.canItemStacksStack(stack, curStack)) {
                                continue Label_0037;
                            }
                            if (StackHelper.getStacksize(stack) + StackHelper.getStacksize(curStack) > Math.min(slot.stackCapacity, stack.func_77976_d())) {
                                continue Label_0037;
                            }
                            continue;
                        }
                    }
                    for (final MachineSlotFluid slot2 : this.machine.fluidOutputs) {
                        final FluidStack fluidStack = fluidOutputs.get(slot2);
                        if (fluidStack != null) {
                            final FluidStack fluidStack2 = this.savedFluids.contents.get(slot2.name);
                            if (fluidStack2 == null) {
                                continue;
                            }
                            if (!fluidStack.isFluidEqual(fluidStack2)) {
                                continue Label_0037;
                            }
                            if (fluidStack.amount + fluidStack2.amount > slot2.stackCapacity) {
                                continue Label_0037;
                            }
                            continue;
                        }
                    }
                    this.curRecipe = recipe;
                    break;
                }
            }
            if (this.curRecipe == null || prevRecipe != this.curRecipe) {
                this.processTime = 0.0f;
            }
        }
    }
    
    public void buildInputMaps() {
        final ImmutableMap.Builder<MachineSlotItem, ItemStack> itemBuilder = (ImmutableMap.Builder<MachineSlotItem, ItemStack>)ImmutableMap.builder();
        for (final MachineSlotItem itemInput : this.machine.itemInputs) {
            final ItemStack stack = this.savedItems.contents.get(itemInput.name);
            if (StackHelper.isNonNull(stack)) {
                itemBuilder.put((Object)itemInput, (Object)stack);
            }
            else {
                if (StackHelper.empty() == null) {
                    continue;
                }
                itemBuilder.put((Object)itemInput, (Object)StackHelper.empty());
            }
        }
        this.itemInputMap = (Map<MachineSlotItem, ItemStack>)itemBuilder.build();
        final ImmutableMap.Builder<MachineSlotFluid, FluidStack> fluidBuilder = (ImmutableMap.Builder<MachineSlotFluid, FluidStack>)ImmutableMap.builder();
        for (final MachineSlotFluid fluidInput : this.machine.fluidInputs) {
            final FluidStack stack2 = this.savedFluids.contents.get(fluidInput.name);
            if (stack2 != null) {
                fluidBuilder.put((Object)fluidInput, (Object)stack2);
            }
        }
        this.fluidInputMap = (Map<MachineSlotFluid, FluidStack>)fluidBuilder.build();
    }
    
    protected void consumeInputs() {
        final TObjectIntMap<MachineSlot> amountToConsume = this.curRecipe.getAmountToConsume(this.itemInputMap, this.fluidInputMap);
        final Map<MachineSlotItem, ItemStack> itemOutputs = this.curRecipe.getItemOutputs(this.itemInputMap, this.fluidInputMap);
        final Map<MachineSlotFluid, FluidStack> fluidOutputs = this.curRecipe.getFluidOutputs(this.itemInputMap, this.fluidInputMap);
        final Map<MachineSlotItem, ItemStack> containerItems = this.curRecipe.getContainerItems(this.itemInputMap, this.fluidInputMap);
        final TObjectFloatMap<MachineSlot> probabilityModifier = this.curRecipe.getProbabilityModifier(this.itemInputMap, this.fluidInputMap);
        for (final MachineSlotItem slot : this.machine.itemInputs) {
            final int i = amountToConsume.get((Object)slot);
            if (i == 0) {
                continue;
            }
            final ItemStack stack = this.savedItems.contents.get(slot.name);
            if (StackHelper.isNull(stack)) {
                continue;
            }
            StackHelper.decrease(stack, i);
            if (StackHelper.getStacksize(stack) > 0) {
                continue;
            }
            this.savedItems.contents.put(slot.name, containerItems.getOrDefault(slot, StackHelper.empty()));
        }
        for (final MachineSlotFluid slot2 : this.machine.fluidInputs) {
            final int i = amountToConsume.get((Object)slot2);
            if (i == 0) {
                continue;
            }
            final FluidStack stack2 = this.savedFluids.contents.get(slot2.name);
            if (stack2 == null) {
                continue;
            }
            final FluidStack fluidStack2 = stack2;
            fluidStack2.amount -= i;
            if (stack2.amount > 0) {
                continue;
            }
            this.savedFluids.contents.put(slot2.name, null);
        }
        for (final MachineSlotItem slot : this.machine.itemOutputs) {
            final ItemStack stack3 = itemOutputs.getOrDefault(slot, StackHelper.empty());
            if (StackHelper.isNull(stack3)) {
                continue;
            }
            if (probabilityModifier != null && probabilityModifier.containsKey((Object)slot)) {
                final float v = probabilityModifier.get((Object)slot);
                for (int n = StackHelper.getStacksize(stack3), j = 0; j < n; ++j) {
                    if (this.field_145850_b.field_73012_v.nextFloat() > v) {
                        StackHelper.decrease(stack3);
                    }
                }
            }
            if (StackHelper.isEmpty(stack3)) {
                continue;
            }
            ItemStack itemStack = this.savedItems.contents.get(slot.name);
            if (StackHelper.isNull(itemStack)) {
                itemStack = stack3.func_77946_l();
                this.savedItems.contents.put(slot.name, itemStack);
            }
            else {
                StackHelper.increase(itemStack, StackHelper.getStacksize(stack3));
            }
            StackHelper.setStackSize(itemStack, Math.min(StackHelper.getStacksize(itemStack), Math.min(itemStack.func_77976_d(), slot.stackCapacity)));
        }
        for (final MachineSlotFluid slot2 : this.machine.fluidOutputs) {
            final FluidStack stack4 = fluidOutputs.get(slot2);
            if (stack4 == null) {
                continue;
            }
            FluidStack fluidStack = this.savedFluids.contents.get(slot2.name);
            if (fluidStack == null) {
                fluidStack = stack4.copy();
                this.savedFluids.contents.put(slot2.name, fluidStack);
            }
            else {
                final FluidStack fluidStack3 = fluidStack;
                fluidStack3.amount += stack4.amount;
            }
            fluidStack.amount = Math.min(fluidStack.amount, slot2.stackCapacity);
        }
        this.recalc = true;
    }
    
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (this.machine == null) {
            return null;
        }
        return new ContainerMachine(this, player);
    }
    
    public Optional<ItemStack> getPickBlock(final EntityPlayer player, final RayTraceResult target) {
        return Optional.of(XU2Entries.machineEntry.value.createStack(this.machine));
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    protected Iterable<ItemStack> getDropHandler() {
        return Iterables.concat((Iterable)InventoryHelper.getItemHandlerIterator(this.itemHandlerPublic), (Iterable)InventoryHelper.getItemHandlerIterator((IItemHandler)this.upgrades));
    }
    
    public float getPower() {
        final int level = this.upgrades.getLevel(Upgrade.SPEED);
        if (level == 0) {
            return Float.NaN;
        }
        return Upgrade.SPEED.getPowerUse(level);
    }
    
    @Nullable
    public abstract IEnergyStorage getEnergyHandler(final EnumFacing p0);
    
    public Collection<ResourceLocation> getTypes() {
        if (this.machine == null) {
            return (Collection<ResourceLocation>)ImmutableList.of();
        }
        return (Collection<ResourceLocation>)ImmutableList.of((Object)this.machine.location);
    }
    
    public boolean isProcessing() {
        return this.processing || this.processingCooldown > 90;
    }
    
    public static class ContainerMachine extends DynamicContainerTile
    {
        protected final EntityPlayer player;
        public TileMachine machine;
        
        public ContainerMachine(final TileMachine machine, final EntityPlayer player) {
            super(machine);
            this.player = player;
            this.addWidget(new WidgetBase(0, 16, 50, 50) {
                @Override
                public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                    this.x = (ContainerMachine.this.width - this.w) / 2;
                    manager.func_110577_a(TextureMap.field_110575_b);
                    GlStateManager.func_179147_l();
                    final Machine machine1 = machine.machine;
                    final int color = machine1.color;
                    GlStateManager.func_179131_c(ColorHelper.getRF(color), ColorHelper.getGF(color), ColorHelper.getBF(color), 1.0f);
                    gui.func_175175_a(guiLeft + this.x, guiTop + this.y, Textures.getSprite((machine1.textureTop != null) ? machine1.textureTop : "extrautils2:machine/machine_base"), this.w, this.h);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    final String tex = machine.getBlockState().func_177229_b((IProperty)BlockMachine.ACTIVE) ? machine1.frontTextureActive : machine1.frontTexture;
                    gui.func_175175_a(guiLeft + this.x, guiTop + this.y, Textures.getSprite(tex), this.w, this.h);
                    manager.func_110577_a(DynamicContainer.texBackground);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.9f);
                    gui.func_73729_b(guiLeft + this.x, guiTop + this.y, 128 - this.w / 2, 128 - this.h / 2, this.w, this.h);
                }
            });
            this.addTitle(BlockMachine.getDisplayName(machine.machine), false);
            final int w = (machine.itemHandlerInputs.getSlots() + machine.machine.fluidInputs.size() + machine.itemHandlerOutputs.getSlots() + machine.machine.fluidOutputs.size()) * 22 + 4 + 22;
            int x = Math.max(4, 85 - w / 2);
            final int y = 32;
            for (final MachineSlotFluid slotFluid : machine.machine.fluidInputs) {
                final IWidget fluidTank;
                this.addWidget(fluidTank = new WidgetFluidBase(x, y + 9 - WidgetFluidBase.uh[0] / 2, 0) {
                    @Override
                    protected int getCapacity() {
                        return slotFluid.stackCapacity;
                    }
                    
                    @Override
                    protected FluidStack getCurrentFluid() {
                        return machine.savedFluids.contents.get(slotFluid.name);
                    }
                });
                x += fluidTank.getW() + 4;
            }
            for (int i = 0; i < machine.itemHandlerInputs.getSlots(); ++i) {
                this.addWidget(new WidgetSlotItemHandler(machine.itemHandlerInputs, i, x, y) {
                    @Override
                    public void func_75218_e() {
                        super.func_75218_e();
                        machine.recalc = true;
                    }
                });
                x += 22;
            }
            final WidgetProgressArrowTimer arrowTimer = new WidgetProgressArrowTimer(x, y) {
                @Override
                protected float getTime() {
                    return machine.processTime / (1 + machine.upgrades.getLevel(Upgrade.SPEED));
                }
                
                @Override
                protected float getMaxTime() {
                    if (!machine.active) {
                        return -1.0f;
                    }
                    if (machine.speed == 0.0f) {
                        return -1.0f;
                    }
                    return machine.totalTime / (float)(1 + machine.upgrades.getLevel(Upgrade.SPEED));
                }
                
                @Override
                public List<String> getErrorMessage() {
                    final String runError = machine.machine.getRunError(machine.world(), machine.getLocation(), machine, machine.speed);
                    if (runError != null) {
                        return (List<String>)ImmutableList.of((Object)runError);
                    }
                    return (List<String>)ImmutableList.of((Object)Lang.translate("Grid is overloaded"));
                }
            };
            this.addWidget(arrowTimer);
            this.addWidget(arrowTimer.getJEIWidget("xu2_machine_" + machine.machine.name));
            x += 26;
            for (int j = 0; j < machine.itemHandlerOutputs.getSlots(); ++j) {
                this.addWidget(new WidgetSlotItemHandler((IItemHandler)machine.itemHandlerOutputs, j, x, y));
                x += 18;
                x += 4;
            }
            for (final MachineSlotFluid slotFluid2 : machine.machine.fluidOutputs) {
                final IWidget fluidTank2;
                this.addWidget(fluidTank2 = new WidgetFluidBase(x, y + 9 - WidgetFluidBase.uh[0] / 2, 0) {
                    @Override
                    protected int getCapacity() {
                        return slotFluid2.stackCapacity;
                    }
                    
                    @Override
                    protected FluidStack getCurrentFluid() {
                        return machine.savedFluids.contents.get(slotFluid2.name);
                    }
                });
                x += fluidTank2.getW() + 4;
            }
            this.crop(4);
            if (this.width < 170) {
                this.width = 170;
            }
            this.addWidget(new WidgetEnergyStorage(this.width - 24, y - 16, (IEnergyStorage)machine.storage));
            this.crop(4);
            this.addWidget(machine.upgrades.getSpeedUpgradeSlot(4, y - 16));
            this.addWidget(TileAdvInteractor.getRSWidget(4, y - 16 + 19, machine.redstone_state, machine.pulses));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
            this.machine = machine;
        }
        
        @Override
        public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int par2) {
            return super.func_82846_b(par1EntityPlayer, par2);
        }
        
        @Override
        public void onSlotChanged(final int index) {
            super.onSlotChanged(index);
        }
    }
    
    public abstract class ComponentHandler<T> implements INBTSerializable<NBTTagCompound>
    {
        public HashMap<String, T> contents;
        
        public ComponentHandler() {
            this.contents = new HashMap<String, T>();
        }
        
        public NBTTagCompound serializeNBT() {
            final NBTTagCompound tag = new NBTTagCompound();
            for (final Map.Entry<String, T> entry : this.contents.entrySet()) {
                final T value = entry.getValue();
                if (value != null) {
                    tag.func_74782_a((String)entry.getKey(), (NBTBase)this.serialize(value));
                }
            }
            return tag;
        }
        
        public void deserializeNBT(final NBTTagCompound nbt) {
            this.contents.clear();
            for (final String s : nbt.func_150296_c()) {
                this.contents.put(s, this.deserialize(nbt.func_74775_l(s)));
            }
        }
        
        protected abstract NBTTagCompound serialize(final T p0);
        
        protected abstract T deserialize(final NBTTagCompound p0);
    }
}
