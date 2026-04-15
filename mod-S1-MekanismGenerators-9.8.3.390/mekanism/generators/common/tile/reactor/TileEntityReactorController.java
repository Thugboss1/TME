// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile.reactor;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.generators.common.item.ItemHohlraum;
import mekanism.common.util.InventoryUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import mekanism.api.gas.GasStack;
import mekanism.common.MekanismFluids;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.TileUtils;
import mekanism.api.TileNetworkList;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.client.sound.SoundHandler;
import net.minecraft.client.Minecraft;
import mekanism.common.config.MekanismConfig;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.Mekanism;
import mekanism.generators.common.FusionReactor;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.audio.ISound;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import mekanism.api.gas.GasTank;
import net.minecraftforge.fluids.FluidTank;
import mekanism.common.base.IActiveState;

public class TileEntityReactorController extends TileEntityReactorBlock implements IActiveState
{
    public static final int MAX_WATER = 100000;
    public static final int MAX_STEAM = 10000000;
    public static final int MAX_FUEL = 1000;
    public FluidTank waterTank;
    public FluidTank steamTank;
    public GasTank deuteriumTank;
    public GasTank tritiumTank;
    public GasTank fuelTank;
    public AxisAlignedBB box;
    public double clientTemp;
    public boolean clientBurning;
    private SoundEvent soundEvent;
    @SideOnly(Side.CLIENT)
    private ISound activeSound;
    private int playSoundCooldown;
    
    public TileEntityReactorController() {
        super("ReactorController", 1.0E9);
        this.waterTank = new FluidTank(100000);
        this.steamTank = new FluidTank(10000000);
        this.deuteriumTank = new GasTank(1000);
        this.tritiumTank = new GasTank(1000);
        this.fuelTank = new GasTank(1000);
        this.clientTemp = 0.0;
        this.clientBurning = false;
        this.soundEvent = new SoundEvent(new ResourceLocation("mekanism", "tile.machine.fusionreactor"));
        this.playSoundCooldown = 0;
        this.inventory = NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public boolean isFrame() {
        return false;
    }
    
    public void radiateNeutrons(final int neutrons) {
    }
    
    public void formMultiblock(final boolean keepBurning) {
        if (this.getReactor() == null) {
            this.setReactor(new FusionReactor(this));
        }
        this.getReactor().formMultiblock(keepBurning);
    }
    
    public double getPlasmaTemp() {
        if (this.getReactor() == null || !this.getReactor().isFormed()) {
            return 0.0;
        }
        return this.getReactor().getPlasmaTemp();
    }
    
    public double getCaseTemp() {
        if (this.getReactor() == null || !this.getReactor().isFormed()) {
            return 0.0;
        }
        return this.getReactor().getCaseTemp();
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.field_145850_b.field_72995_K) {
            this.updateSound();
        }
        if (this.isFormed()) {
            this.getReactor().simulate();
            if (!this.field_145850_b.field_72995_K && (this.getReactor().isBurning() != this.clientBurning || Math.abs(this.getReactor().getPlasmaTemp() - this.clientTemp) > 1000000.0)) {
                Mekanism.packetHandler.sendUpdatePacket((TileEntity)this);
                this.clientBurning = this.getReactor().isBurning();
                this.clientTemp = this.getReactor().getPlasmaTemp();
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    private void updateSound() {
        if (!MekanismConfig.current().client.enableMachineSounds.val()) {
            return;
        }
        if (this.isBurning() && !this.func_145837_r()) {
            if (--this.playSoundCooldown > 0) {
                return;
            }
            if (this.activeSound == null || !Minecraft.func_71410_x().func_147118_V().func_147692_c(this.activeSound)) {
                this.activeSound = SoundHandler.startTileSound(this.soundEvent.func_187503_a(), 1.0f, this.func_174877_v());
                this.playSoundCooldown = 20;
            }
        }
        else if (this.activeSound != null) {
            SoundHandler.stopTileSound(this.func_174877_v());
            this.activeSound = null;
            this.playSoundCooldown = 0;
        }
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        if (this.field_145850_b.field_72995_K) {
            this.updateSound();
        }
    }
    
    @Override
    public void onChunkUnload() {
        super.onChunkUnload();
        this.formMultiblock(true);
    }
    
    @Override
    public void onAdded() {
        super.onAdded();
        this.formMultiblock(false);
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        super.func_189515_b(tag);
        tag.func_74757_a("formed", this.isFormed());
        if (this.isFormed()) {
            tag.func_74780_a("plasmaTemp", this.getReactor().getPlasmaTemp());
            tag.func_74780_a("caseTemp", this.getReactor().getCaseTemp());
            tag.func_74768_a("injectionRate", this.getReactor().getInjectionRate());
            tag.func_74757_a("burning", this.getReactor().isBurning());
        }
        else {
            tag.func_74780_a("plasmaTemp", 0.0);
            tag.func_74780_a("caseTemp", 0.0);
            tag.func_74768_a("injectionRate", 0);
            tag.func_74757_a("burning", false);
        }
        tag.func_74782_a("fuelTank", (NBTBase)this.fuelTank.write(new NBTTagCompound()));
        tag.func_74782_a("deuteriumTank", (NBTBase)this.deuteriumTank.write(new NBTTagCompound()));
        tag.func_74782_a("tritiumTank", (NBTBase)this.tritiumTank.write(new NBTTagCompound()));
        tag.func_74782_a("waterTank", (NBTBase)this.waterTank.writeToNBT(new NBTTagCompound()));
        tag.func_74782_a("steamTank", (NBTBase)this.steamTank.writeToNBT(new NBTTagCompound()));
        return tag;
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        final boolean formed = tag.func_74767_n("formed");
        if (formed) {
            this.setReactor(new FusionReactor(this));
            this.getReactor().setPlasmaTemp(tag.func_74769_h("plasmaTemp"));
            this.getReactor().setCaseTemp(tag.func_74769_h("caseTemp"));
            this.getReactor().setInjectionRate(tag.func_74762_e("injectionRate"));
            this.getReactor().setBurning(tag.func_74767_n("burning"));
            this.getReactor().updateTemperatures();
        }
        this.fuelTank.read(tag.func_74775_l("fuelTank"));
        this.deuteriumTank.read(tag.func_74775_l("deuteriumTank"));
        this.tritiumTank.read(tag.func_74775_l("tritiumTank"));
        this.waterTank.readFromNBT(tag.func_74775_l("waterTank"));
        this.steamTank.readFromNBT(tag.func_74775_l("steamTank"));
    }
    
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)(this.getReactor() != null && this.getReactor().isFormed()));
        if (this.getReactor() != null) {
            data.add((Object)this.getReactor().getPlasmaTemp());
            data.add((Object)this.getReactor().getCaseTemp());
            data.add((Object)this.getReactor().getInjectionRate());
            data.add((Object)this.getReactor().isBurning());
            data.add((Object)this.fuelTank.getStored());
            data.add((Object)this.deuteriumTank.getStored());
            data.add((Object)this.tritiumTank.getStored());
            TileUtils.addTankData(data, this.waterTank);
            TileUtils.addTankData(data, this.steamTank);
        }
        return data;
    }
    
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            final int type = dataStream.readInt();
            if (type == 0 && this.getReactor() != null) {
                this.getReactor().setInjectionRate(dataStream.readInt());
            }
            return;
        }
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final boolean formed = dataStream.readBoolean();
            if (formed) {
                if (this.getReactor() == null || !this.getReactor().formed) {
                    final BlockPos corner = this.func_174877_v().func_177973_b(new Vec3i(2, 4, 2));
                    Mekanism.proxy.doMultiblockSparkle((TileEntity)this, corner, 5, 5, 6, tile -> tile instanceof TileEntityReactorBlock);
                }
                if (this.getReactor() == null) {
                    this.setReactor(new FusionReactor(this));
                    MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
                }
                this.getReactor().formed = true;
                this.getReactor().setPlasmaTemp(dataStream.readDouble());
                this.getReactor().setCaseTemp(dataStream.readDouble());
                this.getReactor().setInjectionRate(dataStream.readInt());
                this.getReactor().setBurning(dataStream.readBoolean());
                this.fuelTank.setGas(new GasStack(MekanismFluids.FusionFuel, dataStream.readInt()));
                this.deuteriumTank.setGas(new GasStack(MekanismFluids.Deuterium, dataStream.readInt()));
                this.tritiumTank.setGas(new GasStack(MekanismFluids.Tritium, dataStream.readInt()));
                TileUtils.readTankData(dataStream, this.waterTank);
                TileUtils.readTankData(dataStream, this.steamTank);
            }
            else if (this.getReactor() != null) {
                this.setReactor(null);
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    public boolean isFormed() {
        return this.getReactor() != null && this.getReactor().isFormed();
    }
    
    public boolean isBurning() {
        return this.getActive() && this.getReactor().isBurning();
    }
    
    public boolean getActive() {
        return this.isFormed();
    }
    
    public void setActive(final boolean active) {
        if (active == (this.getReactor() == null)) {
            this.setReactor(active ? new FusionReactor(this) : null);
        }
    }
    
    public boolean renderUpdate() {
        return true;
    }
    
    public boolean lightUpdate() {
        return false;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.box == null) {
            this.box = new AxisAlignedBB((double)(this.func_174877_v().func_177958_n() - 1), (double)(this.func_174877_v().func_177956_o() - 3), (double)(this.func_174877_v().func_177952_p() - 1), (double)(this.func_174877_v().func_177958_n() + 2), (double)this.func_174877_v().func_177956_o(), (double)(this.func_174877_v().func_177952_p() + 2));
        }
        return this.box;
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return this.isFormed() ? new int[] { 0 } : InventoryUtils.EMPTY;
    }
    
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack stack) {
        return stack.func_77973_b() instanceof ItemHohlraum;
    }
    
    @Override
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && super.isCapabilityDisabled(capability, side);
    }
}
