// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.BlockRenderLayer;
import cofh.core.util.helpers.RenderHelper;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.gui.container.ContainerTileAugmentable;
import cofh.thermalexpansion.gui.client.device.GuiHeatSink;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.BlockHelper;
import cofh.thermalexpansion.util.managers.device.CoolantManager;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.fluid.FluidTankCore;
import cofh.api.core.IAccelerable;
import net.minecraft.util.ITickable;

public class TileHeatSink extends TileDeviceBase implements ITickable
{
    private static final int TYPE;
    public static int fluidAmount;
    public static final int USE_FACTOR = 5;
    private boolean cached;
    private IAccelerable[] accelerables;
    private FluidTankCore tank;
    private FluidStack renderFluid;
    private int coolantRF;
    private int coolantFactor;
    
    public static void initialize() {
        TileHeatSink.SIDE_CONFIGS[TileHeatSink.TYPE] = new SideConfig();
        TileHeatSink.SIDE_CONFIGS[TileHeatSink.TYPE].numConfig = 2;
        TileHeatSink.SIDE_CONFIGS[TileHeatSink.TYPE].slotGroups = new int[][] { new int[0], new int[0] };
        TileHeatSink.SIDE_CONFIGS[TileHeatSink.TYPE].sideTypes = new int[] { 0, 1 };
        TileHeatSink.SIDE_CONFIGS[TileHeatSink.TYPE].defaultSides = new byte[] { 0, 1, 1, 1, 1, 1 };
        TileHeatSink.SLOT_CONFIGS[TileHeatSink.TYPE] = new SlotConfig();
        TileHeatSink.SLOT_CONFIGS[TileHeatSink.TYPE].allowInsertionSlot = new boolean[0];
        TileHeatSink.SLOT_CONFIGS[TileHeatSink.TYPE].allowExtractionSlot = new boolean[0];
        TileHeatSink.LIGHT_VALUES[TileHeatSink.TYPE] = 3;
        GameRegistry.registerTileEntity((Class)TileHeatSink.class, "thermalexpansion:device_heat_sink");
        config();
    }
    
    public static void config() {
        final String category = "Device.HeatSink";
        BlockDevice.enable[TileHeatSink.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
    }
    
    public TileHeatSink() {
        this.accelerables = new IAccelerable[6];
        this.tank = new FluidTankCore(4000);
        this.renderFluid = new FluidStack(FluidRegistry.WATER, 0);
        this.coolantFactor = 20;
    }
    
    public int getType() {
        return TileHeatSink.TYPE;
    }
    
    public void onNeighborBlockChange() {
        super.onNeighborBlockChange();
        this.updateAdjacentHandlers();
    }
    
    public void func_73660_a() {
        final boolean curActive = this.isActive;
        if (this.isActive) {
            if (this.coolantRF <= 0) {
                if (this.tank.getFluidAmount() >= TileHeatSink.fluidAmount) {
                    final String prevID = this.renderFluid.getFluid().getName();
                    this.coolantRF += CoolantManager.getCoolantRF100mB(this.tank.getFluid());
                    this.coolantFactor = CoolantManager.getCoolantFactor(this.tank.getFluid());
                    if (!prevID.equals(this.renderFluid.getFluid().getName())) {
                        this.sendFluidPacket();
                    }
                    this.tank.drain(TileHeatSink.fluidAmount, true);
                    if (this.field_145850_b.field_73012_v.nextInt(100) < this.coolantFactor) {
                        this.updateAccelerables();
                    }
                }
                else {
                    this.isActive = false;
                }
            }
            else if (this.field_145850_b.field_73012_v.nextInt(100) < this.coolantFactor) {
                this.updateAccelerables();
            }
            if (!this.redstoneControlOrDisable()) {
                this.isActive = false;
            }
        }
        else if (this.redstoneControlOrDisable() && this.canStart()) {
            this.isActive = true;
        }
        if (!this.cached) {
            this.updateAdjacentHandlers();
        }
        this.updateIfChanged(curActive);
    }
    
    protected void updateAdjacentHandlers() {
        for (int i = 0; i < 6; ++i) {
            this.accelerables[i] = null;
            final TileEntity tile = BlockHelper.getAdjacentTileEntity((TileEntity)this, i);
            if (tile instanceof IAccelerable) {
                this.accelerables[i] = (IAccelerable)tile;
            }
        }
        this.cached = true;
    }
    
    protected boolean canStart() {
        return this.coolantRF > 0 || this.tank.getFluidAmount() >= TileHeatSink.fluidAmount;
    }
    
    protected void updateAccelerables() {
        for (int i = 0; i < 6; ++i) {
            if (this.accelerables[i] != null) {
                this.coolantRF -= 5 * this.accelerables[i].updateAccelerable();
            }
        }
    }
    
    public int getScaledSpeed(final int scale) {
        return this.isActive ? 16 : 0;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiHeatSink(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerTileAugmentable(inventory, (TileEntity)this);
    }
    
    public FluidTankCore getTank() {
        return this.tank;
    }
    
    public FluidStack getTankFluid() {
        return this.tank.getFluid();
    }
    
    public int getCoolantRF() {
        return this.coolantRF;
    }
    
    public int getCoolantFactor() {
        return this.coolantFactor;
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.coolantRF = nbt.func_74762_e("Coolant");
        this.coolantFactor = nbt.func_74762_e("CoolantFactor");
        this.tank.readFromNBT(nbt);
        if (!CoolantManager.isValidCoolant(this.tank.getFluid())) {
            this.tank.setFluid((FluidStack)null);
        }
        if (this.coolantFactor <= 0) {
            this.coolantFactor = 20;
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("Coolant", this.coolantRF);
        nbt.func_74768_a("CoolantFactor", this.coolantFactor);
        this.tank.writeToNBT(nbt);
        return nbt;
    }
    
    public PacketBase getFluidPacket() {
        final PacketBase payload = super.getFluidPacket();
        payload.addFluidStack(this.renderFluid);
        return payload;
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addInt(this.coolantRF);
        payload.addInt(this.coolantFactor);
        if (this.tank.getFluid() == null) {
            payload.addFluidStack(this.renderFluid);
        }
        else {
            payload.addFluidStack(this.tank.getFluid());
        }
        return payload;
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        if (this.tank.getFluid() == null) {
            payload.addFluidStack(this.renderFluid);
        }
        else {
            payload.addFluidStack(this.tank.getFluid());
        }
        return payload;
    }
    
    protected void handleFluidPacket(final PacketBase payload) {
        super.handleFluidPacket(payload);
        this.renderFluid = payload.getFluidStack();
        this.callBlockUpdate();
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.coolantRF = payload.getInt();
        this.coolantFactor = payload.getInt();
        this.tank.setFluid(payload.getFluidStack());
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.renderFluid = payload.getFluidStack();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getTexture(final int side, final int pass) {
        if (pass == 0) {
            if (side == 0) {
                return TETextures.DEVICE_BOTTOM;
            }
            if (side == 1) {
                return TETextures.DEVICE_TOP;
            }
            return (side != this.facing) ? TETextures.DEVICE_SIDE : (this.isActive ? RenderHelper.getFluidTexture(this.renderFluid) : TETextures.DEVICE_FACE[TileHeatSink.TYPE]);
        }
        else {
            if (side < 6) {
                return (side != this.facing) ? TETextures.CONFIG[this.sideConfig.sideTypes[this.sideCache[side]]] : (this.isActive ? TETextures.DEVICE_ACTIVE[TileHeatSink.TYPE] : TETextures.DEVICE_FACE[TileHeatSink.TYPE]);
            }
            return TETextures.DEVICE_SIDE;
        }
    }
    
    @Override
    public boolean hasFluidUnderlay() {
        return true;
    }
    
    @Override
    public FluidStack getRenderFluid() {
        return this.renderFluid;
    }
    
    @Override
    public int getColorMask(final BlockRenderLayer layer, final EnumFacing side) {
        return (layer == BlockRenderLayer.SOLID && side.ordinal() == this.facing && this.isActive) ? (this.renderFluid.getFluid().getColor(this.renderFluid) << 8 | 0xFF) : super.getColorMask(layer, side);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankInfo info = TileHeatSink.this.tank.getInfo();
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info.fluid, info.capacity, true, true) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    if (CoolantManager.isValidCoolant(resource) && (from == null || SideConfig.allowInsertion(TileHeatSink.this.sideConfig.sideTypes[TileHeatSink.this.sideCache[from.ordinal()]]))) {
                        return TileHeatSink.this.tank.fill(resource, doFill);
                    }
                    return 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileHeatSink.this.sideConfig.sideTypes[TileHeatSink.this.sideCache[from.ordinal()]])) {
                        return TileHeatSink.this.tank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileHeatSink.this.sideConfig.sideTypes[TileHeatSink.this.sideCache[from.ordinal()]])) {
                        return TileHeatSink.this.tank.drain(maxDrain, doDrain);
                    }
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TYPE = BlockDevice.Type.HEAT_SINK.getMetadata();
        TileHeatSink.fluidAmount = 100;
    }
}
