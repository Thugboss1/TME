// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.api.IEEnums;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.common.model.TRSRTransformation;
import java.util.Optional;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.entity.EntityLivingBase;
import java.util.Collection;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import blusunrize.immersiveengineering.common.util.network.MessageTileSync;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.items.ItemHandlerHelper;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.ApiUtils;
import blusunrize.immersiveengineering.common.util.inventory.IEInventoryHandler;
import blusunrize.immersiveengineering.common.Config;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.items.IItemHandler;
import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import net.minecraftforge.fluids.FluidTank;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityBelljar extends TileEntityIEBase implements ITickable, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.IHasDummyBlocks, IIEInventory, EnergyHelper.IIEInternalFluxHandler, IEBlockInterfaces.IGuiTile, IOBJModelCallback<IBlockState>
{
    public static final int SLOT_SOIL = 0;
    public static final int SLOT_SEED = 1;
    public static final int SLOT_FERTILIZER = 2;
    public EnumFacing facing;
    public int dummy;
    private NonNullList<ItemStack> inventory;
    public FluidTank tank;
    public FluxStorage energyStorage;
    private BelljarHandler.IPlantHandler curPlantHandler;
    public int fertilizerAmount;
    public float fertilizerMod;
    private float growth;
    public float renderGrowth;
    public boolean renderActive;
    IItemHandler inputHandler;
    IItemHandler outputHandler;
    EnergyHelper.IEForgeEnergyWrapper energyWrapper;
    AxisAlignedBB renderBB;
    
    public TileEntityBelljar() {
        this.facing = EnumFacing.NORTH;
        this.dummy = 0;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(7, (Object)ItemStack.field_190927_a);
        this.tank = new FluidTank(4000) {
            protected void onContentsChanged() {
                TileEntityBelljar.this.sendSyncPacket(2);
            }
            
            public boolean canFillFluidType(final FluidStack fluid) {
                return BelljarHandler.getFluidFertilizerHandler(fluid) != null;
            }
        };
        this.energyStorage = new FluxStorage(16000, Math.max(256, Config.IEConfig.Machines.belljar_consumption));
        this.fertilizerAmount = 0;
        this.fertilizerMod = 1.0f;
        this.growth = 0.0f;
        this.renderGrowth = 0.0f;
        this.renderActive = false;
        this.inputHandler = (IItemHandler)new IEInventoryHandler(1, this, 2, true, false);
        this.outputHandler = (IItemHandler)new IEInventoryHandler(4, this, 3, false, true);
        this.energyWrapper = new EnergyHelper.IEForgeEnergyWrapper(this, null);
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        if (this.dummy != 0 || this.field_145850_b.func_175687_A(this.func_174877_v()) > 0) {
            return;
        }
        final ItemStack soil = (ItemStack)this.inventory.get(0);
        final ItemStack seed = (ItemStack)this.inventory.get(1);
        if (this.func_145831_w().field_72995_K) {
            if (this.energyStorage.getEnergyStored() > Config.IEConfig.Machines.belljar_consumption && this.fertilizerAmount > 0 && this.renderActive) {
                final BelljarHandler.IPlantHandler handler = this.getCurrentPlantHandler();
                if (handler != null && handler.isCorrectSoil(seed, soil) && this.fertilizerAmount > 0) {
                    if (this.renderGrowth < 1.0f) {
                        this.renderGrowth += Config.IEConfig.Machines.belljar_growth_mod * handler.getGrowthStep(seed, soil, this.renderGrowth, this, this.fertilizerMod, true);
                        --this.fertilizerAmount;
                    }
                    else {
                        this.renderGrowth = handler.resetGrowth(seed, soil, this.renderGrowth, this, true);
                    }
                    if (Utils.RAND.nextInt(8) == 0) {
                        final double partX = this.func_174877_v().func_177958_n() + 0.5;
                        final double partY = this.func_174877_v().func_177956_o() + 2.6875;
                        final double partZ = this.func_174877_v().func_177952_p() + 0.5;
                        ImmersiveEngineering.proxy.spawnRedstoneFX(this.func_145831_w(), partX, partY, partZ, 0.25, 0.25, 0.25, 1.0f, 0.55f, 0.1f, 0.1f);
                    }
                }
            }
        }
        else {
            if (!seed.func_190926_b()) {
                final BelljarHandler.IPlantHandler handler = this.getCurrentPlantHandler();
                if (handler != null && handler.isCorrectSoil(seed, soil) && this.fertilizerAmount > 0 && this.energyStorage.extractEnergy(Config.IEConfig.Machines.belljar_consumption, true) == Config.IEConfig.Machines.belljar_consumption) {
                    boolean consume = false;
                    if (this.growth >= 1.0f) {
                        final ItemStack[] outputs = handler.getOutput(seed, soil, this);
                        int canFit = 0;
                        final boolean[] emptySlotsUsed = new boolean[4];
                        for (final ItemStack output : outputs) {
                            if (!output.func_190926_b()) {
                                int j = 3;
                                while (j < 7) {
                                    final ItemStack existing = (ItemStack)this.inventory.get(j);
                                    if ((existing.func_190926_b() && !emptySlotsUsed[j - 3]) || (ItemHandlerHelper.canItemStacksStack(existing, output) && existing.func_190916_E() + output.func_190916_E() <= existing.func_77976_d())) {
                                        ++canFit;
                                        if (existing.func_190926_b()) {
                                            emptySlotsUsed[j - 3] = true;
                                            break;
                                        }
                                        break;
                                    }
                                    else {
                                        ++j;
                                    }
                                }
                            }
                        }
                        if (canFit >= outputs.length) {
                            for (final ItemStack output : outputs) {
                                for (int j = 3; j < 7; ++j) {
                                    final ItemStack existing = (ItemStack)this.inventory.get(j);
                                    if (existing.func_190926_b()) {
                                        this.inventory.set(j, (Object)output.func_77946_l());
                                        break;
                                    }
                                    if (ItemHandlerHelper.canItemStacksStack(existing, output) && existing.func_190916_E() + output.func_190916_E() <= existing.func_77976_d()) {
                                        existing.func_190917_f(output.func_190916_E());
                                        break;
                                    }
                                }
                            }
                            this.growth = handler.resetGrowth(seed, soil, this.growth, this, false);
                            consume = true;
                        }
                    }
                    else if (this.growth < 1.0f) {
                        this.growth += Config.IEConfig.Machines.belljar_growth_mod * handler.getGrowthStep(seed, soil, this.growth, this, this.fertilizerMod, false);
                        consume = true;
                        if (this.field_145850_b.func_82737_E() % 32L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0x1F)) {
                            this.sendSyncPacket(0);
                        }
                    }
                    if (consume) {
                        this.energyStorage.extractEnergy(Config.IEConfig.Machines.belljar_consumption, false);
                        --this.fertilizerAmount;
                        if (!this.renderActive) {
                            this.renderActive = true;
                            this.sendSyncPacket(0);
                        }
                    }
                    else if (this.renderActive) {
                        this.renderActive = false;
                        this.sendSyncPacket(0);
                    }
                }
                else {
                    this.growth = 0.0f;
                }
                if (this.fertilizerAmount <= 0 && this.tank.getFluidAmount() >= Config.IEConfig.Machines.belljar_fluid) {
                    final BelljarHandler.FluidFertilizerHandler fluidFert = BelljarHandler.getFluidFertilizerHandler(this.tank.getFluid());
                    if (fluidFert != null) {
                        this.fertilizerMod = fluidFert.getGrowthMultiplier(this.tank.getFluid(), seed, soil, this);
                        this.tank.drain(Config.IEConfig.Machines.belljar_fluid, true);
                        final ItemStack fertilizer = (ItemStack)this.inventory.get(2);
                        if (!fertilizer.func_190926_b()) {
                            final BelljarHandler.ItemFertilizerHandler itemFert = BelljarHandler.getItemFertilizerHandler(fertilizer);
                            if (itemFert != null) {
                                this.fertilizerMod *= itemFert.getGrowthMultiplier(fertilizer, seed, soil, this);
                            }
                            fertilizer.func_190918_g(1);
                            if (fertilizer.func_190916_E() <= 0) {
                                this.inventory.set(2, (Object)ItemStack.field_190927_a);
                            }
                        }
                        this.fertilizerAmount = Config.IEConfig.Machines.belljar_fertilizer;
                        this.sendSyncPacket(1);
                    }
                }
            }
            else {
                this.growth = 0.0f;
            }
            if (this.field_145850_b.func_82737_E() % 8L == 0L) {
                final BlockPos outputPos = this.func_174877_v().func_177984_a().func_177972_a(this.facing.func_176734_d());
                final TileEntity outputTile = Utils.getExistingTileEntity(this.field_145850_b, outputPos);
                if (outputTile != null) {
                    for (int i = 3; i < 7; ++i) {
                        final ItemStack outStack = (ItemStack)this.inventory.get(i);
                        if (!outStack.func_190926_b()) {
                            int outCount = Math.min(outStack.func_190916_E(), 16);
                            ItemStack stack = Utils.copyStackWithAmount(outStack, outCount);
                            stack = Utils.insertStackIntoInventory(outputTile, stack, this.facing);
                            if (!stack.func_190926_b()) {
                                outCount -= stack.func_190916_E();
                            }
                            outStack.func_190918_g(outCount);
                            if (outStack.func_190916_E() <= 0) {
                                this.inventory.set(i, (Object)ItemStack.field_190927_a);
                            }
                        }
                    }
                }
            }
        }
    }
    
    public BelljarHandler.IPlantHandler getCurrentPlantHandler() {
        final ItemStack seed = (ItemStack)this.inventory.get(1);
        if (this.curPlantHandler == null || !this.curPlantHandler.isValid(seed)) {
            this.curPlantHandler = BelljarHandler.getHandler(seed);
        }
        return this.curPlantHandler;
    }
    
    protected void sendSyncPacket(final int type) {
        final NBTTagCompound nbt = new NBTTagCompound();
        if (type == 0) {
            nbt.func_74776_a("growth", this.growth);
            nbt.func_74768_a("energy", this.energyStorage.getEnergyStored());
            nbt.func_74757_a("renderActive", this.renderActive);
        }
        else if (type == 1) {
            nbt.func_74768_a("fertilizerAmount", this.fertilizerAmount);
            nbt.func_74776_a("fertilizerMod", this.fertilizerMod);
        }
        else if (type == 2) {
            nbt.func_74782_a("tank", (NBTBase)this.tank.writeToNBT(new NBTTagCompound()));
        }
        ImmersiveEngineering.packetHandler.sendToAllAround((IMessage)new MessageTileSync(this, nbt), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), 128.0));
    }
    
    @Override
    public void receiveMessageFromServer(final NBTTagCompound message) {
        if (message.func_74764_b("growth")) {
            this.renderGrowth = message.func_74760_g("growth");
        }
        if (message.func_74764_b("renderActive")) {
            this.renderActive = message.func_74767_n("renderActive");
        }
        if (message.func_74764_b("energy")) {
            this.energyStorage.setEnergy(message.func_74762_e("energy"));
        }
        if (message.func_74764_b("fertilizerAmount")) {
            this.fertilizerAmount = message.func_74762_e("fertilizerAmount");
        }
        if (message.func_74764_b("fertilizerMod")) {
            this.fertilizerMod = message.func_74760_g("fertilizerMod");
        }
        if (message.func_74764_b("tank")) {
            this.tank.readFromNBT(message.func_74775_l("tank"));
        }
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.dummy = nbt.func_74762_e("dummy");
        this.inventory = Utils.readInventory(nbt.func_150295_c("inventory", 10), 7);
        this.energyStorage.readFromNBT(nbt);
        this.tank.readFromNBT(nbt.func_74775_l("tank"));
        this.fertilizerAmount = nbt.func_74762_e("fertilizerAmount");
        this.fertilizerMod = nbt.func_74760_g("fertilizerMod");
        this.growth = nbt.func_74760_g("growth");
        this.renderBB = null;
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74768_a("dummy", this.dummy);
        nbt.func_74782_a("inventory", (NBTBase)Utils.writeInventory((Collection<ItemStack>)this.inventory));
        this.energyStorage.writeToNBT(nbt);
        final NBTTagCompound tankTag = this.tank.writeToNBT(new NBTTagCompound());
        nbt.func_74782_a("tank", (NBTBase)tankTag);
        nbt.func_74768_a("fertilizerAmount", this.fertilizerAmount);
        nbt.func_74776_a("fertilizerMod", this.fertilizerMod);
        nbt.func_74776_a("growth", this.growth);
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    public int getFacingLimitation() {
        return 2;
    }
    
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return false;
    }
    
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return true;
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return true;
    }
    
    public float[] getBlockBounds() {
        return null;
    }
    
    public boolean isDummy() {
        return this.dummy != 0;
    }
    
    public void placeDummies(final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        for (int i = 1; i <= 2; ++i) {
            this.field_145850_b.func_175656_a(pos.func_177981_b(i), state);
            ((TileEntityBelljar)this.field_145850_b.func_175625_s(pos.func_177981_b(i))).dummy = i;
            ((TileEntityBelljar)this.field_145850_b.func_175625_s(pos.func_177981_b(i))).facing = this.facing;
        }
    }
    
    public void breakDummies(final BlockPos pos, final IBlockState state) {
        for (int i = 0; i <= 2; ++i) {
            final BlockPos p = this.func_174877_v().func_177979_c(this.dummy).func_177981_b(i);
            if (this.field_145850_b.func_175625_s(p) instanceof TileEntityBelljar) {
                this.field_145850_b.func_175698_g(p);
            }
        }
    }
    
    public NonNullList<ItemStack> getInventory() {
        return this.inventory;
    }
    
    public boolean isStackValid(final int slot, final ItemStack stack) {
        return slot != 2 || BelljarHandler.getItemFertilizerHandler(stack) != null;
    }
    
    public int getSlotLimit(final int slot) {
        return (slot < 2) ? 1 : 64;
    }
    
    public void doGraphicalUpdates(final int slot) {
        if (slot == 0) {
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
        }
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if (this.getGuiMaster() != null) {
            if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
                return (this.dummy == 0) ? (facing == null || facing.func_176740_k() != this.facing.func_176746_e().func_176740_k()) : (this.dummy == 1 && (facing == null || facing == this.facing.func_176734_d()));
            }
            if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
                return this.dummy == 0 && (facing == null || facing.func_176740_k() != this.facing.func_176746_e().func_176740_k());
            }
        }
        return super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            if (this.dummy == 0 && (facing == null || facing.func_176740_k() != this.facing.func_176746_e().func_176740_k())) {
                return (T)this.inputHandler;
            }
            if (this.dummy == 1 && (facing == null || facing == this.facing.func_176734_d())) {
                final TileEntityBelljar te = this.getGuiMaster();
                if (te != null) {
                    return (T)te.outputHandler;
                }
            }
        }
        else if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && this.dummy == 0 && (facing == null || facing.func_176740_k() != this.facing.func_176746_e().func_176740_k())) {
            return (T)this.tank;
        }
        return super.getCapability(capability, facing);
    }
    
    public boolean canOpenGui() {
        return true;
    }
    
    public int getGuiID() {
        return 15;
    }
    
    public TileEntityBelljar getGuiMaster() {
        if (this.dummy == 0) {
            return this;
        }
        final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177979_c(this.dummy));
        if (te instanceof TileEntityBelljar) {
            return (TileEntityBelljar)te;
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTextureReplacement(final IBlockState object, final String material) {
        if (!((ItemStack)this.inventory.get(0)).func_190926_b() && "farmland".equals(material)) {
            final ResourceLocation rl = this.getSoilTexture();
            if (rl != null) {
                return ClientUtils.getSprite(rl);
            }
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean shouldRenderGroup(final IBlockState object, final String group) {
        return !"glass".equals(group);
    }
    
    @SideOnly(Side.CLIENT)
    public Optional<TRSRTransformation> applyTransformations(final IBlockState object, final String group, final Optional<TRSRTransformation> transform) {
        return transform;
    }
    
    @SideOnly(Side.CLIENT)
    public String getCacheKey(final IBlockState object) {
        if (!((ItemStack)this.inventory.get(0)).func_190926_b()) {
            final ResourceLocation rl = this.getSoilTexture();
            if (rl != null) {
                return rl.toString();
            }
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    private ResourceLocation getSoilTexture() {
        final ItemStack soil = (ItemStack)this.inventory.get(0);
        ResourceLocation rl = (this.curPlantHandler != null) ? this.curPlantHandler.getSoilTexture((ItemStack)this.inventory.get(1), soil, this) : null;
        if (rl == null) {
            rl = BelljarHandler.getSoilTexture(soil);
        }
        if (rl == null) {
            try {
                final IBlockState state = Utils.getStateFromItemStack(soil);
                if (state != null) {
                    rl = ClientUtils.getSideTexture(state, EnumFacing.UP);
                }
            }
            catch (final Exception e) {
                rl = ClientUtils.getSideTexture(soil, EnumFacing.UP);
            }
        }
        if (rl == null && !soil.func_190926_b() && Utils.isFluidRelatedItemStack(soil)) {
            final FluidStack fs = FluidUtil.getFluidContained(soil);
            if (fs != null) {
                rl = fs.getFluid().getStill(fs);
            }
        }
        return rl;
    }
    
    @Nonnull
    public FluxStorage getFluxStorage() {
        if (this.dummy != 0) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177979_c(this.dummy));
            if (te instanceof TileEntityBelljar) {
                return ((TileEntityBelljar)te).energyStorage;
            }
        }
        return this.energyStorage;
    }
    
    @Nonnull
    public IEEnums.SideConfig getEnergySideConfig(@Nullable final EnumFacing facing) {
        return (facing == null || (this.dummy == 0 && facing.func_176740_k() == this.facing.func_176746_e().func_176740_k()) || (this.dummy == 2 && facing == EnumFacing.UP)) ? IEEnums.SideConfig.INPUT : IEEnums.SideConfig.NONE;
    }
    
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        if (facing == null || (this.dummy == 0 && facing.func_176740_k() == this.facing.func_176746_e().func_176740_k()) || (this.dummy == 2 && facing == EnumFacing.UP)) {
            return this.energyWrapper;
        }
        return null;
    }
    
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.renderBB == null) {
            this.renderBB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 2.0, 1.0).func_186670_a(this.field_174879_c);
        }
        return this.renderBB;
    }
}
