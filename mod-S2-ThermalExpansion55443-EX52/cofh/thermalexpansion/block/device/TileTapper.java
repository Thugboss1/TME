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
import net.minecraft.util.BlockRenderLayer;
import cofh.core.util.helpers.RenderHelper;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.device.ContainerTapper;
import cofh.thermalexpansion.gui.client.device.GuiTapper;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.block.properties.IProperty;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import java.util.Set;
import cofh.thermalexpansion.init.TEBlocks;
import net.minecraft.block.material.Material;
import cofh.core.util.BlockWrapper;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.FluidHelper;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.Fluid;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.util.math.Vec3i;
import cofh.core.util.helpers.MathHelper;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalfoundation.init.TFFluids;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import net.minecraft.util.math.BlockPos;
import cofh.core.fluid.FluidTankCore;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.ITickable;

public class TileTapper extends TileDeviceBase implements ITickable
{
    private static final int TYPE;
    private static final int NUM_LEAVES = 3;
    private static final int TIME_CONSTANT = 500;
    private static boolean requireFertilizer;
    private static int boostCycles;
    private int timeConstant;
    private FluidStack genFluid;
    private boolean cached;
    private int inputTracker;
    private int outputTrackerFluid;
    private boolean validTree;
    private int boostMult;
    private int boostTime;
    private FluidTankCore tank;
    private BlockPos trunkPos;
    private BlockPos[] leafPos;
    private int offset;
    
    public static void initialize() {
        TileTapper.SIDE_CONFIGS[TileTapper.TYPE] = new SideConfig();
        TileTapper.SIDE_CONFIGS[TileTapper.TYPE].numConfig = 5;
        TileTapper.SIDE_CONFIGS[TileTapper.TYPE].slotGroups = new int[][] { new int[0], { 0 }, new int[0], { 0 }, { 0 } };
        TileTapper.SIDE_CONFIGS[TileTapper.TYPE].sideTypes = new int[] { 0, 1, 4, 7, 8 };
        TileTapper.SIDE_CONFIGS[TileTapper.TYPE].defaultSides = new byte[] { 1, 1, 2, 2, 2, 2 };
        TileTapper.SLOT_CONFIGS[TileTapper.TYPE] = new SlotConfig();
        TileTapper.SLOT_CONFIGS[TileTapper.TYPE].allowInsertionSlot = new boolean[] { true };
        TileTapper.SLOT_CONFIGS[TileTapper.TYPE].allowExtractionSlot = new boolean[] { false };
        GameRegistry.registerTileEntity((Class)TileTapper.class, "thermalexpansion:device_tapper");
        config();
    }
    
    public static void config() {
        final String category = "Device.Tapper";
        BlockDevice.enable[TileTapper.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
        String comment = "If TRUE, the Arboreal Extractor will REQUIRE Phyto-Gro to operate.";
        TileTapper.requireFertilizer = ThermalExpansion.CONFIG.get(category, "RequireFertilizer", TileTapper.requireFertilizer, comment);
        comment = "Adjust this value to set the number of cycles Phyto-Gro lasts.";
        TileTapper.boostCycles = ThermalExpansion.CONFIG.getConfiguration().getInt("FertilizerDuration", category, TileTapper.boostCycles, 2, 64, comment);
    }
    
    public TileTapper() {
        this.timeConstant = 500;
        this.genFluid = new FluidStack(TFFluids.fluidResin, 50);
        this.tank = new FluidTankCore(8000);
        this.leafPos = new BlockPos[3];
        Arrays.fill(this.inventory = new ItemStack[1], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
        this.offset = MathHelper.RANDOM.nextInt(500);
        this.hasAutoInput = true;
        this.hasAutoOutput = true;
        this.enableAutoInput = true;
        this.enableAutoOutput = true;
        this.trunkPos = new BlockPos((Vec3i)this.field_174879_c);
        for (int i = 0; i < 3; ++i) {
            this.leafPos[i] = new BlockPos((Vec3i)this.field_174879_c);
        }
    }
    
    public int getType() {
        return TileTapper.TYPE;
    }
    
    public void blockPlaced() {
        super.blockPlaced();
        if (this.validTree && this.redstoneControlOrDisable()) {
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
        final Fluid curFluid = this.genFluid.getFluid();
        if (this.isActive) {
            if (this.validTree) {
                this.genFluid = TapperManager.getFluid(this.field_145850_b.func_180495_p(this.trunkPos));
                if (this.boostTime > 0) {
                    this.tank.fill(new FluidStack(this.genFluid, this.genFluid.amount * this.boostMult), true);
                    --this.boostTime;
                }
                else {
                    this.boostMult = TapperManager.getFertilizerMultiplier(this.inventory[0]);
                    if (this.boostMult > 0) {
                        this.tank.fill(new FluidStack(this.genFluid, this.genFluid.amount * this.boostMult), true);
                        this.boostTime = TileTapper.boostCycles - 1;
                        this.inventory[0].func_190918_g(1);
                        if (this.inventory[0].func_190916_E() <= 0) {
                            this.inventory[0] = ItemStack.field_190927_a;
                        }
                    }
                    else if (!TileTapper.requireFertilizer) {
                        this.tank.fill(this.genFluid, true);
                    }
                }
                this.updateValidity();
            }
            if (!this.redstoneControlOrDisable() || !this.validTree) {
                this.isActive = false;
            }
        }
        else if (this.validTree && this.redstoneControlOrDisable()) {
            this.isActive = true;
        }
        if (!this.cached) {
            this.updateValidity();
        }
        if (curFluid != this.genFluid.getFluid()) {
            this.sendTilePacket(Side.CLIENT);
        }
        this.transferOutput();
        this.updateIfChanged(curActive);
    }
    
    protected void transferInput() {
        if (!this.getTransferIn()) {
            return;
        }
        for (int i = this.inputTracker + 1; i <= this.inputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.extractItem(0, TileTapper.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.inputTracker = side;
                break;
            }
        }
    }
    
    protected void transferOutput() {
        if (!this.getTransferOut() || this.tank.getFluidAmount() <= 0) {
            return;
        }
        final FluidStack output = new FluidStack(this.tank.getFluid(), Math.min(this.tank.getFluidAmount(), 1000));
        for (int i = this.outputTrackerFluid + 1; i <= this.outputTrackerFluid + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]])) {
                final int toDrain = FluidHelper.insertFluidIntoAdjacentFluidHandler((TileEntity)this, EnumFacing.field_82609_l[side], output, true);
                if (toDrain > 0) {
                    this.tank.drain(toDrain, true);
                    this.outputTrackerFluid = side;
                    break;
                }
            }
        }
    }
    
    protected void updateValidity() {
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            return;
        }
        this.timeConstant = this.getTimeConstant();
        if (this.validTree) {
            if (this.isTrunkBase(this.trunkPos)) {
                final Set<BlockWrapper> leafSet = TapperManager.getLeaf(this.field_145850_b.func_180495_p(this.trunkPos));
                int leafCount = 0;
                for (int i = 0; i < 3; ++i) {
                    final IBlockState state = this.field_145850_b.func_180495_p(this.leafPos[i]);
                    final BlockWrapper target = new BlockWrapper(state.func_177230_c(), state.func_177230_c().func_176201_c(state));
                    if (leafSet.contains(target)) {
                        ++leafCount;
                    }
                }
                if (leafCount >= 3) {
                    Iterable<BlockPos.MutableBlockPos> scanArea = BlockPos.func_177975_b(this.trunkPos, this.trunkPos.func_177982_a(0, this.leafPos[0].func_177956_o() - this.trunkPos.func_177956_o(), 0));
                    for (final BlockPos scan : scanArea) {
                        final IBlockState state2 = this.field_145850_b.func_180495_p(scan);
                        final Material material = state2.func_185904_a();
                        if (material == Material.field_151577_b || material == Material.field_151578_c || material == Material.field_151576_e) {
                            this.validTree = false;
                            this.cached = true;
                            return;
                        }
                    }
                    scanArea = BlockPos.func_177975_b(this.field_174879_c.func_177982_a(0, 1, 0), this.field_174879_c.func_177982_a(0, this.leafPos[0].func_177956_o() - this.field_174879_c.func_177956_o(), 0));
                    for (final BlockPos scan : scanArea) {
                        final IBlockState state2 = this.field_145850_b.func_180495_p(scan);
                        if (state2.func_177230_c() == TEBlocks.blockDevice && TEBlocks.blockDevice.func_176201_c(state2) == TileTapper.TYPE) {
                            this.validTree = false;
                            this.cached = true;
                            return;
                        }
                    }
                    this.cached = true;
                    this.genFluid = TapperManager.getFluid(this.field_145850_b.func_180495_p(this.trunkPos));
                    return;
                }
            }
            this.validTree = false;
        }
        if (this.isTrunkBase(this.field_174879_c.func_177976_e())) {
            this.trunkPos = this.field_174879_c.func_177976_e();
        }
        else if (this.isTrunkBase(this.field_174879_c.func_177974_f())) {
            this.trunkPos = this.field_174879_c.func_177974_f();
        }
        else if (this.isTrunkBase(this.field_174879_c.func_177978_c())) {
            this.trunkPos = this.field_174879_c.func_177978_c();
        }
        else if (this.isTrunkBase(this.field_174879_c.func_177968_d())) {
            this.trunkPos = this.field_174879_c.func_177968_d();
        }
        if (!this.isTrunkBase(this.trunkPos)) {
            this.validTree = false;
            this.cached = true;
            return;
        }
        final Iterable<BlockPos.MutableBlockPos> area = BlockPos.func_177975_b(this.field_174879_c.func_177982_a(-1, 0, -1), this.field_174879_c.func_177982_a(1, Math.min(256 - this.field_174879_c.func_177956_o(), 40), 1));
        final Set<BlockWrapper> leafSet2 = TapperManager.getLeaf(this.field_145850_b.func_180495_p(this.trunkPos));
        int leafCount2 = 0;
        for (final BlockPos scan : area) {
            final IBlockState state2 = this.field_145850_b.func_180495_p(scan);
            final BlockWrapper target2 = new BlockWrapper(state2.func_177230_c(), state2.func_177230_c().func_176201_c(state2));
            if (leafSet2.contains(target2)) {
                this.leafPos[leafCount2] = new BlockPos((Vec3i)scan);
                if (++leafCount2 >= 3) {
                    break;
                }
                continue;
            }
        }
        if (leafCount2 >= 3) {
            Iterable<BlockPos.MutableBlockPos> scanArea2 = BlockPos.func_177975_b(this.trunkPos, this.trunkPos.func_177982_a(0, this.leafPos[0].func_177956_o() - this.trunkPos.func_177956_o(), 0));
            for (final BlockPos scan2 : scanArea2) {
                final IBlockState state3 = this.field_145850_b.func_180495_p(scan2);
                final Material material2 = state3.func_185904_a();
                if (material2 == Material.field_151577_b || material2 == Material.field_151578_c || material2 == Material.field_151576_e) {
                    this.validTree = false;
                    this.cached = true;
                    return;
                }
            }
            scanArea2 = BlockPos.func_177975_b(this.field_174879_c.func_177982_a(0, 1, 0), this.field_174879_c.func_177982_a(0, this.leafPos[0].func_177956_o() - this.field_174879_c.func_177956_o(), 0));
            for (final BlockPos scan2 : scanArea2) {
                final IBlockState state3 = this.field_145850_b.func_180495_p(scan2);
                if (state3.func_177230_c() == TEBlocks.blockDevice && TEBlocks.blockDevice.func_176201_c(state3) == TileTapper.TYPE) {
                    this.validTree = false;
                    this.cached = true;
                    return;
                }
            }
            this.validTree = true;
            this.genFluid = TapperManager.getFluid(this.field_145850_b.func_180495_p(this.trunkPos));
        }
        this.cached = true;
    }
    
    protected boolean timeCheckOffset() {
        return (this.field_145850_b.func_82737_E() + this.offset) % this.timeConstant == 0L;
    }
    
    protected int getTimeConstant() {
        int constant = 250;
        final Iterable<BlockPos.MutableBlockPos> area = BlockPos.func_177975_b(this.trunkPos.func_177982_a(-1, 0, -1), this.trunkPos.func_177982_a(1, 0, 1));
        for (final BlockPos scan : area) {
            if (isTapper(this.field_145850_b.func_180495_p(scan))) {
                constant += 250;
            }
        }
        return MathHelper.clamp(constant, 500, 1000);
    }
    
    protected boolean isTrunkBase(final BlockPos checkPos) {
        final IBlockState state = this.field_145850_b.func_180495_p(checkPos.func_177977_b());
        final Material material = state.func_185904_a();
        return (material == Material.field_151577_b || material == Material.field_151578_c || material == Material.field_151576_e) && TapperManager.mappingExists(this.field_145850_b.func_180495_p(checkPos)) && TapperManager.mappingExists(this.field_145850_b.func_180495_p(checkPos.func_177984_a())) && TapperManager.mappingExists(this.field_145850_b.func_180495_p(checkPos.func_177981_b(2)));
    }
    
    protected static boolean isTapper(final IBlockState state) {
        return state.func_177230_c() == TEBlocks.blockDevice && state.func_177229_b((IProperty)BlockDevice.VARIANT) == BlockDevice.Type.TAPPER;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiTapper(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerTapper(inventory, (TileEntity)this);
    }
    
    public int getScaledSpeed(final int scale) {
        if (!this.isActive) {
            return 0;
        }
        return MathHelper.round((double)(scale * this.boostTime / TileTapper.boostCycles));
    }
    
    public FluidTankCore getTank() {
        return this.tank;
    }
    
    public FluidStack getTankFluid() {
        return this.tank.getFluid();
    }
    
    public int getBoostMult() {
        return this.boostMult;
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.validTree = nbt.func_74767_n("Tree");
        this.inputTracker = nbt.func_74762_e("TrackIn");
        this.outputTrackerFluid = nbt.func_74762_e("TrackOut");
        this.tank.readFromNBT(nbt);
        this.boostMult = nbt.func_74762_e("BoostMult");
        this.boostTime = nbt.func_74762_e("BoostTime");
        this.timeConstant = nbt.func_74762_e("TimeConstant");
        if (this.timeConstant <= 0) {
            this.timeConstant = 500;
        }
        for (int i = 0; i < 3; ++i) {
            this.leafPos[i] = new BlockPos(nbt.func_74762_e("LeafX" + i), nbt.func_74762_e("LeafY" + i), nbt.func_74762_e("LeafZ" + i));
        }
        this.trunkPos = new BlockPos(nbt.func_74762_e("TrunkX"), nbt.func_74762_e("TrunkY"), nbt.func_74762_e("TrunkZ"));
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74757_a("Tree", this.validTree);
        nbt.func_74768_a("TrackIn", this.inputTracker);
        nbt.func_74768_a("TrackOut", this.outputTrackerFluid);
        this.tank.writeToNBT(nbt);
        nbt.func_74768_a("BoostMult", this.boostMult);
        nbt.func_74768_a("BoostTime", this.boostTime);
        nbt.func_74768_a("TimeConstant", this.timeConstant);
        for (int i = 0; i < 3; ++i) {
            nbt.func_74768_a("LeafX" + i, this.leafPos[i].func_177958_n());
            nbt.func_74768_a("LeafY" + i, this.leafPos[i].func_177956_o());
            nbt.func_74768_a("LeafZ" + i, this.leafPos[i].func_177952_p());
        }
        nbt.func_74768_a("TrunkX", this.trunkPos.func_177958_n());
        nbt.func_74768_a("TrunkY", this.trunkPos.func_177956_o());
        nbt.func_74768_a("TrunkZ", this.trunkPos.func_177952_p());
        return nbt;
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addInt(this.boostTime);
        payload.addInt(this.boostMult);
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addBool(this.validTree);
        payload.addFluidStack(this.genFluid);
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.boostTime = payload.getInt();
        this.boostMult = payload.getInt();
        this.tank.setFluid(payload.getFluidStack());
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.validTree = payload.getBool();
        this.genFluid = payload.getFluidStack();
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
            return (side != this.facing) ? TETextures.DEVICE_SIDE : (this.isActive ? RenderHelper.getFluidTexture(this.genFluid) : TETextures.DEVICE_FACE[TileTapper.TYPE]);
        }
        else {
            if (side < 6) {
                return (side != this.facing) ? TETextures.CONFIG[this.sideConfig.sideTypes[this.sideCache[side]]] : (this.isActive ? TETextures.DEVICE_ACTIVE[TileTapper.TYPE] : TETextures.DEVICE_FACE[TileTapper.TYPE]);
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
        return this.genFluid;
    }
    
    @Override
    public int getColorMask(final BlockRenderLayer layer, final EnumFacing side) {
        return (layer == BlockRenderLayer.SOLID && side.ordinal() == this.facing && this.isActive) ? (this.genFluid.getFluid().getColor(this.genFluid) << 8 | 0xFF) : super.getColorMask(layer, side);
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return TapperManager.getFertilizerMultiplier(stack) > 0;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankInfo info = TileTapper.this.tank.getInfo();
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info.fluid, info.capacity, false, true) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    return 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileTapper.this.sideConfig.sideTypes[TileTapper.this.sideCache[from.ordinal()]])) {
                        return TileTapper.this.tank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileTapper.this.sideConfig.sideTypes[TileTapper.this.sideCache[from.ordinal()]])) {
                        return TileTapper.this.tank.drain(maxDrain, doDrain);
                    }
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TYPE = BlockDevice.Type.TAPPER.getMetadata();
        TileTapper.requireFertilizer = false;
        TileTapper.boostCycles = 8;
    }
}
