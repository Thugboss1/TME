// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.apparatus;

import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import cofh.core.util.helpers.AugmentHelper;
import cofh.api.item.IAugmentItem;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import cofh.core.util.helpers.InventoryHelper;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.BlockHelper;
import net.minecraft.util.EnumFacing;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.world.WorldServer;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.item.ItemStack;
import java.util.LinkedList;
import cofh.core.entity.FakePlayerCore;
import java.util.HashSet;
import cofh.core.util.core.EnergyConfig;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import net.minecraft.util.ITickable;
import cofh.api.tileentity.IInventoryConnection;
import cofh.api.core.IAccelerable;
import cofh.core.block.TilePowered;

public abstract class TileApparatusBase extends TilePowered implements IAccelerable, IInventoryConnection, ITickable
{
    public static final SideConfig[] SIDE_CONFIGS;
    public static final SlotConfig[] SLOT_CONFIGS;
    public static final EnergyConfig[] ENERGY_CONFIGS;
    public static final HashSet[] VALID_AUGMENTS;
    public static final int[] LIGHT_VALUES;
    protected static boolean enableSecurity;
    protected static final HashSet<String> VALID_AUGMENTS_BASE;
    int processMax;
    int processRem;
    boolean hasModeAugment;
    FakePlayerCore fakePlayer;
    LinkedList<ItemStack> stuffedItems;
    EnergyConfig energyConfig;
    int depth;
    int radius;
    
    public static void config() {
        final String comment = "Enable this to allow for Apparatus to be securable.";
    }
    
    public void onLoad() {
        if (ServerHelper.isServerWorld(this.field_145850_b)) {
            this.fakePlayer = new FakePlayerCore((WorldServer)this.field_145850_b);
        }
    }
    
    public TileApparatusBase() {
        this.stuffedItems = new LinkedList<ItemStack>();
        this.depth = 0;
        this.radius = 0;
        this.sideConfig = TileApparatusBase.SIDE_CONFIGS[this.getType()];
        this.slotConfig = TileApparatusBase.SLOT_CONFIGS[this.getType()];
        this.enableAutoOutput = true;
        this.setDefaultSides();
    }
    
    protected Object getMod() {
        return ThermalExpansion.instance;
    }
    
    protected String getModVersion() {
        return "5.5.4";
    }
    
    protected String getTileName() {
        return "tile.thermalexpansion.apparatus." + BlockApparatus.Type.values()[this.getType()].func_176610_l() + ".name";
    }
    
    public boolean enableSecurity() {
        return TileApparatusBase.enableSecurity;
    }
    
    public boolean sendRedstoneUpdates() {
        return true;
    }
    
    public void setDefaultSides() {
        (this.sideCache = this.getDefaultSides())[this.facing] = 0;
        this.sideCache[this.facing ^ 0x1] = 1;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.func_82737_E() % 16L == 0L && this.redstoneControlOrDisable()) {
            if (!this.isStuffingEmpty()) {
                this.outputBuffer();
            }
            if (this.isStuffingEmpty()) {
                this.activate();
            }
        }
        this.chargeEnergy();
    }
    
    protected void activate() {
    }
    
    protected boolean isStuffingEmpty() {
        return this.stuffedItems.isEmpty();
    }
    
    protected boolean outputBuffer() {
        if (this.getTransferOut()) {
            for (int i = 0; i < 6; ++i) {
                if (this.sideCache[i] == 1) {
                    final EnumFacing side = EnumFacing.field_82609_l[i];
                    final TileEntity curTile = BlockHelper.getAdjacentTileEntity((TileEntity)this, side);
                    if (InventoryHelper.isAccessibleOutput(curTile, side)) {
                        final LinkedList<ItemStack> newStuffed = new LinkedList<ItemStack>();
                        for (ItemStack curItem : this.stuffedItems) {
                            if (curItem.func_190926_b()) {
                                curItem = ItemStack.field_190927_a;
                            }
                            else {
                                curItem = InventoryHelper.addToInventory(curTile, side, curItem);
                            }
                            if (!curItem.func_190926_b()) {
                                newStuffed.add(curItem);
                            }
                        }
                        this.stuffedItems = newStuffed;
                    }
                }
            }
        }
        return this.isStuffingEmpty();
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        final NBTTagList list = nbt.func_150295_c("StuffedInv", 10);
        this.stuffedItems.clear();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound compound = list.func_150305_b(i);
            this.stuffedItems.add(new ItemStack(compound));
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        final NBTTagList list = new NBTTagList();
        for (final ItemStack item : this.stuffedItems) {
            if (!item.func_190926_b()) {
                final NBTTagCompound compound = new NBTTagCompound();
                item.func_77955_b(compound);
                list.func_74742_a((NBTBase)compound);
            }
        }
        nbt.func_74782_a("StuffedInv", (NBTBase)list);
        return nbt;
    }
    
    protected void preAugmentInstall() {
        this.radius = 0;
        this.depth = 0;
    }
    
    protected void postAugmentInstall() {
    }
    
    protected boolean isValidAugment(final IAugmentItem.AugmentType type, final String id) {
        return (type != IAugmentItem.AugmentType.CREATIVE || this.isCreative) && (type != IAugmentItem.AugmentType.MODE || !this.hasModeAugment) && (TileApparatusBase.VALID_AUGMENTS_BASE.contains(id) || super.isValidAugment(type, id));
    }
    
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if ("apparatusDepth".equals(id)) {
            ++this.depth;
            return true;
        }
        if ("apparatusRadius".equals(id)) {
            ++this.radius;
            return true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    public int updateAccelerable() {
        return 0;
    }
    
    public IInventoryConnection.ConnectionType canConnectInventory(final EnumFacing from) {
        if (from != null && from.ordinal() != this.facing && this.sideCache[from.ordinal()] == 1) {
            return IInventoryConnection.ConnectionType.FORCE;
        }
        return IInventoryConnection.ConnectionType.DEFAULT;
    }
    
    public boolean allowYAxisFacing() {
        return true;
    }
    
    public boolean setFacing(final int side, final boolean alternate) {
        if (side < 0 || side > 5) {
            return false;
        }
        this.facing = (byte)side;
        this.sideCache[this.facing] = 0;
        this.sideCache[this.facing ^ 0x1] = 1;
        this.markChunkDirty();
        this.sendTilePacket(Side.CLIENT);
        return true;
    }
    
    public int getNumPasses() {
        return 2;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTexture(final int side, final int pass) {
        if (pass == 0) {
            return (side != this.facing) ? TETextures.APPARATUS_SIDE : (this.redstoneControlOrDisable() ? TETextures.APPARATUS_ACTIVE[this.getType()] : TETextures.APPARATUS_FACE[this.getType()]);
        }
        if (side < 6) {
            return TETextures.CONFIG[this.sideConfig.sideTypes[this.sideCache[side]]];
        }
        return TETextures.APPARATUS_SIDE;
    }
    
    static {
        SIDE_CONFIGS = new SideConfig[BlockApparatus.Type.values().length];
        SLOT_CONFIGS = new SlotConfig[BlockApparatus.Type.values().length];
        ENERGY_CONFIGS = new EnergyConfig[BlockApparatus.Type.values().length];
        VALID_AUGMENTS = new HashSet[BlockApparatus.Type.values().length];
        LIGHT_VALUES = new int[BlockApparatus.Type.values().length];
        TileApparatusBase.enableSecurity = true;
        (VALID_AUGMENTS_BASE = new HashSet<String>()).add("apparatusDepth");
        TileApparatusBase.VALID_AUGMENTS_BASE.add("apparatusRadius");
    }
}
