// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.fluid;

import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import java.util.Iterator;
import cofh.core.util.helpers.BlockHelper;
import net.minecraftforge.fluids.BlockFluidFinite;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraftforge.fluids.BlockFluidClassic;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.init.Blocks;
import net.minecraft.entity.Entity;
import codechicken.lib.util.ItemUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.vec.Vector3;
import java.util.Random;
import java.util.List;
import net.minecraft.util.EnumParticleTypes;
import codechicken.lib.vec.Cuboid6;
import codechicken.lib.raytracer.IndexedCuboid6;
import java.util.LinkedList;
import cofh.core.network.PacketTileInfo;
import net.minecraft.tileentity.TileEntity;
import cofh.core.network.PacketBase;
import cofh.core.network.PacketHandler;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;

public class DuctUnitFluidTemperate extends DuctUnitFluid
{
    public static final int ROOM_TEMPERATURE;
    public static final int FREEZING_TEMPERATURE = 250;
    public static final int MELTING_TEMPERATURE = 800;
    public float internalTemperature;
    int prevTemperature;
    
    public DuctUnitFluidTemperate(final TileGrid parent, final Duct duct) {
        super(parent, duct);
        this.internalTemperature = (float)DuctUnitFluidTemperate.ROOM_TEMPERATURE;
        this.prevTemperature = 0;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        nbt.func_74776_a("temp", this.internalTemperature);
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.internalTemperature = nbt.func_74760_g("temp");
    }
    
    @Override
    public void updateFluid() {
        if (!this.getDuctType().opaque) {
            this.sendRenderPacket();
        }
        else {
            this.sendOpaqueTempPacket();
        }
    }
    
    public void sendOpaqueTempPacket() {
        if (this.grid == null) {
            return;
        }
        int temp = getTemperature(((GridFluid)this.grid).getRenderFluid());
        if (temp != this.prevTemperature) {
            temp = this.prevTemperature;
            final PacketTileInfo myPayload = this.newPacketTileInfo();
            myPayload.addByte((byte)4);
            myPayload.addInt(temp);
            PacketHandler.sendToAllAround((PacketBase)myPayload, (TileEntity)this.parent);
        }
    }
    
    @Override
    public void handleTileInfoPacketType(final PacketBase payload, final byte b) {
        if (b == 4) {
            this.internalTemperature = (float)payload.getInt();
        }
        else {
            super.handleTileInfoPacketType(payload, b);
        }
    }
    
    @Override
    public GridFluid createGrid() {
        final GridFluid grid = new GridFluid(this.world());
        grid.doesPassiveTicking = true;
        return grid;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void randomDisplayTick() {
        Label_0173: {
            if (this.getDuctType().opaque) {
                if (this.internalTemperature <= 800.0f) {
                    break Label_0173;
                }
            }
            else if (this.myRenderFluid == null || this.myRenderFluid.amount <= 0 || getTemperature(this.myRenderFluid) <= 800) {
                break Label_0173;
            }
            final List<IndexedCuboid6> cuboids = new LinkedList<IndexedCuboid6>();
            this.parent.addTraceableCuboids(cuboids);
            if (cuboids.size() == 0) {
                return;
            }
            final Random rand = this.world().field_73012_v;
            final Cuboid6 box = (Cuboid6)cuboids.get(rand.nextInt(cuboids.size()));
            final Vector3 vec = box.max.subtract(box.min).multiply(rand.nextDouble(), rand.nextDouble(), rand.nextDouble()).add(box.min);
            this.world().func_175688_a(EnumParticleTypes.SMOKE_NORMAL, vec.x, vec.y, vec.z, 0.0, 0.0, 0.0, new int[0]);
        }
        super.randomDisplayTick();
    }
    
    @Override
    public boolean tickPass(final int pass) {
        if (!super.tickPass(pass)) {
            return false;
        }
        if (pass == 2) {
            FluidStack fluid = ((GridFluid)this.grid).getFluid();
            final int fluidTemp = getTemperature(fluid);
            this.internalTemperature += (fluidTemp - this.internalTemperature) * 5.0E-4f;
            if ((this.internalTemperature < 250.0f || this.internalTemperature > 800.0f) && this.world().field_73012_v.nextInt(50) == 0) {
                if (fluid != null && fluid.amount > 0) {
                    fluid = fluid.copy();
                    if (fluid.amount < 100 || this.world().field_73012_v.nextInt(5) == 0) {
                        ((GridFluid)this.grid).myTank.setFluid(null);
                    }
                    else {
                        ((GridFluid)this.grid).myTank.drain(this.world().field_73012_v.nextInt(fluid.amount), false);
                    }
                }
                this.breakAndSpill(fluid);
                return false;
            }
        }
        return true;
    }
    
    public static int getTemperature(final FluidStack fluid) {
        if (fluid != null) {
            final Fluid f = fluid.getFluid();
            if (f != null) {
                return f.getTemperature(fluid);
            }
        }
        return DuctUnitFluidTemperate.ROOM_TEMPERATURE;
    }
    
    public void breakAndSpill(final FluidStack fluidStack) {
        final NonNullList<ItemStack> ret = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        this.parent.func_145838_q().getDrops((NonNullList)ret, (IBlockAccess)this.world(), this.pos(), this.world().func_180495_p(this.pos()), 0);
        for (final ItemStack stack : ret) {
            ItemUtils.dropItem(this.world(), this.pos(), stack, 0.3);
        }
        this.world().func_175698_g(this.pos());
        this.world().func_72876_a((Entity)null, this.pos().func_177958_n() + 0.5, this.pos().func_177956_o() + 0.5, this.pos().func_177952_p() + 0.5, 0.5f, false);
        if (fluidStack != null && fluidStack.getFluid().canBePlacedInWorld()) {
            final Fluid fluid = fluidStack.getFluid();
            Block block = fluid.getBlock();
            final boolean fullBucket = fluidStack.amount >= 1000 && this.world().field_73012_v.nextInt(6) == 0;
            if ("water".equals(fluid.getName())) {
                block = (Block)Blocks.field_150358_i;
            }
            else if ("lava".equals(fluid.getName())) {
                block = (Block)Blocks.field_150356_k;
            }
            if (!"water".equals(fluid.getName()) || !BiomeDictionary.hasType(this.world().func_180494_b(this.pos()), BiomeDictionary.Type.NETHER)) {
                if (block == Blocks.field_150358_i || block == Blocks.field_150356_k) {
                    final IBlockState levelState = block.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)(fullBucket ? 0 : (this.world().field_73012_v.nextInt(6) + 1)));
                    this.world().func_180501_a(this.pos(), levelState, 3);
                    this.world().func_180497_b(this.pos(), block, this.world().field_73012_v.nextInt(30) + 10, 0);
                }
                else if (block instanceof BlockFluidClassic) {
                    final IBlockState levelState = block.func_176223_P().func_177226_a((IProperty)BlockFluidBase.LEVEL, (Comparable)(int)(fullBucket ? 0 : 1));
                    this.world().func_180501_a(this.pos(), levelState, 3);
                    this.world().func_180497_b(this.pos(), block, this.world().field_73012_v.nextInt(30) + 10, 0);
                }
                else if (block instanceof BlockFluidFinite && fullBucket) {
                    final IBlockState levelState = block.func_176223_P().func_177226_a((IProperty)BlockFluidBase.LEVEL, (Comparable)0);
                    this.world().func_180501_a(this.pos(), levelState, 3);
                    this.world().func_180497_b(this.pos(), block, this.world().field_73012_v.nextInt(30) + 10, 0);
                }
                BlockHelper.callBlockUpdate(this.world(), this.pos());
            }
        }
    }
    
    static {
        ROOM_TEMPERATURE = FluidRegistry.WATER.getTemperature();
    }
}
