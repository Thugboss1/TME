// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.util.helpers.RenderHelper;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.device.ContainerFisher;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.device.GuiFisher;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.util.math.BlockPos;
import cofh.core.util.helpers.ServerHelper;
import cofh.thermalexpansion.util.managers.device.FisherManager;
import net.minecraftforge.fml.relauncher.Side;
import cofh.core.util.helpers.MathHelper;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import net.minecraft.util.ITickable;

public class TileFisher extends TileDeviceBase implements ITickable
{
    private static final int TYPE;
    private static final int[] TARGET_WATER;
    private static final int TIME_CONSTANT = 7200;
    private static boolean requireBait;
    private static int boostCycles;
    private int targetWater;
    private int timeConstant;
    private boolean isOcean;
    private boolean isRiver;
    private boolean isRaining;
    private int inputTracker;
    private int outputTracker;
    private int boostMult;
    private int boostTime;
    private int offset;
    
    public static void initialize() {
        TileFisher.SIDE_CONFIGS[TileFisher.TYPE] = new SideConfig();
        TileFisher.SIDE_CONFIGS[TileFisher.TYPE].numConfig = 5;
        TileFisher.SIDE_CONFIGS[TileFisher.TYPE].slotGroups = new int[][] { new int[0], { 0 }, { 1, 2, 3, 4 }, { 0, 1, 2, 3, 4 }, { 0, 1, 2, 3, 4 } };
        TileFisher.SIDE_CONFIGS[TileFisher.TYPE].sideTypes = new int[] { 0, 1, 4, 7, 8 };
        TileFisher.SIDE_CONFIGS[TileFisher.TYPE].defaultSides = new byte[] { 1, 1, 2, 2, 2, 2 };
        TileFisher.SLOT_CONFIGS[TileFisher.TYPE] = new SlotConfig();
        TileFisher.SLOT_CONFIGS[TileFisher.TYPE].allowInsertionSlot = new boolean[] { true, false, false, false, false };
        TileFisher.SLOT_CONFIGS[TileFisher.TYPE].allowExtractionSlot = new boolean[] { false, true, true, true, true };
        GameRegistry.registerTileEntity((Class)TileFisher.class, "thermalexpansion:device_fisher");
        config();
    }
    
    public static void config() {
        final String category = "Device.Fisher";
        BlockDevice.enable[TileFisher.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
        String comment = "If TRUE, the Aquatic Entangler will REQUIRE Aqua-Chow to operate.";
        TileFisher.requireBait = ThermalExpansion.CONFIG.get(category, "RequireBait", TileFisher.requireBait, comment);
        comment = "Adjust this value to set the number of cycles Aqua-Chow lasts.";
        TileFisher.boostCycles = ThermalExpansion.CONFIG.getConfiguration().getInt("BaitDuration", category, TileFisher.boostCycles, 2, 64, comment);
    }
    
    public TileFisher() {
        this.targetWater = -1;
        this.timeConstant = 7200;
        Arrays.fill(this.inventory = new ItemStack[5], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
        this.offset = MathHelper.RANDOM.nextInt(7200);
        this.hasAutoInput = true;
        this.hasAutoOutput = true;
        this.enableAutoInput = true;
        this.enableAutoOutput = true;
    }
    
    public int getType() {
        return TileFisher.TYPE;
    }
    
    public void blockPlaced() {
        super.blockPlaced();
        if (this.redstoneControlOrDisable() && this.targetWater >= TileFisher.TARGET_WATER[0]) {
            this.isActive = true;
            this.sendTilePacket(Side.CLIENT);
        }
    }
    
    public void onNeighborBlockChange() {
        super.onNeighborBlockChange();
        this.updateValidity();
    }
    
    public void func_73660_a() {
        if (!this.timeCheckOffset()) {
            return;
        }
        this.transferInput();
        final boolean curActive = this.isActive;
        this.updateValidity();
        if (this.isActive) {
            if (this.targetWater >= TileFisher.TARGET_WATER[0]) {
                if (this.boostTime > 0) {
                    for (int i = 0; i < this.boostMult; ++i) {
                        this.catchFish();
                    }
                    --this.boostTime;
                }
                else {
                    this.boostMult = FisherManager.getBaitMultiplier(this.inventory[0]);
                    if (this.boostMult > 0) {
                        for (int i = 0; i < this.boostMult; ++i) {
                            this.catchFish();
                        }
                        this.boostTime = TileFisher.boostCycles - 1;
                        this.inventory[0].func_190918_g(1);
                        if (this.inventory[0].func_190916_E() <= 0) {
                            this.inventory[0] = ItemStack.field_190927_a;
                        }
                    }
                    else if (!TileFisher.requireBait) {
                        this.catchFish();
                    }
                }
            }
            if (this.targetWater < TileFisher.TARGET_WATER[0] || !this.redstoneControlOrDisable()) {
                this.isActive = false;
            }
        }
        else if (this.targetWater >= TileFisher.TARGET_WATER[0] && this.redstoneControlOrDisable()) {
            this.isActive = true;
        }
        this.transferOutput();
        this.updateIfChanged(curActive);
    }
    
    protected void updateValidity() {
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            return;
        }
        int adjacentSources = 0;
        this.targetWater = 0;
        if (isWater(this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()))) {
            ++adjacentSources;
        }
        if (isWater(this.field_145850_b.func_180495_p(this.field_174879_c.func_177976_e()))) {
            ++adjacentSources;
        }
        if (isWater(this.field_145850_b.func_180495_p(this.field_174879_c.func_177974_f()))) {
            ++adjacentSources;
        }
        if (isWater(this.field_145850_b.func_180495_p(this.field_174879_c.func_177978_c()))) {
            ++adjacentSources;
        }
        if (isWater(this.field_145850_b.func_180495_p(this.field_174879_c.func_177968_d()))) {
            ++adjacentSources;
        }
        if (adjacentSources < 2) {
            return;
        }
        final Iterable<BlockPos> area = BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-2, -1, -2), this.field_174879_c.func_177982_a(2, 0, 2));
        for (final BlockPos query : area) {
            if (isWater(this.field_145850_b.func_180495_p(query))) {
                ++this.targetWater;
            }
        }
        this.isOcean = BiomeDictionary.hasType(this.field_145850_b.func_180494_b(this.field_174879_c), BiomeDictionary.Type.OCEAN);
        this.isRiver = BiomeDictionary.hasType(this.field_145850_b.func_180494_b(this.field_174879_c), BiomeDictionary.Type.RIVER);
        this.isRaining = this.field_145850_b.func_175727_C(this.field_174879_c);
        this.timeConstant = this.getTimeConstant();
    }
    
    protected void transferInput() {
        if (!this.getTransferIn()) {
            return;
        }
        for (int i = this.inputTracker + 1; i <= this.inputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.extractItem(0, TileFisher.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.inputTracker = side;
                break;
            }
        }
    }
    
    protected void transferOutput() {
        if (!this.getTransferOut()) {
            return;
        }
        boolean foundOutput = false;
        for (int i = this.outputTracker + 1; i <= this.outputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]])) {
                for (int j = 1; j < 5; ++j) {
                    if (this.transferItem(j, TileFisher.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                        foundOutput = true;
                    }
                }
                if (foundOutput) {
                    this.outputTracker = side;
                    break;
                }
            }
        }
    }
    
    protected void catchFish() {
        final ItemStack fish = FisherManager.getFish();
        for (int j = 1; j < 5; ++j) {
            if (this.inventory[j].func_190926_b()) {
                this.inventory[j] = ItemHelper.cloneStack(fish);
                break;
            }
            if (this.inventory[j].func_190916_E() < this.inventory[j].func_77976_d() && ItemHelper.itemsIdentical(this.inventory[j], fish)) {
                this.inventory[j].func_190917_f(1);
                break;
            }
        }
    }
    
    protected boolean timeCheckOffset() {
        return (this.field_145850_b.func_82737_E() + this.offset) % this.timeConstant == 0L;
    }
    
    protected int getTimeConstant() {
        int constant = 7200;
        if (this.isOcean) {
            constant /= 3;
        }
        else if (this.isRiver) {
            constant /= 2;
        }
        if (this.targetWater >= TileFisher.TARGET_WATER[2]) {
            return constant / (this.isRaining ? 4 : 3);
        }
        if (this.targetWater >= TileFisher.TARGET_WATER[1]) {
            return constant / (this.isRaining ? 3 : 2);
        }
        return constant / (this.isRaining ? 2 : 1);
    }
    
    protected static boolean isWater(final IBlockState state) {
        return (state.func_177230_c() == Blocks.field_150355_j || state.func_177230_c() == Blocks.field_150358_i) && (int)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiFisher(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerFisher(inventory, (TileEntity)this);
    }
    
    public int getScaledSpeed(final int scale) {
        if (!this.isActive) {
            return 0;
        }
        return MathHelper.round((double)(scale * this.boostTime / TileFisher.boostCycles));
    }
    
    public int getBoostMult() {
        return this.boostMult;
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.targetWater = nbt.func_74762_e("Water");
        this.inputTracker = nbt.func_74762_e("TrackIn");
        this.outputTracker = nbt.func_74762_e("TrackOut");
        this.boostMult = nbt.func_74762_e("BoostMult");
        this.boostTime = nbt.func_74762_e("BoostTime");
        this.timeConstant = nbt.func_74762_e("TimeConstant");
        if (this.timeConstant <= 0) {
            this.timeConstant = 7200;
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("Water", this.targetWater);
        nbt.func_74768_a("TrackIn", this.inputTracker);
        nbt.func_74768_a("TrackOut", this.outputTracker);
        nbt.func_74768_a("BoostMult", this.boostMult);
        nbt.func_74768_a("BoostTime", this.boostTime);
        nbt.func_74768_a("TimeConstant", this.timeConstant);
        return nbt;
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addInt(this.boostTime);
        payload.addInt(this.boostMult);
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.boostTime = payload.getInt();
        this.boostMult = payload.getInt();
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return FisherManager.isValidBait(stack);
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
            return (side != this.facing) ? TETextures.DEVICE_SIDE : (this.isActive ? RenderHelper.getFluidTexture(FluidRegistry.WATER) : TETextures.DEVICE_FACE[TileFisher.TYPE]);
        }
        else {
            if (side < 6) {
                return (side != this.facing) ? TETextures.CONFIG[this.sideConfig.sideTypes[this.sideCache[side]]] : (this.isActive ? TETextures.DEVICE_ACTIVE[TileFisher.TYPE] : TETextures.DEVICE_FACE[TileFisher.TYPE]);
            }
            return TETextures.DEVICE_SIDE;
        }
    }
    
    @Override
    public int getColorMask(final BlockRenderLayer layer, final EnumFacing side) {
        return (layer == BlockRenderLayer.SOLID && side.ordinal() == this.facing && this.isActive) ? (FluidRegistry.WATER.getColor() << 8 | 0xFF) : super.getColorMask(layer, side);
    }
    
    static {
        TYPE = BlockDevice.Type.FISHER.getMetadata();
        TARGET_WATER = new int[] { 10, 20, 30 };
        TileFisher.requireBait = false;
        TileFisher.boostCycles = 8;
    }
}
