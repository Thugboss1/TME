// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.capability.IFluidHandler;
import blusunrize.immersiveengineering.api.crafting.BottlingMachineRecipe;
import blusunrize.immersiveengineering.common.Config;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockBottlingMachine;
import net.minecraftforge.items.IItemHandler;
import java.util.List;
import net.minecraftforge.fluids.FluidTank;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;

public class TileEntityBottlingMachine extends TileEntityMultiblockMetal<TileEntityBottlingMachine, IMultiblockRecipe> implements ConveyorHandler.IConveyorAttachable
{
    public FluidTank[] tanks;
    public List<BottlingProcess> bottlingProcessQueue;
    IItemHandler insertionHandler;
    
    public TileEntityBottlingMachine() {
        super(MultiblockBottlingMachine.instance, new int[] { 3, 2, 3 }, 16000, true);
        this.tanks = new FluidTank[] { new FluidTank(8000) };
        this.bottlingProcessQueue = new ArrayList<BottlingProcess>();
        this.insertionHandler = (IItemHandler)new BottlingMachineInventoryHandler(this);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        final NBTTagList processNBT = nbt.func_150295_c("bottlingQueue", 10);
        this.bottlingProcessQueue.clear();
        for (int i = 0; i < processNBT.func_74745_c(); ++i) {
            final NBTTagCompound tag = processNBT.func_150305_b(i);
            final BottlingProcess process = BottlingProcess.readFromNBT(tag);
            this.bottlingProcessQueue.add(process);
        }
        this.tanks[0].readFromNBT(nbt.func_74775_l("tank"));
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        final NBTTagList processNBT = new NBTTagList();
        for (final BottlingProcess process : this.bottlingProcessQueue) {
            processNBT.func_74742_a((NBTBase)process.writeToNBT());
        }
        nbt.func_74782_a("bottlingQueue", (NBTBase)processNBT);
        nbt.func_74782_a("tank", (NBTBase)this.tanks[0].writeToNBT(new NBTTagCompound()));
    }
    
    @Override
    public void receiveMessageFromClient(final NBTTagCompound message) {
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.isDummy() || this.isRSDisabled() || this.field_145850_b.field_72995_K) {
            return;
        }
        this.tickedProcesses = 0;
        final int max = this.getMaxProcessPerTick();
        int i = 0;
        final Iterator<BottlingProcess> processIterator = this.bottlingProcessQueue.iterator();
        this.tickedProcesses = 0;
        while (processIterator.hasNext() && i++ < max) {
            final BottlingProcess process = processIterator.next();
            if (process.processStep(this)) {
                ++this.tickedProcesses;
            }
            if (process.processFinished) {
                ItemStack output = (ItemStack)(((ItemStack)process.items.get(1)).func_190926_b() ? process.items.get(0) : ((ItemStack)process.items.get(1)));
                final EnumFacing outDir = this.mirrored ? this.facing.func_176735_f() : this.facing.func_176746_e();
                final BlockPos outPos = this.getBlockPosForPos(8).func_177972_a(outDir);
                final TileEntity inventoryTile = Utils.getExistingTileEntity(this.field_145850_b, outPos);
                if (inventoryTile != null) {
                    output = Utils.insertStackIntoInventory(inventoryTile, output, outDir.func_176734_d());
                }
                if (!output.func_190926_b()) {
                    Utils.dropStackAtPos(this.field_145850_b, outPos, output, outDir);
                }
                processIterator.remove();
            }
        }
    }
    
    public float[] getBlockBounds() {
        if (this.field_174879_c == 4) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f };
        }
        if (this.field_174879_c < 6 || this.field_174879_c == 11) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
        }
        if (this.field_174879_c >= 6 && this.field_174879_c <= 8) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.125f, 1.0f };
        }
        if (this.field_174879_c == 9) {
            return new float[] { 0.0625f, 0.0f, 0.0625f, 0.9375f, 1.0f, 0.9375f };
        }
        if (this.field_174879_c == 10) {
            final EnumFacing f = this.mirrored ? this.facing.func_176735_f() : this.facing.func_176746_e();
            final float xMin = (f == EnumFacing.EAST) ? -0.0625f : ((f == EnumFacing.WEST) ? 0.25f : ((this.facing == EnumFacing.WEST) ? 0.125f : ((this.facing == EnumFacing.EAST) ? 0.25f : 0.0f)));
            final float zMin = (this.facing == EnumFacing.NORTH) ? 0.125f : ((this.facing == EnumFacing.SOUTH) ? 0.25f : ((f == EnumFacing.SOUTH) ? -0.0625f : ((f == EnumFacing.NORTH) ? 0.25f : 0.0f)));
            final float xMax = (f == EnumFacing.EAST) ? 0.75f : ((f == EnumFacing.WEST) ? 1.0625f : ((this.facing == EnumFacing.WEST) ? 0.75f : ((this.facing == EnumFacing.EAST) ? 0.875f : 1.0f)));
            final float zMax = (this.facing == EnumFacing.NORTH) ? 0.75f : ((this.facing == EnumFacing.SOUTH) ? 0.875f : ((f == EnumFacing.SOUTH) ? 0.75f : ((f == EnumFacing.NORTH) ? 1.0625f : 1.0f)));
            return new float[] { xMin, 0.0625f, zMin, xMax, 0.6875f, zMax };
        }
        if (this.field_174879_c == 13) {
            final float xMin2 = (this.facing == EnumFacing.WEST) ? 0.0f : 0.21875f;
            final float zMin2 = (this.facing == EnumFacing.NORTH) ? 0.0f : 0.21875f;
            final float xMax2 = (this.facing == EnumFacing.EAST) ? 1.0f : 0.78125f;
            final float zMax2 = (this.facing == EnumFacing.SOUTH) ? 1.0f : 0.78125f;
            return new float[] { xMin2, -0.4375f, zMin2, xMax2, 0.5625f, zMax2 };
        }
        if (this.field_174879_c == 16) {
            final float xMin2 = (this.facing == EnumFacing.WEST) ? 0.8125f : ((this.facing == EnumFacing.EAST) ? 0.0f : 0.125f);
            final float zMin2 = (this.facing == EnumFacing.NORTH) ? 0.8125f : ((this.facing == EnumFacing.SOUTH) ? 0.0f : 0.125f);
            final float xMax2 = (this.facing == EnumFacing.WEST) ? 1.0f : ((this.facing == EnumFacing.EAST) ? 0.1875f : 0.875f);
            final float zMax2 = (this.facing == EnumFacing.NORTH) ? 1.0f : ((this.facing == EnumFacing.SOUTH) ? 0.1875f : 0.875f);
            return new float[] { xMin2, -1.0f, zMin2, xMax2, 0.25f, zMax2 };
        }
        return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
    }
    
    @Override
    public int[] getEnergyPos() {
        return new int[] { 11 };
    }
    
    @Override
    public int[] getRedstonePos() {
        return new int[] { 1 };
    }
    
    @Override
    public void replaceStructureBlock(final BlockPos pos, final IBlockState state, final ItemStack stack, final int h, final int l, final int w) {
        super.replaceStructureBlock(pos, state, stack, h, l, w);
        if (h == 2 && l == 1 && w == 1) {
            final TileEntity tile = this.field_145850_b.func_175625_s(pos);
            if (tile instanceof TileEntityFluidPump) {
                ((TileEntityFluidPump)tile).dummy = true;
            }
        }
        else if (h == 1 && l == 0) {
            final TileEntity tile = this.field_145850_b.func_175625_s(pos);
            if (tile instanceof TileEntityConveyorBelt) {
                ((TileEntityConveyorBelt)tile).setFacing(this.mirrored ? this.facing.func_176735_f() : this.facing.func_176746_e());
            }
        }
    }
    
    @Override
    public void onEntityCollision(final World world, final Entity entity) {
        if (this.field_174879_c == 6 && !world.field_72995_K && entity != null && !entity.field_70128_L && entity instanceof EntityItem) {
            final TileEntityBottlingMachine master = ((TileEntityMultiblockPart<TileEntityBottlingMachine>)this).master();
            if (master == null) {
                return;
            }
            final ItemStack stack = ((EntityItem)entity).func_92059_d();
            if (stack.func_190926_b()) {
                return;
            }
            if (master.bottlingProcessQueue.size() < master.getProcessQueueMaxLength()) {
                float dist = 1.0f;
                BottlingProcess p = null;
                if (master.bottlingProcessQueue.size() > 0) {
                    p = master.bottlingProcessQueue.get(master.bottlingProcessQueue.size() - 1);
                    if (p != null) {
                        dist = p.processTick / (float)p.maxProcessTick;
                    }
                }
                if (p != null && dist < master.getMinProcessDistance(null)) {
                    return;
                }
                p = new BottlingProcess(Utils.copyStackWithAmount(stack, 1));
                master.bottlingProcessQueue.add(p);
                master.func_70296_d();
                master.markContainingBlockForUpdate(null);
                stack.func_190918_g(1);
                if (stack.func_190916_E() <= 0) {
                    entity.func_70106_y();
                }
            }
        }
    }
    
    @Override
    public boolean isInWorldProcessingMachine() {
        return true;
    }
    
    @Override
    public boolean additionalCanProcessCheck(final MultiblockProcess<IMultiblockRecipe> process) {
        return true;
    }
    
    @Override
    public void doProcessOutput(ItemStack output) {
        final EnumFacing outDir = this.mirrored ? this.facing.func_176735_f() : this.facing.func_176746_e();
        final BlockPos pos = this.func_174877_v().func_177967_a(outDir, 2);
        final TileEntity inventoryTile = this.field_145850_b.func_175625_s(pos);
        if (inventoryTile != null) {
            output = Utils.insertStackIntoInventory(inventoryTile, output, outDir.func_176734_d());
        }
        if (!output.func_190926_b()) {
            Utils.dropStackAtPos(this.field_145850_b, pos, output, outDir);
        }
    }
    
    @Override
    public void doProcessFluidOutput(final FluidStack output) {
    }
    
    @Override
    public void onProcessFinish(final MultiblockProcess<IMultiblockRecipe> process) {
    }
    
    @Override
    public int getMaxProcessPerTick() {
        return 2;
    }
    
    @Override
    public int getProcessQueueMaxLength() {
        return 2;
    }
    
    @Override
    public float getMinProcessDistance(final MultiblockProcess<IMultiblockRecipe> process) {
        return 0.5f;
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        return null;
    }
    
    @Override
    public boolean isStackValid(final int slot, final ItemStack stack) {
        return true;
    }
    
    @Override
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    @Override
    public int[] getOutputSlots() {
        return null;
    }
    
    @Override
    public int[] getOutputTanks() {
        return new int[0];
    }
    
    @Override
    public IFluidTank[] getInternalTanks() {
        return (IFluidTank[])this.tanks;
    }
    
    @Override
    public void doGraphicalUpdates(final int slot) {
        this.func_70296_d();
        this.markContainingBlockForUpdate(null);
    }
    
    @Override
    public IMultiblockRecipe findRecipeForInsertion(final ItemStack inserting) {
        return null;
    }
    
    @Override
    protected IMultiblockRecipe readRecipeFromNBT(final NBTTagCompound tag) {
        return null;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            final TileEntityBottlingMachine master = ((TileEntityMultiblockPart<TileEntityBottlingMachine>)this).master();
            return master != null && this.field_174879_c == 6 && facing == (this.mirrored ? this.facing.func_176746_e() : this.facing.func_176735_f());
        }
        return super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return super.getCapability(capability, facing);
        }
        final TileEntityBottlingMachine master = ((TileEntityMultiblockPart<TileEntityBottlingMachine>)this).master();
        if (master == null) {
            return null;
        }
        if (this.field_174879_c == 6 && facing == (this.mirrored ? this.facing.func_176746_e() : this.facing.func_176735_f())) {
            return (T)master.insertionHandler;
        }
        return null;
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        final TileEntityBottlingMachine master = ((TileEntityMultiblockPart<TileEntityBottlingMachine>)this).master();
        if (master != null && this.field_174879_c == 3 && (side == null || side.func_176740_k() != EnumFacing.Axis.Y)) {
            return (IFluidTank[])master.tanks;
        }
        return (IFluidTank[])new FluidTank[0];
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resource) {
        if (this.field_174879_c == 3 && (side == null || side.func_176740_k() != EnumFacing.Axis.Y)) {
            final TileEntityBottlingMachine master = ((TileEntityMultiblockPart<TileEntityBottlingMachine>)this).master();
            return master != null && master.tanks[iTank].getFluidAmount() < master.tanks[iTank].getCapacity();
        }
        return false;
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return false;
    }
    
    @Override
    public EnumFacing[] sigOutputDirections() {
        if (this.field_174879_c == 8) {
            return new EnumFacing[] { this.mirrored ? this.facing.func_176735_f() : this.facing.func_176746_e() };
        }
        return new EnumFacing[0];
    }
    
    public static class BottlingProcess
    {
        public NonNullList<ItemStack> items;
        public int processTick;
        public int maxProcessTick;
        boolean processFinished;
        
        public BottlingProcess(final ItemStack input) {
            this.maxProcessTick = (int)(120.0f * Config.IEConfig.Machines.bottlingMachine_timeModifier);
            this.processFinished = false;
            (this.items = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a)).set(0, (Object)input);
        }
        
        public boolean processStep(final TileEntityBottlingMachine tile) {
            final int energyExtracted = (int)(8.0f * Config.IEConfig.Machines.bottlingMachine_energyModifier);
            if (tile.energyStorage.extractEnergy(energyExtracted, true) >= energyExtracted) {
                tile.energyStorage.extractEnergy(energyExtracted, false);
                if (++this.processTick == (int)(this.maxProcessTick * 0.4375)) {
                    final FluidStack fs = tile.tanks[0].getFluid();
                    if (fs != null) {
                        final BottlingMachineRecipe recipe = BottlingMachineRecipe.findRecipe((ItemStack)this.items.get(0), fs);
                        if (recipe != null) {
                            if (tile.tanks[0].drainInternal(recipe.fluidInput, false).amount == recipe.fluidInput.amount) {
                                this.items.set(1, recipe.getActualItemOutputs(tile).get(0));
                                tile.tanks[0].drainInternal(recipe.fluidInput, true);
                            }
                        }
                        else {
                            final ItemStack ret = Utils.fillFluidContainer((IFluidHandler)tile.tanks[0], (ItemStack)this.items.get(0), ItemStack.field_190927_a, null);
                            if (!ret.func_190926_b()) {
                                this.items.set(1, (Object)ret);
                            }
                        }
                        if (((ItemStack)this.items.get(1)).func_190926_b()) {
                            this.items.set(1, this.items.get(0));
                        }
                    }
                }
                if (this.processTick >= this.maxProcessTick) {
                    this.processFinished = true;
                }
                return true;
            }
            return false;
        }
        
        public NBTTagCompound writeToNBT() {
            final NBTTagCompound nbt = new NBTTagCompound();
            if (!((ItemStack)this.items.get(0)).func_190926_b()) {
                nbt.func_74782_a("input", (NBTBase)((ItemStack)this.items.get(0)).func_77955_b(new NBTTagCompound()));
            }
            if (!((ItemStack)this.items.get(1)).func_190926_b()) {
                nbt.func_74782_a("output", (NBTBase)((ItemStack)this.items.get(1)).func_77955_b(new NBTTagCompound()));
            }
            nbt.func_74768_a("processTick", this.processTick);
            return nbt;
        }
        
        public static BottlingProcess readFromNBT(final NBTTagCompound nbt) {
            final ItemStack input = new ItemStack(nbt.func_74775_l("input"));
            final BottlingProcess process = new BottlingProcess(input);
            if (nbt.func_74764_b("output")) {
                process.items.set(1, (Object)new ItemStack(nbt.func_74775_l("output")));
            }
            process.processTick = nbt.func_74762_e("processTick");
            return process;
        }
    }
    
    public static class BottlingMachineInventoryHandler implements IItemHandlerModifiable
    {
        TileEntityBottlingMachine multiblock;
        
        public BottlingMachineInventoryHandler(final TileEntityBottlingMachine multiblock) {
            this.multiblock = multiblock;
        }
        
        public int getSlots() {
            return 1;
        }
        
        public ItemStack getStackInSlot(final int slot) {
            return ItemStack.field_190927_a;
        }
        
        public ItemStack insertItem(final int slot, ItemStack stack, final boolean simulate) {
            if (this.multiblock.bottlingProcessQueue.size() < this.multiblock.getProcessQueueMaxLength()) {
                stack = stack.func_77946_l();
                float dist = 1.0f;
                BottlingProcess p = null;
                if (this.multiblock.bottlingProcessQueue.size() > 0) {
                    p = this.multiblock.bottlingProcessQueue.get(this.multiblock.bottlingProcessQueue.size() - 1);
                    if (p != null) {
                        dist = p.processTick / (float)p.maxProcessTick;
                    }
                }
                if (p != null && dist < this.multiblock.getMinProcessDistance(null)) {
                    return stack;
                }
                if (!simulate) {
                    p = new BottlingProcess(Utils.copyStackWithAmount(stack, 1));
                    this.multiblock.bottlingProcessQueue.add(p);
                    this.multiblock.func_70296_d();
                    this.multiblock.markContainingBlockForUpdate(null);
                }
                stack.func_190918_g(1);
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
