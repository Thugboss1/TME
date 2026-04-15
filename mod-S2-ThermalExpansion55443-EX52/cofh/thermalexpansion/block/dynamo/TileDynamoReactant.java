// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.dynamo;

import javax.annotation.Nullable;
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
import cofh.thermalexpansion.gui.container.dynamo.ContainerDynamoReactant;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.dynamo.GuiDynamoReactant;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.render.TextureHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.dynamo.ReactantManager;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.Collection;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.fluid.FluidTankCore;
import java.util.HashSet;
import cofh.core.util.core.EnergyConfig;

public class TileDynamoReactant extends TileDynamoBase
{
    protected static final EnergyConfig ENERGY_CONFIG;
    protected static final HashSet<String> VALID_AUGMENTS;
    public static boolean enable;
    public static int basePower;
    public static int fluidAmount;
    private FluidTankCore tank;
    private FluidStack renderFluid;
    public boolean augmentElemental;
    
    public static void initialize() {
        TileDynamoReactant.VALID_AUGMENTS.addAll((Collection<?>)TileDynamoReactant.VALID_AUGMENTS_BASE);
        TileDynamoReactant.VALID_AUGMENTS.add("dynamoReactantElemental");
        GameRegistry.registerTileEntity((Class)TileDynamoReactant.class, "thermalexpansion:dynamo_reactant");
        config();
    }
    
    public static void config() {
        final String category = "Dynamo.Reactant";
        TileDynamoReactant.enable = ThermalExpansion.CONFIG.get(category, "Enable", true);
        final String comment = "Adjust this value to change the Energy generation (in RF/t) for a Reactant Dynamo. This base value will scale with block level and Augments.";
        TileDynamoReactant.basePower = ThermalExpansion.CONFIG.getConfiguration().getInt("BasePower", category, TileDynamoReactant.basePower, 10, 1000, comment);
        TileDynamoReactant.ENERGY_CONFIG.setDefaultParams(TileDynamoReactant.basePower, TileDynamoReactant.smallStorage);
    }
    
    public TileDynamoReactant() {
        this.tank = new FluidTankCore(4000);
        this.renderFluid = new FluidStack(FluidRegistry.LAVA, 1000);
        Arrays.fill(this.inventory = new ItemStack[1], ItemStack.field_190927_a);
    }
    
    protected String getTileName() {
        return "tile.thermalexpansion.dynamo.reactant.name";
    }
    
    @Override
    protected EnergyConfig getEnergyConfig() {
        return TileDynamoReactant.ENERGY_CONFIG;
    }
    
    @Override
    protected HashSet<String> getValidAugments() {
        return TileDynamoReactant.VALID_AUGMENTS;
    }
    
    @Override
    protected boolean canStart() {
        return this.fuelRF > 0 || (this.inventory[0] != null && this.tank.getFluidAmount() >= TileDynamoReactant.fluidAmount && (!this.augmentElemental || (ReactantManager.validReactantElemental(this.inventory[0]) && ReactantManager.validFluidElemental(this.tank.getFluid()))) && ReactantManager.reactionExists(this.inventory[0], this.tank.getFluid()));
    }
    
    @Override
    protected void processStart() {
        final ReactantManager.Reaction reaction = ReactantManager.getReaction(this.inventory[0], this.tank.getFluid());
        this.maxFuelRF = reaction.getEnergy() * this.energyMod / 100;
        this.fuelRF += this.maxFuelRF;
        this.inventory[0] = ItemHelper.consumeItem(this.inventory[0]);
        this.tank.drain(TileDynamoReactant.fluidAmount, true);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getBaseUnderlayTexture() {
        return TextureHelper.getTexture(this.renderFluid.getFluid().getStill());
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiDynamoReactant(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerDynamoReactant(inventory, (TileEntity)this);
    }
    
    @Override
    public int getScaledDuration(final int scale) {
        if (this.maxFuelRF <= 0) {
            this.maxFuelRF = Math.max(this.fuelRF, ReactantManager.DEFAULT_ENERGY);
        }
        return this.fuelRF * scale / this.maxFuelRF;
    }
    
    @Override
    public FluidTankCore getTank(final int tankIndex) {
        return this.tank;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.maxFuelRF = nbt.func_74762_e("FuelMax");
        this.tank.readFromNBT(nbt);
        if (this.maxFuelRF <= 0) {
            this.maxFuelRF = Math.max(this.fuelRF, ReactantManager.DEFAULT_ENERGY);
        }
        if (!ReactantManager.validFluid(this.tank.getFluid())) {
            this.tank.setFluid((FluidStack)null);
        }
        if (this.tank.getFluid() != null) {
            this.renderFluid = this.tank.getFluid();
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("FuelMax", this.maxFuelRF);
        this.tank.writeToNBT(nbt);
        return nbt;
    }
    
    @Override
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addInt(this.maxFuelRF);
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    @Override
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    @Override
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.maxFuelRF = payload.getInt();
        this.tank.setFluid(payload.getFluidStack());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        final FluidStack tempRender = payload.getFluidStack();
        if (tempRender == null) {
            this.renderFluid = new FluidStack(FluidRegistry.LAVA, 1000);
        }
        else {
            this.renderFluid = tempRender;
        }
    }
    
    @Override
    protected void preAugmentInstall() {
        super.preAugmentInstall();
        this.augmentElemental = false;
    }
    
    @Override
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if (!this.augmentElemental && "dynamoReactantElemental".equals(id)) {
            this.augmentElemental = true;
            this.hasModeAugment = true;
            this.energyConfig.setDefaultParams(this.energyConfig.maxPower + 4 * this.getBasePower(this.level), TileDynamoReactant.smallStorage);
            this.energyMod += 25;
            return true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return this.augmentElemental ? ReactantManager.validReactantElemental(stack) : ReactantManager.validReactant(stack);
    }
    
    @Override
    public int[] func_180463_a(final EnumFacing side) {
        return (side.ordinal() != this.facing || this.augmentCoilDuct) ? CoreProps.SINGLE_INVENTORY : CoreProps.EMPTY_INVENTORY;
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
                    return (IFluidTankProperties[])FluidTankProperties.convert(new FluidTankInfo[] { TileDynamoReactant.this.tank.getInfo() });
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    if (from == null || TileDynamoReactant.this.augmentCoilDuct || from.ordinal() != TileDynamoReactant.this.facing) {
                        if (TileDynamoReactant.this.augmentElemental) {
                            if (ReactantManager.validFluidElemental(resource)) {
                                return TileDynamoReactant.this.tank.fill(resource, doFill);
                            }
                            return 0;
                        }
                        else if (ReactantManager.validFluid(resource)) {
                            return TileDynamoReactant.this.tank.fill(resource, doFill);
                        }
                    }
                    return 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (from == null || TileDynamoReactant.this.augmentCoilDuct || from.ordinal() != TileDynamoReactant.this.facing) {
                        return TileDynamoReactant.this.tank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (from == null || TileDynamoReactant.this.augmentCoilDuct || from.ordinal() != TileDynamoReactant.this.facing) {
                        return TileDynamoReactant.this.tank.drain(maxDrain, doDrain);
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
        TileDynamoReactant.enable = true;
        TileDynamoReactant.basePower = 40;
        TileDynamoReactant.fluidAmount = 100;
    }
}
