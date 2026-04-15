// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.device.ContainerItemCollectorFilter;
import cofh.thermalexpansion.gui.client.device.GuiItemCollectorFilter;
import cofh.thermalexpansion.gui.container.device.ContainerItemCollector;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.device.GuiItemCollector;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.EntitySelectors;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.MathHelper;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import cofh.core.util.filter.ItemFilter;
import net.minecraft.util.ITickable;

public class TileItemCollector extends TileDeviceBase implements ITickable
{
    private static final int TYPE;
    private static int radius;
    private static final int TIME_CONSTANT = 16;
    private ItemFilter filter;
    private int outputTracker;
    private int offset;
    private boolean forcedCycle;
    
    public static void initialize() {
        TileItemCollector.SIDE_CONFIGS[TileItemCollector.TYPE] = new SideConfig();
        TileItemCollector.SIDE_CONFIGS[TileItemCollector.TYPE].numConfig = 2;
        TileItemCollector.SIDE_CONFIGS[TileItemCollector.TYPE].slotGroups = new int[][] { new int[0], { 0, 1, 2, 3, 4, 5, 6, 7, 8 } };
        TileItemCollector.SIDE_CONFIGS[TileItemCollector.TYPE].sideTypes = new int[] { 0, 4 };
        TileItemCollector.SIDE_CONFIGS[TileItemCollector.TYPE].defaultSides = new byte[] { 0, 1, 0, 0, 0, 0 };
        TileItemCollector.SLOT_CONFIGS[TileItemCollector.TYPE] = new SlotConfig();
        TileItemCollector.SLOT_CONFIGS[TileItemCollector.TYPE].allowInsertionSlot = new boolean[] { false, false, false, false, false, false, false, false, false };
        TileItemCollector.SLOT_CONFIGS[TileItemCollector.TYPE].allowExtractionSlot = new boolean[] { true, true, true, true, true, true, true, true, true };
        GameRegistry.registerTileEntity((Class)TileItemCollector.class, "thermalexpansion:device_item_collector");
        config();
    }
    
    public static void config() {
        final String category = "Device.ItemCollector";
        BlockDevice.enable[TileItemCollector.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
        final String comment = "Adjust this value to change the capture radius for the Vacuumulator.";
        TileItemCollector.radius = ThermalExpansion.CONFIG.getConfiguration().getInt("Radius", category, TileItemCollector.radius, 2, 16, comment);
    }
    
    public TileItemCollector() {
        this.filter = new ItemFilter(9);
        Arrays.fill(this.inventory = new ItemStack[9], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
        this.offset = MathHelper.RANDOM.nextInt(16);
        this.hasAutoOutput = true;
        this.enableAutoOutput = true;
    }
    
    public int getType() {
        return TileItemCollector.TYPE;
    }
    
    @Override
    public void onRedstoneUpdate() {
        final boolean curActive = this.isActive;
        this.isActive = this.redstoneControlOrDisable();
        if (this.isActive && !curActive && !this.forcedCycle) {
            this.collectItems();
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
        this.transferOutput();
        final boolean curActive = this.isActive;
        if (this.isActive) {
            this.collectItems();
            if (!this.redstoneControlOrDisable()) {
                this.isActive = false;
            }
        }
        else if (this.redstoneControlOrDisable()) {
            this.isActive = true;
        }
        this.updateIfChanged(curActive);
    }
    
    protected boolean timeCheckOffset() {
        return (this.field_145850_b.func_82737_E() + this.offset) % 16L == 0L;
    }
    
    protected void transferOutput() {
        if (!this.getTransferOut()) {
            return;
        }
        for (int i = this.outputTracker + 1; i <= this.outputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]])) {
                for (int j = this.inventory.length - 1; j >= 0; --j) {
                    if (this.transferItem(j, 64, EnumFacing.field_82609_l[side])) {
                        this.outputTracker = side;
                        break;
                    }
                }
            }
        }
    }
    
    protected void collectItems() {
        final AxisAlignedBB area = new AxisAlignedBB(this.field_174879_c.func_177982_a(-TileItemCollector.radius, -TileItemCollector.radius, -TileItemCollector.radius), this.field_174879_c.func_177982_a(1 + TileItemCollector.radius, 1 + TileItemCollector.radius, 1 + TileItemCollector.radius));
        final List<EntityItem> items = this.field_145850_b.func_175647_a((Class)EntityItem.class, area, EntitySelectors.field_94557_a);
        for (final EntityItem item : items) {
            if (item.getEntityData().func_74767_n("PreventRemoteMovement") && !item.getEntityData().func_74767_n("AllowMachineRemoteMovement")) {
                continue;
            }
            final ItemStack groundStack = item.func_92059_d();
            if (!this.filter.matches(groundStack)) {
                continue;
            }
            for (int i = 0; i < this.inventory.length; ++i) {
                if (this.inventory[i].func_190926_b()) {
                    this.func_70299_a(i, groundStack.func_77946_l());
                    groundStack.func_190920_e(0);
                }
                else if (ItemHandlerHelper.canItemStacksStack(this.inventory[i], groundStack)) {
                    final int fill = this.inventory[i].func_77976_d() - this.inventory[i].func_190916_E();
                    if (fill > groundStack.func_190916_E()) {
                        this.inventory[i].func_190917_f(groundStack.func_190916_E());
                    }
                    else {
                        this.inventory[i].func_190920_e(this.inventory[i].func_77976_d());
                    }
                    groundStack.func_77979_a(fill);
                }
                if (groundStack.func_190926_b()) {
                    item.func_70106_y();
                    break;
                }
            }
        }
    }
    
    public ItemFilter getFilter() {
        return this.filter;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiItemCollector(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerItemCollector(inventory, (TileEntity)this);
    }
    
    public Object getConfigGuiClient(final InventoryPlayer inventory) {
        return new GuiItemCollectorFilter(inventory, (TileEntity)this);
    }
    
    public Object getConfigGuiServer(final InventoryPlayer inventory) {
        return new ContainerItemCollectorFilter(inventory, (TileEntity)this);
    }
    
    public boolean hasConfigGui() {
        return true;
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.outputTracker = nbt.func_74762_e("TrackOut");
        this.filter.deserializeNBT(nbt.func_74775_l("Filter"));
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackOut", this.outputTracker);
        nbt.func_74782_a("Filter", (NBTBase)this.filter.serializeNBT());
        return nbt;
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addByte(this.filter.getFlagByte());
        return payload;
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addByte(this.filter.getFlagByte());
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.filter.setFlagByte((int)payload.getByte());
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.filter.setFlagByte((int)payload.getByte());
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return this.filter.matches(stack);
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
            return (side != this.facing) ? TETextures.DEVICE_SIDE : (this.isActive ? TETextures.PORTAL_UNDERLAY : TETextures.DEVICE_FACE[TileItemCollector.TYPE]);
        }
        else {
            if (side < 6) {
                return (side != this.facing) ? TETextures.CONFIG[this.sideConfig.sideTypes[this.sideCache[side]]] : (this.isActive ? TETextures.DEVICE_ACTIVE[TileItemCollector.TYPE] : TETextures.DEVICE_FACE[TileItemCollector.TYPE]);
            }
            return TETextures.DEVICE_SIDE;
        }
    }
    
    static {
        TYPE = BlockDevice.Type.ITEM_COLLECTOR.getMetadata();
        TileItemCollector.radius = 5;
    }
}
