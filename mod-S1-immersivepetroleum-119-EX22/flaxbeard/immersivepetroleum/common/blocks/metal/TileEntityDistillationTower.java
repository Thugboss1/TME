// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks.metal;

import blusunrize.immersiveengineering.common.Config;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.RayTraceResult;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.fluids.capability.IFluidHandler;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import java.util.Collection;
import net.minecraft.nbt.NBTBase;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import flaxbeard.immersivepetroleum.common.blocks.multiblocks.MultiblockDistillationTower;
import net.minecraftforge.fluids.Fluid;
import blusunrize.immersiveengineering.common.util.inventory.MultiFluidTank;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import flaxbeard.immersivepetroleum.api.crafting.DistillationRecipe;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;

public class TileEntityDistillationTower extends TileEntityMultiblockMetal<TileEntityDistillationTower, DistillationRecipe> implements IEBlockInterfaces.IAdvancedSelectionBounds, IEBlockInterfaces.IAdvancedCollisionBounds, IEBlockInterfaces.IGuiTile
{
    public NonNullList<ItemStack> inventory;
    public MultiFluidTank[] tanks;
    public Fluid lastFluidOut;
    private int cooldownTicks;
    private boolean operated;
    private boolean wasActive;
    
    public TileEntityDistillationTower() {
        super((MultiblockHandler.IMultiblock)MultiblockDistillationTower.instance, new int[] { 16, 4, 4 }, 16000, true);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
        this.tanks = new MultiFluidTank[] { new MultiFluidTank(24000), new MultiFluidTank(24000) };
        this.lastFluidOut = null;
        this.cooldownTicks = 0;
        this.operated = false;
        this.wasActive = false;
    }
    
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.tanks[0].readFromNBT(nbt.func_74775_l("tank0"));
        this.tanks[1].readFromNBT(nbt.func_74775_l("tank1"));
        this.operated = nbt.func_74767_n("operated");
        this.cooldownTicks = nbt.func_74762_e("cooldownTicks");
        final String lastFluidName = nbt.func_74779_i("lastFluidOut");
        if (lastFluidName.length() > 0) {
            this.lastFluidOut = FluidRegistry.getFluid(lastFluidName);
        }
        else {
            this.lastFluidOut = null;
        }
        if (!descPacket) {
            this.inventory = (NonNullList<ItemStack>)Utils.readInventory(nbt.func_150295_c("inventory", 10), 6);
        }
    }
    
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74782_a("tank0", (NBTBase)this.tanks[0].writeToNBT(new NBTTagCompound()));
        nbt.func_74782_a("tank1", (NBTBase)this.tanks[1].writeToNBT(new NBTTagCompound()));
        nbt.func_74757_a("operated", this.operated);
        nbt.func_74768_a("cooldownTicks", this.cooldownTicks);
        nbt.func_74778_a("lastFluidOut", (this.lastFluidOut == null) ? "" : this.lastFluidOut.getName());
        if (!descPacket) {
            nbt.func_74782_a("inventory", (NBTBase)Utils.writeInventory((Collection)this.inventory));
        }
    }
    
    public boolean shouldRenderAsActive() {
        return this.cooldownTicks > 0 || super.shouldRenderAsActive();
    }
    
    public boolean hammerUseSide(final EnumFacing side, final EntityPlayer player, final float hitX, final float hitY, final float hitZ) {
        return !this.operated || super.hammerUseSide(side, player, hitX, hitY, hitZ);
    }
    
    public void func_73660_a() {
        super.func_73660_a();
        if (this.cooldownTicks > 0) {
            --this.cooldownTicks;
        }
        if (this.field_145850_b.field_72995_K || this.isDummy()) {
            return;
        }
        boolean update = false;
        if (!this.operated) {
            this.operated = true;
        }
        if (this.energyStorage.getEnergyStored() > 0 && this.processQueue.size() < this.getProcessQueueMaxLength() && this.tanks[0].getFluidAmount() > 0) {
            final DistillationRecipe recipe = DistillationRecipe.findRecipe(this.tanks[0].getFluid());
            if (recipe != null) {
                final TileEntityMultiblockMetal.MultiblockProcessInMachine<DistillationRecipe> process = (TileEntityMultiblockMetal.MultiblockProcessInMachine<DistillationRecipe>)new TileEntityMultiblockMetal.MultiblockProcessInMachine((IMultiblockRecipe)recipe, new int[0]).setInputTanks(new int[] { 0 });
                if (this.addProcessToQueue((TileEntityMultiblockMetal.MultiblockProcess)process, true)) {
                    this.addProcessToQueue((TileEntityMultiblockMetal.MultiblockProcess)process, false);
                    update = true;
                }
            }
        }
        if (this.processQueue.size() > 0) {
            this.wasActive = true;
            this.cooldownTicks = 6;
        }
        else if (this.wasActive) {
            this.wasActive = false;
            update = true;
        }
        if (this.tanks[1].getFluidAmount() > 0) {
            final ItemStack filledContainer = Utils.fillFluidContainer((IFluidHandler)this.tanks[1], (ItemStack)this.inventory.get(2), (ItemStack)this.inventory.get(3), (EntityPlayer)null);
            if (!filledContainer.func_190926_b()) {
                if (!((ItemStack)this.inventory.get(3)).func_190926_b() && OreDictionary.itemMatches((ItemStack)this.inventory.get(3), filledContainer, true)) {
                    ((ItemStack)this.inventory.get(3)).func_190917_f(filledContainer.func_190916_E());
                }
                else if (((ItemStack)this.inventory.get(3)).func_190926_b()) {
                    this.inventory.set(3, (Object)filledContainer.func_77946_l());
                }
                ((ItemStack)this.inventory.get(2)).func_190918_g(1);
                if (((ItemStack)this.inventory.get(2)).func_190916_E() <= 0) {
                    this.inventory.set(2, (Object)ItemStack.field_190927_a);
                }
                update = true;
            }
            final int amountLeft = 80;
            BlockPos outputPos = this.func_174877_v().func_177967_a(this.facing.func_176734_d(), 1).func_177967_a(this.facing.func_176746_e().func_176734_d(), 1).func_177967_a(EnumFacing.DOWN, 1);
            IFluidHandler output = FluidUtil.getFluidHandler(this.field_145850_b, outputPos, this.facing.func_176746_e());
            if (this.mirrored) {
                outputPos = this.func_174877_v().func_177967_a(this.facing.func_176734_d(), 1).func_177967_a(this.facing.func_176746_e(), 1).func_177967_a(EnumFacing.DOWN, 1);
                output = FluidUtil.getFluidHandler(this.field_145850_b, outputPos, this.facing.func_176735_f());
            }
            if (output != null) {
                FluidStack targetFluidStack = null;
                if (this.lastFluidOut != null) {
                    for (final FluidStack stack : this.tanks[1].fluids) {
                        if (stack.getFluid() == this.lastFluidOut) {
                            targetFluidStack = stack;
                        }
                    }
                }
                if (targetFluidStack == null) {
                    int max = 0;
                    for (final FluidStack stack2 : this.tanks[1].fluids) {
                        if (stack2.amount > max) {
                            max = stack2.amount;
                            targetFluidStack = stack2;
                        }
                    }
                }
                final Iterator<FluidStack> iterator = this.tanks[1].fluids.iterator();
                this.lastFluidOut = null;
                if (targetFluidStack != null) {
                    FluidStack out = Utils.copyFluidStackWithAmount(targetFluidStack, Math.min(targetFluidStack.amount, 80), false);
                    int accepted = output.fill(out, false);
                    if (accepted > 0) {
                        this.lastFluidOut = targetFluidStack.getFluid();
                        final int drained = output.fill(Utils.copyFluidStackWithAmount(out, Math.min(out.amount, accepted), false), true);
                        this.tanks[1].drain(new FluidStack(targetFluidStack.getFluid(), drained), true);
                        update = true;
                    }
                    else {
                        while (iterator.hasNext()) {
                            targetFluidStack = iterator.next();
                            out = Utils.copyFluidStackWithAmount(targetFluidStack, Math.min(targetFluidStack.amount, 80), false);
                            accepted = output.fill(out, false);
                            if (accepted > 0) {
                                this.lastFluidOut = targetFluidStack.getFluid();
                                final int drained = output.fill(Utils.copyFluidStackWithAmount(out, Math.min(out.amount, accepted), false), true);
                                this.tanks[1].drain(new FluidStack(targetFluidStack.getFluid(), drained), true);
                                update = true;
                                break;
                            }
                        }
                    }
                }
            }
        }
        final ItemStack emptyContainer = Utils.drainFluidContainer((IFluidHandler)this.tanks[0], (ItemStack)this.inventory.get(0), (ItemStack)this.inventory.get(1), (EntityPlayer)null);
        if (!emptyContainer.func_190926_b() && emptyContainer.func_190916_E() > 0) {
            if (!((ItemStack)this.inventory.get(1)).func_190926_b() && OreDictionary.itemMatches((ItemStack)this.inventory.get(1), emptyContainer, true)) {
                ((ItemStack)this.inventory.get(1)).func_190917_f(emptyContainer.func_190916_E());
            }
            else if (((ItemStack)this.inventory.get(1)).func_190926_b()) {
                this.inventory.set(1, (Object)emptyContainer.func_77946_l());
            }
            ((ItemStack)this.inventory.get(0)).func_190918_g(1);
            if (((ItemStack)this.inventory.get(0)).func_190916_E() <= 0) {
                this.inventory.set(0, (Object)ItemStack.field_190927_a);
            }
            update = true;
        }
        if (update) {
            this.func_70296_d();
            this.markContainingBlockForUpdate((IBlockState)null);
        }
    }
    
    public float[] getBlockBounds() {
        return new float[] { 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f };
    }
    
    public List<AxisAlignedBB> getAdvancedSelectionBounds() {
        final EnumFacing fl = this.facing;
        EnumFacing fw = this.facing.func_176746_e();
        if (this.mirrored) {
            fw = fw.func_176734_d();
        }
        final int y = this.field_174879_c / 16;
        final int x = this.field_174879_c % 16 / 4;
        final int z = this.field_174879_c % 4;
        if (this.field_174879_c == 2 || this.field_174879_c == 3 || this.field_174879_c == 4 || this.field_174879_c == 7 || this.field_174879_c == 11 || this.field_174879_c == 13 || this.field_174879_c == 15) {
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        if (this.field_174879_c == 12) {
            final List list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            float minX = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.125f : ((fl == EnumFacing.EAST) ? 0.625f : 0.125f);
            float maxX = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.25f : ((fl == EnumFacing.EAST) ? 0.875f : 0.375f);
            float minZ = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.125f : ((fl == EnumFacing.SOUTH) ? 0.625f : 0.125f);
            float maxZ = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.25f : ((fl == EnumFacing.SOUTH) ? 0.875f : 0.375f);
            list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            minX = ((fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.75f : minX);
            maxX = ((fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.875f : maxX);
            minZ = ((fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.75f : minZ);
            maxZ = ((fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.875f : maxZ);
            list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        if (this.field_174879_c == 28) {
            final float minX2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.0f : ((fl == EnumFacing.EAST) ? 0.5f : 0.0f);
            final float maxX2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 1.0f : ((fl == EnumFacing.EAST) ? 1.0f : 0.5f);
            final float minZ2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.0f : ((fl == EnumFacing.SOUTH) ? 0.5f : 0.0f);
            final float maxZ2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 1.0f : ((fl == EnumFacing.SOUTH) ? 1.0f : 0.5f);
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, 0.0, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        if (this.field_174879_c == 23 || this.field_174879_c == 39) {
            return null;
        }
        if (this.field_174879_c == 33) {
            final float minX2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.125f : ((fl == EnumFacing.EAST) ? 0.125f : 0.0f);
            final float maxX2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.875f : ((fl == EnumFacing.EAST) ? 1.0f : 0.875f);
            final float minZ2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.125f : ((fl == EnumFacing.SOUTH) ? 0.125f : 0.0f);
            final float maxZ2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.875f : ((fl == EnumFacing.SOUTH) ? 1.0f : 0.875f);
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, 0.0, (double)minZ2, (double)maxX2, 1.125, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        if (this.field_174879_c % 16 == 7) {
            final List list = new ArrayList();
            if (y % 4 > 2 || (fl != EnumFacing.EAST && fl != EnumFacing.WEST)) {
                final float bottom = (fl != EnumFacing.EAST && fl != EnumFacing.WEST) ? 0.0f : 0.5f;
                list.add(new AxisAlignedBB(0.0, (double)bottom, 0.0, 0.0, 1.0, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
                list.add(new AxisAlignedBB(1.0, (double)bottom, 0.0, 1.0, 1.0, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            if (y % 4 > 2 || (fl != EnumFacing.NORTH && fl != EnumFacing.SOUTH)) {
                final float bottom = (fl != EnumFacing.NORTH && fl != EnumFacing.SOUTH) ? 0.0f : 0.5f;
                list.add(new AxisAlignedBB(0.0, (double)bottom, 0.0, 1.0, 1.0, 0.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
                list.add(new AxisAlignedBB(0.0, (double)bottom, 1.0, 1.0, 1.0, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            return list;
        }
        if (y > 0 && x == 2 && z == 0) {
            final List list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 1.0, 0.8125).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            if (y > 0 && y % 4 == 0) {
                list.add(new AxisAlignedBB(0.0, 0.5, 0.0, 1.0, 1.0, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            return list;
        }
        if (y > 0 && y % 4 == 0 && (x == 0 || z == 0 || x == 3 || z == 3)) {
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.5, 0.0, 1.0, 1.0, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        final List list = new ArrayList();
        list.add(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
        return list;
    }
    
    public boolean isOverrideBox(final AxisAlignedBB box, final EntityPlayer player, final RayTraceResult mop, final ArrayList<AxisAlignedBB> list) {
        return false;
    }
    
    public List<AxisAlignedBB> getAdvancedColisionBounds() {
        final List list = new ArrayList();
        return this.getAdvancedSelectionBounds();
    }
    
    public int[] getEnergyPos() {
        return new int[] { 16 };
    }
    
    public int[] getRedstonePos() {
        return new int[] { 28 };
    }
    
    public boolean isInWorldProcessingMachine() {
        return false;
    }
    
    public boolean additionalCanProcessCheck(final TileEntityMultiblockMetal.MultiblockProcess<DistillationRecipe> process) {
        return true;
    }
    
    public void doProcessOutput(ItemStack output) {
        final BlockPos pos = this.func_174877_v().func_177967_a(this.facing, 1).func_177967_a(this.mirrored ? this.facing.func_176734_d().func_176746_e() : this.facing.func_176746_e(), 2).func_177967_a(EnumFacing.DOWN, 1);
        final TileEntity inventoryTile = this.field_145850_b.func_175625_s(pos);
        if (inventoryTile != null) {
            output = Utils.insertStackIntoInventory(inventoryTile, output, this.facing.func_176734_d());
        }
        if (!output.func_190926_b()) {
            Utils.dropStackAtPos(this.field_145850_b, pos, output, this.facing);
        }
    }
    
    public void doProcessFluidOutput(final FluidStack output) {
    }
    
    public void onProcessFinish(final TileEntityMultiblockMetal.MultiblockProcess<DistillationRecipe> process) {
    }
    
    public int getMaxProcessPerTick() {
        return 1;
    }
    
    public int getProcessQueueMaxLength() {
        return 1;
    }
    
    public float getMinProcessDistance(final TileEntityMultiblockMetal.MultiblockProcess<DistillationRecipe> process) {
        return 0.0f;
    }
    
    public NonNullList<ItemStack> getInventory() {
        return this.inventory;
    }
    
    public boolean isStackValid(final int slot, final ItemStack stack) {
        return true;
    }
    
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    public int[] getOutputSlots() {
        return null;
    }
    
    public int[] getOutputTanks() {
        return new int[] { 1 };
    }
    
    public IFluidTank[] getInternalTanks() {
        return (IFluidTank[])this.tanks;
    }
    
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        final TileEntityDistillationTower master = (TileEntityDistillationTower)this.master();
        if (master != null) {
            if (this.field_174879_c == 0 && (side == null || side == this.facing.func_176734_d())) {
                return (IFluidTank[])new MultiFluidTank[] { master.tanks[0] };
            }
            if (this.field_174879_c == 8 && (side == null || side == this.facing.func_176734_d().func_176746_e() || side == this.facing.func_176746_e())) {
                return new IFluidTank[] { (IFluidTank)master.tanks[1] };
            }
        }
        return (IFluidTank[])new FluidTank[0];
    }
    
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resource) {
        if (this.field_174879_c != 0 || (side != null && side != this.facing.func_176734_d())) {
            return false;
        }
        final TileEntityDistillationTower master = (TileEntityDistillationTower)this.master();
        final FluidStack resourceClone = Utils.copyFluidStackWithAmount(resource, 1000, false);
        final FluidStack resourceClone2 = Utils.copyFluidStackWithAmount(master.tanks[0].getFluid(), 1000, false);
        if (master == null || master.tanks[iTank].getFluidAmount() >= master.tanks[iTank].getCapacity()) {
            return false;
        }
        if (master.tanks[0].getFluid() == null) {
            final DistillationRecipe incompleteRecipes = DistillationRecipe.findRecipe(resourceClone);
            return incompleteRecipes != null;
        }
        final DistillationRecipe incompleteRecipes2 = DistillationRecipe.findRecipe(resourceClone);
        final DistillationRecipe incompleteRecipes3 = DistillationRecipe.findRecipe(resourceClone2);
        return incompleteRecipes2 == incompleteRecipes3;
    }
    
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return this.field_174879_c == 8 && (side == null || side == this.facing.func_176734_d().func_176746_e() || side == this.facing.func_176746_e());
    }
    
    public void doGraphicalUpdates(final int slot) {
        this.func_70296_d();
        this.markContainingBlockForUpdate((IBlockState)null);
    }
    
    public DistillationRecipe findRecipeForInsertion(final ItemStack inserting) {
        return null;
    }
    
    protected DistillationRecipe readRecipeFromNBT(final NBTTagCompound tag) {
        return DistillationRecipe.loadFromNBT(tag);
    }
    
    public boolean canOpenGui() {
        return this.formed && this.field_174879_c / 16 < 4;
    }
    
    public int getGuiID() {
        return 0;
    }
    
    public TileEntity getGuiMaster() {
        return (TileEntity)this.master();
    }
    
    public boolean isLadder() {
        return this.field_174879_c % 16 == 7;
    }
    
    public TileEntityDistillationTower getTileForPos(final int targetPos) {
        final BlockPos target = this.getBlockPosForPos(targetPos);
        final TileEntity tile = this.field_145850_b.func_175625_s(target);
        return (tile instanceof TileEntityDistillationTower) ? tile : null;
    }
    
    public static class TileEntityDistillationTowerParent extends TileEntityDistillationTower
    {
        @SideOnly(Side.CLIENT)
        public AxisAlignedBB getRenderBoundingBox() {
            final BlockPos pos = this.func_174877_v();
            return new AxisAlignedBB(pos.func_177982_a(-4, -16, -4), pos.func_177982_a(4, 16, 4));
        }
        
        @SideOnly(Side.CLIENT)
        public double func_145833_n() {
            return super.func_145833_n() * Config.IEConfig.increasedTileRenderdistance;
        }
    }
}
