// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import java.util.Collections;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fluids.FluidUtil;
import java.util.HashSet;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fluids.FluidStack;
import java.util.Collection;
import net.minecraft.nbt.NBTBase;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.util.inventory.IEInventoryHandler;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockMixer;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.util.inventory.MultiFluidTank;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.crafting.MixerRecipe;

public class TileEntityMixer extends TileEntityMultiblockMetal<TileEntityMixer, MixerRecipe> implements IEBlockInterfaces.IAdvancedSelectionBounds, IEBlockInterfaces.IAdvancedCollisionBounds, IEBlockInterfaces.IGuiTile
{
    public MultiFluidTank tank;
    public NonNullList<ItemStack> inventory;
    public float animation_agitator;
    public boolean outputAll;
    IItemHandler insertionHandler;
    
    public TileEntityMixer() {
        super(MultiblockMixer.instance, new int[] { 3, 3, 3 }, 16000, true);
        this.tank = new MultiFluidTank(8000);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(8, (Object)ItemStack.field_190927_a);
        this.animation_agitator = 0.0f;
        this.insertionHandler = (IItemHandler)new IEInventoryHandler(8, this, 0, new boolean[] { true, true, true, true, true, true, true, true }, new boolean[8]);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.tank.readFromNBT(nbt.func_74775_l("tank"));
        if (!descPacket) {
            this.inventory = Utils.readInventory(nbt.func_150295_c("inventory", 10), 8);
        }
        this.outputAll = nbt.func_74767_n("outputAll");
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        final NBTTagCompound tankTag = this.tank.writeToNBT(new NBTTagCompound());
        nbt.func_74782_a("tank", (NBTBase)tankTag);
        if (!descPacket) {
            nbt.func_74782_a("inventory", (NBTBase)Utils.writeInventory((Collection<ItemStack>)this.inventory));
        }
        nbt.func_74757_a("outputAll", this.outputAll);
    }
    
    @Override
    public void receiveMessageFromClient(final NBTTagCompound message) {
        super.receiveMessageFromClient(message);
        if (message.func_74764_b("outputAll")) {
            this.outputAll = message.func_74767_n("outputAll");
        }
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.isDummy() || this.isRSDisabled()) {
            return;
        }
        if (this.field_145850_b.field_72995_K) {
            if (this.shouldRenderAsActive()) {
                if (Utils.RAND.nextInt(8) == 0) {
                    final FluidStack fs = this.tank.fluids.isEmpty() ? null : this.tank.fluids.get(0);
                    if (fs != null) {
                        final float amount = this.tank.getFluidAmount() / (float)this.tank.getCapacity() * 1.125f;
                        Vec3d partPos = new Vec3d((double)(this.func_174877_v().func_177958_n() + 0.5f + this.facing.func_82601_c() * 0.5f + (this.mirrored ? this.facing.func_176735_f() : this.facing.func_176746_e()).func_82601_c() * 0.5f), (double)(this.func_174877_v().func_177956_o() - 0.0625f + amount), (double)(this.func_174877_v().func_177952_p() + 0.5f + this.facing.func_82599_e() * 0.5f + (this.mirrored ? this.facing.func_176735_f() : this.facing.func_176746_e()).func_82599_e() * 0.5f));
                        final float r = Utils.RAND.nextFloat() * 0.8125f;
                        final float angleRad = (float)Math.toRadians(this.animation_agitator);
                        partPos = partPos.func_72441_c(r * Math.cos(angleRad), 0.0, r * Math.sin(angleRad));
                        if (Utils.RAND.nextBoolean()) {
                            ImmersiveEngineering.proxy.spawnBubbleFX(this.field_145850_b, fs, partPos.field_72450_a, partPos.field_72448_b, partPos.field_72449_c, 0.0, 0.0, 0.0);
                        }
                        else {
                            ImmersiveEngineering.proxy.spawnFluidSplashFX(this.field_145850_b, fs, partPos.field_72450_a, partPos.field_72448_b, partPos.field_72449_c, 0.0, 0.0, 0.0);
                        }
                    }
                }
                this.animation_agitator = (this.animation_agitator + 9.0f) % 360.0f;
            }
        }
        else {
            boolean update = false;
            boolean foundRecipe = false;
            if (this.energyStorage.getEnergyStored() > 0 && this.processQueue.size() < this.getProcessQueueMaxLength()) {
                final int tankAmount = this.tank.getFluidAmount();
                if (tankAmount > 0) {
                    final Set<Integer> usedInvSlots = new HashSet<Integer>();
                    for (final MultiblockProcess<MixerRecipe> process : this.processQueue) {
                        if (process instanceof MultiblockProcessInMachine) {
                            for (final int i : ((MultiblockProcessInMachine)process).inputSlots) {
                                usedInvSlots.add(i);
                            }
                        }
                    }
                    final NonNullList<ItemStack> components = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.inventory.size(), (Object)ItemStack.field_190927_a);
                    for (int j = 0; j < components.size(); ++j) {
                        if (!usedInvSlots.contains(j)) {
                            components.set(j, this.inventory.get(j));
                        }
                    }
                    for (final FluidStack fs2 : this.tank.fluids) {
                        final MixerRecipe recipe = MixerRecipe.findRecipe(fs2, components);
                        if (recipe != null) {
                            foundRecipe = true;
                            final MultiblockProcessInMachine process2 = new MultiblockProcessMixer(recipe, recipe.getUsedSlots(fs2, components)).setInputTanks(0);
                            if (!((TileEntityMultiblockMetal<T, MixerRecipe>)this).addProcessToQueue(process2, true)) {
                                continue;
                            }
                            ((TileEntityMultiblockMetal<T, MixerRecipe>)this).addProcessToQueue(process2, false);
                            update = true;
                        }
                    }
                }
            }
            if (this.tank.getFluidTypes() > 1 || !foundRecipe || this.outputAll) {
                final BlockPos outputPos = this.func_174877_v().func_177977_b().func_177967_a(this.facing.func_176734_d(), 2);
                final IFluidHandler output = FluidUtil.getFluidHandler(this.field_145850_b, outputPos, this.facing);
                if (output != null) {
                    if (!this.outputAll) {
                        final FluidStack inTank = this.tank.getFluid();
                        if (inTank != null) {
                            final FluidStack out = Utils.copyFluidStackWithAmount(inTank, Math.min(inTank.amount, 80), false);
                            final int accepted = output.fill(out, false);
                            if (accepted > 0) {
                                final int drained = output.fill(Utils.copyFluidStackWithAmount(out, Math.min(out.amount, accepted), false), true);
                                this.tank.drain(drained, true);
                                update = true;
                            }
                        }
                    }
                    else {
                        int totalOut = 0;
                        final Iterator<FluidStack> it = this.tank.fluids.iterator();
                        while (it.hasNext()) {
                            final FluidStack fs2 = it.next();
                            if (fs2 != null) {
                                final FluidStack out2 = Utils.copyFluidStackWithAmount(fs2, Math.min(fs2.amount, 80 - totalOut), false);
                                final int accepted2 = output.fill(out2, false);
                                if (accepted2 > 0) {
                                    final int drained2 = output.fill(Utils.copyFluidStackWithAmount(out2, Math.min(out2.amount, accepted2), false), true);
                                    MultiFluidTank.drain(drained2, fs2, it, true);
                                    totalOut += drained2;
                                    update = true;
                                }
                                if (totalOut >= 80) {
                                    break;
                                }
                                continue;
                            }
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
        if (this.field_174879_c > 1 && this.field_174879_c < 9 && this.field_174879_c != 3) {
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
        if (this.field_174879_c == 4 || this.field_174879_c == 5 || this.field_174879_c == 7 || this.field_174879_c == 8) {
            final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            if (this.field_174879_c > 5) {
                fl = fl.func_176734_d();
            }
            if (this.field_174879_c % 3 == 2) {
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
        if (this.field_174879_c == 13 || this.field_174879_c == 14 || this.field_174879_c == 16 || this.field_174879_c == 17) {
            final List<AxisAlignedBB> list = new ArrayList<AxisAlignedBB>(3);
            if (this.field_174879_c % 9 > 5) {
                fl = fl.func_176734_d();
            }
            if (this.field_174879_c % 3 == 2) {
                fw = fw.func_176734_d();
            }
            float minX = (fl == EnumFacing.WEST) ? 0.0f : ((fl == EnumFacing.EAST) ? 0.1875f : ((fw == EnumFacing.EAST) ? 0.1875f : 0.0f));
            float maxX = (fl == EnumFacing.EAST) ? 1.0f : ((fl == EnumFacing.WEST) ? 0.8125f : ((fw == EnumFacing.EAST) ? 1.0f : 0.8125f));
            float minZ = (fl == EnumFacing.NORTH) ? 0.0f : ((fl == EnumFacing.SOUTH) ? 0.1875f : ((fw == EnumFacing.SOUTH) ? 0.1875f : 0.0f));
            float maxZ = (fl == EnumFacing.SOUTH) ? 1.0f : ((fl == EnumFacing.NORTH) ? 0.8125f : ((fw == EnumFacing.SOUTH) ? 1.0f : 0.8125f));
            list.add(new AxisAlignedBB((double)minX, -0.25, (double)minZ, (double)maxX, 0.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            minX = ((fl == EnumFacing.WEST) ? 0.0f : ((fl == EnumFacing.EAST) ? 0.0625f : ((fw == EnumFacing.EAST) ? 0.0625f : 0.8125f)));
            maxX = ((fl == EnumFacing.EAST) ? 1.0f : ((fl == EnumFacing.WEST) ? 0.9375f : ((fw == EnumFacing.EAST) ? 0.1875f : 0.9375f)));
            minZ = ((fl == EnumFacing.NORTH) ? 0.0f : ((fl == EnumFacing.SOUTH) ? 0.0625f : ((fw == EnumFacing.SOUTH) ? 0.0625f : 0.8125f)));
            maxZ = ((fl == EnumFacing.SOUTH) ? 1.0f : ((fl == EnumFacing.NORTH) ? 0.9375f : ((fw == EnumFacing.SOUTH) ? 0.1875f : 0.9375f)));
            list.add(new AxisAlignedBB((double)minX, 0.0, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            minX = ((fl == EnumFacing.WEST) ? 0.8125f : ((fl == EnumFacing.EAST) ? 0.0625f : ((fw == EnumFacing.EAST) ? 0.1875f : 0.0f)));
            maxX = ((fl == EnumFacing.EAST) ? 0.1875f : ((fl == EnumFacing.WEST) ? 0.9375f : ((fw == EnumFacing.EAST) ? 1.0f : 0.8125f)));
            minZ = ((fl == EnumFacing.NORTH) ? 0.8125f : ((fl == EnumFacing.SOUTH) ? 0.0625f : ((fw == EnumFacing.SOUTH) ? 0.1875f : 0.0f)));
            maxZ = ((fl == EnumFacing.SOUTH) ? 0.1875f : ((fl == EnumFacing.NORTH) ? 0.9375f : ((fw == EnumFacing.SOUTH) ? 1.0f : 0.8125f)));
            list.add(new AxisAlignedBB((double)minX, 0.0, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        if (this.field_174879_c == 21) {
            final List<AxisAlignedBB> list = new ArrayList<AxisAlignedBB>(1);
            final float minX = (fl == EnumFacing.WEST) ? 0.1875f : ((fl == EnumFacing.EAST) ? 0.3125f : ((fw == EnumFacing.EAST) ? 0.1875f : 0.0f));
            final float maxX = (fl == EnumFacing.EAST) ? 0.8125f : ((fl == EnumFacing.WEST) ? 0.6875f : ((fw == EnumFacing.EAST) ? 1.0f : 0.8125f));
            final float minZ = (fl == EnumFacing.NORTH) ? 0.1875f : ((fl == EnumFacing.SOUTH) ? 0.3125f : ((fw == EnumFacing.SOUTH) ? 0.1875f : 0.0f));
            final float maxZ = (fl == EnumFacing.SOUTH) ? 0.8125f : ((fl == EnumFacing.NORTH) ? 0.6875f : ((fw == EnumFacing.SOUTH) ? 1.0f : 0.8125f));
            list.add(new AxisAlignedBB((double)minX, 0.0, (double)minZ, (double)maxX, 0.625, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        if (this.field_174879_c == 22) {
            final List<AxisAlignedBB> list = new ArrayList<AxisAlignedBB>(2);
            float minX = (fl == EnumFacing.WEST) ? -0.4375f : ((fl == EnumFacing.EAST) ? 0.5625f : ((fw == EnumFacing.EAST) ? 0.5625f : -0.4375f));
            float maxX = (fl == EnumFacing.EAST) ? 1.4375f : ((fl == EnumFacing.WEST) ? 0.4375f : ((fw == EnumFacing.EAST) ? 1.4375f : 0.4375f));
            float minZ = (fl == EnumFacing.NORTH) ? -0.4375f : ((fl == EnumFacing.SOUTH) ? 0.5625f : ((fw == EnumFacing.SOUTH) ? 0.5625f : -0.4375f));
            float maxZ = (fl == EnumFacing.SOUTH) ? 1.4375f : ((fl == EnumFacing.NORTH) ? 0.4375f : ((fw == EnumFacing.SOUTH) ? 1.4375f : 0.4375f));
            list.add(new AxisAlignedBB((double)minX, 0.1875, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            minX = ((fl == EnumFacing.WEST) ? 0.0f : ((fl == EnumFacing.EAST) ? 0.5f : ((fw == EnumFacing.EAST) ? 0.0f : 0.4375f)));
            maxX = ((fl == EnumFacing.EAST) ? 1.0f : ((fl == EnumFacing.WEST) ? 0.5f : ((fw == EnumFacing.EAST) ? 0.5625f : 1.0f)));
            minZ = ((fl == EnumFacing.NORTH) ? 0.0f : ((fl == EnumFacing.SOUTH) ? 0.5f : ((fw == EnumFacing.SOUTH) ? 0.0f : 0.4375f)));
            maxZ = ((fl == EnumFacing.SOUTH) ? 1.0f : ((fl == EnumFacing.NORTH) ? 0.5f : ((fw == EnumFacing.SOUTH) ? 0.5625f : 1.0f)));
            list.add(new AxisAlignedBB((double)minX, 0.0, (double)minZ, (double)maxX, 0.875, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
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
    public boolean additionalCanProcessCheck(final MultiblockProcess<MixerRecipe> process) {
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
    public void onProcessFinish(final MultiblockProcess<MixerRecipe> process) {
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
    public float getMinProcessDistance(final MultiblockProcess<MixerRecipe> process) {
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
        return new int[] { 0 };
    }
    
    @Override
    public IFluidTank[] getInternalTanks() {
        return new IFluidTank[] { (IFluidTank)this.tank };
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        final TileEntityMixer master = ((TileEntityMultiblockPart<TileEntityMixer>)this).master();
        if (master != null && ((this.field_174879_c == 1 && (side == null || side == this.facing.func_176734_d())) || (this.field_174879_c == 3 && (side == null || side == (this.mirrored ? this.facing.func_176746_e() : this.facing.func_176735_f()))))) {
            return master.getInternalTanks();
        }
        return (IFluidTank[])new FluidTank[0];
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resources) {
        return side == null || side == (this.mirrored ? this.facing.func_176746_e() : this.facing.func_176735_f());
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return side == null || side == this.facing.func_176734_d();
    }
    
    @Override
    public void doGraphicalUpdates(final int slot) {
        this.func_70296_d();
        this.markContainingBlockForUpdate(null);
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if ((facing == null || this.field_174879_c == 16) && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return this.master() != null;
        }
        return super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if ((facing != null && this.field_174879_c != 16) || capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return super.getCapability(capability, facing);
        }
        final TileEntityMixer master = ((TileEntityMultiblockPart<TileEntityMixer>)this).master();
        if (master != null) {
            return (T)master.insertionHandler;
        }
        return null;
    }
    
    @Override
    public MixerRecipe findRecipeForInsertion(final ItemStack inserting) {
        return null;
    }
    
    @Override
    protected MixerRecipe readRecipeFromNBT(final NBTTagCompound tag) {
        return MixerRecipe.loadFromNBT(tag);
    }
    
    @Override
    protected MultiblockProcess loadProcessFromNBT(final NBTTagCompound tag) {
        final IMultiblockRecipe recipe = this.readRecipeFromNBT(tag);
        if (recipe != null && recipe instanceof MixerRecipe) {
            return new MultiblockProcessMixer((MixerRecipe)recipe, tag.func_74759_k("process_inputSlots")).setInputTanks(tag.func_74759_k("process_inputTanks"));
        }
        return null;
    }
    
    @Override
    public boolean canOpenGui() {
        return this.formed;
    }
    
    @Override
    public int getGuiID() {
        return 12;
    }
    
    @Override
    public TileEntity getGuiMaster() {
        return ((TileEntityMultiblockPart<TileEntity>)this).master();
    }
    
    public static class MultiblockProcessMixer extends MultiblockProcessInMachine<MixerRecipe>
    {
        public MultiblockProcessMixer(final MixerRecipe recipe, final int... inputSlots) {
            super(recipe, inputSlots);
        }
        
        @Override
        protected List<FluidStack> getRecipeFluidOutputs(final TileEntityMultiblockMetal multiblock) {
            return Collections.emptyList();
        }
        
        @Override
        protected List<FluidStack> getRecipeFluidInputs(final TileEntityMultiblockMetal multiblock) {
            return Collections.emptyList();
        }
        
        @Override
        public boolean canProcess(final TileEntityMultiblockMetal multiblock) {
            if (!(multiblock instanceof TileEntityMixer)) {
                return false;
            }
            final TileEntityMixer mixer = (TileEntityMixer)multiblock;
            return mixer.energyStorage.extractEnergy(this.energyPerTick, true) == this.energyPerTick && mixer.tank.drain(Utils.copyFluidStackWithAmount(((MixerRecipe)this.recipe).fluidInput, 1, false), false) != null;
        }
        
        @Override
        public void doProcessTick(final TileEntityMultiblockMetal multiblock) {
            final int timerStep = Math.max(this.maxTicks / ((MixerRecipe)this.recipe).fluidAmount, 1);
            if (timerStep != 0 && this.processTick % timerStep == 0) {
                int amount = ((MixerRecipe)this.recipe).fluidAmount / this.maxTicks;
                final int leftover = ((MixerRecipe)this.recipe).fluidAmount % this.maxTicks;
                if (leftover > 0) {
                    final double distBetweenExtra = this.maxTicks / (double)leftover;
                    if (Math.floor(this.processTick / distBetweenExtra) != Math.floor((this.processTick - 1) / distBetweenExtra)) {
                        ++amount;
                    }
                }
                final FluidStack drained = ((TileEntityMixer)multiblock).tank.drain(Utils.copyFluidStackWithAmount(((MixerRecipe)this.recipe).fluidInput, amount, false), true);
                if (drained != null) {
                    final NonNullList<ItemStack> components = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.inputSlots.length, (Object)ItemStack.field_190927_a);
                    for (int i = 0; i < components.size(); ++i) {
                        components.set(i, multiblock.getInventory().get(this.inputSlots[i]));
                    }
                    final FluidStack output = ((MixerRecipe)this.recipe).getFluidOutput(drained, components);
                    final FluidStack fs = Utils.copyFluidStackWithAmount(output, drained.amount, false);
                    ((TileEntityMixer)multiblock).tank.fill(fs, true);
                }
            }
            super.doProcessTick(multiblock);
        }
    }
}
