// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import blusunrize.immersiveengineering.common.util.IESounds;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.entities.EntityChemthrowerShot;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.api.tool.ChemthrowerHandler;
import blusunrize.immersiveengineering.common.Config;
import net.minecraftforge.fluids.FluidTank;

public class TileEntityTurretChem extends TileEntityTurret
{
    public FluidTank tank;
    public boolean ignite;
    
    public TileEntityTurretChem() {
        this.tank = new FluidTank(4000);
        this.ignite = false;
    }
    
    @Override
    protected double getRange() {
        return 8.0;
    }
    
    @Override
    protected boolean canActivate() {
        return this.tank.getFluidAmount() > 0 && this.energyStorage.getEnergyStored() >= Config.IEConfig.Machines.turret_chem_consumption;
    }
    
    @Override
    protected int getChargeupTicks() {
        return 10;
    }
    
    @Override
    protected int getActiveTicks() {
        return 1;
    }
    
    @Override
    protected boolean loopActivation() {
        return true;
    }
    
    @Override
    protected void activate() {
        final FluidStack fs = this.tank.getFluid();
        if (fs != null && fs.getFluid() != null) {
            final int consumed = Config.IEConfig.Tools.chemthrower_consumption;
            final int energy = Config.IEConfig.Machines.turret_chem_consumption;
            if (consumed <= fs.amount && this.energyStorage.extractEnergy(energy, true) >= energy) {
                this.tank.drain(consumed, true);
                this.energyStorage.extractEnergy(energy, false);
                final Vec3d v = this.getGunToTargetVec(this.target).func_72432_b();
                final int split = 8;
                final boolean isGas = fs.getFluid().isGaseous() || ChemthrowerHandler.isGas(fs.getFluid());
                final float scatter = isGas ? 0.15f : 0.05f;
                final float range = isGas ? 0.5f : 1.0f;
                final boolean ignite = ChemthrowerHandler.isFlammable(fs.getFluid()) && this.ignite;
                for (int i = 0; i < split; ++i) {
                    final Vec3d vecDir = v.func_72441_c(Utils.RAND.nextGaussian() * scatter, Utils.RAND.nextGaussian() * scatter, Utils.RAND.nextGaussian() * scatter);
                    final Vec3d throwerPos = this.getGunPosition();
                    final EntityChemthrowerShot chem = new EntityChemthrowerShot(this.field_145850_b, throwerPos.field_72450_a + v.field_72450_a * 0.875, throwerPos.field_72448_b + v.field_72448_b * 0.875, throwerPos.field_72449_c + v.field_72449_c * 0.875, 0.0, 0.0, 0.0, fs);
                    chem.field_70159_w = vecDir.field_72450_a * range;
                    chem.field_70181_x = vecDir.field_72448_b * range;
                    chem.field_70179_y = vecDir.field_72449_c * range;
                    if (ignite) {
                        chem.func_70015_d(10);
                    }
                    if (!this.field_145850_b.field_72995_K) {
                        this.field_145850_b.func_72838_d((Entity)chem);
                    }
                }
                if (this.tick % 4 == 0) {
                    if (ignite) {
                        this.field_145850_b.func_184133_a((EntityPlayer)null, this.func_174877_v(), IESounds.sprayFire, SoundCategory.BLOCKS, 0.5f, 1.5f);
                    }
                    else {
                        this.field_145850_b.func_184133_a((EntityPlayer)null, this.func_174877_v(), IESounds.spray, SoundCategory.BLOCKS, 0.5f, 0.75f);
                    }
                }
            }
        }
    }
    
    @Override
    public void receiveMessageFromClient(final NBTTagCompound message) {
        super.receiveMessageFromClient(message);
        if (message.func_74764_b("ignite")) {
            this.ignite = message.func_74767_n("ignite");
        }
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.tank.readFromNBT(nbt.func_74775_l("tank"));
        this.ignite = nbt.func_74767_n("ignite");
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74782_a("tank", (NBTBase)this.tank.writeToNBT(new NBTTagCompound()));
        nbt.func_74757_a("ignite", this.ignite);
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return (!this.dummy && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && (facing == null || facing == EnumFacing.DOWN || facing == this.facing.func_176734_d())) || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (!this.dummy && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && (facing == null || facing == EnumFacing.DOWN || facing == this.facing.func_176734_d())) {
            return (T)this.tank;
        }
        return super.getCapability(capability, facing);
    }
}
