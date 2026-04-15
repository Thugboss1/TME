// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.dynamo;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import cofh.core.init.CoreProps;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.AugmentHelper;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.dynamo.ContainerDynamoSteam;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.dynamo.GuiDynamoSteam;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.render.TextureHelper;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.dynamo.SteamManager;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.Collection;
import cofh.core.fluid.FluidTankCore;
import java.util.HashSet;
import cofh.core.util.core.EnergyConfig;

public class TileDynamoSteam extends TileDynamoBase
{
    protected static final EnergyConfig ENERGY_CONFIG;
    protected static final HashSet<String> VALID_AUGMENTS;
    public static boolean enable;
    public static int basePower;
    public static int fluidAmount;
    public static final int STEAM_RF = 25000;
    public static final int STEAM_MINIMUM = 2000;
    private FluidTankCore tank;
    private int waterRF;
    protected boolean augmentTurbine;
    
    public static void initialize() {
        TileDynamoSteam.VALID_AUGMENTS.addAll((Collection<?>)TileDynamoSteam.VALID_AUGMENTS_BASE);
        TileDynamoSteam.VALID_AUGMENTS.add("dynamoBoiler");
        TileDynamoSteam.VALID_AUGMENTS.add("dynamoSteamTurbine");
        GameRegistry.registerTileEntity((Class)TileDynamoSteam.class, "thermalexpansion:dynamo_steam");
        config();
    }
    
    public static void config() {
        final String category = "Dynamo.Steam";
        TileDynamoSteam.enable = ThermalExpansion.CONFIG.get(category, "Enable", true);
        final String comment = "Adjust this value to change the Energy generation (in RF/t) for a Steam Dynamo. This base value will scale with block level and Augments.";
        TileDynamoSteam.basePower = ThermalExpansion.CONFIG.getConfiguration().getInt("BasePower", category, TileDynamoSteam.basePower, 10, 1000, comment);
        TileDynamoSteam.ENERGY_CONFIG.setDefaultParams(TileDynamoSteam.basePower, TileDynamoSteam.smallStorage);
    }
    
    public TileDynamoSteam() {
        this.tank = new FluidTankCore(4000);
        Arrays.fill(this.inventory = new ItemStack[1], ItemStack.field_190927_a);
        this.tank.setLock(FluidRegistry.WATER);
    }
    
    protected String getTileName() {
        return "tile.thermalexpansion.dynamo.steam.name";
    }
    
    @Override
    protected EnergyConfig getEnergyConfig() {
        return TileDynamoSteam.ENERGY_CONFIG;
    }
    
    @Override
    protected HashSet<String> getValidAugments() {
        return TileDynamoSteam.VALID_AUGMENTS;
    }
    
    @Override
    protected boolean canStart() {
        if (this.augmentTurbine) {
            return this.tank.getFluidAmount() > 2000;
        }
        return (this.waterRF > 0 || this.tank.getFluidAmount() >= TileDynamoSteam.fluidAmount) && (this.fuelRF > 0 || SteamManager.getFuelEnergy(this.inventory[0]) > 0);
    }
    
    @Override
    protected boolean canFinish() {
        if (this.augmentTurbine) {
            return this.tank.getFluidAmount() <= 2000 || !this.redstoneControlOrDisable();
        }
        return this.fuelRF <= 0 || this.waterRF <= 0;
    }
    
    @Override
    protected void processStart() {
        if (this.augmentTurbine) {
            return;
        }
        if (this.fuelRF <= 0) {
            this.maxFuelRF = SteamManager.getFuelEnergy(this.inventory[0]) * this.energyMod / 100;
            this.fuelRF += this.maxFuelRF;
            this.inventory[0] = ItemHelper.consumeItem(this.inventory[0]);
        }
        if (this.waterRF <= 0) {
            this.waterRF += 25000;
            this.tank.modifyFluidStored(-TileDynamoSteam.fluidAmount);
        }
    }
    
    @Override
    protected int processTick() {
        if (this.augmentBoiler) {
            this.fuelRF -= this.energyConfig.maxPower;
            this.waterRF -= this.energyConfig.maxPower;
            this.transferSteam();
            return this.energyConfig.maxPower;
        }
        if (this.augmentTurbine) {
            this.lastEnergy = Math.min(this.calcEnergy(), 2 * (this.tank.getFluidAmount() - 2000));
            this.energyStorage.modifyEnergyStored(this.lastEnergy);
            this.tank.modifyFluidStored(-this.lastEnergy / 2);
            this.transferEnergy();
            return this.lastEnergy;
        }
        this.lastEnergy = this.calcEnergy();
        this.energyStorage.modifyEnergyStored(this.lastEnergy);
        this.fuelRF -= this.lastEnergy;
        this.waterRF -= this.lastEnergy;
        this.transferEnergy();
        return this.lastEnergy;
    }
    
    @Override
    protected void processIdle() {
        if (this.augmentTurbine) {
            this.tank.modifyFluidStored(-250);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getBaseUnderlayTexture() {
        return TextureHelper.getTexture(TFFluids.fluidSteam.getStill());
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiDynamoSteam(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerDynamoSteam(inventory, (TileEntity)this);
    }
    
    @Override
    public int getScaledDuration(final int scale) {
        if (this.maxFuelRF <= 0) {
            this.maxFuelRF = Math.max(this.fuelRF, SteamManager.DEFAULT_ENERGY);
        }
        return this.fuelRF * scale / this.maxFuelRF;
    }
    
    @Override
    public FluidTankCore getTank(final int tankIndex) {
        return this.tank;
    }
    
    @Override
    public boolean showSteamTab() {
        return this.augmentBoiler || this.augmentTurbine;
    }
    
    @Override
    public int getFuelEnergy(final ItemStack stack) {
        return (this.augmentTurbine ? 0 : SteamManager.getFuelEnergy(stack)) * this.energyMod / 100;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.maxFuelRF = nbt.func_74762_e("FuelMax");
        this.waterRF = nbt.func_74762_e("Water");
        this.tank.readFromNBT(nbt);
        if (this.maxFuelRF <= 0) {
            this.maxFuelRF = Math.max(this.fuelRF, SteamManager.DEFAULT_ENERGY);
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("FuelMax", this.maxFuelRF);
        nbt.func_74768_a("Water", this.waterRF);
        this.tank.writeToNBT(nbt);
        return nbt;
    }
    
    @Override
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addBool(this.augmentTurbine);
        payload.addInt(this.maxFuelRF);
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    @Override
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addBool(this.augmentTurbine);
        return payload;
    }
    
    @Override
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.augmentTurbine = payload.getBool();
        this.maxFuelRF = payload.getInt();
        this.tank.setFluid(payload.getFluidStack());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.augmentTurbine = payload.getBool();
    }
    
    @Override
    protected void preAugmentInstall() {
        super.preAugmentInstall();
        this.augmentTurbine = false;
        this.tank.clearLocked();
    }
    
    @Override
    protected void postAugmentInstall() {
        super.postAugmentInstall();
        if (this.augmentTurbine) {
            this.tank.setLock(TFFluids.fluidSteam);
        }
        else {
            this.tank.setLock(FluidRegistry.WATER);
        }
    }
    
    @Override
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if (!this.augmentBoiler && "dynamoBoiler".equals(id)) {
            this.augmentBoiler = true;
            this.hasModeAugment = true;
            this.energyConfig.setDefaultParams(this.energyConfig.maxPower + 3 * this.getBasePower(this.level), TileDynamoSteam.smallStorage);
            this.energyStorage.setEnergyStored(0);
            this.energyMod += 15;
            return true;
        }
        if (!this.augmentTurbine && "dynamoSteamTurbine".equals(id)) {
            this.augmentTurbine = true;
            this.hasModeAugment = true;
            this.energyConfig.setDefaultParams(this.energyConfig.maxPower + 3 * this.getBasePower(this.level), TileDynamoSteam.smallStorage);
            this.fuelRF = 0;
            this.waterRF = 0;
            return true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    @Override
    public int getInfoSteamPerTick() {
        if (!this.isActive) {
            return 0;
        }
        if (this.augmentTurbine) {
            return this.lastEnergy / 2;
        }
        return this.augmentBoiler ? this.energyConfig.maxPower : this.lastEnergy;
    }
    
    @Override
    public int getInfoMaxSteamPerTick() {
        return this.augmentTurbine ? (this.energyConfig.maxPower / 2) : this.energyConfig.maxPower;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return !this.augmentTurbine && SteamManager.getFuelEnergy(stack) > 0;
    }
    
    @Override
    public int[] func_180463_a(final EnumFacing side) {
        return (side == null || side.ordinal() != this.facing || this.augmentCoilDuct) ? CoreProps.SINGLE_INVENTORY : CoreProps.EMPTY_INVENTORY;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability(capability, from) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    return (IFluidTankProperties[])FluidTankProperties.convert(new FluidTankInfo[] { TileDynamoSteam.this.tank.getInfo() });
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    if (from == null || TileDynamoSteam.this.augmentCoilDuct || from.ordinal() != TileDynamoSteam.this.facing) {
                        if (TileDynamoSteam.this.augmentTurbine) {
                            if (resource.getFluid() == TFFluids.fluidSteam) {
                                return TileDynamoSteam.this.tank.fill(resource, doFill);
                            }
                            return 0;
                        }
                        else if (resource.getFluid() == FluidRegistry.WATER) {
                            return TileDynamoSteam.this.tank.fill(resource, doFill);
                        }
                    }
                    return 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (from == null || TileDynamoSteam.this.augmentCoilDuct || from.ordinal() != TileDynamoSteam.this.facing) {
                        return TileDynamoSteam.this.tank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (from == null || TileDynamoSteam.this.augmentCoilDuct || from.ordinal() != TileDynamoSteam.this.facing) {
                        return TileDynamoSteam.this.tank.drain(maxDrain, doDrain);
                    }
                    return null;
                }
            });
        }
        return super.getCapability(capability, from);
    }
    
    static {
        ENERGY_CONFIG = new EnergyConfig();
        VALID_AUGMENTS = new HashSet<String>();
        TileDynamoSteam.enable = true;
        TileDynamoSteam.basePower = 40;
        TileDynamoSteam.fluidAmount = 100;
    }
}
