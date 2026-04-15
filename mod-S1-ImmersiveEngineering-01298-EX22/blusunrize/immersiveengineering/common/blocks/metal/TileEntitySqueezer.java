// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.util.math.RayTraceResult;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Collection;
import net.minecraft.nbt.NBTBase;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.util.inventory.IEInventoryHandler;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockSqueezer;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidTank;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.crafting.SqueezerRecipe;

public class TileEntitySqueezer extends TileEntityMultiblockMetal<TileEntitySqueezer, SqueezerRecipe> implements IEBlockInterfaces.IAdvancedSelectionBounds, IEBlockInterfaces.IAdvancedCollisionBounds, IEBlockInterfaces.IGuiTile
{
    public FluidTank[] tanks;
    public NonNullList<ItemStack> inventory;
    public float animation_piston;
    public boolean animation_down;
    IItemHandler insertionHandler;
    IItemHandler extractionHandler;
    
    public TileEntitySqueezer() {
        super(MultiblockSqueezer.instance, new int[] { 3, 3, 3 }, 16000, true);
        this.tanks = new FluidTank[] { new FluidTank(24000) };
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(11, (Object)ItemStack.field_190927_a);
        this.animation_piston = 0.0f;
        this.animation_down = true;
        this.insertionHandler = (IItemHandler)new IEInventoryHandler(8, this, 0, new boolean[] { true, true, true, true, true, true, true, true }, new boolean[8]);
        this.extractionHandler = (IItemHandler)new IEInventoryHandler(1, this, 8, new boolean[1], new boolean[] { true });
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.tanks[0].readFromNBT(nbt.func_74775_l("tank"));
        if (!descPacket) {
            this.inventory = Utils.readInventory(nbt.func_150295_c("inventory", 10), 11);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        final NBTTagCompound tankTag = this.tanks[0].writeToNBT(new NBTTagCompound());
        nbt.func_74782_a("tank", (NBTBase)tankTag);
        if (!descPacket) {
            nbt.func_74782_a("inventory", (NBTBase)Utils.writeInventory((Collection<ItemStack>)this.inventory));
        }
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.isDummy() || this.isRSDisabled()) {
            return;
        }
        if (this.field_145850_b.field_72995_K) {
            if (this.processQueue.isEmpty() && this.animation_piston < 0.6875) {
                this.animation_piston = Math.min(0.6875f, this.animation_piston + 0.03125f);
            }
            else if (this.shouldRenderAsActive()) {
                if (this.animation_down) {
                    this.animation_piston = Math.max(0.0f, this.animation_piston - 0.03125f);
                }
                else {
                    this.animation_piston = Math.min(0.6875f, this.animation_piston + 0.03125f);
                }
                if (this.animation_piston <= 0.0f && this.animation_down) {
                    this.animation_down = false;
                }
                else if (this.animation_piston >= 0.6875 && !this.animation_down) {
                    this.animation_down = true;
                }
            }
        }
        else {
            boolean update = false;
            if (this.energyStorage.getEnergyStored() > 0 && this.processQueue.size() < this.getProcessQueueMaxLength()) {
                final int[] usedInvSlots = new int[8];
                for (final MultiblockProcess process : this.processQueue) {
                    if (process instanceof MultiblockProcessInMachine) {
                        for (final int i : ((MultiblockProcessInMachine)process).inputSlots) {
                            final int[] array = usedInvSlots;
                            final int n = i;
                            ++array[n];
                        }
                    }
                }
                final Integer[] preferredSlots = { 0, 1, 2, 3, 4, 5, 6, 7 };
                Arrays.sort(preferredSlots, 0, 8, new Comparator<Integer>() {
                    @Override
                    public int compare(final Integer arg0, final Integer arg1) {
                        return Integer.compare(usedInvSlots[arg0], usedInvSlots[arg1]);
                    }
                });
                for (final int slot : preferredSlots) {
                    ItemStack stack = (ItemStack)this.getInventory().get(slot);
                    if (!stack.func_190926_b()) {
                        stack = stack.func_77946_l();
                        stack.func_190918_g(usedInvSlots[slot]);
                    }
                    if (!stack.func_190926_b() && stack.func_190916_E() > 0) {
                        final SqueezerRecipe recipe = this.findRecipeForInsertion(stack);
                        if (recipe != null) {
                            final MultiblockProcessInMachine<SqueezerRecipe> process2 = new MultiblockProcessInMachine<SqueezerRecipe>(recipe, new int[] { slot });
                            if (((TileEntityMultiblockMetal<T, SqueezerRecipe>)this).addProcessToQueue(process2, true)) {
                                ((TileEntityMultiblockMetal<T, SqueezerRecipe>)this).addProcessToQueue(process2, false);
                                update = true;
                            }
                        }
                    }
                }
            }
            final EnumFacing fw = this.mirrored ? this.facing.func_176735_f() : this.facing.func_176746_e();
            if (this.tanks[0].getFluidAmount() > 0) {
                final FluidStack out = Utils.copyFluidStackWithAmount(this.tanks[0].getFluid(), Math.min(this.tanks[0].getFluidAmount(), 80), false);
                final BlockPos outputPos = this.func_174877_v().func_177982_a(0, -1, 0).func_177967_a(fw, 2);
                final IFluidHandler output = FluidUtil.getFluidHandler(this.field_145850_b, outputPos, fw.func_176734_d());
                if (output != null) {
                    final int accepted = output.fill(out, false);
                    if (accepted > 0) {
                        final int drained = output.fill(Utils.copyFluidStackWithAmount(out, Math.min(out.amount, accepted), false), true);
                        this.tanks[0].drain(drained, true);
                        update = true;
                    }
                }
                final ItemStack empty = (ItemStack)this.getInventory().get(9);
                if (!empty.func_190926_b() && this.tanks[0].getFluidAmount() > 0) {
                    final ItemStack full = Utils.fillFluidContainer((IFluidHandler)this.tanks[0], empty, (ItemStack)this.getInventory().get(10), null);
                    if (!full.func_190926_b()) {
                        if (((ItemStack)this.getInventory().get(9)).func_190916_E() == 1 && !Utils.isFluidContainerFull(full)) {
                            this.getInventory().set(9, (Object)full.func_77946_l());
                        }
                        else {
                            if (!((ItemStack)this.getInventory().get(10)).func_190926_b() && OreDictionary.itemMatches(full, (ItemStack)this.getInventory().get(10), true)) {
                                ((ItemStack)this.getInventory().get(10)).func_190917_f(full.func_190916_E());
                            }
                            else {
                                this.getInventory().set(10, (Object)full);
                            }
                            ((ItemStack)this.inventory.get(9)).func_190918_g(1);
                            if (((ItemStack)this.inventory.get(9)).func_190916_E() <= 0) {
                                this.inventory.set(9, (Object)ItemStack.field_190927_a);
                            }
                        }
                        update = true;
                    }
                }
            }
            if (!((ItemStack)this.inventory.get(8)).func_190926_b() && this.field_145850_b.func_82737_E() % 8L == 0L) {
                final BlockPos outputPos2 = this.func_174877_v().func_177972_a(fw);
                final TileEntity outputTile = Utils.getExistingTileEntity(this.field_145850_b, outputPos2);
                if (outputTile != null) {
                    ItemStack stack2 = Utils.copyStackWithAmount((ItemStack)this.inventory.get(8), 1);
                    stack2 = Utils.insertStackIntoInventory(outputTile, stack2, fw.func_176734_d());
                    if (stack2.func_190926_b()) {
                        ((ItemStack)this.inventory.get(8)).func_190918_g(1);
                        if (((ItemStack)this.inventory.get(8)).func_190916_E() <= 0) {
                            this.inventory.set(8, (Object)ItemStack.field_190927_a);
                        }
                    }
                }
            }
            if (update) {
                this.func_70296_d();
                this.markContainingBlockForUpdate(null);
            }
        }
    }
    
    @Override
    public float[] getBlockBounds() {
        if (this.field_174879_c > 0 && this.field_174879_c < 9 && this.field_174879_c != 5) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f };
        }
        if (this.field_174879_c == 11) {
            return new float[] { (this.facing == EnumFacing.WEST) ? 0.5f : 0.0f, 0.0f, (this.facing == EnumFacing.NORTH) ? 0.5f : 0.0f, (this.facing == EnumFacing.EAST) ? 0.5f : 1.0f, 1.0f, (this.facing == EnumFacing.SOUTH) ? 0.5f : 1.0f };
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
        if (this.field_174879_c == 2) {
            final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            float minX = (fl == EnumFacing.WEST) ? 0.625f : ((fl == EnumFacing.EAST) ? 0.125f : 0.125f);
            float maxX = (fl == EnumFacing.EAST) ? 0.375f : ((fl == EnumFacing.WEST) ? 0.875f : 0.25f);
            float minZ = (fl == EnumFacing.NORTH) ? 0.625f : ((fl == EnumFacing.SOUTH) ? 0.125f : 0.125f);
            float maxZ = (fl == EnumFacing.SOUTH) ? 0.375f : ((fl == EnumFacing.NORTH) ? 0.875f : 0.25f);
            list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            minX = ((fl == EnumFacing.WEST) ? 0.625f : ((fl == EnumFacing.EAST) ? 0.125f : 0.75f));
            maxX = ((fl == EnumFacing.EAST) ? 0.375f : ((fl == EnumFacing.WEST) ? 0.875f : 0.875f));
            minZ = ((fl == EnumFacing.NORTH) ? 0.625f : ((fl == EnumFacing.SOUTH) ? 0.125f : 0.75f));
            maxZ = ((fl == EnumFacing.SOUTH) ? 0.375f : ((fl == EnumFacing.NORTH) ? 0.875f : 0.875f));
            list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        if (this.field_174879_c == 3 || this.field_174879_c == 4 || this.field_174879_c == 6 || this.field_174879_c == 7) {
            final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            if (this.field_174879_c > 5) {
                fl = fl.func_176734_d();
            }
            if (this.field_174879_c % 3 == 1) {
                fw = fw.func_176734_d();
            }
            float minX = (fl == EnumFacing.WEST) ? 0.6875f : ((fl == EnumFacing.EAST) ? 0.0625f : ((fw == EnumFacing.EAST) ? 0.0625f : 0.6875f));
            float maxX = (fl == EnumFacing.EAST) ? 0.3125f : ((fl == EnumFacing.WEST) ? 0.9375f : ((fw == EnumFacing.EAST) ? 0.3125f : 0.9375f));
            float minZ = (fl == EnumFacing.NORTH) ? 0.6875f : ((fl == EnumFacing.SOUTH) ? 0.0625f : ((fw == EnumFacing.SOUTH) ? 0.0625f : 0.6875f));
            float maxZ = (fl == EnumFacing.SOUTH) ? 0.3125f : ((fl == EnumFacing.NORTH) ? 0.9375f : ((fw == EnumFacing.SOUTH) ? 0.3125f : 0.9375f));
            list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            if (this.field_174879_c == 4) {
                minX = ((fl == EnumFacing.WEST) ? 0.375f : ((fl == EnumFacing.EAST) ? 0.625f : ((fw == EnumFacing.WEST) ? -0.125f : 0.0f)));
                maxX = ((fl == EnumFacing.EAST) ? 0.375f : ((fl == EnumFacing.WEST) ? 0.625f : ((fw == EnumFacing.EAST) ? 1.125f : 1.0f)));
                minZ = ((fl == EnumFacing.NORTH) ? 0.375f : ((fl == EnumFacing.SOUTH) ? 0.625f : ((fw == EnumFacing.NORTH) ? -0.125f : 0.0f)));
                maxZ = ((fl == EnumFacing.SOUTH) ? 0.375f : ((fl == EnumFacing.NORTH) ? 0.625f : ((fw == EnumFacing.SOUTH) ? 1.125f : 1.0f)));
                list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 0.75, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
                minX = ((fl == EnumFacing.WEST) ? -0.125f : ((fl == EnumFacing.EAST) ? 0.625f : ((fw == EnumFacing.WEST) ? -0.125f : 0.875f)));
                maxX = ((fl == EnumFacing.EAST) ? 1.125f : ((fl == EnumFacing.WEST) ? 0.375f : ((fw == EnumFacing.EAST) ? 1.125f : 0.125f)));
                minZ = ((fl == EnumFacing.NORTH) ? -0.125f : ((fl == EnumFacing.SOUTH) ? 0.625f : ((fw == EnumFacing.NORTH) ? -0.125f : 0.875f)));
                maxZ = ((fl == EnumFacing.SOUTH) ? 1.25f : ((fl == EnumFacing.NORTH) ? 0.375f : ((fw == EnumFacing.SOUTH) ? 1.125f : 0.125f)));
                list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 0.75, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
                minX = ((fl == EnumFacing.WEST) ? -0.125f : ((fl == EnumFacing.EAST) ? 0.875f : ((fw == EnumFacing.WEST) ? -0.125f : 0.875f)));
                maxX = ((fl == EnumFacing.EAST) ? 1.125f : ((fl == EnumFacing.WEST) ? 0.125f : ((fw == EnumFacing.EAST) ? 1.125f : 0.125f)));
                minZ = ((fl == EnumFacing.NORTH) ? -0.125f : ((fl == EnumFacing.SOUTH) ? 0.875f : ((fw == EnumFacing.NORTH) ? -0.125f : 0.875f)));
                maxZ = ((fl == EnumFacing.SOUTH) ? 1.25f : ((fl == EnumFacing.NORTH) ? 0.125f : ((fw == EnumFacing.SOUTH) ? 1.125f : 0.125f)));
                list.add(new AxisAlignedBB((double)minX, 0.75, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            return list;
        }
        if (this.field_174879_c == 12 || this.field_174879_c == 13 || this.field_174879_c == 15 || this.field_174879_c == 16 || this.field_174879_c == 21 || this.field_174879_c == 22 || this.field_174879_c == 24 || this.field_174879_c == 25) {
            final List<AxisAlignedBB> list = new ArrayList<AxisAlignedBB>(2);
            if (this.field_174879_c < 18) {
                list.add(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.125, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            if (this.field_174879_c % 9 > 5) {
                fl = fl.func_176734_d();
            }
            if (this.field_174879_c % 3 == 1) {
                fw = fw.func_176734_d();
            }
            final float minY = (this.field_174879_c < 18) ? 0.125f : -0.875f;
            final float maxY = (this.field_174879_c < 18) ? 1.125f : 0.125f;
            float minX2 = (fl == EnumFacing.WEST) ? 0.84375f : ((fl == EnumFacing.EAST) ? 0.0f : ((fw == EnumFacing.EAST) ? 0.0f : 0.84375f));
            float maxX2 = (fl == EnumFacing.EAST) ? 0.15625f : ((fl == EnumFacing.WEST) ? 1.0f : ((fw == EnumFacing.EAST) ? 0.15625f : 1.0f));
            float minZ2 = (fl == EnumFacing.NORTH) ? 0.84375f : ((fl == EnumFacing.SOUTH) ? 0.0f : ((fw == EnumFacing.SOUTH) ? 0.0f : 0.84375f));
            float maxZ2 = (fl == EnumFacing.SOUTH) ? 0.15625f : ((fl == EnumFacing.NORTH) ? 1.0f : ((fw == EnumFacing.SOUTH) ? 0.15625f : 1.0f));
            list.add(new AxisAlignedBB((double)minX2, (double)minY, (double)minZ2, (double)maxX2, (double)maxY, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            minX2 = ((fl == EnumFacing.WEST) ? 0.0f : ((fl == EnumFacing.EAST) ? 0.15625f : ((fw == EnumFacing.EAST) ? 0.0625f : 0.8125f)));
            maxX2 = ((fl == EnumFacing.EAST) ? 1.0f : ((fl == EnumFacing.WEST) ? 0.84375f : ((fw == EnumFacing.EAST) ? 0.1875f : 0.9375f)));
            minZ2 = ((fl == EnumFacing.NORTH) ? 0.0f : ((fl == EnumFacing.SOUTH) ? 0.15625f : ((fw == EnumFacing.SOUTH) ? 0.0625f : 0.8125f)));
            maxZ2 = ((fl == EnumFacing.SOUTH) ? 1.0f : ((fl == EnumFacing.NORTH) ? 0.84375f : ((fw == EnumFacing.SOUTH) ? 0.1875f : 0.9375f)));
            list.add(new AxisAlignedBB((double)minX2, (double)minY, (double)minZ2, (double)maxX2, (double)maxY, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            minX2 = ((fl == EnumFacing.WEST) ? 0.8125f : ((fl == EnumFacing.EAST) ? 0.0625f : ((fw == EnumFacing.EAST) ? 0.15625f : 0.0f)));
            maxX2 = ((fl == EnumFacing.EAST) ? 0.1875f : ((fl == EnumFacing.WEST) ? 0.9375f : ((fw == EnumFacing.EAST) ? 1.0f : 0.84375f)));
            minZ2 = ((fl == EnumFacing.NORTH) ? 0.8125f : ((fl == EnumFacing.SOUTH) ? 0.0625f : ((fw == EnumFacing.SOUTH) ? 0.15625f : 0.0f)));
            maxZ2 = ((fl == EnumFacing.SOUTH) ? 0.1875f : ((fl == EnumFacing.NORTH) ? 0.9375f : ((fw == EnumFacing.SOUTH) ? 1.0f : 0.84375f)));
            list.add(new AxisAlignedBB((double)minX2, (double)minY, (double)minZ2, (double)maxX2, (double)maxY, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            if (this.field_174879_c > 18) {
                minX2 = ((fl == EnumFacing.WEST) ? -0.25f : ((fl == EnumFacing.EAST) ? 1.25f : ((fw == EnumFacing.EAST) ? 0.75f : -0.25f)));
                maxX2 = ((fl == EnumFacing.EAST) ? 0.75f : ((fl == EnumFacing.WEST) ? 0.25f : ((fw == EnumFacing.EAST) ? 1.25f : 0.25f)));
                minZ2 = ((fl == EnumFacing.NORTH) ? -0.25f : ((fl == EnumFacing.SOUTH) ? 1.25f : ((fw == EnumFacing.SOUTH) ? 0.75f : -0.25f)));
                maxZ2 = ((fl == EnumFacing.SOUTH) ? 0.75f : ((fl == EnumFacing.NORTH) ? 0.25f : ((fw == EnumFacing.SOUTH) ? 1.25f : 0.25f)));
                list.add(new AxisAlignedBB((double)minX2, 0.375, (double)minZ2, (double)maxX2, 0.9375, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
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
        return new int[] { 9 };
    }
    
    @Override
    public int[] getRedstonePos() {
        return new int[] { 11 };
    }
    
    @Override
    public boolean isInWorldProcessingMachine() {
        return false;
    }
    
    @Override
    public boolean additionalCanProcessCheck(final MultiblockProcess<SqueezerRecipe> process) {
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
    public void onProcessFinish(final MultiblockProcess<SqueezerRecipe> process) {
    }
    
    @Override
    public int getMaxProcessPerTick() {
        return 8;
    }
    
    @Override
    public int getProcessQueueMaxLength() {
        return 8;
    }
    
    @Override
    public float getMinProcessDistance(final MultiblockProcess<SqueezerRecipe> process) {
        return 0.0f;
    }
    
    @Override
    public int getComparatedSize() {
        return 8;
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
        return new int[] { 8 };
    }
    
    @Override
    public int[] getOutputTanks() {
        return new int[] { 0 };
    }
    
    @Override
    public IFluidTank[] getInternalTanks() {
        return (IFluidTank[])this.tanks;
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        final TileEntitySqueezer master = ((TileEntityMultiblockPart<TileEntitySqueezer>)this).master();
        if (master != null && this.field_174879_c == 5 && (side == null || side == (this.mirrored ? this.facing.func_176735_f() : this.facing.func_176746_e()))) {
            return (IFluidTank[])master.tanks;
        }
        return (IFluidTank[])new FluidTank[0];
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resources) {
        return false;
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return true;
    }
    
    @Override
    public void doGraphicalUpdates(final int slot) {
        this.func_70296_d();
        this.markContainingBlockForUpdate(null);
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if ((this.field_174879_c == 15 || this.field_174879_c == 13) && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return this.master() != null;
        }
        return super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if ((this.field_174879_c != 15 && this.field_174879_c != 13) || capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return super.getCapability(capability, facing);
        }
        final TileEntitySqueezer master = ((TileEntityMultiblockPart<TileEntitySqueezer>)this).master();
        if (master == null) {
            return null;
        }
        if (this.field_174879_c == 15) {
            return (T)master.insertionHandler;
        }
        if (this.field_174879_c == 13) {
            return (T)master.extractionHandler;
        }
        return null;
    }
    
    @Override
    public SqueezerRecipe findRecipeForInsertion(final ItemStack inserting) {
        return SqueezerRecipe.findRecipe(inserting);
    }
    
    @Override
    protected SqueezerRecipe readRecipeFromNBT(final NBTTagCompound tag) {
        return SqueezerRecipe.loadFromNBT(tag);
    }
    
    @Override
    public boolean canOpenGui() {
        return this.formed;
    }
    
    @Override
    public int getGuiID() {
        return 7;
    }
    
    @Override
    public TileEntity getGuiMaster() {
        return ((TileEntityMultiblockPart<TileEntity>)this).master();
    }
}
