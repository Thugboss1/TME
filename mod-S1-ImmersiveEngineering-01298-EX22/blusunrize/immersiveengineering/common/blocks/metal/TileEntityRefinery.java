// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.tileentity.TileEntity;
import java.util.ArrayList;
import net.minecraft.util.math.RayTraceResult;
import com.google.common.collect.Lists;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.capability.IFluidHandler;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;
import java.util.Collection;
import net.minecraft.nbt.NBTBase;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockRefinery;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidTank;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.crafting.RefineryRecipe;

public class TileEntityRefinery extends TileEntityMultiblockMetal<TileEntityRefinery, RefineryRecipe> implements IEBlockInterfaces.IAdvancedSelectionBounds, IEBlockInterfaces.IAdvancedCollisionBounds, IEBlockInterfaces.IGuiTile
{
    public FluidTank[] tanks;
    public NonNullList<ItemStack> inventory;
    
    public TileEntityRefinery() {
        super(MultiblockRefinery.instance, new int[] { 3, 3, 5 }, 16000, true);
        this.tanks = new FluidTank[] { new FluidTank(24000), new FluidTank(24000), new FluidTank(24000) };
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(6, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.tanks[0].readFromNBT(nbt.func_74775_l("tank0"));
        this.tanks[1].readFromNBT(nbt.func_74775_l("tank1"));
        this.tanks[2].readFromNBT(nbt.func_74775_l("tank2"));
        if (!descPacket) {
            this.inventory = Utils.readInventory(nbt.func_150295_c("inventory", 10), 6);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74782_a("tank0", (NBTBase)this.tanks[0].writeToNBT(new NBTTagCompound()));
        nbt.func_74782_a("tank1", (NBTBase)this.tanks[1].writeToNBT(new NBTTagCompound()));
        nbt.func_74782_a("tank2", (NBTBase)this.tanks[2].writeToNBT(new NBTTagCompound()));
        if (!descPacket) {
            nbt.func_74782_a("inventory", (NBTBase)Utils.writeInventory((Collection<ItemStack>)this.inventory));
        }
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.field_145850_b.field_72995_K || this.isDummy()) {
            return;
        }
        boolean update = false;
        if (this.energyStorage.getEnergyStored() > 0 && this.processQueue.size() < this.getProcessQueueMaxLength() && (this.tanks[0].getFluidAmount() > 0 || this.tanks[1].getFluidAmount() > 0)) {
            final RefineryRecipe recipe = RefineryRecipe.findRecipe(this.tanks[0].getFluid(), this.tanks[1].getFluid());
            if (recipe != null) {
                final MultiblockProcessInMachine<RefineryRecipe> process = new MultiblockProcessInMachine(recipe, new int[0]).setInputTanks((this.tanks[0].getFluidAmount() > 0 && this.tanks[1].getFluidAmount() > 0) ? new int[] { 0, 1 } : ((this.tanks[0].getFluidAmount() > 0) ? new int[] { 0 } : new int[] { 1 }));
                if (((TileEntityMultiblockMetal<T, RefineryRecipe>)this).addProcessToQueue(process, true)) {
                    ((TileEntityMultiblockMetal<T, RefineryRecipe>)this).addProcessToQueue(process, false);
                    update = true;
                }
            }
        }
        if (this.tanks[2].getFluidAmount() > 0) {
            final ItemStack filledContainer = Utils.fillFluidContainer((IFluidHandler)this.tanks[2], (ItemStack)this.inventory.get(4), (ItemStack)this.inventory.get(5), null);
            if (!filledContainer.func_190926_b()) {
                if (((ItemStack)this.getInventory().get(4)).func_190916_E() == 1 && !Utils.isFluidContainerFull(filledContainer)) {
                    this.getInventory().set(4, (Object)filledContainer.func_77946_l());
                }
                else {
                    if (!((ItemStack)this.inventory.get(5)).func_190926_b() && OreDictionary.itemMatches((ItemStack)this.inventory.get(5), filledContainer, true)) {
                        ((ItemStack)this.inventory.get(5)).func_190917_f(filledContainer.func_190916_E());
                    }
                    else if (((ItemStack)this.inventory.get(5)).func_190926_b()) {
                        this.inventory.set(5, (Object)filledContainer.func_77946_l());
                    }
                    ((ItemStack)this.inventory.get(4)).func_190918_g(1);
                    if (((ItemStack)this.inventory.get(4)).func_190916_E() <= 0) {
                        this.inventory.set(4, (Object)ItemStack.field_190927_a);
                    }
                }
                update = true;
            }
            if (this.tanks[2].getFluidAmount() > 0) {
                final FluidStack out = Utils.copyFluidStackWithAmount(this.tanks[2].getFluid(), Math.min(this.tanks[2].getFluidAmount(), 80), false);
                final BlockPos outputPos = this.func_174877_v().func_177982_a(0, -1, 0).func_177972_a(this.facing.func_176734_d());
                final IFluidHandler output = FluidUtil.getFluidHandler(this.field_145850_b, outputPos, this.facing);
                if (output != null) {
                    final int accepted = output.fill(out, false);
                    if (accepted > 0) {
                        final int drained = output.fill(Utils.copyFluidStackWithAmount(out, Math.min(out.amount, accepted), false), true);
                        this.tanks[2].drain(drained, true);
                        update = true;
                    }
                }
            }
        }
        int amount_prev = this.tanks[0].getFluidAmount();
        ItemStack emptyContainer = Utils.drainFluidContainer((IFluidHandler)this.tanks[0], (ItemStack)this.inventory.get(0), (ItemStack)this.inventory.get(1), null);
        if (amount_prev != this.tanks[0].getFluidAmount()) {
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
        amount_prev = this.tanks[1].getFluidAmount();
        emptyContainer = Utils.drainFluidContainer((IFluidHandler)this.tanks[1], (ItemStack)this.inventory.get(2), (ItemStack)this.inventory.get(3), null);
        if (amount_prev != this.tanks[1].getFluidAmount()) {
            if (!((ItemStack)this.inventory.get(3)).func_190926_b() && OreDictionary.itemMatches((ItemStack)this.inventory.get(3), emptyContainer, true)) {
                ((ItemStack)this.inventory.get(3)).func_190917_f(emptyContainer.func_190916_E());
            }
            else if (((ItemStack)this.inventory.get(3)).func_190926_b()) {
                this.inventory.set(3, (Object)emptyContainer.func_77946_l());
            }
            ((ItemStack)this.inventory.get(2)).func_190918_g(1);
            if (((ItemStack)this.inventory.get(2)).func_190916_E() <= 0) {
                this.inventory.set(2, (Object)ItemStack.field_190927_a);
            }
            update = true;
        }
        if (update) {
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
        }
    }
    
    @Override
    public float[] getBlockBounds() {
        if (this.field_174879_c == 0 || this.field_174879_c == 1 || this.field_174879_c == 3) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f };
        }
        if (this.field_174879_c == 19) {
            return new float[] { (this.facing == EnumFacing.WEST) ? 0.5f : 0.0f, 0.0f, (this.facing == EnumFacing.NORTH) ? 0.5f : 0.0f, (this.facing == EnumFacing.EAST) ? 0.5f : 1.0f, 1.0f, (this.facing == EnumFacing.SOUTH) ? 0.5f : 1.0f };
        }
        if (this.field_174879_c == 17) {
            return new float[] { 0.0625f, 0.0f, 0.0625f, 0.9375f, 1.0f, 0.9375f };
        }
        return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedSelectionBounds() {
        EnumFacing fl = this.facing;
        EnumFacing fw = this.facing.func_176746_e();
        if (this.mirrored) {
            fw = fw.func_176734_d();
        }
        if (this.field_174879_c == 0 || this.field_174879_c == 4 || this.field_174879_c == 10 || this.field_174879_c == 14) {
            final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            if (this.field_174879_c >= 10) {
                fl = fl.func_176734_d();
            }
            if (this.field_174879_c % 10 == 0) {
                fw = fw.func_176734_d();
            }
            float minX = (fl == EnumFacing.WEST) ? 0.0f : ((fl == EnumFacing.EAST) ? 0.75f : ((fw == EnumFacing.WEST) ? 0.5f : 0.25f));
            float maxX = (fl == EnumFacing.EAST) ? 1.0f : ((fl == EnumFacing.WEST) ? 0.25f : ((fw == EnumFacing.EAST) ? 0.5f : 0.75f));
            float minZ = (fl == EnumFacing.NORTH) ? 0.0f : ((fl == EnumFacing.SOUTH) ? 0.75f : ((fw == EnumFacing.NORTH) ? 0.5f : 0.25f));
            float maxZ = (fl == EnumFacing.SOUTH) ? 1.0f : ((fl == EnumFacing.NORTH) ? 0.25f : ((fw == EnumFacing.SOUTH) ? 0.5f : 0.75f));
            list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.375, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            if (this.field_174879_c == 4) {
                minX = ((fl == EnumFacing.WEST) ? 0.625f : ((fl == EnumFacing.EAST) ? 0.125f : 0.125f));
                maxX = ((fl == EnumFacing.EAST) ? 0.375f : ((fl == EnumFacing.WEST) ? 0.875f : 0.25f));
                minZ = ((fl == EnumFacing.NORTH) ? 0.625f : ((fl == EnumFacing.SOUTH) ? 0.125f : 0.125f));
                maxZ = ((fl == EnumFacing.SOUTH) ? 0.375f : ((fl == EnumFacing.NORTH) ? 0.875f : 0.25f));
                list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
                minX = ((fl == EnumFacing.WEST) ? 0.625f : ((fl == EnumFacing.EAST) ? 0.125f : 0.75f));
                maxX = ((fl == EnumFacing.EAST) ? 0.375f : ((fl == EnumFacing.WEST) ? 0.875f : 0.875f));
                minZ = ((fl == EnumFacing.NORTH) ? 0.625f : ((fl == EnumFacing.SOUTH) ? 0.125f : 0.75f));
                maxZ = ((fl == EnumFacing.SOUTH) ? 0.375f : ((fl == EnumFacing.NORTH) ? 0.875f : 0.875f));
                list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            return list;
        }
        if (this.field_174879_c == 1 || this.field_174879_c == 3 || this.field_174879_c == 11 || this.field_174879_c == 13) {
            final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.0, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            if (this.field_174879_c >= 10) {
                fl = fl.func_176734_d();
            }
            if (this.field_174879_c % 10 == 1) {
                fw = fw.func_176734_d();
            }
            final float minX = (fl == EnumFacing.WEST) ? 0.0f : ((fl == EnumFacing.EAST) ? 0.75f : ((fw == EnumFacing.WEST) ? 0.75f : 0.0f));
            final float maxX = (fl == EnumFacing.EAST) ? 1.0f : ((fl == EnumFacing.WEST) ? 0.25f : ((fw == EnumFacing.EAST) ? 0.25f : 1.0f));
            final float minZ = (fl == EnumFacing.NORTH) ? 0.0f : ((fl == EnumFacing.SOUTH) ? 0.75f : ((fw == EnumFacing.NORTH) ? 0.75f : 0.0f));
            final float maxZ = (fl == EnumFacing.SOUTH) ? 1.0f : ((fl == EnumFacing.NORTH) ? 0.25f : ((fw == EnumFacing.SOUTH) ? 0.25f : 1.0f));
            list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.375, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        if (this.field_174879_c == 20 || this.field_174879_c == 24 || this.field_174879_c == 25 || this.field_174879_c == 29 || this.field_174879_c == 35 || this.field_174879_c == 39 || this.field_174879_c == 40 || this.field_174879_c == 44) {
            final List<AxisAlignedBB> list = Lists.newArrayList();
            if (this.field_174879_c % 5 == 4) {
                fw = fw.func_176734_d();
            }
            float minX = (fl == EnumFacing.WEST) ? -0.25f : ((fl == EnumFacing.EAST) ? -0.25f : ((fw == EnumFacing.WEST) ? -1.0f : 0.5f));
            float maxX = (fl == EnumFacing.EAST) ? 1.25f : ((fl == EnumFacing.WEST) ? 1.25f : ((fw == EnumFacing.EAST) ? 2.0f : 0.5f));
            float minZ = (fl == EnumFacing.NORTH) ? -0.25f : ((fl == EnumFacing.SOUTH) ? -0.25f : ((fw == EnumFacing.NORTH) ? -1.0f : 0.5f));
            float maxZ = (fl == EnumFacing.SOUTH) ? 1.25f : ((fl == EnumFacing.NORTH) ? 1.25f : ((fw == EnumFacing.SOUTH) ? 2.0f : 0.5f));
            final float minY = (this.field_174879_c < 35) ? 0.5f : -0.5f;
            final float maxY = (this.field_174879_c < 35) ? 2.0f : 1.0f;
            if (this.field_174879_c % 15 >= 10) {
                minX += ((fl == EnumFacing.WEST) ? 1.0f : ((fl == EnumFacing.EAST) ? -1.0f : 0.0f));
                maxX += ((fl == EnumFacing.WEST) ? 1.0f : ((fl == EnumFacing.EAST) ? -1.0f : 0.0f));
                minZ += ((fl == EnumFacing.NORTH) ? 1.0f : ((fl == EnumFacing.SOUTH) ? -1.0f : 0.0f));
                maxZ += ((fl == EnumFacing.NORTH) ? 1.0f : ((fl == EnumFacing.SOUTH) ? -1.0f : 0.0f));
            }
            list.add(new AxisAlignedBB((double)minX, (double)minY, (double)minZ, (double)maxX, (double)maxY, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        if (this.field_174879_c == 21 || this.field_174879_c == 23 || this.field_174879_c == 26 || this.field_174879_c == 28 || this.field_174879_c == 36 || this.field_174879_c == 38 || this.field_174879_c == 41 || this.field_174879_c == 43) {
            final List<AxisAlignedBB> list = Lists.newArrayList();
            if (this.field_174879_c % 5 == 3) {
                fw = fw.func_176734_d();
            }
            float minX = (fl == EnumFacing.WEST) ? -0.25f : ((fl == EnumFacing.EAST) ? -0.25f : ((fw == EnumFacing.WEST) ? 0.0f : -0.5f));
            float maxX = (fl == EnumFacing.EAST) ? 1.25f : ((fl == EnumFacing.WEST) ? 1.25f : ((fw == EnumFacing.EAST) ? 1.0f : 1.5f));
            float minZ = (fl == EnumFacing.NORTH) ? -0.25f : ((fl == EnumFacing.SOUTH) ? -0.25f : ((fw == EnumFacing.NORTH) ? 0.0f : -0.5f));
            float maxZ = (fl == EnumFacing.SOUTH) ? 1.25f : ((fl == EnumFacing.NORTH) ? 1.25f : ((fw == EnumFacing.SOUTH) ? 1.0f : 1.5f));
            final float minY = (this.field_174879_c < 35) ? 0.5f : -0.5f;
            final float maxY = (this.field_174879_c < 35) ? 2.0f : 1.0f;
            if (this.field_174879_c % 15 >= 10) {
                minX += ((fl == EnumFacing.WEST) ? 1.0f : ((fl == EnumFacing.EAST) ? -1.0f : 0.0f));
                maxX += ((fl == EnumFacing.WEST) ? 1.0f : ((fl == EnumFacing.EAST) ? -1.0f : 0.0f));
                minZ += ((fl == EnumFacing.NORTH) ? 1.0f : ((fl == EnumFacing.SOUTH) ? -1.0f : 0.0f));
                maxZ += ((fl == EnumFacing.NORTH) ? 1.0f : ((fl == EnumFacing.SOUTH) ? -1.0f : 0.0f));
            }
            list.add(new AxisAlignedBB((double)minX, (double)minY, (double)minZ, (double)maxX, (double)maxY, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        return null;
    }
    
    @Override
    public boolean isOverrideBox(final AxisAlignedBB box, final EntityPlayer player, final RayTraceResult mop, final ArrayList<AxisAlignedBB> list) {
        return false;
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedColisionBounds() {
        return this.getAdvancedSelectionBounds();
    }
    
    @Override
    public int[] getEnergyPos() {
        return new int[] { 27 };
    }
    
    @Override
    public int[] getRedstonePos() {
        return new int[] { 19 };
    }
    
    @Override
    public boolean isInWorldProcessingMachine() {
        return false;
    }
    
    @Override
    public boolean additionalCanProcessCheck(final MultiblockProcess<RefineryRecipe> process) {
        return true;
    }
    
    @Override
    public void doProcessOutput(ItemStack output) {
        final BlockPos pos = this.func_174877_v().func_177967_a(this.facing, 2);
        final TileEntity inventoryTile = this.field_145850_b.func_175625_s(pos);
        if (inventoryTile != null) {
            output = Utils.insertStackIntoInventory(inventoryTile, output, this.facing.func_176734_d());
        }
        if (!output.func_190926_b()) {
            Utils.dropStackAtPos(this.field_145850_b, pos, output, this.facing);
        }
    }
    
    @Override
    public void doProcessFluidOutput(final FluidStack output) {
    }
    
    @Override
    public void onProcessFinish(final MultiblockProcess<RefineryRecipe> process) {
    }
    
    @Override
    public int getMaxProcessPerTick() {
        return 1;
    }
    
    @Override
    public int getProcessQueueMaxLength() {
        return 1;
    }
    
    @Override
    public float getMinProcessDistance(final MultiblockProcess<RefineryRecipe> process) {
        return 0.0f;
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        return this.inventory;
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
        return new int[0];
    }
    
    @Override
    public int[] getOutputTanks() {
        return new int[] { 2 };
    }
    
    @Override
    public IFluidTank[] getInternalTanks() {
        return (IFluidTank[])this.tanks;
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        final TileEntityRefinery master = ((TileEntityMultiblockPart<TileEntityRefinery>)this).master();
        if (master != null) {
            if (this.field_174879_c == 2 && (side == null || side == this.facing.func_176734_d())) {
                return (IFluidTank[])new FluidTank[] { master.tanks[2] };
            }
            if ((this.field_174879_c == 5 || this.field_174879_c == 9) && (side == null || side.func_176740_k() == this.facing.func_176735_f().func_176740_k())) {
                return (IFluidTank[])new FluidTank[] { master.tanks[0], master.tanks[1] };
            }
        }
        return (IFluidTank[])this.tanks;
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resource) {
        if ((this.field_174879_c != 5 && this.field_174879_c != 9) || (side != null && side.func_176740_k() != this.facing.func_176735_f().func_176740_k())) {
            return false;
        }
        final TileEntityRefinery master = ((TileEntityMultiblockPart<TileEntityRefinery>)this).master();
        if (master == null || master.tanks[iTank].getFluidAmount() >= master.tanks[iTank].getCapacity()) {
            return false;
        }
        if (master.tanks[0].getFluid() == null && master.tanks[1].getFluid() == null) {
            final List<RefineryRecipe> incompleteRecipes = RefineryRecipe.findIncompleteRefineryRecipe(resource, null);
            return incompleteRecipes != null && !incompleteRecipes.isEmpty();
        }
        final List<RefineryRecipe> incompleteRecipes = RefineryRecipe.findIncompleteRefineryRecipe(resource, master.tanks[iTank == 0].getFluid());
        return incompleteRecipes != null && !incompleteRecipes.isEmpty();
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return this.field_174879_c == 2 && (side == null || side == this.facing.func_176734_d());
    }
    
    @Override
    public void doGraphicalUpdates(final int slot) {
        this.func_70296_d();
        this.markContainingBlockForUpdate(null);
    }
    
    @Override
    public RefineryRecipe findRecipeForInsertion(final ItemStack inserting) {
        return null;
    }
    
    @Override
    protected RefineryRecipe readRecipeFromNBT(final NBTTagCompound tag) {
        return RefineryRecipe.loadFromNBT(tag);
    }
    
    @Override
    public boolean canOpenGui() {
        return this.formed;
    }
    
    @Override
    public int getGuiID() {
        return 9;
    }
    
    @Override
    public TileEntity getGuiMaster() {
        return ((TileEntityMultiblockPart<TileEntity>)this).master();
    }
}
