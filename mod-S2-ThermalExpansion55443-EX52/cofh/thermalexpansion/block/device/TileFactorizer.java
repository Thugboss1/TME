// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.device.ContainerFactorizer;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.device.GuiFactorizer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.device.FactorizerManager;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import net.minecraft.util.ITickable;

public class TileFactorizer extends TileDeviceBase implements ITickable
{
    private static final int TYPE;
    private int inputTracker;
    private int outputTracker;
    public boolean recipeMode;
    
    public static void initialize() {
        TileFactorizer.SIDE_CONFIGS[TileFactorizer.TYPE] = new SideConfig();
        TileFactorizer.SIDE_CONFIGS[TileFactorizer.TYPE].numConfig = 5;
        TileFactorizer.SIDE_CONFIGS[TileFactorizer.TYPE].slotGroups = new int[][] { new int[0], { 0 }, { 1 }, { 0, 1 }, { 0, 1 } };
        TileFactorizer.SIDE_CONFIGS[TileFactorizer.TYPE].sideTypes = new int[] { 0, 1, 4, 7, 8 };
        TileFactorizer.SIDE_CONFIGS[TileFactorizer.TYPE].defaultSides = new byte[] { 2, 1, 1, 1, 1, 1 };
        TileFactorizer.SLOT_CONFIGS[TileFactorizer.TYPE] = new SlotConfig();
        TileFactorizer.SLOT_CONFIGS[TileFactorizer.TYPE].allowInsertionSlot = new boolean[] { true, false };
        TileFactorizer.SLOT_CONFIGS[TileFactorizer.TYPE].allowExtractionSlot = new boolean[] { false, true };
        TileFactorizer.LIGHT_VALUES[TileFactorizer.TYPE] = 4;
        GameRegistry.registerTileEntity((Class)TileFactorizer.class, "thermalexpansion:device_factorizer");
        config();
    }
    
    public static void config() {
        final String category = "Device.Factorizer";
        BlockDevice.enable[TileFactorizer.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
    }
    
    public TileFactorizer() {
        Arrays.fill(this.inventory = new ItemStack[2], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
        this.hasAutoInput = true;
        this.hasAutoOutput = true;
        this.enableAutoInput = true;
        this.enableAutoOutput = true;
    }
    
    public int getType() {
        return TileFactorizer.TYPE;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.func_82737_E() % 16L != 0L) {
            return;
        }
        this.transferInput();
        final boolean curActive = this.isActive;
        if (this.isActive) {
            this.transmute();
            if (!this.redstoneControlOrDisable()) {
                this.isActive = false;
            }
        }
        else if (this.redstoneControlOrDisable()) {
            this.isActive = true;
        }
        this.transferOutput();
        this.updateIfChanged(curActive);
    }
    
    protected void transmute() {
        if (this.inventory[0].func_190926_b()) {
            return;
        }
        final FactorizerManager.FactorizerRecipe recipe = FactorizerManager.getRecipe(this.inventory[0], this.recipeMode);
        if (recipe == null) {
            return;
        }
        final ItemStack input = recipe.getInput();
        if (this.inventory[0].func_190916_E() < input.func_190916_E()) {
            return;
        }
        final ItemStack output = recipe.getOutput();
        if (this.inventory[1].func_190916_E() + output.func_190916_E() > this.inventory[1].func_77976_d()) {
            return;
        }
        if (this.inventory[1].func_190926_b()) {
            this.inventory[0].func_190918_g(input.func_190916_E());
            this.inventory[1] = ItemHelper.cloneStack(output, output.func_190916_E());
        }
        else if (this.inventory[1].func_77969_a(output)) {
            this.inventory[0].func_190918_g(input.func_190916_E());
            this.inventory[1].func_190917_f(output.func_190916_E());
        }
    }
    
    protected void transferInput() {
        if (!this.getTransferIn()) {
            return;
        }
        for (int i = this.inputTracker + 1; i <= this.inputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.extractItem(0, 64, EnumFacing.field_82609_l[side])) {
                this.inputTracker = side;
                break;
            }
        }
    }
    
    protected void transferOutput() {
        if (!this.getTransferOut()) {
            return;
        }
        for (int i = this.outputTracker + 1; i <= this.outputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.transferItem(1, 64, EnumFacing.field_82609_l[side])) {
                this.outputTracker = side;
                break;
            }
        }
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiFactorizer(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerFactorizer(inventory, (TileEntity)this);
    }
    
    public void setMode(final boolean mode) {
        final boolean lastMode = this.recipeMode;
        this.recipeMode = mode;
        this.sendModePacket();
        this.recipeMode = lastMode;
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.inputTracker = nbt.func_74762_e("TrackIn");
        this.outputTracker = nbt.func_74762_e("TrackOut");
        this.recipeMode = nbt.func_74767_n("Mode");
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackIn", this.inputTracker);
        nbt.func_74768_a("TrackOut", this.outputTracker);
        nbt.func_74757_a("Mode", this.recipeMode);
        return nbt;
    }
    
    public PacketBase getModePacket() {
        final PacketBase payload = super.getModePacket();
        payload.addBool(this.recipeMode);
        return payload;
    }
    
    protected void handleModePacket(final PacketBase payload) {
        super.handleModePacket(payload);
        this.recipeMode = payload.getBool();
        this.callNeighborTileChange();
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addBool(this.recipeMode);
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.recipeMode = payload.getBool();
    }
    
    public int func_70302_i_() {
        return 2;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return slot != 0 || FactorizerManager.recipeExists(stack, this.recipeMode);
    }
    
    static {
        TYPE = BlockDevice.Type.FACTORIZER.getMetadata();
    }
}
