// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks.metal;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.util.NonNullList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice1;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import flaxbeard.immersivepetroleum.common.Config;
import net.minecraftforge.fluids.Fluid;
import flaxbeard.immersivepetroleum.api.crafting.PumpjackHandler;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import flaxbeard.immersivepetroleum.common.blocks.multiblocks.MultiblockPumpjack;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fluids.FluidTank;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;

public class TileEntityPumpjack extends TileEntityMultiblockMetal<TileEntityPumpjack, IMultiblockRecipe> implements IEBlockInterfaces.IAdvancedSelectionBounds, IEBlockInterfaces.IAdvancedCollisionBounds, IEBlockInterfaces.IGuiTile
{
    public FluidTank fakeTank;
    public boolean wasActive;
    public float activeTicks;
    private int pipeTicks;
    private boolean lastHadPipes;
    public IBlockState state;
    
    public TileEntityPumpjack() {
        super((MultiblockHandler.IMultiblock)MultiblockPumpjack.instance, new int[] { 4, 6, 3 }, 16000, true);
        this.fakeTank = new FluidTank(0);
        this.wasActive = false;
        this.activeTicks = 0.0f;
        this.pipeTicks = 0;
        this.lastHadPipes = true;
        this.state = null;
    }
    
    public boolean canExtract() {
        return true;
    }
    
    public int availableOil() {
        return PumpjackHandler.getFluidAmount(this.field_145850_b, this.func_174877_v().func_177958_n() >> 4, this.func_174877_v().func_177952_p() >> 4);
    }
    
    public Fluid availableFluid() {
        return PumpjackHandler.getFluid(this.field_145850_b, this.func_174877_v().func_177958_n() >> 4, this.func_174877_v().func_177952_p() >> 4);
    }
    
    public int getResidualOil() {
        return PumpjackHandler.getResidualFluid(this.field_145850_b, this.func_174877_v().func_177958_n() >> 4, this.func_174877_v().func_177952_p() >> 4);
    }
    
    public void extractOil(final int amount) {
        PumpjackHandler.depleteFluid(this.field_145850_b, this.func_174877_v().func_177958_n() >> 4, this.func_174877_v().func_177952_p() >> 4, amount);
    }
    
    private boolean hasPipes() {
        if (!Config.IPConfig.Extraction.req_pipes) {
            return true;
        }
        final BlockPos basePos = this.func_174877_v().func_177967_a(this.getFacing(), 4);
        for (int y = basePos.func_177956_o() - 2; y > 0; --y) {
            final BlockPos pos = new BlockPos(basePos.func_177958_n(), y, basePos.func_177952_p());
            final IBlockState state = this.field_145850_b.func_180495_p(pos);
            if (state.func_177230_c() == Blocks.field_150357_h) {
                return true;
            }
            if (!Utils.isBlockAt(this.field_145850_b, pos, (Block)IEContent.blockMetalDevice1, BlockTypes_MetalDevice1.FLUID_PIPE.getMeta())) {
                return false;
            }
        }
        return true;
    }
    
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        final boolean lastActive = this.wasActive;
        this.wasActive = nbt.func_74767_n("wasActive");
        this.lastHadPipes = nbt.func_74767_n("lastHadPipes");
        if (!this.wasActive && lastActive) {
            ++this.activeTicks;
        }
        this.state = null;
        if (nbt.func_74764_b("comp")) {
            final ItemStack stack = new ItemStack(nbt.func_74775_l("comp"));
            if (!stack.func_190926_b()) {
                final Block block = Block.func_149634_a(stack.func_77973_b());
                this.state = block.func_176223_P();
            }
        }
    }
    
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74757_a("wasActive", this.wasActive);
        nbt.func_74757_a("lastHadPipes", this.lastHadPipes);
        if (this.availableFluid() != null && this.availableFluid().getBlock() != null) {
            final ItemStack stack = new ItemStack(this.availableFluid().getBlock());
            final NBTTagCompound comp = new NBTTagCompound();
            stack.func_77955_b(comp);
            nbt.func_74782_a("comp", (NBTBase)comp);
        }
    }
    
    public void func_73660_a() {
        this.update(true);
    }
    
    public void update(final boolean consumePower) {
        super.func_73660_a();
        if (this.field_145850_b.field_72995_K || this.isDummy()) {
            if (this.field_145850_b.field_72995_K && !this.isDummy() && this.state != null && this.wasActive) {
                final BlockPos particlePos = this.func_174877_v().func_177967_a(this.facing, 4);
                final float r1 = (this.field_145850_b.field_73012_v.nextFloat() - 0.5f) * 2.0f;
                final float r2 = (this.field_145850_b.field_73012_v.nextFloat() - 0.5f) * 2.0f;
                this.field_145850_b.func_175688_a(EnumParticleTypes.BLOCK_DUST, (double)(particlePos.func_177958_n() + 0.5f), (double)particlePos.func_177956_o(), (double)(particlePos.func_177952_p() + 0.5f), (double)(r1 * 0.04f), 0.25, (double)(r2 * 0.025f), new int[] { Block.func_176210_f(this.state) });
            }
            if (this.wasActive && consumePower) {
                ++this.activeTicks;
            }
            return;
        }
        boolean active = false;
        final int consumed = Config.IPConfig.Extraction.pumpjack_consumption;
        final int extracted = consumePower ? this.energyStorage.extractEnergy(consumed, true) : consumed;
        if (extracted >= consumed && this.canExtract() && !this.isRSDisabled()) {
            if ((this.func_174877_v().func_177958_n() + this.func_174877_v().func_177952_p()) % Config.IPConfig.Extraction.pipe_check_ticks == this.pipeTicks) {
                this.lastHadPipes = this.hasPipes();
            }
            if (this.lastHadPipes) {
                final int residual = this.getResidualOil();
                if (this.availableOil() > 0 || residual > 0) {
                    final int oilAmnt = (this.availableOil() <= 0) ? residual : this.availableOil();
                    this.energyStorage.extractEnergy(consumed, false);
                    active = true;
                    FluidStack out = new FluidStack(this.availableFluid(), Math.min(Config.IPConfig.Extraction.pumpjack_speed, oilAmnt));
                    BlockPos outputPos = this.func_174877_v().func_177967_a(this.facing, 2).func_177967_a(this.facing.func_176746_e().func_176734_d(), 2).func_177967_a(EnumFacing.DOWN, 1);
                    IFluidHandler output = FluidUtil.getFluidHandler(this.field_145850_b, outputPos, this.facing.func_176746_e());
                    if (output != null) {
                        final int accepted = output.fill(out, false);
                        if (accepted > 0) {
                            final int drained = output.fill(Utils.copyFluidStackWithAmount(out, Math.min(out.amount, accepted), false), true);
                            this.extractOil(drained);
                            out = Utils.copyFluidStackWithAmount(out, out.amount - drained, false);
                        }
                    }
                    outputPos = this.func_174877_v().func_177967_a(this.facing, 2).func_177967_a(this.facing.func_176746_e(), 2).func_177967_a(EnumFacing.DOWN, 1);
                    output = FluidUtil.getFluidHandler(this.field_145850_b, outputPos, this.facing.func_176735_f());
                    if (output != null) {
                        final int accepted = output.fill(out, false);
                        if (accepted > 0) {
                            final int drained = output.fill(Utils.copyFluidStackWithAmount(out, Math.min(out.amount, accepted), false), true);
                            this.extractOil(drained);
                        }
                    }
                    ++this.activeTicks;
                }
            }
            this.pipeTicks = (this.pipeTicks + 1) % Config.IPConfig.Extraction.pipe_check_ticks;
        }
        if (active != this.wasActive) {
            this.func_70296_d();
            this.markContainingBlockForUpdate((IBlockState)null);
        }
        this.wasActive = active;
    }
    
    public float[] getBlockBounds() {
        return new float[] { 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f };
    }
    
    public List<AxisAlignedBB> getAdvancedSelectionBounds() {
        EnumFacing fl = this.facing;
        EnumFacing fw = this.facing.func_176746_e();
        if (this.mirrored) {
            fw = fw.func_176734_d();
        }
        final int y = this.field_174879_c / 16;
        final int x = this.field_174879_c % 16 / 4;
        final int z = this.field_174879_c % 4;
        if (this.field_174879_c == 0) {
            final List list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            float minX = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.125f : ((fl == EnumFacing.WEST) ? 0.625f : 0.125f);
            float maxX = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.25f : ((fl == EnumFacing.WEST) ? 0.875f : 0.375f);
            float minZ = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.125f : ((fl == EnumFacing.NORTH) ? 0.625f : 0.125f);
            float maxZ = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.25f : ((fl == EnumFacing.NORTH) ? 0.875f : 0.375f);
            list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            minX = ((fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.75f : minX);
            maxX = ((fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.875f : maxX);
            minZ = ((fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.75f : minZ);
            maxZ = ((fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.875f : maxZ);
            list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        if (this.field_174879_c == 18) {
            final float minX2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.0f : ((fl == EnumFacing.WEST) ? 0.5f : 0.0f);
            final float maxX2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 1.0f : ((fl == EnumFacing.WEST) ? 1.0f : 0.5f);
            final float minZ2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.0f : ((fl == EnumFacing.NORTH) ? 0.5f : 0.0f);
            final float maxZ2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 1.0f : ((fl == EnumFacing.NORTH) ? 1.0f : 0.5f);
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, 0.0, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        if ((this.field_174879_c >= 3 && this.field_174879_c <= 14 && this.field_174879_c != 10 && this.field_174879_c != 13 && this.field_174879_c != 11 && this.field_174879_c != 9) || this.field_174879_c == 1) {
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        if (this.field_174879_c == 13) {
            final float minX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.0f : 0.3125f;
            final float maxX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 1.0f : 0.685f;
            final float minZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.0f : 0.3125f;
            final float maxZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 1.0f : 0.685f;
            final List list2 = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, 0.5, (double)minZ2, (double)maxX2, 0.875, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            list2.add(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list2;
        }
        if (this.field_174879_c == 10) {
            float minX2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.3125f : ((fl == EnumFacing.EAST) ? 0.6875f : 0.0f);
            float maxX2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.685f : ((fl == EnumFacing.EAST) ? 1.0f : 0.3125f);
            float minZ2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.3125f : ((fl == EnumFacing.SOUTH) ? 0.6875f : 0.0f);
            float maxZ2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.685f : ((fl == EnumFacing.SOUTH) ? 1.0f : 0.3125f);
            final List list2 = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, 0.5, (double)minZ2, (double)maxX2, 0.875, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            minX2 = ((fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.0f : 0.3125f);
            maxX2 = ((fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 1.0f : 0.6875f);
            minZ2 = ((fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.0f : 0.3125f);
            maxZ2 = ((fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 1.0f : 0.6875f);
            list2.add(new AxisAlignedBB((double)minX2, 0.5, (double)minZ2, (double)maxX2, 0.875, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            list2.add(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list2;
        }
        if (this.field_174879_c == 16) {
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 1.0, 0.8125).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        if (this.field_174879_c == 22) {
            final float minX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.0f : 0.25f;
            final float maxX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 1.0f : 0.75f;
            final float minZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.0f : 0.25f;
            final float maxZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 1.0f : 0.75f;
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, -0.75, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        if (this.field_174879_c == 40) {
            final float minX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.0f : 0.25f;
            final float maxX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 1.0f : 0.75f;
            final float minZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.0f : 0.25f;
            final float maxZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 1.0f : 0.75f;
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, 0.0, (double)minZ2, (double)maxX2, 0.25, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        if (this.field_174879_c == 27) {
            fl = (this.mirrored ? this.facing.func_176734_d() : this.facing);
            float minX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.7f : ((fl == EnumFacing.NORTH) ? 0.6f : -0.1f);
            float maxX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 1.4f : ((fl == EnumFacing.NORTH) ? 1.1f : 0.4f);
            float minZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.7f : ((fl == EnumFacing.EAST) ? 0.6f : -0.1f);
            float maxZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 1.4f : ((fl == EnumFacing.EAST) ? 1.1f : 0.4f);
            final List list2 = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, -0.5, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            minX2 = ((fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? -0.4f : ((fl == EnumFacing.NORTH) ? 0.6f : -0.1f));
            maxX2 = ((fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.3f : ((fl == EnumFacing.NORTH) ? 1.1f : 0.4f));
            minZ2 = ((fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? -0.4f : ((fl == EnumFacing.EAST) ? 0.6f : -0.1f));
            maxZ2 = ((fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.3f : ((fl == EnumFacing.EAST) ? 1.1f : 0.4f));
            list2.add(new AxisAlignedBB((double)minX2, -0.5, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list2;
        }
        if (this.field_174879_c == 29) {
            fl = (this.mirrored ? this.facing.func_176734_d() : this.facing);
            float minX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.7f : ((fl == EnumFacing.SOUTH) ? 0.6f : -0.1f);
            float maxX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 1.4f : ((fl == EnumFacing.SOUTH) ? 1.1f : 0.4f);
            float minZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.7f : ((fl == EnumFacing.WEST) ? 0.6f : -0.1f);
            float maxZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 1.4f : ((fl == EnumFacing.WEST) ? 1.1f : 0.4f);
            final List list2 = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, -0.5, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            minX2 = ((fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? -0.4f : ((fl == EnumFacing.SOUTH) ? 0.6f : -0.1f));
            maxX2 = ((fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.3f : ((fl == EnumFacing.SOUTH) ? 1.1f : 0.4f));
            minZ2 = ((fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? -0.4f : ((fl == EnumFacing.WEST) ? 0.6f : -0.1f));
            maxZ2 = ((fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.3f : ((fl == EnumFacing.WEST) ? 1.1f : 0.4f));
            list2.add(new AxisAlignedBB((double)minX2, -0.5, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list2;
        }
        if (this.field_174879_c == 45) {
            fl = (this.mirrored ? this.facing.func_176734_d() : this.facing);
            final float minX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.0f : ((fl == EnumFacing.NORTH) ? 0.8f : -0.2f);
            final float maxX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 1.0f : ((fl == EnumFacing.NORTH) ? 1.2f : 0.2f);
            final float minZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.0f : ((fl == EnumFacing.EAST) ? 0.8f : -0.2f);
            final float maxZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 1.0f : ((fl == EnumFacing.EAST) ? 1.2f : 0.2f);
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, 0.0, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        if (this.field_174879_c == 47) {
            fl = (this.mirrored ? this.facing.func_176734_d() : this.facing);
            final float minX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.0f : ((fl == EnumFacing.NORTH) ? -0.2f : 0.8f);
            final float maxX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 1.0f : ((fl == EnumFacing.NORTH) ? 0.2f : 1.2f);
            final float minZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.0f : ((fl == EnumFacing.EAST) ? -0.2f : 0.8f);
            final float maxZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 1.0f : ((fl == EnumFacing.EAST) ? 0.2f : 1.2f);
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, 0.0, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        if (this.field_174879_c == 63 || this.field_174879_c == 65) {
            return new ArrayList<AxisAlignedBB>();
        }
        if (this.field_174879_c == 58 || this.field_174879_c == 61 || this.field_174879_c == 64 || this.field_174879_c == 67) {
            final float minX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.0f : 0.25f;
            final float maxX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 1.0f : 0.75f;
            final float minZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.0f : 0.25f;
            final float maxZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 1.0f : 0.75f;
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, -0.25, (double)minZ2, (double)maxX2, 0.75, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        if (this.field_174879_c == 70) {
            final float minX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.0f : 0.125f;
            final float maxX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 1.0f : 0.875f;
            final float minZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.0f : 0.125f;
            final float maxZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 1.0f : 0.875f;
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, 0.0, (double)minZ2, (double)maxX2, 1.25, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
        }
        if (this.field_174879_c == 52) {
            final float minX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.0f : 0.125f;
            final float maxX2 = (fl == EnumFacing.EAST || fl == EnumFacing.WEST) ? 1.0f : 0.875f;
            final float minZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.0f : 0.125f;
            final float maxZ2 = (fl == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 1.0f : 0.875f;
            return Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((double)minX2, 0.25, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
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
        return new int[] { 20 };
    }
    
    public int[] getRedstonePos() {
        return new int[] { 18 };
    }
    
    public boolean isInWorldProcessingMachine() {
        return false;
    }
    
    public void doProcessOutput(final ItemStack output) {
    }
    
    public void doProcessFluidOutput(final FluidStack output) {
    }
    
    public void onProcessFinish(final TileEntityMultiblockMetal.MultiblockProcess<IMultiblockRecipe> process) {
    }
    
    public int getMaxProcessPerTick() {
        return 1;
    }
    
    public int getProcessQueueMaxLength() {
        return 1;
    }
    
    public float getMinProcessDistance(final TileEntityMultiblockMetal.MultiblockProcess<IMultiblockRecipe> process) {
        return 0.0f;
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
    
    public void doGraphicalUpdates(final int slot) {
        this.func_70296_d();
        this.markContainingBlockForUpdate((IBlockState)null);
    }
    
    public IMultiblockRecipe findRecipeForInsertion(final ItemStack inserting) {
        return null;
    }
    
    protected IMultiblockRecipe readRecipeFromNBT(final NBTTagCompound tag) {
        return null;
    }
    
    public boolean canOpenGui() {
        return true;
    }
    
    public int getGuiID() {
        return 0;
    }
    
    public TileEntity getGuiMaster() {
        return (TileEntity)this.master();
    }
    
    public NonNullList<ItemStack> getInventory() {
        return null;
    }
    
    public IFluidTank[] getInternalTanks() {
        return null;
    }
    
    public boolean additionalCanProcessCheck(final TileEntityMultiblockMetal.MultiblockProcess<IMultiblockRecipe> process) {
        return false;
    }
    
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        final TileEntityPumpjack master = this.master();
        if (master != null) {
            if (this.field_174879_c == 9 && (side == null || side == this.facing.func_176746_e() || side == this.facing.func_176734_d().func_176746_e())) {
                return (IFluidTank[])new FluidTank[] { this.fakeTank };
            }
            if (this.field_174879_c == 11 && (side == null || side == this.facing.func_176746_e() || side == this.facing.func_176734_d().func_176746_e())) {
                return (IFluidTank[])new FluidTank[] { this.fakeTank };
            }
            if (this.field_174879_c == 16 && Config.IPConfig.Extraction.req_pipes && (side == null || side == EnumFacing.DOWN)) {
                return (IFluidTank[])new FluidTank[] { this.fakeTank };
            }
        }
        return (IFluidTank[])new FluidTank[0];
    }
    
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resource) {
        return false;
    }
    
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return false;
    }
    
    public boolean isDummy() {
        return true;
    }
    
    public TileEntityPumpjack master() {
        if (this.offset[0] == 0 && this.offset[1] == 0 && this.offset[2] == 0) {
            return this;
        }
        final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(-this.offset[0], -this.offset[1], -this.offset[2]));
        return this.getClass().isInstance(te) ? ((TileEntityPumpjack)te) : null;
    }
    
    public TileEntityPumpjack getTileForPos(final int targetPos) {
        final BlockPos target = this.getBlockPosForPos(targetPos);
        final TileEntity tile = this.field_145850_b.func_175625_s(target);
        return (tile instanceof TileEntityPumpjack) ? tile : null;
    }
    
    public static class TileEntityPumpjackParent extends TileEntityPumpjack
    {
        @SideOnly(Side.CLIENT)
        public AxisAlignedBB getRenderBoundingBox() {
            final BlockPos nullPos = this.func_174877_v();
            return new AxisAlignedBB(nullPos.func_177967_a(this.facing, -2).func_177967_a(this.mirrored ? this.facing.func_176735_f() : this.facing.func_176746_e(), -1).func_177979_c(1), nullPos.func_177967_a(this.facing, 5).func_177967_a(this.mirrored ? this.facing.func_176735_f() : this.facing.func_176746_e(), 2).func_177981_b(3));
        }
        
        @Override
        public boolean isDummy() {
            return false;
        }
        
        @SideOnly(Side.CLIENT)
        public double func_145833_n() {
            return super.func_145833_n() * blusunrize.immersiveengineering.common.Config.IEConfig.increasedTileRenderdistance;
        }
    }
}
