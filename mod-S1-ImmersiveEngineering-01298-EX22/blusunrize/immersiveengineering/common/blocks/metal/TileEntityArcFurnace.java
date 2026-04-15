// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.collect.Lists;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import java.util.HashMap;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.nbt.NBTBase;
import java.util.Collection;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.ArrayList;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.util.inventory.IEInventoryHandler;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockArcFurnace;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;

public class TileEntityArcFurnace extends TileEntityMultiblockMetal<TileEntityArcFurnace, ArcFurnaceRecipe> implements IEBlockInterfaces.ISoundTile, IEBlockInterfaces.IGuiTile, IEBlockInterfaces.IAdvancedSelectionBounds, IEBlockInterfaces.IAdvancedCollisionBounds
{
    public NonNullList<ItemStack> inventory;
    public int pouringMetal;
    @SideOnly(Side.CLIENT)
    private AxisAlignedBB renderAABB;
    static int[] outputSlots;
    IItemHandler inputHandler;
    IItemHandler additiveHandler;
    IItemHandler outputHandler;
    IItemHandler slagHandler;
    
    public TileEntityArcFurnace() {
        super(MultiblockArcFurnace.instance, new int[] { 5, 5, 5 }, 64000, true);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(26, (Object)ItemStack.field_190927_a);
        this.pouringMetal = 0;
        this.inputHandler = (IItemHandler)new IEInventoryHandler(12, (IIEInventory)this, 0, true, false) {
            @Override
            public ItemStack insertItem(final int slot, ItemStack stack, final boolean simulate) {
                if (stack.func_190926_b()) {
                    return stack;
                }
                stack = stack.func_77946_l();
                final List<Integer> possibleSlots = new ArrayList<Integer>(12);
                for (int i = 0; i < 12; ++i) {
                    final ItemStack here = (ItemStack)TileEntityArcFurnace.this.inventory.get(i);
                    if (here.func_190926_b()) {
                        if (!simulate) {
                            TileEntityArcFurnace.this.inventory.set(i, (Object)stack);
                        }
                        return ItemStack.field_190927_a;
                    }
                    if (ItemHandlerHelper.canItemStacksStack(stack, here) && here.func_190916_E() < here.func_77976_d()) {
                        possibleSlots.add(i);
                    }
                }
                Collections.sort(possibleSlots, (a, b) -> Integer.compare(((ItemStack)TileEntityArcFurnace.this.inventory.get((int)a)).func_190916_E(), ((ItemStack)TileEntityArcFurnace.this.inventory.get((int)b)).func_190916_E()));
                for (final int j : possibleSlots) {
                    final ItemStack here2 = (ItemStack)TileEntityArcFurnace.this.inventory.get(j);
                    final int fillCount = Math.min(here2.func_77976_d() - here2.func_190916_E(), stack.func_190916_E());
                    if (!simulate) {
                        here2.func_190917_f(fillCount);
                    }
                    stack.func_190918_g(fillCount);
                    if (stack.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                }
                return stack;
            }
        };
        this.additiveHandler = (IItemHandler)new IEInventoryHandler(4, this, 12, true, false);
        this.outputHandler = (IItemHandler)new IEInventoryHandler(6, this, 16, false, true);
        this.slagHandler = (IItemHandler)new IEInventoryHandler(1, this, 22, false, true);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        if (!descPacket) {
            this.inventory = Utils.readInventory(nbt.func_150295_c("inventory", 10), 26);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        if (!descPacket) {
            nbt.func_74782_a("inventory", (NBTBase)Utils.writeInventory((Collection<ItemStack>)this.inventory));
        }
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.isDummy()) {
            return;
        }
        if (this.field_145850_b.field_72995_K) {
            if (this.pouringMetal > 0) {
                --this.pouringMetal;
            }
            if (this.shouldRenderAsActive()) {
                for (int i = 0; i < 4; ++i) {
                    if (Utils.RAND.nextInt(6) == 0) {
                        ImmersiveEngineering.proxy.spawnSparkFX(this.field_145850_b, this.func_174877_v().func_177958_n() + 0.5 - 0.25 * this.facing.func_82601_c(), this.func_174877_v().func_177956_o() + 2.9, this.func_174877_v().func_177952_p() + 0.5 - 0.25 * this.facing.func_82599_e(), Utils.RAND.nextDouble() * 0.05 - 0.025, 0.025, Utils.RAND.nextDouble() * 0.05 - 0.025);
                    }
                    if (Utils.RAND.nextInt(6) == 0) {
                        ImmersiveEngineering.proxy.spawnSparkFX(this.field_145850_b, this.func_174877_v().func_177958_n() + 0.5 + ((this.facing == EnumFacing.EAST) ? -0.25 : 0.25), this.func_174877_v().func_177956_o() + 2.9, this.func_174877_v().func_177952_p() + 0.5 + ((this.facing == EnumFacing.SOUTH) ? 0.25 : -0.25), Utils.RAND.nextDouble() * 0.05 - 0.025, 0.025, Utils.RAND.nextDouble() * 0.05 - 0.025);
                    }
                    if (Utils.RAND.nextInt(6) == 0) {
                        ImmersiveEngineering.proxy.spawnSparkFX(this.field_145850_b, this.func_174877_v().func_177958_n() + 0.5 + ((this.facing == EnumFacing.WEST) ? 0.25 : -0.25), this.func_174877_v().func_177956_o() + 2.9, this.func_174877_v().func_177952_p() + 0.5 + ((this.facing == EnumFacing.NORTH) ? -0.25 : 0.25), Utils.RAND.nextDouble() * 0.05 - 0.025, 0.025, Utils.RAND.nextDouble() * 0.05 - 0.025);
                    }
                }
            }
        }
        else if (!this.isRSDisabled() && this.energyStorage.getEnergyStored() > 0) {
            if (this.tickedProcesses > 0) {
                for (int i = 23; i < 26; ++i) {
                    if (((ItemStack)this.inventory.get(i)).func_96631_a(1, Utils.RAND, (EntityPlayerMP)null)) {
                        this.inventory.set(i, (Object)ItemStack.field_190927_a);
                    }
                }
            }
            if (this.processQueue.size() < this.getProcessQueueMaxLength()) {
                final Map<Integer, Integer> usedInvSlots = new HashMap<Integer, Integer>();
                for (final MultiblockProcess<ArcFurnaceRecipe> process : this.processQueue) {
                    if (process instanceof MultiblockProcessInMachine) {
                        final int[] inputSlots = ((MultiblockProcessInMachine)process).getInputSlots();
                        final int[] inputAmounts = ((MultiblockProcessInMachine)process).getInputAmounts();
                        if (inputAmounts == null) {
                            continue;
                        }
                        for (int j = 0; j < inputSlots.length; ++j) {
                            if (usedInvSlots.containsKey(inputSlots[j])) {
                                usedInvSlots.put(inputSlots[j], usedInvSlots.get(inputSlots[j]) + inputAmounts[j]);
                            }
                            else {
                                usedInvSlots.put(inputSlots[j], inputAmounts[j]);
                            }
                        }
                    }
                }
                final NonNullList<ItemStack> additives = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
                for (int k = 0; k < 4; ++k) {
                    if (!((ItemStack)this.inventory.get(12 + k)).func_190926_b()) {
                        additives.set(k, (Object)((ItemStack)this.inventory.get(12 + k)).func_77946_l());
                        if (usedInvSlots.containsKey(12 + k)) {
                            ((ItemStack)additives.get(k)).func_190918_g((int)usedInvSlots.get(12 + k));
                        }
                    }
                }
                for (int slot = 0; slot < 12; ++slot) {
                    if (!usedInvSlots.containsKey(slot)) {
                        final ItemStack stack = (ItemStack)this.getInventory().get(slot);
                        if (!stack.func_190926_b() && stack.func_190916_E() > 0) {
                            final ArcFurnaceRecipe recipe = ArcFurnaceRecipe.findRecipe(stack, additives);
                            if (recipe != null) {
                                final MultiblockProcessArcFurnace process2 = new MultiblockProcessArcFurnace(recipe, new int[] { slot, 12, 13, 14, 15 });
                                if (((TileEntityMultiblockMetal<T, ArcFurnaceRecipe>)this).addProcessToQueue(process2, true)) {
                                    ((TileEntityMultiblockMetal<T, ArcFurnaceRecipe>)this).addProcessToQueue(process2, false);
                                    final int[] consumedAdditives = recipe.getConsumedAdditives(additives, true);
                                    if (consumedAdditives != null) {
                                        process2.setInputAmounts(recipe.input.inputSize, consumedAdditives[0], consumedAdditives[1], consumedAdditives[2], consumedAdditives[3]);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (this.field_145850_b.func_82737_E() % 8L == 0L) {
                BlockPos outputPos = this.getBlockPosForPos(2).func_177967_a(this.facing, -1);
                TileEntity outputTile = Utils.getExistingTileEntity(this.field_145850_b, outputPos);
                if (outputTile != null) {
                    for (int l = 16; l < 22; ++l) {
                        if (!((ItemStack)this.inventory.get(l)).func_190926_b()) {
                            ItemStack stack = Utils.copyStackWithAmount((ItemStack)this.inventory.get(l), 1);
                            stack = Utils.insertStackIntoInventory(outputTile, stack, this.facing.func_176734_d());
                            if (stack.func_190926_b()) {
                                ((ItemStack)this.inventory.get(l)).func_190918_g(1);
                                if (((ItemStack)this.inventory.get(l)).func_190916_E() <= 0) {
                                    this.inventory.set(l, (Object)ItemStack.field_190927_a);
                                }
                            }
                        }
                    }
                }
                outputPos = this.getBlockPosForPos(22).func_177972_a(this.facing);
                outputTile = Utils.getExistingTileEntity(this.field_145850_b, outputPos);
                if (outputTile != null && !((ItemStack)this.inventory.get(22)).func_190926_b()) {
                    int out = Math.min(((ItemStack)this.inventory.get(22)).func_190916_E(), 16);
                    ItemStack stack = Utils.copyStackWithAmount((ItemStack)this.inventory.get(22), out);
                    stack = Utils.insertStackIntoInventory(outputTile, stack, this.facing);
                    if (!stack.func_190926_b()) {
                        out -= stack.func_190916_E();
                    }
                    ((ItemStack)this.inventory.get(22)).func_190918_g(out);
                    if (((ItemStack)this.inventory.get(22)).func_190916_E() <= 0) {
                        this.inventory.set(22, (Object)ItemStack.field_190927_a);
                    }
                }
            }
        }
    }
    
    @Override
    public boolean func_145842_c(final int id, final int type) {
        if (id == 0) {
            this.pouringMetal = type;
        }
        return super.func_145842_c(id, type);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB((double)(this.func_174877_v().func_177958_n() - ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 2 : 1)), (double)this.func_174877_v().func_177956_o(), (double)(this.func_174877_v().func_177952_p() - ((this.facing.func_176740_k() == EnumFacing.Axis.X) ? 2 : 1)), (double)(this.func_174877_v().func_177958_n() + ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 3 : 2)), (double)(this.func_174877_v().func_177956_o() + 3), (double)(this.func_174877_v().func_177952_p() + ((this.facing.func_176740_k() == EnumFacing.Axis.X) ? 3 : 2)));
    }
    
    @Override
    public float[] getBlockBounds() {
        if (this.field_174879_c == 1 || this.field_174879_c == 3) {
            return new float[] { (this.facing == EnumFacing.EAST) ? 0.4375f : 0.0f, 0.0f, (this.facing == EnumFacing.SOUTH) ? 0.4375f : 0.0f, (this.facing == EnumFacing.WEST) ? 0.5625f : 1.0f, 0.5f, (this.facing == EnumFacing.NORTH) ? 0.5625f : 1.0f };
        }
        if (this.field_174879_c < 20 && this.field_174879_c != 2) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f };
        }
        if (this.field_174879_c == 25) {
            return new float[] { (this.facing == EnumFacing.WEST) ? 0.5f : 0.0f, 0.0f, (this.facing == EnumFacing.NORTH) ? 0.5f : 0.0f, (this.facing == EnumFacing.EAST) ? 0.5f : 1.0f, 1.0f, (this.facing == EnumFacing.SOUTH) ? 0.5f : 1.0f };
        }
        if ((this.field_174879_c >= 36 && this.field_174879_c <= 38) || (this.field_174879_c >= 41 && this.field_174879_c <= 43)) {
            EnumFacing fw = this.facing.func_176746_e();
            if (this.mirrored | this.field_174879_c % 5 == 3) {
                fw = fw.func_176734_d();
            }
            if (this.field_174879_c % 5 == 2) {
                fw = null;
            }
            float minX = (fw == EnumFacing.EAST) ? 0.125f : 0.0f;
            float maxX = (fw == EnumFacing.WEST) ? 0.875f : 1.0f;
            float minZ = (fw == EnumFacing.SOUTH) ? 0.125f : 0.0f;
            float maxZ = (fw == EnumFacing.NORTH) ? 0.875f : 1.0f;
            if (this.field_174879_c <= 38) {
                minX -= ((this.facing == EnumFacing.EAST) ? 0.875f : 0.0f);
                maxX += ((this.facing == EnumFacing.WEST) ? 0.875f : 0.0f);
                minZ -= ((this.facing == EnumFacing.SOUTH) ? 0.875f : 0.0f);
                maxZ += ((this.facing == EnumFacing.NORTH) ? 0.875f : 0.0f);
            }
            return new float[] { minX, 0.5f, minZ, maxX, 1.0f, maxZ };
        }
        if (this.field_174879_c == 40 || this.field_174879_c == 44) {
            final EnumFacing fl = (this.field_174879_c == 44) ? this.facing.func_176734_d() : this.facing;
            return new float[] { (fl == EnumFacing.NORTH) ? 0.125f : ((fl == EnumFacing.SOUTH) ? 0.625f : 0.0f), 0.125f, (fl == EnumFacing.EAST) ? 0.125f : ((fl == EnumFacing.WEST) ? 0.625f : 0.0f), (fl == EnumFacing.SOUTH) ? 0.875f : ((fl == EnumFacing.NORTH) ? 0.375f : 1.0f), 0.375f, (fl == EnumFacing.WEST) ? 0.875f : ((fl == EnumFacing.EAST) ? 0.375f : 1.0f) };
        }
        if (this.field_174879_c >= 46 && this.field_174879_c <= 48) {
            return new float[] { (this.facing == EnumFacing.WEST) ? 0.25f : 0.0f, 0.0f, (this.facing == EnumFacing.NORTH) ? 0.25f : 0.0f, (this.facing == EnumFacing.EAST) ? 0.75f : 1.0f, 1.0f, (this.facing == EnumFacing.SOUTH) ? 0.75f : 1.0f };
        }
        if (this.field_174879_c == 97) {
            return new float[] { (this.facing.func_176740_k() == EnumFacing.Axis.X) ? 0.375f : 0.0f, 0.0f, (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0.375f : 0.0f, (this.facing.func_176740_k() == EnumFacing.Axis.X) ? 0.625f : 1.0f, 1.0f, (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0.625f : 1.0f };
        }
        if (this.field_174879_c == 122) {
            return new float[] { (this.facing == EnumFacing.WEST) ? 0.3125f : 0.0f, 0.0f, (this.facing == EnumFacing.NORTH) ? 0.3125f : 0.0f, (this.facing == EnumFacing.EAST) ? 0.6875f : 1.0f, 0.9375f, (this.facing == EnumFacing.SOUTH) ? 0.6875f : 1.0f };
        }
        if (this.field_174879_c == 117) {
            return new float[] { 0.0f, 0.625f, 0.0f, 1.0f, 0.9375f, 1.0f };
        }
        if (this.field_174879_c == 112) {
            return new float[] { (this.facing == EnumFacing.EAST) ? 0.125f : 0.0f, 0.0f, (this.facing == EnumFacing.SOUTH) ? 0.125f : 0.0f, (this.facing == EnumFacing.WEST) ? 0.875f : 1.0f, 0.9375f, (this.facing == EnumFacing.NORTH) ? 0.875f : 1.0f };
        }
        if (this.field_174879_c == 51 || this.field_174879_c == 53 || this.field_174879_c == 96 || this.field_174879_c == 98 || this.field_174879_c == 121 || this.field_174879_c == 123) {
            EnumFacing fw = this.facing.func_176746_e();
            if (this.mirrored ^ this.field_174879_c % 5 == 3) {
                fw = fw.func_176734_d();
            }
            return new float[] { (fw == EnumFacing.EAST) ? 0.5f : 0.0f, 0.0f, (fw == EnumFacing.SOUTH) ? 0.5f : 0.0f, (fw == EnumFacing.WEST) ? 0.5f : 1.0f, 1.0f, (fw == EnumFacing.NORTH) ? 0.5f : 1.0f };
        }
        return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedSelectionBounds() {
        if (this.field_174879_c % 15 == 7) {
            return null;
        }
        final EnumFacing fl = this.facing;
        EnumFacing fw = this.facing.func_176746_e();
        if (this.mirrored) {
            fw = fw.func_176734_d();
        }
        if (this.field_174879_c == 0) {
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
        if (this.field_174879_c >= 46 && this.field_174879_c <= 48) {
            float minX2 = (fl == EnumFacing.WEST) ? 0.25f : 0.0f;
            float maxX2 = (fl == EnumFacing.EAST) ? 0.75f : 1.0f;
            float minZ2 = (fl == EnumFacing.NORTH) ? 0.25f : 0.0f;
            float maxZ2 = (fl == EnumFacing.SOUTH) ? 0.75f : 1.0f;
            final List<AxisAlignedBB> list2 = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, 0.0, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            minX2 = ((fl == EnumFacing.WEST) ? 0.0f : ((fl == EnumFacing.EAST) ? 0.75f : 0.25f));
            maxX2 = ((fl == EnumFacing.EAST) ? 1.0f : ((fl == EnumFacing.WEST) ? 0.25f : 0.75f));
            minZ2 = ((fl == EnumFacing.NORTH) ? 0.0f : ((fl == EnumFacing.SOUTH) ? 0.75f : 0.25f));
            maxZ2 = ((fl == EnumFacing.SOUTH) ? 1.0f : ((fl == EnumFacing.NORTH) ? 0.25f : 0.75f));
            list2.add(new AxisAlignedBB((double)minX2, 0.25, (double)minZ2, (double)maxX2, 0.75, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list2;
        }
        if (this.field_174879_c % 25 >= 10 && (this.field_174879_c % 5 == 0 || this.field_174879_c % 5 == 4)) {
            final List<AxisAlignedBB> list = (this.field_174879_c < 25) ? Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) }) : new ArrayList<AxisAlignedBB>(2);
            if (this.field_174879_c % 5 == 4) {
                fw = fw.func_176734_d();
            }
            float minX = (fw == EnumFacing.EAST) ? 0.5f : 0.0f;
            float maxX = (fw == EnumFacing.WEST) ? 0.5f : 1.0f;
            float minZ = (fw == EnumFacing.SOUTH) ? 0.5f : 0.0f;
            float maxZ = (fw == EnumFacing.NORTH) ? 0.5f : 1.0f;
            if (this.field_174879_c % 25 / 5 != 3) {
                list.add(new AxisAlignedBB((double)minX, (this.field_174879_c < 25) ? 0.5 : 0.0, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            if (this.field_174879_c < 25) {
                minX = ((fw == EnumFacing.EAST) ? 0.125f : ((fw == EnumFacing.WEST) ? 0.625f : ((fl == EnumFacing.EAST) ? 0.375f : -1.625f)));
                maxX = ((fw == EnumFacing.EAST) ? 0.375f : ((fw == EnumFacing.WEST) ? 0.875f : ((fl == EnumFacing.WEST) ? 0.625f : 2.625f)));
                minZ = ((fw == EnumFacing.SOUTH) ? 0.125f : ((fw == EnumFacing.NORTH) ? 0.625f : ((fl == EnumFacing.SOUTH) ? 0.375f : -1.625f)));
                maxZ = ((fw == EnumFacing.SOUTH) ? 0.375f : ((fw == EnumFacing.NORTH) ? 0.875f : ((fl == EnumFacing.NORTH) ? 0.625f : 2.625f)));
                AxisAlignedBB aabb = new AxisAlignedBB((double)minX, 0.6875, (double)minZ, (double)maxX, 0.9375, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p());
                aabb = aabb.func_72317_d((double)(-fl.func_82601_c() * (this.field_174879_c % 25 - 10) / 5), 0.0, (double)(-fl.func_82599_e() * (this.field_174879_c % 25 - 10) / 5));
                list.add(aabb);
                minX = ((fw == EnumFacing.EAST) ? 0.375f : ((fw == EnumFacing.WEST) ? 0.5f : ((fl == EnumFacing.EAST) ? 0.375f : 0.375f)));
                maxX = ((fw == EnumFacing.EAST) ? 0.5f : ((fw == EnumFacing.WEST) ? 0.625f : ((fl == EnumFacing.WEST) ? 0.625f : 0.625f)));
                minZ = ((fw == EnumFacing.SOUTH) ? 0.375f : ((fw == EnumFacing.NORTH) ? 0.5f : ((fl == EnumFacing.SOUTH) ? 0.375f : 0.375f)));
                maxZ = ((fw == EnumFacing.SOUTH) ? 0.5f : ((fw == EnumFacing.NORTH) ? 0.625f : ((fl == EnumFacing.NORTH) ? 0.625f : 0.625f)));
                aabb = new AxisAlignedBB((double)minX, 0.6875, (double)minZ, (double)maxX, 0.9375, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p());
                aabb = aabb.func_72317_d((double)(-fl.func_82601_c() * (this.field_174879_c % 25 - 10) / 5), 0.0, (double)(-fl.func_82599_e() * (this.field_174879_c % 25 - 10) / 5));
                list.add(aabb);
                minX = ((fw == EnumFacing.EAST) ? 0.375f : ((fw == EnumFacing.WEST) ? 0.5f : ((fl == EnumFacing.EAST) ? 2.375f : -1.625f)));
                maxX = ((fw == EnumFacing.EAST) ? 0.5f : ((fw == EnumFacing.WEST) ? 0.625f : ((fl == EnumFacing.WEST) ? -1.375f : 2.625f)));
                minZ = ((fw == EnumFacing.SOUTH) ? 0.375f : ((fw == EnumFacing.NORTH) ? 0.5f : ((fl == EnumFacing.SOUTH) ? 2.375f : -1.625f)));
                maxZ = ((fw == EnumFacing.SOUTH) ? 0.5f : ((fw == EnumFacing.NORTH) ? 0.625f : ((fl == EnumFacing.NORTH) ? -1.375f : 2.625f)));
                aabb = new AxisAlignedBB((double)minX, 0.6875, (double)minZ, (double)maxX, 0.9375, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p());
                aabb = aabb.func_72317_d((double)(-fl.func_82601_c() * (this.field_174879_c % 25 - 10) / 5), 0.0, (double)(-fl.func_82599_e() * (this.field_174879_c % 25 - 10) / 5));
                list.add(aabb);
            }
            else if (this.field_174879_c < 50) {
                minX = ((fw == EnumFacing.EAST) ? 0.125f : ((fw == EnumFacing.WEST) ? 0.625f : ((fl == EnumFacing.EAST) ? 0.375f : -1.625f)));
                maxX = ((fw == EnumFacing.EAST) ? 0.375f : ((fw == EnumFacing.WEST) ? 0.875f : ((fl == EnumFacing.WEST) ? 0.625f : 2.625f)));
                minZ = ((fw == EnumFacing.SOUTH) ? 0.125f : ((fw == EnumFacing.NORTH) ? 0.625f : ((fl == EnumFacing.SOUTH) ? 0.375f : -1.625f)));
                maxZ = ((fw == EnumFacing.SOUTH) ? 0.375f : ((fw == EnumFacing.NORTH) ? 0.875f : ((fl == EnumFacing.NORTH) ? 0.625f : 2.625f)));
                AxisAlignedBB aabb = new AxisAlignedBB((double)minX, 0.125, (double)minZ, (double)maxX, 0.375, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p());
                aabb = aabb.func_72317_d((double)(-fl.func_82601_c() * (this.field_174879_c % 25 - 10) / 5), 0.0, (double)(-fl.func_82599_e() * (this.field_174879_c % 25 - 10) / 5));
                list.add(aabb);
                minX = ((fw == EnumFacing.EAST) ? 0.375f : ((fw == EnumFacing.WEST) ? 0.5f : ((fl == EnumFacing.EAST) ? 0.375f : 0.375f)));
                maxX = ((fw == EnumFacing.EAST) ? 0.5f : ((fw == EnumFacing.WEST) ? 0.625f : ((fl == EnumFacing.WEST) ? 0.625f : 0.625f)));
                minZ = ((fw == EnumFacing.SOUTH) ? 0.375f : ((fw == EnumFacing.NORTH) ? 0.5f : ((fl == EnumFacing.SOUTH) ? 0.375f : 0.375f)));
                maxZ = ((fw == EnumFacing.SOUTH) ? 0.5f : ((fw == EnumFacing.NORTH) ? 0.625f : ((fl == EnumFacing.NORTH) ? 0.625f : 0.625f)));
                aabb = new AxisAlignedBB((double)minX, 0.125, (double)minZ, (double)maxX, 0.375, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p());
                aabb = aabb.func_72317_d((double)(-fl.func_82601_c() * (this.field_174879_c % 25 - 10) / 5), 0.0, (double)(-fl.func_82599_e() * (this.field_174879_c % 25 - 10) / 5));
                if (this.field_174879_c % 5 == 0) {
                    aabb = aabb.func_72317_d(0.0, 0.6875, 0.0);
                }
                list.add(aabb);
                if (this.field_174879_c % 5 == 0) {
                    minX = ((fw == EnumFacing.EAST) ? 0.125f : ((fw == EnumFacing.WEST) ? 0.625f : ((fl == EnumFacing.EAST) ? 0.375f : 0.375f)));
                    maxX = ((fw == EnumFacing.EAST) ? 0.375f : ((fw == EnumFacing.WEST) ? 0.875f : ((fl == EnumFacing.WEST) ? 0.625f : 0.625f)));
                    minZ = ((fw == EnumFacing.SOUTH) ? 0.125f : ((fw == EnumFacing.NORTH) ? 0.625f : ((fl == EnumFacing.SOUTH) ? 0.375f : 0.375f)));
                    maxZ = ((fw == EnumFacing.SOUTH) ? 0.375f : ((fw == EnumFacing.NORTH) ? 0.875f : ((fl == EnumFacing.NORTH) ? 0.625f : 0.625f)));
                    aabb = new AxisAlignedBB((double)minX, 0.375, (double)minZ, (double)maxX, 1.0625, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p());
                    aabb = aabb.func_72317_d((double)(-fl.func_82601_c() * (this.field_174879_c % 25 - 10) / 5), 0.0, (double)(-fl.func_82599_e() * (this.field_174879_c % 25 - 10) / 5));
                    list.add(aabb);
                }
                minX = ((fw == EnumFacing.EAST) ? 0.375f : ((fw == EnumFacing.WEST) ? 0.5f : ((fl == EnumFacing.EAST) ? 2.375f : -1.625f)));
                maxX = ((fw == EnumFacing.EAST) ? 0.5f : ((fw == EnumFacing.WEST) ? 0.625f : ((fl == EnumFacing.WEST) ? -1.375f : 2.625f)));
                minZ = ((fw == EnumFacing.SOUTH) ? 0.375f : ((fw == EnumFacing.NORTH) ? 0.5f : ((fl == EnumFacing.SOUTH) ? 2.375f : -1.625f)));
                maxZ = ((fw == EnumFacing.SOUTH) ? 0.5f : ((fw == EnumFacing.NORTH) ? 0.625f : ((fl == EnumFacing.NORTH) ? -1.375f : 2.625f)));
                aabb = new AxisAlignedBB((double)minX, 0.125, (double)minZ, (double)maxX, 0.375, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p());
                aabb = aabb.func_72317_d((double)(-fl.func_82601_c() * (this.field_174879_c % 25 - 10) / 5), 0.0, (double)(-fl.func_82599_e() * (this.field_174879_c % 25 - 10) / 5));
                list.add(aabb);
            }
            else if (this.field_174879_c == 60 || this.field_174879_c == 64) {
                minX = ((fw == EnumFacing.EAST) ? 0.375f : ((fw == EnumFacing.WEST) ? 0.5f : 0.25f));
                maxX = ((fw == EnumFacing.EAST) ? 0.5f : ((fw == EnumFacing.WEST) ? 0.625f : 0.75f));
                minZ = ((fw == EnumFacing.SOUTH) ? 0.375f : ((fw == EnumFacing.NORTH) ? 0.5f : 0.25f));
                maxZ = ((fw == EnumFacing.SOUTH) ? 0.5f : ((fw == EnumFacing.NORTH) ? 0.625f : 0.75f));
                list.add(new AxisAlignedBB((double)minX, 0.25, (double)minZ, (double)maxX, 0.75, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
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
        return new int[] { 46, 47, 48 };
    }
    
    @Override
    public int[] getRedstonePos() {
        return new int[] { 25 };
    }
    
    @Override
    public int getComparatorInputOverride() {
        if (this.field_174879_c == 112) {
            final TileEntityArcFurnace master = ((TileEntityMultiblockPart<TileEntityArcFurnace>)this).master();
            if (master != null) {
                float f = 0.0f;
                for (int i = 23; i < 26; ++i) {
                    if (!((ItemStack)master.inventory.get(i)).func_190926_b()) {
                        f += 1.0f - ((ItemStack)master.inventory.get(i)).func_77952_i() / (float)((ItemStack)master.inventory.get(i)).func_77958_k();
                    }
                }
                return MathHelper.func_76141_d(Math.max(f / 3.0f, 0.0f) * 15.0f);
            }
        }
        return super.getComparatorInputOverride();
    }
    
    @Override
    public boolean isInWorldProcessingMachine() {
        return false;
    }
    
    @Override
    public boolean shouldRenderAsActive() {
        return this.hasElectrodes() && super.shouldRenderAsActive();
    }
    
    @Override
    public boolean additionalCanProcessCheck(final MultiblockProcess<ArcFurnaceRecipe> process) {
        return this.hasElectrodes() && (process.recipe == null || process.recipe.slag.func_190926_b() || ((ItemStack)this.inventory.get(22)).func_190926_b() || (ItemHandlerHelper.canItemStacksStack((ItemStack)this.inventory.get(22), process.recipe.slag) && ((ItemStack)this.inventory.get(22)).func_190916_E() + process.recipe.slag.func_190916_E() <= this.getSlotLimit(22)));
    }
    
    @Override
    public void doProcessOutput(ItemStack output) {
        final BlockPos pos = this.func_174877_v().func_177982_a(0, -1, 0).func_177967_a(this.facing, -2);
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
    public void onProcessFinish(final MultiblockProcess<ArcFurnaceRecipe> process) {
        if (!process.recipe.slag.func_190926_b()) {
            if (((ItemStack)this.inventory.get(22)).func_190926_b()) {
                this.inventory.set(22, (Object)process.recipe.slag.func_77946_l());
            }
            else if (ItemHandlerHelper.canItemStacksStack((ItemStack)this.inventory.get(22), process.recipe.slag) || ((ItemStack)this.inventory.get(22)).func_190916_E() + process.recipe.slag.func_190916_E() > this.getSlotLimit(22)) {
                ((ItemStack)this.inventory.get(22)).func_190917_f(process.recipe.slag.func_190916_E());
            }
        }
    }
    
    @Override
    public int getMaxProcessPerTick() {
        return 12;
    }
    
    @Override
    public int getProcessQueueMaxLength() {
        return 12;
    }
    
    @Override
    public float getMinProcessDistance(final MultiblockProcess<ArcFurnaceRecipe> process) {
        return 0.0f;
    }
    
    @Override
    public int getComparatedSize() {
        return 12;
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
        return (slot > 22) ? 1 : 64;
    }
    
    @Override
    public int[] getOutputSlots() {
        return TileEntityArcFurnace.outputSlots;
    }
    
    @Override
    public int[] getOutputTanks() {
        return null;
    }
    
    @Override
    public IFluidTank[] getInternalTanks() {
        return null;
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        return new IFluidTank[0];
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resources) {
        return false;
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return false;
    }
    
    @Override
    public void doGraphicalUpdates(final int slot) {
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if ((this.field_174879_c == 2 || this.field_174879_c == 22 || this.field_174879_c == 86 || this.field_174879_c == 88) && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return this.master() != null;
        }
        return super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            final TileEntityArcFurnace master = ((TileEntityMultiblockPart<TileEntityArcFurnace>)this).master();
            if (master == null) {
                return null;
            }
            if (this.field_174879_c == 2) {
                return (T)master.outputHandler;
            }
            if (this.field_174879_c == 22) {
                return (T)master.slagHandler;
            }
            if (this.field_174879_c == (this.mirrored ? 88 : 86)) {
                return (T)master.inputHandler;
            }
            if (this.field_174879_c == (this.mirrored ? 86 : 88)) {
                return (T)master.additiveHandler;
            }
        }
        return super.getCapability(capability, facing);
    }
    
    @Override
    public ArcFurnaceRecipe findRecipeForInsertion(final ItemStack inserting) {
        return null;
    }
    
    @Override
    protected ArcFurnaceRecipe readRecipeFromNBT(final NBTTagCompound tag) {
        return ArcFurnaceRecipe.loadFromNBT(tag);
    }
    
    @Override
    protected MultiblockProcess loadProcessFromNBT(final NBTTagCompound tag) {
        final IMultiblockRecipe recipe = this.readRecipeFromNBT(tag);
        if (recipe != null && recipe instanceof ArcFurnaceRecipe) {
            final MultiblockProcessArcFurnace process = new MultiblockProcessArcFurnace((ArcFurnaceRecipe)recipe, tag.func_74759_k("process_inputSlots"));
            if (tag.func_74764_b("process_inputAmounts")) {
                process.setInputAmounts(tag.func_74759_k("process_inputAmounts"));
            }
            return process;
        }
        return null;
    }
    
    @Override
    public boolean canOpenGui() {
        return this.formed && (this.field_174879_c == 2 || this.field_174879_c == 25 || (this.field_174879_c > 25 && this.field_174879_c % 5 > 0 && this.field_174879_c % 5 < 4 && this.field_174879_c % 25 / 5 < 4));
    }
    
    @Override
    public int getGuiID() {
        return 10;
    }
    
    @Override
    public TileEntity getGuiMaster() {
        return ((TileEntityMultiblockPart<TileEntity>)this).master();
    }
    
    @Override
    public boolean shoudlPlaySound(final String sound) {
        return false;
    }
    
    public boolean hasElectrodes() {
        for (int i = 23; i < 26; ++i) {
            if (((ItemStack)this.inventory.get(i)).func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    static {
        TileEntityArcFurnace.outputSlots = new int[] { 16, 17, 18, 19, 20, 21 };
    }
    
    public static class MultiblockProcessArcFurnace extends MultiblockProcessInMachine<ArcFurnaceRecipe>
    {
        public MultiblockProcessArcFurnace(final ArcFurnaceRecipe recipe, final int... inputSlots) {
            super(recipe, inputSlots);
        }
        
        protected NonNullList<ItemStack> getRecipeItemOutputs(final TileEntityMultiblockMetal multiblock) {
            final ItemStack input = (ItemStack)multiblock.getInventory().get(this.inputSlots[0]);
            final NonNullList<ItemStack> additives = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
            for (int i = 0; i < 4; ++i) {
                additives.set(i, (Object)(((ItemStack)multiblock.getInventory().get(12 + i)).func_190926_b() ? ItemStack.field_190927_a : ((ItemStack)multiblock.getInventory().get(12 + i)).func_77946_l()));
            }
            return ((ArcFurnaceRecipe)this.recipe).getOutputs(input, additives);
        }
        
        @Override
        protected void processFinish(final TileEntityMultiblockMetal te) {
            super.processFinish(te);
            te.func_145831_w().func_175641_c(te.func_174877_v(), te.func_145838_q(), 0, 40);
        }
    }
}
