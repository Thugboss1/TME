// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTBase;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.device.ContainerItemBufferFilter;
import cofh.thermalexpansion.gui.client.device.GuiItemBufferFilter;
import cofh.thermalexpansion.gui.container.device.ContainerItemBuffer;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.device.GuiItemBuffer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import cofh.core.util.filter.ItemFilter;
import net.minecraft.util.ITickable;

public class TileItemBuffer extends TileDeviceBase implements ITickable
{
    private static final int TYPE;
    private ItemFilter filter;
    private int inputTracker;
    private int outputTracker;
    public int amountInput;
    public int amountOutput;
    
    public static void initialize() {
        TileItemBuffer.SIDE_CONFIGS[TileItemBuffer.TYPE] = new SideConfig();
        TileItemBuffer.SIDE_CONFIGS[TileItemBuffer.TYPE].numConfig = 5;
        TileItemBuffer.SIDE_CONFIGS[TileItemBuffer.TYPE].slotGroups = new int[][] { new int[0], { 0, 1, 2, 3, 4, 5, 6, 7, 8 }, { 0, 1, 2, 3, 4, 5, 6, 7, 8 }, { 0, 1, 2, 3, 4, 5, 6, 7, 8 }, { 0, 1, 2, 3, 4, 5, 6, 7, 8 } };
        TileItemBuffer.SIDE_CONFIGS[TileItemBuffer.TYPE].sideTypes = new int[] { 0, 1, 4, 7, 8 };
        TileItemBuffer.SIDE_CONFIGS[TileItemBuffer.TYPE].defaultSides = new byte[] { 2, 1, 1, 1, 1, 1 };
        TileItemBuffer.SLOT_CONFIGS[TileItemBuffer.TYPE] = new SlotConfig();
        TileItemBuffer.SLOT_CONFIGS[TileItemBuffer.TYPE].allowInsertionSlot = new boolean[] { true, true, true, true, true, true, true, true, true };
        TileItemBuffer.SLOT_CONFIGS[TileItemBuffer.TYPE].allowExtractionSlot = new boolean[] { true, true, true, true, true, true, true, true, true };
        TileItemBuffer.LIGHT_VALUES[TileItemBuffer.TYPE] = 5;
        GameRegistry.registerTileEntity((Class)TileItemBuffer.class, "thermalexpansion:device_item_buffer");
        config();
    }
    
    public static void config() {
        final String category = "Device.ItemBuffer";
        BlockDevice.enable[TileItemBuffer.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
    }
    
    public TileItemBuffer() {
        this.filter = new ItemFilter(9);
        this.amountInput = 4;
        this.amountOutput = 4;
        Arrays.fill(this.inventory = new ItemStack[9], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
        this.hasAutoInput = true;
        this.hasAutoOutput = true;
        this.enableAutoInput = true;
        this.enableAutoOutput = true;
    }
    
    public int getType() {
        return TileItemBuffer.TYPE;
    }
    
    public int getComparatorInputOverride() {
        return Container.func_94526_b((IInventory)this);
    }
    
    @Override
    protected void setLevelFlags() {
        this.level = 0;
        this.hasRedstoneControl = true;
    }
    
    public void func_73660_a() {
        final boolean curActive = this.isActive;
        if (this.isActive) {
            if (this.field_145850_b.func_82737_E() % 16L == 0L) {
                this.transferOutput();
                this.transferInput();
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
        if (!this.getTransferIn() || this.amountInput <= 0) {
            return;
        }
        for (int i = this.inputTracker + 1; i <= this.inputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryInput(this.sideConfig.sideTypes[this.sideCache[side]])) {
                for (int j = 0; j < this.inventory.length; ++j) {
                    if (this.extractItem(j, this.amountInput, EnumFacing.field_82609_l[side])) {
                        this.inputTracker = side;
                        break;
                    }
                }
            }
        }
    }
    
    protected void transferOutput() {
        if (!this.getTransferOut() || this.amountOutput <= 0) {
            return;
        }
        for (int i = this.outputTracker + 1; i <= this.outputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]])) {
                for (int j = this.inventory.length - 1; j >= 0; --j) {
                    if (this.transferItem(j, this.amountOutput, EnumFacing.field_82609_l[side])) {
                        this.outputTracker = side;
                        break;
                    }
                }
            }
        }
    }
    
    public ItemFilter getFilter() {
        return this.filter;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiItemBuffer(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerItemBuffer(inventory, (TileEntity)this);
    }
    
    public Object getConfigGuiClient(final InventoryPlayer inventory) {
        return new GuiItemBufferFilter(inventory, (TileEntity)this);
    }
    
    public Object getConfigGuiServer(final InventoryPlayer inventory) {
        return new ContainerItemBufferFilter(inventory, (TileEntity)this);
    }
    
    public boolean hasConfigGui() {
        return true;
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.inputTracker = nbt.func_74762_e("TrackIn");
        this.outputTracker = nbt.func_74762_e("TrackOut");
        this.amountInput = MathHelper.clamp(nbt.func_74762_e("AmountIn"), 0, 64);
        this.amountOutput = MathHelper.clamp(nbt.func_74762_e("AmountOut"), 0, 64);
        this.filter.deserializeNBT(nbt.func_74775_l("Filter"));
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackIn", this.inputTracker);
        nbt.func_74768_a("TrackOut", this.outputTracker);
        nbt.func_74768_a("AmountIn", this.amountInput);
        nbt.func_74768_a("AmountOut", this.amountOutput);
        nbt.func_74782_a("Filter", (NBTBase)this.filter.serializeNBT());
        return nbt;
    }
    
    public PacketBase getModePacket() {
        final PacketBase payload = super.getModePacket();
        payload.addInt(MathHelper.clamp(this.amountInput, 0, 64));
        payload.addInt(MathHelper.clamp(this.amountOutput, 0, 64));
        return payload;
    }
    
    protected void handleModePacket(final PacketBase payload) {
        super.handleModePacket(payload);
        this.amountInput = payload.getInt();
        this.amountOutput = payload.getInt();
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addInt(this.amountInput);
        payload.addInt(this.amountOutput);
        payload.addByte(this.filter.getFlagByte());
        return payload;
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addInt(this.amountInput);
        payload.addInt(this.amountOutput);
        payload.addByte(this.filter.getFlagByte());
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.amountInput = payload.getInt();
        this.amountOutput = payload.getInt();
        this.filter.setFlagByte((int)payload.getByte());
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.amountInput = payload.getInt();
        this.amountOutput = payload.getInt();
        this.filter.setFlagByte((int)payload.getByte());
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return this.filter.matches(stack);
    }
    
    static {
        TYPE = BlockDevice.Type.ITEM_BUFFER.getMetadata();
    }
}
