// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.machine;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import cofh.core.util.helpers.RenderHelper;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.util.helpers.AugmentHelper;
import cofh.core.util.helpers.ServerHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalexpansion.gui.container.machine.ContainerExtruder;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.machine.GuiExtruder;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.ItemHelper;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalexpansion.util.managers.machine.ExtruderManager;
import java.util.Arrays;
import cofh.core.util.core.EnergyConfig;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.HashSet;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import cofh.core.fluid.FluidTankCore;
import net.minecraft.item.ItemStack;
import cofh.core.gui.container.ICustomInventory;

public class TileExtruder extends TileMachineBase implements ICustomInventory
{
    private static final int TYPE;
    public static int basePower;
    private ItemStack[] outputItem;
    private int outputTracker;
    private int index;
    private byte direction;
    private FluidTankCore hotTank;
    private FluidTankCore coldTank;
    protected boolean augmentNoWater;
    protected boolean augmentSedimentary;
    protected boolean flagNoWater;
    protected boolean flagSedimentary;
    
    public static void initialize() {
        TileExtruder.SIDE_CONFIGS[TileExtruder.TYPE] = new SideConfig();
        TileExtruder.SIDE_CONFIGS[TileExtruder.TYPE].numConfig = 5;
        TileExtruder.SIDE_CONFIGS[TileExtruder.TYPE].slotGroups = new int[][] { new int[0], new int[0], { 0 }, { 0 }, { 0 } };
        TileExtruder.SIDE_CONFIGS[TileExtruder.TYPE].sideTypes = new int[] { 0, 1, 4, 7, 8 };
        TileExtruder.SIDE_CONFIGS[TileExtruder.TYPE].defaultSides = new byte[] { 1, 1, 2, 2, 2, 2 };
        TileExtruder.ALT_SIDE_CONFIGS[TileExtruder.TYPE] = new SideConfig();
        TileExtruder.ALT_SIDE_CONFIGS[TileExtruder.TYPE].numConfig = 2;
        TileExtruder.ALT_SIDE_CONFIGS[TileExtruder.TYPE].slotGroups = new int[][] { new int[0], new int[0], { 0 }, { 0 }, { 0 } };
        TileExtruder.ALT_SIDE_CONFIGS[TileExtruder.TYPE].sideTypes = new int[] { 0, 7 };
        TileExtruder.ALT_SIDE_CONFIGS[TileExtruder.TYPE].defaultSides = new byte[] { 1, 1, 1, 1, 1, 1 };
        TileExtruder.SLOT_CONFIGS[TileExtruder.TYPE] = new SlotConfig();
        TileExtruder.SLOT_CONFIGS[TileExtruder.TYPE].allowInsertionSlot = new boolean[] { false, false };
        TileExtruder.SLOT_CONFIGS[TileExtruder.TYPE].allowExtractionSlot = new boolean[] { true, false };
        (TileExtruder.VALID_AUGMENTS[TileExtruder.TYPE] = new HashSet<String>()).add("machineExtruderNoWater");
        TileExtruder.VALID_AUGMENTS[TileExtruder.TYPE].add("machineExtruderSedimentary");
        TileExtruder.LIGHT_VALUES[TileExtruder.TYPE] = 14;
        GameRegistry.registerTileEntity((Class)TileExtruder.class, "thermalexpansion:machine_extruder");
        config();
    }
    
    public static void config() {
        final String category = "Machine.Extruder";
        BlockMachine.enable[TileExtruder.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
        final String comment = "Adjust this value to change the Energy consumption (in RF/t) for an Igneous Extruder. This base value will scale with block level and Augments.";
        TileExtruder.basePower = ThermalExpansion.CONFIG.getConfiguration().getInt("BasePower", category, TileExtruder.basePower, 10, 5000, comment);
        (TileExtruder.ENERGY_CONFIGS[TileExtruder.TYPE] = new EnergyConfig()).setDefaultParams(TileExtruder.basePower, TileExtruder.smallStorage);
    }
    
    public TileExtruder() {
        this.outputItem = new ItemStack[2];
        this.index = 0;
        this.direction = 0;
        this.hotTank = new FluidTankCore(4000);
        this.coldTank = new FluidTankCore(4000);
        Arrays.fill(this.inventory = new ItemStack[2], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
        this.outputItem[0] = ExtruderManager.getOutput(this.index, this.augmentSedimentary);
        this.outputItem[1] = this.outputItem[0].func_77946_l();
        this.hotTank.setLock(FluidRegistry.LAVA);
        this.coldTank.setLock(FluidRegistry.WATER);
    }
    
    public int getType() {
        return TileExtruder.TYPE;
    }
    
    @Override
    protected int getMaxInputSlot() {
        return -1;
    }
    
    @Override
    protected boolean canStart() {
        final ExtruderManager.ExtruderRecipe recipe = ExtruderManager.getRecipe(this.outputItem[0], this.augmentSedimentary);
        return recipe != null && this.hotTank.getFluidAmount() >= Math.max(recipe.getInputHot().amount, 1000) && (this.augmentNoWater || this.coldTank.getFluidAmount() >= Math.max(recipe.getInputCold().amount, 1000)) && this.energyStorage.getEnergyStored() > 0 && (this.inventory[0].func_190926_b() || (this.inventory[0].func_77969_a(this.outputItem[0]) && this.inventory[0].func_190916_E() + this.outputItem[0].func_190916_E() <= this.outputItem[0].func_77976_d()));
    }
    
    @Override
    protected boolean canFinish() {
        return this.processRem <= 0;
    }
    
    @Override
    protected void processStart() {
        this.processMax = ExtruderManager.getRecipe(this.outputItem[0], this.augmentSedimentary).getEnergy() * this.energyMod / 100;
        this.processRem = this.processMax;
        this.outputItem[1] = this.outputItem[0].func_77946_l();
    }
    
    @Override
    protected void processFinish() {
        final ExtruderManager.ExtruderRecipe recipe = ExtruderManager.getRecipe(this.outputItem[1], this.augmentSedimentary);
        if (recipe == null) {
            this.processOff();
            return;
        }
        final ItemStack output = recipe.getOutput();
        if (this.inventory[0].func_190926_b()) {
            this.inventory[0] = ItemHelper.cloneStack(output);
        }
        else {
            this.inventory[0].func_190917_f(output.func_190916_E());
        }
        this.hotTank.drain(recipe.getInputHot().amount, true);
        if (!this.augmentNoWater) {
            this.coldTank.drain(recipe.getInputCold().amount, true);
        }
        this.outputItem[1] = this.outputItem[0].func_77946_l();
    }
    
    @Override
    protected void transferOutput() {
        if (!this.getTransferOut()) {
            return;
        }
        if (this.inventory[0].func_190926_b()) {
            return;
        }
        for (int i = this.outputTracker + 1; i <= this.outputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.transferItem(0, TileExtruder.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.outputTracker = side;
                break;
            }
        }
    }
    
    protected boolean readPortableTagInternal(final EntityPlayer player, final NBTTagCompound tag) {
        if (!super.readPortableTagInternal(player, tag)) {
            return false;
        }
        if (tag.func_150297_b("OutputItem", 10)) {
            this.index = ExtruderManager.getIndex(new ItemStack(tag.func_74775_l("OutputItem")), this.augmentSedimentary);
            this.outputItem[0] = ExtruderManager.getOutput(this.index, this.augmentSedimentary);
            if (!this.isActive) {
                this.outputItem[1] = this.outputItem[0].func_77946_l();
            }
        }
        return true;
    }
    
    protected boolean writePortableTagInternal(final EntityPlayer player, final NBTTagCompound tag) {
        if (!super.writePortableTagInternal(player, tag)) {
            return false;
        }
        tag.func_74782_a("OutputItem", (NBTBase)this.outputItem[0].func_77955_b(new NBTTagCompound()));
        return true;
    }
    
    @Override
    protected void setLevelFlags() {
        super.setLevelFlags();
        this.hasAutoInput = false;
        this.enableAutoInput = false;
    }
    
    private void setOutput() {
        if (this.index >= ExtruderManager.getOutputListSize(this.augmentSedimentary)) {
            this.index = 0;
        }
        else if (this.index < 0) {
            this.index = ExtruderManager.getOutputListSize(this.augmentSedimentary) - 1;
        }
        this.outputItem[0] = ExtruderManager.getOutput(this.index, this.augmentSedimentary);
        if (!this.isActive) {
            this.outputItem[1] = this.outputItem[0].func_77946_l();
        }
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiExtruder(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerExtruder(inventory, (TileEntity)this);
    }
    
    public FluidTankCore getTank(final int tankIndex) {
        if (tankIndex == 0) {
            return this.hotTank;
        }
        return this.coldTank;
    }
    
    public FluidStack getTankFluid(final int tankIndex) {
        if (tankIndex == 0) {
            return this.hotTank.getFluid();
        }
        return this.coldTank.getFluid();
    }
    
    public boolean augmentNoWater() {
        return this.augmentNoWater && this.flagNoWater;
    }
    
    public void setMode(final byte direction) {
        this.direction = direction;
        this.sendModePacket();
        this.direction = 0;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.outputTracker = nbt.func_74762_e("TrackOut");
        this.augmentSedimentary = (nbt.func_74771_c("Mode") == 1);
        if (nbt.func_150297_b("OutputItem", 10)) {
            this.index = ExtruderManager.getIndex(new ItemStack(nbt.func_74775_l("OutputItem")), this.augmentSedimentary);
        }
        this.outputItem[0] = ExtruderManager.getOutput(this.index, this.augmentSedimentary);
        this.outputItem[1] = this.outputItem[0].func_77946_l();
        this.hotTank.readFromNBT(nbt.func_74775_l("HotTank"));
        this.coldTank.readFromNBT(nbt.func_74775_l("ColdTank"));
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackOut", this.outputTracker);
        nbt.func_74774_a("Mode", (byte)(byte)(this.augmentSedimentary ? 1 : 0));
        nbt.func_74782_a("OutputItem", (NBTBase)this.outputItem[0].func_77955_b(new NBTTagCompound()));
        nbt.func_74782_a("HotTank", (NBTBase)this.hotTank.writeToNBT(new NBTTagCompound()));
        nbt.func_74782_a("ColdTank", (NBTBase)this.coldTank.writeToNBT(new NBTTagCompound()));
        return nbt;
    }
    
    public PacketBase getModePacket() {
        final PacketBase payload = super.getModePacket();
        payload.addByte(this.direction);
        return payload;
    }
    
    protected void handleModePacket(final PacketBase payload) {
        super.handleModePacket(payload);
        this.direction = payload.getByte();
        this.index += this.direction;
        this.setOutput();
        this.direction = 0;
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addBool(this.augmentNoWater);
        payload.addBool(this.augmentSedimentary);
        return payload;
    }
    
    @Override
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addFluidStack(this.hotTank.getFluid());
        payload.addFluidStack(this.coldTank.getFluid());
        payload.addBool(this.augmentNoWater);
        payload.addBool(this.augmentSedimentary);
        return payload;
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.augmentNoWater = payload.getBool();
        this.augmentSedimentary = payload.getBool();
        this.flagNoWater = this.augmentNoWater;
        this.flagSedimentary = this.augmentSedimentary;
    }
    
    @Override
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.hotTank.setFluid(payload.getFluidStack());
        this.coldTank.setFluid(payload.getFluidStack());
        this.augmentNoWater = payload.getBool();
        this.augmentSedimentary = payload.getBool();
        this.flagNoWater = this.augmentNoWater;
        this.flagSedimentary = this.augmentSedimentary;
    }
    
    @Override
    protected void preAugmentInstall() {
        super.preAugmentInstall();
        if (this.field_145850_b != null && ServerHelper.isServerWorld(this.field_145850_b)) {
            this.flagNoWater = this.augmentNoWater;
            this.flagSedimentary = this.augmentSedimentary;
        }
        this.augmentNoWater = false;
        this.augmentSedimentary = false;
    }
    
    @Override
    protected void postAugmentInstall() {
        super.postAugmentInstall();
        if (!this.augmentNoWater && this.isActive && this.coldTank.getFluidAmount() < 1000) {
            this.processOff();
        }
        if (this.field_145850_b != null && this.flagSedimentary != this.augmentSedimentary) {
            this.processOff();
            this.index = 0;
            this.outputItem[0] = ExtruderManager.getOutput(this.index, this.augmentSedimentary);
            this.outputItem[1] = this.outputItem[0].func_77946_l();
        }
        if (this.field_145850_b != null && ServerHelper.isServerWorld(this.field_145850_b) && this.flagNoWater != this.augmentNoWater) {
            this.sendTilePacket(Side.CLIENT);
        }
    }
    
    @Override
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if (!this.augmentNoWater && "machineExtruderNoWater".equals(id)) {
            this.augmentNoWater = true;
            return this.hasModeAugment = true;
        }
        if (!this.augmentSedimentary && "machineExtruderSedimentary".equals(id)) {
            this.augmentSedimentary = true;
            return this.hasModeAugment = true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    public ItemStack[] getInventorySlots(final int inventoryIndex) {
        return this.outputItem;
    }
    
    public int getSlotStackLimit(final int slotIndex) {
        return 64;
    }
    
    public void onSlotUpdate(final int slotIndex) {
        this.markChunkDirty();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getTexture(final int side, final int pass) {
        if (pass == 0) {
            if (side == 0) {
                return TETextures.MACHINE_BOTTOM;
            }
            if (side == 1) {
                return TETextures.MACHINE_TOP;
            }
            return (side != this.facing) ? TETextures.MACHINE_SIDE : (this.isActive ? (this.augmentNoWater ? RenderHelper.getFluidTexture(FluidRegistry.LAVA) : TETextures.MACHINE_UNDERLAY_EXTRUDER) : TETextures.MACHINE_FACE[TileExtruder.TYPE]);
        }
        else {
            if (side < 6) {
                return (side != this.facing) ? TETextures.CONFIG[this.sideConfig.sideTypes[this.sideCache[side]]] : (this.isActive ? TETextures.MACHINE_ACTIVE[TileExtruder.TYPE] : TETextures.MACHINE_FACE[TileExtruder.TYPE]);
            }
            return TETextures.MACHINE_SIDE;
        }
    }
    
    @Override
    public boolean hasFluidUnderlay() {
        return true;
    }
    
    @Override
    public FluidStack getRenderFluid() {
        return null;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankInfo hotInfo = TileExtruder.this.hotTank.getInfo();
                    final FluidTankInfo coldInfo = TileExtruder.this.coldTank.getInfo();
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(hotInfo.fluid, hotInfo.capacity, true, false), (IFluidTankProperties)new FluidTankProperties(coldInfo.fluid, coldInfo.capacity, true, false) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    if (from == null || SideConfig.allowInsertion(TileExtruder.this.sideConfig.sideTypes[TileExtruder.this.sideCache[from.ordinal()]])) {
                        final int ret = TileExtruder.this.hotTank.fill(resource, doFill);
                        return (ret > 0) ? ret : TileExtruder.this.coldTank.fill(resource, doFill);
                    }
                    return 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (TileExtruder.this.isActive) {
                        return null;
                    }
                    if (from == null || SideConfig.allowExtraction(TileExtruder.this.sideConfig.sideTypes[TileExtruder.this.sideCache[from.ordinal()]])) {
                        final FluidStack ret = TileExtruder.this.hotTank.drain(resource, doDrain);
                        return (ret != null) ? ret : TileExtruder.this.coldTank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (TileExtruder.this.isActive) {
                        return null;
                    }
                    if (from == null || SideConfig.allowExtraction(TileExtruder.this.sideConfig.sideTypes[TileExtruder.this.sideCache[from.ordinal()]])) {
                        final FluidStack ret = TileExtruder.this.hotTank.drain(maxDrain, doDrain);
                        return (ret != null) ? ret : TileExtruder.this.coldTank.drain(maxDrain, doDrain);
                    }
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TYPE = BlockMachine.Type.EXTRUDER.getMetadata();
        TileExtruder.basePower = 20;
    }
}
