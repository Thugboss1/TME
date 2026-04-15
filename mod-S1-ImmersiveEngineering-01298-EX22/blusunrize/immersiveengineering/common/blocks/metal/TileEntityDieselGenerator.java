// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.collect.Lists;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import javax.annotation.Nullable;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.Config;
import blusunrize.immersiveengineering.api.energy.DieselHandler;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.IESounds;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockDieselGenerator;
import net.minecraftforge.fluids.FluidTank;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;

public class TileEntityDieselGenerator extends TileEntityMultiblockMetal<TileEntityDieselGenerator, IMultiblockRecipe> implements IEBlockInterfaces.IAdvancedSelectionBounds, IEBlockInterfaces.IAdvancedCollisionBounds, IEBlockInterfaces.IGuiTile, IEBlockInterfaces.ISoundTile, IEBlockInterfaces.IFaceShape
{
    public FluidTank[] tanks;
    public boolean active;
    public float animation_fanRotationStep;
    public float animation_fanRotation;
    public int animation_fanFadeIn;
    public int animation_fanFadeOut;
    
    public TileEntityDieselGenerator() {
        super(MultiblockDieselGenerator.instance, new int[] { 3, 5, 3 }, 0, true);
        this.tanks = new FluidTank[] { new FluidTank(24000) };
        this.active = false;
        this.animation_fanRotationStep = 0.0f;
        this.animation_fanRotation = 0.0f;
        this.animation_fanFadeIn = 0;
        this.animation_fanFadeOut = 0;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.tanks[0].readFromNBT(nbt.func_74775_l("tank0"));
        this.active = nbt.func_74767_n("active");
        this.animation_fanRotation = nbt.func_74760_g("animation_fanRotation");
        this.animation_fanFadeIn = nbt.func_74762_e("animation_fanFadeIn");
        this.animation_fanFadeOut = nbt.func_74762_e("animation_fanFadeOut");
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74782_a("tank0", (NBTBase)this.tanks[0].writeToNBT(new NBTTagCompound()));
        nbt.func_74757_a("active", this.active);
        nbt.func_74776_a("animation_fanRotation", this.animation_fanRotation);
        nbt.func_74768_a("animation_fanFadeIn", this.animation_fanFadeIn);
        nbt.func_74768_a("animation_fanFadeOut", this.animation_fanFadeOut);
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.isDummy()) {
            return;
        }
        if (this.active || this.animation_fanFadeIn > 0 || this.animation_fanFadeOut > 0) {
            final float base = 18.0f;
            float step = this.active ? base : 0.0f;
            if (this.animation_fanFadeIn > 0) {
                step -= this.animation_fanFadeIn / 80.0f * base;
                --this.animation_fanFadeIn;
            }
            if (this.animation_fanFadeOut > 0) {
                step += this.animation_fanFadeOut / 80.0f * base;
                --this.animation_fanFadeOut;
            }
            this.animation_fanRotationStep = step;
            this.animation_fanRotation += step;
            this.animation_fanRotation %= 360.0f;
        }
        if (this.field_145850_b.field_72995_K) {
            ImmersiveEngineering.proxy.handleTileSound(IESounds.dieselGenerator, this, this.active, 0.5f, 1.0f);
            if (this.active && this.field_145850_b.func_82737_E() % 4L == 0L) {
                final BlockPos exhaust = this.getBlockPosForPos(38);
                final EnumFacing fl = this.facing;
                EnumFacing fw = this.facing.func_176746_e();
                if (this.mirrored) {
                    fw = fw.func_176734_d();
                }
                this.field_145850_b.func_175688_a(EnumParticleTypes.SMOKE_LARGE, exhaust.func_177958_n() + 0.5 + fl.func_82601_c() * 0.3125f + -fw.func_82601_c() * 0.3125f, exhaust.func_177956_o() + 1.25, exhaust.func_177952_p() + 0.5 + fl.func_82599_e() * 0.3125f + -fw.func_82599_e() * 0.3125f, 0.0, 0.0, 0.0, new int[0]);
            }
        }
        else {
            final boolean prevActive = this.active;
            if (!this.isRSDisabled() && this.tanks[0].getFluid() != null && this.tanks[0].getFluid().getFluid() != null) {
                final int burnTime = DieselHandler.getBurnTime(this.tanks[0].getFluid().getFluid());
                if (burnTime > 0) {
                    final int fluidConsumed = 1000 / burnTime;
                    final int output = Config.IEConfig.Machines.dieselGen_output;
                    int connected = 0;
                    final TileEntity[] receivers = new TileEntity[3];
                    for (int i = 0; i < 3; ++i) {
                        receivers[i] = this.getEnergyOutput((i == 1) ? -1 : ((i == 2) ? 1 : 0));
                        if (receivers[i] != null && EnergyHelper.insertFlux(receivers[i], EnumFacing.DOWN, 4096, true) > 0) {
                            ++connected;
                        }
                    }
                    if (connected > 0 && this.tanks[0].getFluidAmount() >= fluidConsumed) {
                        if (!this.active) {
                            this.active = true;
                            this.animation_fanFadeIn = 80;
                        }
                        this.tanks[0].drain(fluidConsumed, true);
                        final int splitOutput = output / connected;
                        int leftover = output % connected;
                        for (int j = 0; j < 3; ++j) {
                            if (receivers[j] != null) {
                                EnergyHelper.insertFlux(receivers[j], EnumFacing.DOWN, splitOutput + ((leftover-- > 0) ? 1 : 0), false);
                            }
                        }
                    }
                    else if (this.active) {
                        this.active = false;
                        this.animation_fanFadeOut = 80;
                    }
                }
            }
            else if (this.active) {
                this.active = false;
                this.animation_fanFadeOut = 80;
            }
            if (prevActive != this.active) {
                this.func_70296_d();
                this.markContainingBlockForUpdate(null);
            }
        }
    }
    
    @Nullable
    TileEntity getEnergyOutput(final int w) {
        final BlockPos outPos = this.getBlockPosForPos(16 + w).func_177982_a(0, 1, 0);
        final TileEntity eTile = Utils.getExistingTileEntity(this.field_145850_b, outPos);
        if (EnergyHelper.isFluxReceiver(eTile, EnumFacing.DOWN)) {
            return eTile;
        }
        return null;
    }
    
    @Override
    public float[] getBlockBounds() {
        final EnumFacing fl = this.facing;
        EnumFacing fw = this.facing.func_176746_e();
        if (this.mirrored) {
            fw = fw.func_176734_d();
        }
        if (this.field_174879_c == 1) {
            return new float[] { (fl == EnumFacing.WEST) ? -0.625f : 0.0f, 0.5f, (fl == EnumFacing.NORTH) ? -0.625f : 0.0f, (fl == EnumFacing.EAST) ? 1.375f : 1.0f, 1.5f, (fl == EnumFacing.SOUTH) ? 1.375f : 1.0f };
        }
        if (this.field_174879_c == 0 || this.field_174879_c == 29 || this.field_174879_c == 44) {
            return new float[] { (fw == EnumFacing.WEST) ? 0.5f : ((this.field_174879_c % 15 > 11 && fl == EnumFacing.EAST) ? -0.125f : 0.0f), 0.0f, (fw == EnumFacing.NORTH) ? 0.5f : ((this.field_174879_c % 15 > 11 && fl == EnumFacing.SOUTH) ? -0.125f : 0.0f), (fw == EnumFacing.EAST) ? 0.5f : ((this.field_174879_c % 15 > 11 && fl == EnumFacing.WEST) ? 1.125f : 1.0f), (this.field_174879_c > 30) ? 0.8125f : 1.0f, (fw == EnumFacing.SOUTH) ? 0.5f : ((this.field_174879_c % 15 > 11 && fl == EnumFacing.NORTH) ? 1.125f : 1.0f) };
        }
        if (this.field_174879_c == 2 || this.field_174879_c == 27 || this.field_174879_c == 42) {
            return new float[] { (fw == EnumFacing.EAST) ? 0.5f : ((this.field_174879_c % 15 > 11 && fl == EnumFacing.EAST) ? -0.125f : 0.0f), 0.0f, (fw == EnumFacing.SOUTH) ? 0.5f : ((this.field_174879_c % 15 > 11 && fl == EnumFacing.SOUTH) ? -0.125f : 0.0f), (fw == EnumFacing.WEST) ? 0.5f : ((this.field_174879_c % 15 > 11 && fl == EnumFacing.WEST) ? 1.125f : 1.0f), (this.field_174879_c > 30) ? 0.8125f : 1.0f, (fw == EnumFacing.NORTH) ? 0.5f : ((this.field_174879_c % 15 > 11 && fl == EnumFacing.NORTH) ? 1.125f : 1.0f) };
        }
        if (this.field_174879_c == 43) {
            return new float[] { (this.field_174879_c % 15 > 11 && fl == EnumFacing.EAST) ? 0.375f : 0.0f, 0.0f, (this.field_174879_c % 15 > 11 && fl == EnumFacing.SOUTH) ? 0.375f : 0.0f, (this.field_174879_c % 15 > 11 && fl == EnumFacing.WEST) ? 0.625f : 1.0f, (this.field_174879_c > 30) ? 0.8125f : 1.0f, (this.field_174879_c % 15 > 11 && fl == EnumFacing.NORTH) ? 0.625f : 1.0f };
        }
        if (this.field_174879_c >= 15 && this.field_174879_c <= 17) {
            return new float[] { 0.0f, 0.5f, 0.0f, 1.0f, 1.0f, 1.0f };
        }
        if (this.field_174879_c == 19 || this.field_174879_c == 34) {
            return new float[] { (fl == EnumFacing.EAST) ? 0.375f : ((fl.func_176740_k() == EnumFacing.Axis.Z) ? 0.0625f : 0.0f), 0.0f, (fl == EnumFacing.SOUTH) ? 0.375f : ((fl.func_176740_k() == EnumFacing.Axis.X) ? 0.0625f : 0.0f), (fl == EnumFacing.WEST) ? 0.625f : ((fl.func_176740_k() == EnumFacing.Axis.Z) ? 0.9375f : 1.0f), (this.field_174879_c > 30) ? 0.3125f : 1.0f, (fl == EnumFacing.NORTH) ? 0.625f : ((fl.func_176740_k() == EnumFacing.Axis.X) ? 0.9375f : 1.0f) };
        }
        if (this.field_174879_c == 37 || this.field_174879_c == 40) {
            return new float[] { (fl.func_176740_k() == EnumFacing.Axis.Z) ? 0.0625f : 0.0f, 0.0f, (fl.func_176740_k() == EnumFacing.Axis.X) ? 0.0625f : 0.0f, (fl.func_176740_k() == EnumFacing.Axis.Z) ? 0.9375f : 1.0f, 0.3125f, (fl.func_176740_k() == EnumFacing.Axis.X) ? 0.9375f : 1.0f };
        }
        if (this.field_174879_c < 15 && this.field_174879_c % 3 != 1) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f };
        }
        if (this.field_174879_c < 30 && this.field_174879_c % 3 == 0) {
            return new float[] { (fw == EnumFacing.EAST) ? 0.9375f : ((this.field_174879_c < 21 && fl == EnumFacing.EAST) ? 0.375f : 0.0f), -0.5f, (fw == EnumFacing.SOUTH) ? 0.9375f : ((this.field_174879_c < 21 && fl == EnumFacing.SOUTH) ? 0.375f : 0.0f), (fw == EnumFacing.WEST) ? 0.0625f : ((this.field_174879_c < 21 && fl == EnumFacing.WEST) ? 0.625f : 1.0f), 0.625f, (fw == EnumFacing.NORTH) ? 0.0625f : ((this.field_174879_c < 21 && fl == EnumFacing.NORTH) ? 0.625f : 1.0f) };
        }
        if (this.field_174879_c < 30 && this.field_174879_c % 3 == 2) {
            return new float[] { (fw == EnumFacing.WEST) ? 0.9375f : ((this.field_174879_c < 21 && fl == EnumFacing.EAST) ? 0.375f : 0.0f), -0.5f, (fw == EnumFacing.NORTH) ? 0.9375f : ((this.field_174879_c < 21 && fl == EnumFacing.SOUTH) ? 0.375f : 0.0f), (fw == EnumFacing.EAST) ? 0.0625f : ((this.field_174879_c < 21 && fl == EnumFacing.WEST) ? 0.625f : 1.0f), 0.625f, (fw == EnumFacing.SOUTH) ? 0.0625f : ((this.field_174879_c < 21 && fl == EnumFacing.NORTH) ? 0.625f : 1.0f) };
        }
        if (this.field_174879_c == 36 || this.field_174879_c == 38) {
            if (this.field_174879_c == 38) {
                fw = fw.func_176734_d();
            }
            final float minX = (fl == EnumFacing.WEST) ? -0.0625f : ((fl == EnumFacing.EAST) ? 0.5625f : ((fw == EnumFacing.WEST) ? -0.0625f : 0.5625f));
            final float maxX = (fl == EnumFacing.WEST) ? 0.4375f : ((fl == EnumFacing.EAST) ? 1.0625f : ((fw == EnumFacing.WEST) ? 0.4375f : 1.0625f));
            final float minZ = (fl == EnumFacing.NORTH) ? -0.0625f : ((fl == EnumFacing.SOUTH) ? 0.5625f : ((fw == EnumFacing.NORTH) ? -0.0625f : 0.5625f));
            final float maxZ = (fl == EnumFacing.NORTH) ? 0.4375f : ((fl == EnumFacing.SOUTH) ? 1.0625f : ((fw == EnumFacing.NORTH) ? 0.4375f : 1.0625f));
            return new float[] { minX, 0.0f, minZ, maxX, (this.field_174879_c == 38) ? 1.125f : 0.75f, maxZ };
        }
        return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedSelectionBounds() {
        final EnumFacing fl = this.facing;
        EnumFacing fw = this.facing.func_176746_e();
        if (this.mirrored) {
            fw = fw.func_176734_d();
        }
        if (this.field_174879_c == 16) {
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.5, 0.0, 1.0, 1.0, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()), new AxisAlignedBB((fl == EnumFacing.WEST) ? -0.625 : 0.0, -0.5, (fl == EnumFacing.NORTH) ? -0.625 : 0.0, (fl == EnumFacing.EAST) ? 1.375 : 1.0, 0.5, (fl == EnumFacing.SOUTH) ? 1.375 : 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        if (this.field_174879_c == 15 || this.field_174879_c == 17) {
            final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.5, 0.0, 1.0, 1.0, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            if (this.field_174879_c == 17) {
                fw = fw.func_176734_d();
            }
            list.add(new AxisAlignedBB((fw == EnumFacing.EAST) ? 0.125 : ((fw == EnumFacing.WEST) ? 0.625 : 0.125), 0.0, (fw == EnumFacing.SOUTH) ? 0.125 : ((fw == EnumFacing.NORTH) ? 0.625 : 0.125), (fw == EnumFacing.EAST) ? 0.375 : ((fw == EnumFacing.WEST) ? 0.875 : 0.375), 0.5, (fw == EnumFacing.SOUTH) ? 0.375 : ((fw == EnumFacing.NORTH) ? 0.875 : 0.375)).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            list.add(new AxisAlignedBB((fw == EnumFacing.EAST) ? 0.125 : ((fw == EnumFacing.WEST) ? 0.625 : 0.625), 0.0, (fw == EnumFacing.SOUTH) ? 0.125 : ((fw == EnumFacing.NORTH) ? 0.625 : 0.625), (fw == EnumFacing.EAST) ? 0.375 : ((fw == EnumFacing.WEST) ? 0.875 : 0.875), 0.5, (fw == EnumFacing.SOUTH) ? 0.375 : ((fw == EnumFacing.NORTH) ? 0.875 : 0.875)).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        if (this.field_174879_c == 23) {
            final float[] defaultBounds = this.getBlockBounds();
            final List<AxisAlignedBB> list2 = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)defaultBounds[0], (double)defaultBounds[1], (double)defaultBounds[2], (double)defaultBounds[3], (double)defaultBounds[4], (double)defaultBounds[5]).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            list2.add(new AxisAlignedBB((fw == EnumFacing.EAST) ? 0.5 : ((fw == EnumFacing.WEST) ? 0.0 : 0.3125), 0.25, (fw == EnumFacing.SOUTH) ? 0.5 : ((fw == EnumFacing.NORTH) ? 0.0 : 0.3125), (fw == EnumFacing.EAST) ? 1.0 : ((fw == EnumFacing.WEST) ? 0.5 : 0.6875), 0.75, (fw == EnumFacing.SOUTH) ? 1.0 : ((fw == EnumFacing.NORTH) ? 0.5 : 0.6875)).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            list2.add(new AxisAlignedBB((fw == EnumFacing.EAST) ? 0.6875 : ((fw == EnumFacing.WEST) ? 0.1875 : 0.4375), -0.5, (fw == EnumFacing.SOUTH) ? 0.6875 : ((fw == EnumFacing.NORTH) ? 0.1875 : 0.4375), (fw == EnumFacing.EAST) ? 0.8125 : ((fw == EnumFacing.WEST) ? 0.3125 : 0.5625), 0.25, (fw == EnumFacing.SOUTH) ? 0.8125 : ((fw == EnumFacing.NORTH) ? 0.3125 : 0.5625)).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list2;
        }
        if (this.field_174879_c > 2 && this.field_174879_c < 15 && this.field_174879_c % 3 != 1) {
            final float[] defaultBounds = this.getBlockBounds();
            final List<AxisAlignedBB> list2 = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)defaultBounds[0], (double)defaultBounds[1], (double)defaultBounds[2], (double)defaultBounds[3], (double)defaultBounds[4], (double)defaultBounds[5]).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            if (this.field_174879_c % 3 == 2) {
                fw = fw.func_176734_d();
            }
            if (this.field_174879_c < 6) {
                float minX = (fw == EnumFacing.WEST) ? 0.0f : ((fw == EnumFacing.EAST) ? 0.125f : ((fl == EnumFacing.WEST) ? 0.25f : 0.5f));
                float maxX = (fw == EnumFacing.WEST) ? 0.875f : ((fw == EnumFacing.EAST) ? 1.0f : ((fl == EnumFacing.EAST) ? 0.75f : 0.5f));
                float minZ = (fw == EnumFacing.NORTH) ? 0.0f : ((fw == EnumFacing.SOUTH) ? 0.125f : ((fl == EnumFacing.NORTH) ? 0.25f : 0.5f));
                float maxZ = (fw == EnumFacing.NORTH) ? 0.875f : ((fw == EnumFacing.SOUTH) ? 1.0f : ((fl == EnumFacing.SOUTH) ? 0.75f : 0.5f));
                list2.add(new AxisAlignedBB((double)minX, 0.5625, (double)minZ, (double)maxX, 0.8125, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
                minX = ((fw == EnumFacing.WEST) ? 0.625f : ((fw == EnumFacing.EAST) ? 0.125f : ((fl == EnumFacing.EAST) ? 0.0f : 0.5f)));
                maxX = ((fw == EnumFacing.WEST) ? 0.875f : ((fw == EnumFacing.EAST) ? 0.375f : ((fl == EnumFacing.WEST) ? 1.0f : 0.5f)));
                minZ = ((fw == EnumFacing.NORTH) ? 0.625f : ((fw == EnumFacing.SOUTH) ? 0.125f : ((fl == EnumFacing.SOUTH) ? 0.0f : 0.5f)));
                maxZ = ((fw == EnumFacing.NORTH) ? 0.875f : ((fw == EnumFacing.SOUTH) ? 0.375f : ((fl == EnumFacing.NORTH) ? 1.0f : 0.5f)));
                list2.add(new AxisAlignedBB((double)minX, 0.5625, (double)minZ, (double)maxX, 0.8125, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            else if (this.field_174879_c < 12) {
                final float minX = ((fw == EnumFacing.WEST) ? 0.0f : ((fw == EnumFacing.EAST) ? 0.4375f : ((fl == EnumFacing.EAST) ? 0.25f : -0.5625f))) + ((this.field_174879_c <= 8) ? 0 : ((fl == EnumFacing.WEST) ? 1 : ((fl == EnumFacing.EAST) ? -1 : 0)));
                final float maxX = ((fw == EnumFacing.WEST) ? 0.5626f : ((fw == EnumFacing.EAST) ? 1.0f : ((fl == EnumFacing.WEST) ? 0.75f : 1.4375f))) + ((this.field_174879_c <= 8) ? 0 : ((fl == EnumFacing.WEST) ? 1 : ((fl == EnumFacing.EAST) ? -1 : 0)));
                final float minZ = ((fw == EnumFacing.NORTH) ? 0.0f : ((fw == EnumFacing.SOUTH) ? 0.4375f : ((fl == EnumFacing.SOUTH) ? 0.25f : -0.5625f))) + ((this.field_174879_c <= 8) ? 0 : ((fl == EnumFacing.NORTH) ? 1 : ((fl == EnumFacing.SOUTH) ? -1 : 0)));
                final float maxZ = ((fw == EnumFacing.NORTH) ? 0.5625f : ((fw == EnumFacing.SOUTH) ? 1.0f : ((fl == EnumFacing.NORTH) ? 0.75f : 1.4375f))) + ((this.field_174879_c <= 8) ? 0 : ((fl == EnumFacing.NORTH) ? 1 : ((fl == EnumFacing.SOUTH) ? -1 : 0)));
                list2.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            if (this.field_174879_c > 8) {
                float minX = ((fw == EnumFacing.WEST) ? 0.5625f : ((fw == EnumFacing.EAST) ? 0.375f : ((fl == EnumFacing.WEST) ? 0.5625f : 0.1875f))) + ((this.field_174879_c <= 11) ? 0 : ((fl == EnumFacing.WEST) ? 1 : ((fl == EnumFacing.EAST) ? -1 : 0)));
                float maxX = ((fw == EnumFacing.WEST) ? 0.625f : ((fw == EnumFacing.EAST) ? 0.4375f : ((fl == EnumFacing.EAST) ? 0.4375f : 0.8125f))) + ((this.field_174879_c <= 11) ? 0 : ((fl == EnumFacing.WEST) ? 1 : ((fl == EnumFacing.EAST) ? -1 : 0)));
                float minZ = ((fw == EnumFacing.NORTH) ? 0.5625f : ((fw == EnumFacing.SOUTH) ? 0.375f : ((fl == EnumFacing.NORTH) ? 0.5625f : 0.1875f))) + ((this.field_174879_c <= 11) ? 0 : ((fl == EnumFacing.NORTH) ? 1 : ((fl == EnumFacing.SOUTH) ? -1 : 0)));
                float maxZ = ((fw == EnumFacing.NORTH) ? 0.625f : ((fw == EnumFacing.SOUTH) ? 0.4375f : ((fl == EnumFacing.SOUTH) ? 0.4375f : 0.8125f))) + ((this.field_174879_c <= 11) ? 0 : ((fl == EnumFacing.NORTH) ? 1 : ((fl == EnumFacing.SOUTH) ? -1 : 0)));
                list2.add(new AxisAlignedBB((double)minX, 0.5625, (double)minZ, (double)maxX, 0.8125, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
                minX = ((fw == EnumFacing.WEST) ? 0.5f : ((fw == EnumFacing.EAST) ? 0.375f : ((fl == EnumFacing.WEST) ? -0.875f : 1.625f))) + ((this.field_174879_c <= 11) ? 0 : ((fl == EnumFacing.WEST) ? 1 : ((fl == EnumFacing.EAST) ? -1 : 0)));
                maxX = ((fw == EnumFacing.WEST) ? 0.625f : ((fw == EnumFacing.EAST) ? 0.5f : ((fl == EnumFacing.EAST) ? 1.875f : -0.625f))) + ((this.field_174879_c <= 11) ? 0 : ((fl == EnumFacing.WEST) ? 1 : ((fl == EnumFacing.EAST) ? -1 : 0)));
                minZ = ((fw == EnumFacing.NORTH) ? 0.5f : ((fw == EnumFacing.SOUTH) ? 0.375f : ((fl == EnumFacing.NORTH) ? -0.875f : 1.625f))) + ((this.field_174879_c <= 11) ? 0 : ((fl == EnumFacing.NORTH) ? 1 : ((fl == EnumFacing.SOUTH) ? -1 : 0)));
                maxZ = ((fw == EnumFacing.NORTH) ? 0.625f : ((fw == EnumFacing.SOUTH) ? 0.5f : ((fl == EnumFacing.SOUTH) ? 1.875f : -0.625f))) + ((this.field_174879_c <= 11) ? 0 : ((fl == EnumFacing.NORTH) ? 1 : ((fl == EnumFacing.SOUTH) ? -1 : 0)));
                list2.add(new AxisAlignedBB((double)minX, 0.5625, (double)minZ, (double)maxX, 0.8125, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
                minX = ((fw == EnumFacing.WEST) ? 0.625f : ((fw == EnumFacing.EAST) ? 0.125f : ((fl == EnumFacing.EAST) ? 0.1875f : -0.875f))) + ((this.field_174879_c <= 11) ? 0 : ((fl == EnumFacing.WEST) ? 1 : ((fl == EnumFacing.EAST) ? -1 : 0)));
                maxX = ((fw == EnumFacing.WEST) ? 0.875f : ((fw == EnumFacing.EAST) ? 0.375f : ((fl == EnumFacing.WEST) ? 0.8125f : 1.875f))) + ((this.field_174879_c <= 11) ? 0 : ((fl == EnumFacing.WEST) ? 1 : ((fl == EnumFacing.EAST) ? -1 : 0)));
                minZ = ((fw == EnumFacing.NORTH) ? 0.625f : ((fw == EnumFacing.SOUTH) ? 0.125f : ((fl == EnumFacing.SOUTH) ? 0.1875f : -0.875f))) + ((this.field_174879_c <= 11) ? 0 : ((fl == EnumFacing.NORTH) ? 1 : ((fl == EnumFacing.SOUTH) ? -1 : 0)));
                maxZ = ((fw == EnumFacing.NORTH) ? 0.875f : ((fw == EnumFacing.SOUTH) ? 0.375f : ((fl == EnumFacing.NORTH) ? 0.8125f : 1.875f))) + ((this.field_174879_c <= 11) ? 0 : ((fl == EnumFacing.NORTH) ? 1 : ((fl == EnumFacing.SOUTH) ? -1 : 0)));
                list2.add(new AxisAlignedBB((double)minX, 0.5625, (double)minZ, (double)maxX, 0.8125, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            return list2;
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
        return new int[] { 15, 16, 17 };
    }
    
    @Override
    public int[] getRedstonePos() {
        return new int[] { 23 };
    }
    
    @Override
    public boolean isInWorldProcessingMachine() {
        return false;
    }
    
    @Override
    public boolean additionalCanProcessCheck(final MultiblockProcess<IMultiblockRecipe> process) {
        return false;
    }
    
    @Override
    public void doProcessOutput(final ItemStack output) {
    }
    
    @Override
    public void doProcessFluidOutput(final FluidStack output) {
    }
    
    @Override
    public void onProcessFinish(final MultiblockProcess<IMultiblockRecipe> process) {
    }
    
    @Override
    public int getMaxProcessPerTick() {
        return 0;
    }
    
    @Override
    public int getProcessQueueMaxLength() {
        return 0;
    }
    
    @Override
    public float getMinProcessDistance(final MultiblockProcess<IMultiblockRecipe> process) {
        return 0.0f;
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        return null;
    }
    
    @Override
    public boolean isStackValid(final int slot, final ItemStack stack) {
        return false;
    }
    
    @Override
    public int getSlotLimit(final int slot) {
        return 0;
    }
    
    @Override
    public int[] getOutputSlots() {
        return new int[0];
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
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        final TileEntityDieselGenerator master = ((TileEntityMultiblockPart<TileEntityDieselGenerator>)this).master();
        if (master != null && (this.field_174879_c == 0 || this.field_174879_c == 2) && (side == null || side.func_176740_k() == this.facing.func_176735_f().func_176740_k())) {
            return (IFluidTank[])master.tanks;
        }
        return (IFluidTank[])new FluidTank[0];
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resources) {
        return resources != null && DieselHandler.isValidFuel(resources.getFluid());
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return false;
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
    public boolean canOpenGui() {
        return false;
    }
    
    @Override
    public int getGuiID() {
        return -1;
    }
    
    @Override
    public TileEntity getGuiMaster() {
        return ((TileEntityMultiblockPart<TileEntity>)this).master();
    }
    
    @Override
    public boolean shoudlPlaySound(final String sound) {
        return this.active;
    }
    
    @Override
    public BlockFaceShape getFaceShape(final EnumFacing side) {
        if (this.field_174879_c == 0 || this.field_174879_c == 2) {
            return (side.func_176740_k() == this.facing.func_176746_e().func_176740_k()) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
        }
        if (this.field_174879_c >= 15 && this.field_174879_c <= 17) {
            return (side == EnumFacing.UP) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
        }
        if (this.field_174879_c == 23) {
            return (side.func_176740_k() == this.facing.func_176746_e().func_176740_k()) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
        }
        return BlockFaceShape.UNDEFINED;
    }
}
