// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import cofh.thermalfoundation.util.LexiconManager;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.device.ContainerLexicon;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.device.GuiLexicon;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.util.oredict.OreDictionaryArbiter;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.ItemHelper;
import java.util.Arrays;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import net.minecraft.item.ItemStack;
import java.util.Map;
import net.minecraft.util.ITickable;

public class TileLexicon extends TileDeviceBase implements ITickable
{
    private static final int TYPE;
    private int inputTracker;
    private int outputTracker;
    private Map<String, ItemStack> preferredStacks;
    
    public static void initialize() {
        TileLexicon.SIDE_CONFIGS[TileLexicon.TYPE] = new SideConfig();
        TileLexicon.SIDE_CONFIGS[TileLexicon.TYPE].numConfig = 5;
        TileLexicon.SIDE_CONFIGS[TileLexicon.TYPE].slotGroups = new int[][] { new int[0], { 0 }, { 1 }, { 0, 1 }, { 0, 1 } };
        TileLexicon.SIDE_CONFIGS[TileLexicon.TYPE].sideTypes = new int[] { 0, 1, 4, 7, 8 };
        TileLexicon.SIDE_CONFIGS[TileLexicon.TYPE].defaultSides = new byte[] { 2, 1, 1, 1, 1, 1 };
        TileLexicon.SLOT_CONFIGS[TileLexicon.TYPE] = new SlotConfig();
        TileLexicon.SLOT_CONFIGS[TileLexicon.TYPE].allowInsertionSlot = new boolean[] { true, false };
        TileLexicon.SLOT_CONFIGS[TileLexicon.TYPE].allowExtractionSlot = new boolean[] { false, true };
        TileLexicon.LIGHT_VALUES[TileLexicon.TYPE] = 12;
        GameRegistry.registerTileEntity((Class)TileLexicon.class, "thermalexpansion:device_lexicon");
        config();
    }
    
    public static void config() {
        final String category = "Device.Lexicon";
        BlockDevice.enable[TileLexicon.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
    }
    
    public TileLexicon() {
        this.preferredStacks = (Map<String, ItemStack>)new Object2ObjectOpenHashMap();
        Arrays.fill(this.inventory = new ItemStack[11], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length - 9);
        this.hasAutoInput = true;
        this.hasAutoOutput = true;
        this.enableAutoInput = true;
        this.enableAutoOutput = true;
    }
    
    public int getType() {
        return TileLexicon.TYPE;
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
        if (this.hasPreferredStack(this.inventory[0])) {
            final ItemStack transmuteStack = ItemHelper.cloneStack(this.getPreferredStack(this.inventory[0]), this.inventory[0].func_190916_E());
            if (this.inventory[1].func_190926_b()) {
                this.inventory[0] = ItemStack.field_190927_a;
                this.inventory[1] = transmuteStack;
            }
            else if (this.inventory[1].func_77969_a(transmuteStack)) {
                final int total = this.inventory[1].func_190916_E() + transmuteStack.func_190916_E();
                if (total <= this.inventory[1].func_77976_d()) {
                    this.inventory[0] = ItemStack.field_190927_a;
                    this.inventory[1].func_190917_f(transmuteStack.func_190916_E());
                }
                else {
                    this.inventory[0].func_190918_g(this.inventory[1].func_77976_d() - this.inventory[1].func_190916_E());
                    this.inventory[1].func_190920_e(this.inventory[1].func_77976_d());
                }
            }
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
    
    public void updatePreferredStacks() {
        this.preferredStacks.clear();
        for (int i = 2; i < this.inventory.length; ++i) {
            if (!this.inventory[i].func_190926_b()) {
                this.preferredStacks.put(OreDictionaryArbiter.getOreName(this.inventory[i]), this.inventory[i]);
            }
        }
    }
    
    public boolean hasPreferredStack(final ItemStack stack) {
        return this.preferredStacks.containsKey(OreDictionaryArbiter.getOreName(stack));
    }
    
    public ItemStack getPreferredStack(final ItemStack stack) {
        return this.preferredStacks.get(OreDictionaryArbiter.getOreName(stack));
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiLexicon(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerLexicon(inventory, (TileEntity)this);
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.inputTracker = nbt.func_74762_e("TrackIn");
        this.outputTracker = nbt.func_74762_e("TrackOut");
        this.updatePreferredStacks();
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackIn", this.inputTracker);
        nbt.func_74768_a("TrackOut", this.outputTracker);
        return nbt;
    }
    
    public int func_70302_i_() {
        return 2;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return slot != 0 || (LexiconManager.validOre(stack) && this.hasPreferredStack(stack) && !ItemHelper.itemsIdentical(stack, this.getPreferredStack(stack)));
    }
    
    static {
        TYPE = BlockDevice.Type.LEXICON.getMetadata();
    }
}
