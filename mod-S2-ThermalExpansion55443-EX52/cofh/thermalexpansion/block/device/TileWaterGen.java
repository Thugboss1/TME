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
import cofh.thermalexpansion.init.TESounds;
import cofh.thermalexpansion.init.TEProps;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.util.helpers.RenderHelper;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.gui.container.ContainerTileAugmentable;
import cofh.thermalexpansion.gui.client.device.GuiWaterGen;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.FluidHelper;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.core.util.helpers.MathHelper;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import cofh.core.fluid.FluidTankCore;
import net.minecraft.util.ITickable;

public class TileWaterGen extends TileDeviceBase implements ITickable
{
    private static final int TYPE;
    private static final int TIME_CONSTANT = 40;
    private static int genRate;
    private static int genRatePassive;
    private static boolean infiniteSource;
    private static boolean passiveGen;
    private static boolean biomeRestriction;
    private int targetWater;
    private int outputTracker;
    private boolean inNether;
    private boolean inBiome;
    private FluidTankCore tank;
    private int offset;
    
    public static void initialize() {
        TileWaterGen.SIDE_CONFIGS[TileWaterGen.TYPE] = new SideConfig();
        TileWaterGen.SIDE_CONFIGS[TileWaterGen.TYPE].numConfig = 2;
        TileWaterGen.SIDE_CONFIGS[TileWaterGen.TYPE].slotGroups = new int[][] { new int[0], new int[0] };
        TileWaterGen.SIDE_CONFIGS[TileWaterGen.TYPE].sideTypes = new int[] { 0, 4 };
        TileWaterGen.SIDE_CONFIGS[TileWaterGen.TYPE].defaultSides = new byte[] { 0, 1, 0, 0, 0, 0 };
        TileWaterGen.SLOT_CONFIGS[TileWaterGen.TYPE] = new SlotConfig();
        TileWaterGen.SLOT_CONFIGS[TileWaterGen.TYPE].allowInsertionSlot = new boolean[0];
        TileWaterGen.SLOT_CONFIGS[TileWaterGen.TYPE].allowExtractionSlot = new boolean[0];
        GameRegistry.registerTileEntity((Class)TileWaterGen.class, "thermalexpansion:device_water_gen");
        config();
    }
    
    public static void config() {
        final String category = "Device.WaterGen";
        BlockDevice.enable[TileWaterGen.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
        String comment = "If TRUE, the Aqueous Accumulator will act as an Infinite Source and will also function in the Nether.";
        TileWaterGen.infiniteSource = ThermalExpansion.CONFIG.get(category, "Infinite", TileWaterGen.infiniteSource, comment);
        comment = "If TRUE, the Aqueous Accumulator will produce water very slowly even without adjacent source blocks.";
        TileWaterGen.passiveGen = ThermalExpansion.CONFIG.get(category, "PassiveGeneration", TileWaterGen.passiveGen, comment);
    }
    
    public TileWaterGen() {
        this.targetWater = -1;
        this.tank = new FluidTankCore(8000);
        this.offset = MathHelper.RANDOM.nextInt(40);
        this.tank.setLock(FluidRegistry.WATER);
        if (TileWaterGen.infiniteSource) {
            this.tank.modifyFluidStored(this.tank.getCapacity());
        }
        this.hasAutoOutput = true;
        this.enableAutoOutput = true;
    }
    
    public int getType() {
        return TileWaterGen.TYPE;
    }
    
    public void onNeighborBlockChange() {
        super.onNeighborBlockChange();
        this.updateValidity();
    }
    
    public void func_73660_a() {
        if (!this.timeCheckOffset()) {
            return;
        }
        final boolean curActive = this.isActive;
        if (this.isActive) {
            if (!TileWaterGen.infiniteSource) {
                if (this.targetWater >= 2) {
                    this.tank.modifyFluidStored(TileWaterGen.genRate * (this.targetWater - 1));
                }
                else if (this.field_145850_b.func_72896_J() && this.field_145850_b.func_175678_i(this.func_174877_v())) {
                    this.tank.modifyFluidStored(TileWaterGen.genRate);
                }
                else if (TileWaterGen.passiveGen) {
                    this.tank.modifyFluidStored(TileWaterGen.genRatePassive);
                }
            }
            if (!this.redstoneControlOrDisable()) {
                this.isActive = false;
            }
        }
        else if (this.redstoneControlOrDisable() && !this.inNether) {
            this.isActive = true;
        }
        if (this.targetWater < 0) {
            this.updateValidity();
        }
        this.transferOutput();
        this.updateIfChanged(curActive);
    }
    
    protected void updateValidity() {
        this.inNether = (BiomeDictionary.hasType(this.field_145850_b.func_180494_b(this.field_174879_c), BiomeDictionary.Type.NETHER) && !TileWaterGen.infiniteSource);
        this.targetWater = 0;
        if (isWater(this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()))) {
            ++this.targetWater;
        }
        if (isWater(this.field_145850_b.func_180495_p(this.field_174879_c.func_177984_a()))) {
            ++this.targetWater;
        }
        if (isWater(this.field_145850_b.func_180495_p(this.field_174879_c.func_177976_e()))) {
            ++this.targetWater;
        }
        if (isWater(this.field_145850_b.func_180495_p(this.field_174879_c.func_177974_f()))) {
            ++this.targetWater;
        }
        if (isWater(this.field_145850_b.func_180495_p(this.field_174879_c.func_177978_c()))) {
            ++this.targetWater;
        }
        if (isWater(this.field_145850_b.func_180495_p(this.field_174879_c.func_177968_d()))) {
            ++this.targetWater;
        }
    }
    
    protected void transferOutput() {
        if (!this.getTransferOut() || this.tank.getFluidAmount() <= 0) {
            return;
        }
        final FluidStack output = new FluidStack(this.tank.getFluid(), this.tank.getFluidAmount());
        for (int i = this.outputTracker + 1; i <= this.outputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]])) {
                final int toDrain = FluidHelper.insertFluidIntoAdjacentFluidHandler((TileEntity)this, EnumFacing.field_82609_l[side], output, true);
                if (toDrain > 0) {
                    this.tank.drain(toDrain, !TileWaterGen.infiniteSource);
                    this.outputTracker = side;
                    break;
                }
            }
        }
    }
    
    protected static boolean isWater(final IBlockState state) {
        return (state.func_177230_c() == Blocks.field_150355_j || state.func_177230_c() == Blocks.field_150358_i) && (int)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0;
    }
    
    protected boolean timeCheckOffset() {
        return (this.field_145850_b.func_82737_E() + this.offset) % 40L == 0L;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiWaterGen(inventory, (TileEntity)this);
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
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.inNether = nbt.func_74767_n("Hell");
        this.targetWater = nbt.func_74762_e("Sources");
        this.outputTracker = nbt.func_74762_e("TrackOut");
        this.tank.readFromNBT(nbt);
        if (TileWaterGen.infiniteSource) {
            this.tank.modifyFluidStored(this.tank.getCapacity());
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74757_a("Hell", this.inNether);
        nbt.func_74768_a("Sources", this.targetWater);
        nbt.func_74768_a("TrackOut", this.outputTracker);
        this.tank.writeToNBT(nbt);
        return nbt;
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.tank.setFluid(payload.getFluidStack());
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
            return (side != this.facing) ? TETextures.DEVICE_SIDE : (this.isActive ? RenderHelper.getFluidTexture(FluidRegistry.WATER) : TETextures.DEVICE_FACE[TileWaterGen.TYPE]);
        }
        else {
            if (side < 6) {
                return (side != this.facing) ? TETextures.CONFIG[this.sideConfig.sideTypes[this.sideCache[side]]] : (this.isActive ? TETextures.DEVICE_ACTIVE[TileWaterGen.TYPE] : TETextures.DEVICE_FACE[TileWaterGen.TYPE]);
            }
            return TETextures.DEVICE_SIDE;
        }
    }
    
    @Override
    public int getColorMask(final BlockRenderLayer layer, final EnumFacing side) {
        return (layer == BlockRenderLayer.SOLID && side.ordinal() == this.facing && this.isActive) ? (FluidRegistry.WATER.getColor() << 8 | 0xFF) : super.getColorMask(layer, side);
    }
    
    public SoundEvent getSoundEvent() {
        return TEProps.enableSounds ? TESounds.deviceWaterGen : null;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankInfo info = TileWaterGen.this.tank.getInfo();
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info.fluid, info.capacity, false, true) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    return 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileWaterGen.this.sideConfig.sideTypes[TileWaterGen.this.sideCache[from.ordinal()]])) {
                        return TileWaterGen.infiniteSource ? resource : TileWaterGen.this.tank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileWaterGen.this.sideConfig.sideTypes[TileWaterGen.this.sideCache[from.ordinal()]])) {
                        return TileWaterGen.infiniteSource ? new FluidStack(TileWaterGen.this.tank.getFluid(), maxDrain) : TileWaterGen.this.tank.drain(maxDrain, doDrain);
                    }
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TYPE = BlockDevice.Type.WATER_GEN.getMetadata();
        TileWaterGen.genRate = 4000;
        TileWaterGen.genRatePassive = 80;
        TileWaterGen.infiniteSource = false;
        TileWaterGen.passiveGen = false;
        TileWaterGen.biomeRestriction = false;
    }
}
