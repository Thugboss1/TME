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
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.device.ContainerXpCollector;
import cofh.thermalexpansion.gui.client.device.GuiXpCollector;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.util.managers.device.XpCollectorManager;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.EntitySelectors;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.EnumFacing;
import cofh.thermalfoundation.init.TFFluids;
import cofh.core.util.helpers.MathHelper;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import cofh.core.fluid.FluidTankCore;
import net.minecraft.util.ITickable;

public class TileXpCollector extends TileDeviceBase implements ITickable
{
    private static final int TYPE;
    private static int radius;
    private static final int TIME_CONSTANT = 16;
    private int inputTracker;
    private int outputTracker;
    private int xpBuffer;
    private int maxBoostXp;
    private int boostXp;
    private int boostFactor;
    private FluidTankCore tank;
    private int offset;
    private boolean forcedCycle;
    
    public static void initialize() {
        TileXpCollector.SIDE_CONFIGS[TileXpCollector.TYPE] = new SideConfig();
        TileXpCollector.SIDE_CONFIGS[TileXpCollector.TYPE].numConfig = 5;
        TileXpCollector.SIDE_CONFIGS[TileXpCollector.TYPE].slotGroups = new int[][] { new int[0], { 0 }, new int[0], { 0 }, { 0 } };
        TileXpCollector.SIDE_CONFIGS[TileXpCollector.TYPE].sideTypes = new int[] { 0, 1, 4, 7, 8 };
        TileXpCollector.SIDE_CONFIGS[TileXpCollector.TYPE].defaultSides = new byte[] { 1, 1, 2, 2, 2, 2 };
        TileXpCollector.SLOT_CONFIGS[TileXpCollector.TYPE] = new SlotConfig();
        TileXpCollector.SLOT_CONFIGS[TileXpCollector.TYPE].allowInsertionSlot = new boolean[] { true };
        TileXpCollector.SLOT_CONFIGS[TileXpCollector.TYPE].allowExtractionSlot = new boolean[] { false };
        TileXpCollector.LIGHT_VALUES[TileXpCollector.TYPE] = 2;
        GameRegistry.registerTileEntity((Class)TileXpCollector.class, "thermalexpansion:device_xp_collector");
        config();
    }
    
    public static void config() {
        final String category = "Device.XpCollector";
        BlockDevice.enable[TileXpCollector.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
        final String comment = "Adjust this value to change the capture radius for the Insightful Condenser.";
        TileXpCollector.radius = ThermalExpansion.CONFIG.getConfiguration().getInt("Radius", category, TileXpCollector.radius, 2, 16, comment);
    }
    
    public TileXpCollector() {
        this.tank = new FluidTankCore(8000);
        Arrays.fill(this.inventory = new ItemStack[1], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
        this.offset = MathHelper.RANDOM.nextInt(16);
        this.tank.setLock(TFFluids.fluidExperience);
        this.hasAutoInput = true;
        this.hasAutoOutput = true;
        this.enableAutoInput = true;
        this.enableAutoOutput = true;
    }
    
    public int getType() {
        return TileXpCollector.TYPE;
    }
    
    @Override
    public void onRedstoneUpdate() {
        final boolean curActive = this.isActive;
        this.isActive = this.redstoneControlOrDisable();
        if (this.isActive && !curActive && !this.forcedCycle) {
            this.collectXpOrbs();
            this.offset = (int)(16L - this.field_145850_b.func_82737_E() % 16L);
            this.forcedCycle = true;
        }
        this.updateIfChanged(curActive);
    }
    
    public void func_73660_a() {
        if (!this.timeCheckOffset()) {
            return;
        }
        this.forcedCycle = false;
        this.convertXp();
        this.transferOutputFluid();
        this.transferInput();
        final boolean curActive = this.isActive;
        if (this.isActive) {
            if (this.xpBuffer <= 0) {
                this.collectXpOrbs();
            }
            if (!this.redstoneControlOrDisable()) {
                this.isActive = false;
            }
        }
        else if (this.redstoneControlOrDisable()) {
            this.isActive = true;
        }
        this.updateIfChanged(curActive);
    }
    
    protected void transferInput() {
        if (!this.getTransferIn()) {
            return;
        }
        for (int i = this.inputTracker + 1; i <= this.inputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.extractItem(0, TileXpCollector.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.inputTracker = side;
                break;
            }
        }
    }
    
    protected void transferOutputFluid() {
        if (!this.getTransferOut() || this.tank.getFluidAmount() <= 0) {
            return;
        }
        final FluidStack output = new FluidStack(this.tank.getFluid(), Math.min(this.tank.getFluidAmount(), this.tank.getCapacity()));
        for (int i = this.outputTracker + 1; i <= this.outputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]])) {
                final int toDrain = FluidHelper.insertFluidIntoAdjacentFluidHandler((TileEntity)this, EnumFacing.field_82609_l[side], output, true);
                if (toDrain > 0) {
                    this.tank.drain(toDrain, true);
                    this.outputTracker = side;
                    break;
                }
            }
        }
    }
    
    protected void collectXpOrbs() {
        final AxisAlignedBB area = new AxisAlignedBB(this.field_174879_c.func_177982_a(-TileXpCollector.radius, -TileXpCollector.radius, -TileXpCollector.radius), this.field_174879_c.func_177982_a(1 + TileXpCollector.radius, 1 + TileXpCollector.radius, 1 + TileXpCollector.radius));
        final List<EntityXPOrb> xpOrbs = this.field_145850_b.func_175647_a((Class)EntityXPOrb.class, area, EntitySelectors.field_94557_a);
        for (final EntityXPOrb orb : xpOrbs) {
            this.xpBuffer += orb.func_70526_d();
            orb.func_70106_y();
        }
    }
    
    protected void collectMachineXp() {
    }
    
    protected void convertXp() {
        if (this.boostXp <= 0 && XpCollectorManager.getCatalystFactor(this.inventory[0]) > 0) {
            this.boostXp = XpCollectorManager.getCatalystXp(this.inventory[0]);
            this.boostFactor = XpCollectorManager.getCatalystFactor(this.inventory[0]);
            this.inventory[0].func_190918_g(1);
            if (this.inventory[0].func_190916_E() <= 0) {
                this.inventory[0] = ItemStack.field_190927_a;
            }
        }
        final int conversion = 20 * (100 + this.boostFactor) / 100;
        int toConvert;
        if (this.xpBuffer * conversion <= this.tank.getSpace()) {
            toConvert = this.xpBuffer;
            this.tank.modifyFluidStored(this.xpBuffer * conversion);
            this.xpBuffer = 0;
        }
        else {
            toConvert = this.tank.getSpace() / conversion;
            this.tank.modifyFluidStored(this.tank.getSpace());
            this.xpBuffer -= toConvert;
        }
        this.boostXp -= toConvert * this.boostFactor / 100;
        if (this.boostXp <= 0) {
            this.boostXp = 0;
            this.boostFactor = 0;
        }
    }
    
    protected boolean timeCheckOffset() {
        return (this.field_145850_b.func_82737_E() + this.offset) % 16L == 0L;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiXpCollector(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerXpCollector(inventory, (TileEntity)this);
    }
    
    public FluidTankCore getTank() {
        return this.tank;
    }
    
    public FluidStack getTankFluid() {
        return this.tank.getFluid();
    }
    
    public int getScaledSpeed(final int scale) {
        if (this.maxBoostXp <= 0) {
            this.maxBoostXp = Math.max(this.boostXp, 100);
        }
        return this.boostXp * scale / this.maxBoostXp;
    }
    
    public int getBoostFactor() {
        return this.boostFactor;
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.inputTracker = nbt.func_74762_e("TrackIn");
        this.outputTracker = nbt.func_74762_e("TrackOut");
        this.tank.readFromNBT(nbt);
        this.boostFactor = nbt.func_74762_e("BoostFactor");
        this.boostXp = nbt.func_74762_e("BoostXp");
        this.maxBoostXp = nbt.func_74762_e("BoostXpMax");
        if (this.maxBoostXp <= 0) {
            this.maxBoostXp = Math.max(this.boostXp, 100);
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackIn", this.inputTracker);
        nbt.func_74768_a("TrackOut", this.outputTracker);
        this.tank.writeToNBT(nbt);
        nbt.func_74768_a("BoostFactor", this.boostFactor);
        nbt.func_74768_a("BoostXp", this.boostXp);
        nbt.func_74768_a("BoostXpMax", this.maxBoostXp);
        return nbt;
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addInt(this.boostXp);
        payload.addInt(this.boostFactor);
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.boostXp = payload.getInt();
        this.boostFactor = payload.getInt();
        this.tank.setFluid(payload.getFluidStack());
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return XpCollectorManager.getCatalystFactor(stack) > 0;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankInfo info = TileXpCollector.this.tank.getInfo();
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info.fluid, info.capacity, false, true) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    return 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileXpCollector.this.sideConfig.sideTypes[TileXpCollector.this.sideCache[from.ordinal()]])) {
                        return TileXpCollector.this.tank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileXpCollector.this.sideConfig.sideTypes[TileXpCollector.this.sideCache[from.ordinal()]])) {
                        return TileXpCollector.this.tank.drain(maxDrain, doDrain);
                    }
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TYPE = BlockDevice.Type.XP_COLLECTOR.getMetadata();
        TileXpCollector.radius = 5;
    }
}
