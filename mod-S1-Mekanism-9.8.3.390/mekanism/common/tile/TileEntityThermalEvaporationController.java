// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.fluids.FluidUtil;
import mekanism.common.util.InventoryUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import net.minecraft.util.math.BlockPos;
import mekanism.common.util.TileUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.util.FluidContainerUtils;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.Block;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.machines.ThermalEvaporationRecipe;
import mekanism.common.Mekanism;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.config.MekanismConfig;
import mekanism.common.recipe.inputs.FluidInput;
import mekanism.common.recipe.outputs.FluidOutput;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.HashSet;
import mekanism.api.IEvaporationSolar;
import mekanism.api.Coord4D;
import java.util.Set;
import net.minecraftforge.fluids.FluidTank;
import mekanism.common.base.ITankManager;
import mekanism.common.base.IActiveState;

public class TileEntityThermalEvaporationController extends TileEntityThermalEvaporationBlock implements IActiveState, ITankManager
{
    public static final int MAX_OUTPUT = 10000;
    public static final int MAX_SOLARS = 4;
    public static final int MAX_HEIGHT = 18;
    private static final int[] SLOTS;
    public FluidTank inputTank;
    public FluidTank outputTank;
    public Set<Coord4D> tankParts;
    public IEvaporationSolar[] solars;
    public boolean temperatureSet;
    public double partialInput;
    public double partialOutput;
    public float biomeTemp;
    public float temperature;
    public float heatToAbsorb;
    public float lastGain;
    public int height;
    public boolean structured;
    public boolean controllerConflict;
    public boolean isLeftOnFace;
    public int renderY;
    public boolean updatedThisTick;
    public int clientSolarAmount;
    public boolean clientStructured;
    public boolean cacheStructure;
    public float prevScale;
    public float totalLoss;
    
    public TileEntityThermalEvaporationController() {
        super("ThermalEvaporationController");
        this.inputTank = new FluidTank(0);
        this.outputTank = new FluidTank(10000);
        this.tankParts = new HashSet<Coord4D>();
        this.solars = new IEvaporationSolar[4];
        this.temperatureSet = false;
        this.partialInput = 0.0;
        this.partialOutput = 0.0;
        this.biomeTemp = 0.0f;
        this.temperature = 0.0f;
        this.heatToAbsorb = 0.0f;
        this.lastGain = 0.0f;
        this.height = 0;
        this.structured = false;
        this.controllerConflict = false;
        this.updatedThisTick = false;
        this.cacheStructure = false;
        this.totalLoss = 0.0f;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(TileEntityThermalEvaporationController.SLOTS.length, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            this.updatedThisTick = false;
            if (this.ticker == 5) {
                this.refresh();
            }
            if (this.structured) {
                this.updateTemperature();
            }
            this.manageBuckets();
            final ThermalEvaporationRecipe recipe = this.getRecipe();
            if (this.canOperate(recipe)) {
                final int outputNeeded = this.outputTank.getCapacity() - this.outputTank.getFluidAmount();
                final int inputStored = this.inputTank.getFluidAmount();
                final double outputRatio = ((FluidOutput)recipe.recipeOutput).output.amount / (double)((FluidInput)recipe.recipeInput).ingredient.amount;
                final double tempMult = Math.max(0.0f, this.getTemperature()) * MekanismConfig.current().general.evaporationTempMultiplier.val();
                double inputToUse = tempMult * ((FluidInput)recipe.recipeInput).ingredient.amount * (this.height / 18.0f);
                inputToUse = Math.min(this.inputTank.getFluidAmount(), inputToUse);
                inputToUse = Math.min(inputToUse, outputNeeded / outputRatio);
                this.lastGain = (float)inputToUse / ((FluidInput)recipe.recipeInput).ingredient.amount;
                this.partialInput += inputToUse;
                if (this.partialInput >= 1.0) {
                    final int inputInt = (int)Math.floor(this.partialInput);
                    this.inputTank.drain(inputInt, true);
                    this.partialInput %= 1.0;
                    this.partialOutput += inputInt / (double)((FluidInput)recipe.recipeInput).ingredient.amount;
                }
                if (this.partialOutput >= 1.0) {
                    final int outputInt = (int)Math.floor(this.partialOutput);
                    this.outputTank.fill(new FluidStack(((FluidOutput)recipe.recipeOutput).output.getFluid(), outputInt), true);
                    this.partialOutput %= 1.0;
                }
            }
            else {
                this.lastGain = 0.0f;
            }
            if (this.structured && Math.abs(this.inputTank.getFluidAmount() / (float)this.inputTank.getCapacity() - this.prevScale) > 0.01) {
                Mekanism.packetHandler.sendUpdatePacket(this);
                this.prevScale = this.inputTank.getFluidAmount() / (float)this.inputTank.getCapacity();
            }
        }
    }
    
    public ThermalEvaporationRecipe getRecipe() {
        return RecipeHandler.getThermalEvaporationRecipe(new FluidInput(this.inputTank.getFluid()));
    }
    
    @Override
    public void onChunkUnload() {
        super.onChunkUnload();
        this.refresh();
    }
    
    @Override
    public void onNeighborChange(final Block block) {
        super.onNeighborChange(block);
        this.refresh();
    }
    
    public boolean hasRecipe(final Fluid fluid) {
        return fluid != null && RecipeHandler.Recipe.THERMAL_EVAPORATION_PLANT.containsRecipe(fluid);
    }
    
    protected void refresh() {
        if (!this.field_145850_b.field_72995_K && !this.updatedThisTick) {
            this.clearStructure();
            this.structured = this.buildStructure();
            if (this.structured != this.clientStructured) {
                Mekanism.packetHandler.sendUpdatePacket(this);
                this.clientStructured = this.structured;
            }
            if (this.structured) {
                this.inputTank.setCapacity(this.getMaxFluid());
                if (this.inputTank.getFluid() != null) {
                    this.inputTank.getFluid().amount = Math.min(this.inputTank.getFluid().amount, this.getMaxFluid());
                }
            }
            else {
                this.clearStructure();
            }
        }
    }
    
    public boolean canOperate(final ThermalEvaporationRecipe recipe) {
        return this.structured && this.height >= 3 && this.height <= 18 && this.inputTank.getFluid() != null && recipe != null && recipe.canOperate(this.inputTank, this.outputTank);
    }
    
    private void manageBuckets() {
        if (this.outputTank.getFluid() != null && FluidContainerUtils.isFluidContainer((ItemStack)this.inventory.get(2))) {
            FluidContainerUtils.handleContainerItemFill(this, this.outputTank, 2, 3);
        }
        if (this.structured && FluidContainerUtils.isFluidContainer((ItemStack)this.inventory.get(0))) {
            FluidContainerUtils.handleContainerItemEmpty(this, this.inputTank, 0, 1, new FluidContainerUtils.FluidChecker() {
                @Override
                public boolean isValid(final Fluid f) {
                    return TileEntityThermalEvaporationController.this.hasRecipe(f);
                }
            });
        }
    }
    
    private void updateTemperature() {
        if (!this.temperatureSet) {
            this.biomeTemp = this.field_145850_b.getBiomeForCoordsBody(this.func_174877_v()).func_180626_a(this.func_174877_v());
            this.temperatureSet = true;
        }
        this.heatToAbsorb += (float)(this.getActiveSolars() * MekanismConfig.current().general.evaporationSolarMultiplier.val());
        this.temperature += this.heatToAbsorb / this.height;
        final float biome = this.biomeTemp - 0.5f;
        final float base = (biome > 0.0f) ? (biome * 20.0f) : (this.biomeTemp * 40.0f);
        if (Math.abs(this.temperature - base) < 0.001) {
            this.temperature = base;
        }
        float incr = (float)Math.sqrt(Math.abs(this.temperature - base)) * (float)MekanismConfig.current().general.evaporationHeatDissipation.val();
        if (this.temperature > base) {
            incr = -incr;
        }
        final float prev = this.temperature;
        this.temperature = (float)Math.min(MekanismConfig.current().general.evaporationMaxTemp.val(), this.temperature + incr / this.height);
        if (incr < 0.0f) {
            this.totalLoss = prev - this.temperature;
        }
        else {
            this.totalLoss = 0.0f;
        }
        this.heatToAbsorb = 0.0f;
        MekanismUtils.saveChunk(this);
    }
    
    public float getTemperature() {
        return this.temperature;
    }
    
    public int getActiveSolars() {
        if (this.field_145850_b.field_72995_K) {
            return this.clientSolarAmount;
        }
        int ret = 0;
        for (final IEvaporationSolar solar : this.solars) {
            if (solar != null && solar.canSeeSun()) {
                ++ret;
            }
        }
        return ret;
    }
    
    public boolean buildStructure() {
        final EnumFacing right = MekanismUtils.getRight(this.facing);
        final EnumFacing left = MekanismUtils.getLeft(this.facing);
        this.height = 0;
        this.controllerConflict = false;
        this.updatedThisTick = true;
        Coord4D startPoint;
        for (startPoint = Coord4D.get(this); startPoint.offset(EnumFacing.UP).getTileEntity((IBlockAccess)this.field_145850_b) instanceof TileEntityThermalEvaporationBlock; startPoint = startPoint.offset(EnumFacing.UP)) {}
        final Coord4D test = startPoint.offset(EnumFacing.DOWN).offset(right, 2);
        this.isLeftOnFace = (test.getTileEntity((IBlockAccess)this.field_145850_b) instanceof TileEntityThermalEvaporationBlock);
        startPoint = startPoint.offset(left, this.isLeftOnFace ? 1 : 2);
        if (!this.scanTopLayer(startPoint)) {
            return false;
        }
        this.height = 1;
        Coord4D middlePointer;
        for (middlePointer = startPoint.offset(EnumFacing.DOWN); this.scanLowerLayer(middlePointer); middlePointer = middlePointer.offset(EnumFacing.DOWN)) {}
        this.renderY = middlePointer.y + 1;
        if (this.height < 3 || this.height > 18) {
            this.height = 0;
            return false;
        }
        this.structured = true;
        this.func_70296_d();
        return true;
    }
    
    public boolean scanTopLayer(final Coord4D current) {
        final EnumFacing right = MekanismUtils.getRight(this.facing);
        final EnumFacing back = MekanismUtils.getBack(this.facing);
        for (int x = 0; x < 4; ++x) {
            for (int z = 0; z < 4; ++z) {
                final Coord4D pointer = current.offset(right, x).offset(back, z);
                final TileEntity pointerTile = pointer.getTileEntity((IBlockAccess)this.field_145850_b);
                final int corner = this.getCorner(x, z);
                if (corner != -1) {
                    if (!this.addSolarPanel(pointer.getTileEntity((IBlockAccess)this.field_145850_b), corner) && (pointer.offset(EnumFacing.UP).getTileEntity((IBlockAccess)this.field_145850_b) instanceof TileEntityThermalEvaporationBlock || !this.addTankPart(pointerTile))) {
                        return false;
                    }
                }
                else if ((x == 1 || x == 2) && (z == 1 || z == 2)) {
                    if (!pointer.isAirBlock((IBlockAccess)this.field_145850_b)) {
                        return false;
                    }
                }
                else if (pointer.offset(EnumFacing.UP).getTileEntity((IBlockAccess)this.field_145850_b) instanceof TileEntityThermalEvaporationBlock || !this.addTankPart(pointerTile)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public int getMaxFluid() {
        return this.height * 4 * 64000;
    }
    
    public int getCorner(final int x, final int z) {
        if (x == 0 && z == 0) {
            return 0;
        }
        if (x == 0 && z == 3) {
            return 1;
        }
        if (x == 3 && z == 0) {
            return 2;
        }
        if (x == 3 && z == 3) {
            return 3;
        }
        return -1;
    }
    
    public boolean scanLowerLayer(final Coord4D current) {
        final EnumFacing right = MekanismUtils.getRight(this.facing);
        final EnumFacing back = MekanismUtils.getBack(this.facing);
        boolean foundCenter = false;
        for (int x = 0; x < 4; ++x) {
            for (int z = 0; z < 4; ++z) {
                final Coord4D pointer = current.offset(right, x).offset(back, z);
                final TileEntity pointerTile = pointer.getTileEntity((IBlockAccess)this.field_145850_b);
                if ((x == 1 || x == 2) && (z == 1 || z == 2)) {
                    if (pointerTile instanceof TileEntityThermalEvaporationBlock) {
                        if (!foundCenter) {
                            if (x != 1 || z != 1) {
                                this.height = -1;
                                return false;
                            }
                            foundCenter = true;
                        }
                    }
                    else if (foundCenter || !pointer.isAirBlock((IBlockAccess)this.field_145850_b)) {
                        this.height = -1;
                        return false;
                    }
                }
                else if (!this.addTankPart(pointerTile)) {
                    this.height = -1;
                    return false;
                }
            }
        }
        ++this.height;
        return !foundCenter;
    }
    
    public boolean addTankPart(final TileEntity tile) {
        if (tile instanceof TileEntityThermalEvaporationBlock && (tile == this || !(tile instanceof TileEntityThermalEvaporationController))) {
            if (tile != this) {
                ((TileEntityThermalEvaporationBlock)tile).addToStructure(Coord4D.get(this));
                this.tankParts.add(Coord4D.get(tile));
            }
            return true;
        }
        if (tile != this && tile instanceof TileEntityThermalEvaporationController) {
            this.controllerConflict = true;
        }
        return false;
    }
    
    public boolean addSolarPanel(final TileEntity tile, final int i) {
        if (tile != null && !tile.func_145837_r() && CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.EVAPORATION_SOLAR_CAPABILITY, EnumFacing.DOWN)) {
            this.solars[i] = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.EVAPORATION_SOLAR_CAPABILITY, EnumFacing.DOWN);
            return true;
        }
        return false;
    }
    
    public int getScaledTempLevel(final int i) {
        return (int)(i * Math.min(1.0, this.getTemperature() / MekanismConfig.current().general.evaporationMaxTemp.val()));
    }
    
    public Coord4D getRenderLocation() {
        if (!this.structured) {
            return null;
        }
        final EnumFacing right = MekanismUtils.getRight(this.facing);
        Coord4D renderLocation = Coord4D.get(this).offset(right);
        renderLocation = (this.isLeftOnFace ? renderLocation.offset(right) : renderLocation);
        renderLocation = renderLocation.offset(right.func_176734_d()).offset(MekanismUtils.getBack(this.facing));
        renderLocation.y = this.renderY;
        switch (this.facing) {
            case SOUTH: {
                renderLocation = renderLocation.offset(EnumFacing.NORTH).offset(EnumFacing.WEST);
                break;
            }
            case WEST: {
                renderLocation = renderLocation.offset(EnumFacing.NORTH);
                break;
            }
            case EAST: {
                renderLocation = renderLocation.offset(EnumFacing.WEST);
                break;
            }
        }
        return renderLocation;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            TileUtils.readTankData(dataStream, this.inputTank);
            TileUtils.readTankData(dataStream, this.outputTank);
            this.structured = dataStream.readBoolean();
            this.controllerConflict = dataStream.readBoolean();
            this.clientSolarAmount = dataStream.readInt();
            this.height = dataStream.readInt();
            this.temperature = dataStream.readFloat();
            this.biomeTemp = dataStream.readFloat();
            this.isLeftOnFace = dataStream.readBoolean();
            this.lastGain = dataStream.readFloat();
            this.totalLoss = dataStream.readFloat();
            this.renderY = dataStream.readInt();
            if (this.structured != this.clientStructured) {
                this.inputTank.setCapacity(this.getMaxFluid());
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
                if (this.structured) {
                    final BlockPos corner1 = this.getRenderLocation().getPos().func_177972_a(EnumFacing.WEST).func_177972_a(EnumFacing.NORTH).func_177977_b();
                    final BlockPos corner2 = corner1.func_177967_a(EnumFacing.EAST, 3).func_177967_a(EnumFacing.SOUTH, 3).func_177981_b(this.height - 1);
                    Mekanism.proxy.doMultiblockSparkle(this, corner1, corner2, tile -> tile instanceof TileEntityThermalEvaporationBlock);
                }
                this.clientStructured = this.structured;
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        TileUtils.addTankData(data, this.inputTank);
        TileUtils.addTankData(data, this.outputTank);
        data.add((Object)this.structured);
        data.add((Object)this.controllerConflict);
        data.add((Object)this.getActiveSolars());
        data.add((Object)this.height);
        data.add((Object)this.temperature);
        data.add((Object)this.biomeTemp);
        data.add((Object)this.isLeftOnFace);
        data.add((Object)this.lastGain);
        data.add((Object)this.totalLoss);
        data.add((Object)this.renderY);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.inputTank.readFromNBT(nbtTags.func_74775_l("waterTank"));
        this.outputTank.readFromNBT(nbtTags.func_74775_l("brineTank"));
        this.temperature = nbtTags.func_74760_g("temperature");
        this.partialInput = nbtTags.func_74769_h("partialWater");
        this.partialOutput = nbtTags.func_74769_h("partialBrine");
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74782_a("waterTank", (NBTBase)this.inputTank.writeToNBT(new NBTTagCompound()));
        nbtTags.func_74782_a("brineTank", (NBTBase)this.outputTank.writeToNBT(new NBTTagCompound()));
        nbtTags.func_74776_a("temperature", this.temperature);
        nbtTags.func_74780_a("partialWater", this.partialInput);
        nbtTags.func_74780_a("partialBrine", this.partialOutput);
        return nbtTags;
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    @Override
    public TileEntityThermalEvaporationController getController() {
        return this.structured ? this : null;
    }
    
    public void clearStructure() {
        for (final Coord4D tankPart : this.tankParts) {
            final TileEntity tile = tankPart.getTileEntity((IBlockAccess)this.field_145850_b);
            if (tile instanceof TileEntityThermalEvaporationBlock) {
                ((TileEntityThermalEvaporationBlock)tile).controllerGone();
            }
        }
        this.tankParts.clear();
        this.solars = new IEvaporationSolar[] { null, null, null, null };
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return TileEntityThermalEvaporationController.INFINITE_EXTENT_AABB;
    }
    
    @Override
    public boolean getActive() {
        return this.structured;
    }
    
    @Override
    public void setActive(final boolean active) {
    }
    
    @Override
    public boolean renderUpdate() {
        return true;
    }
    
    @Override
    public boolean lightUpdate() {
        return false;
    }
    
    @Override
    public Object[] getTanks() {
        return new Object[] { this.inputTank, this.outputTank };
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return (this.getController() == null) ? InventoryUtils.EMPTY : TileEntityThermalEvaporationController.SLOTS;
    }
    
    @Override
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack stack) {
        if (slot == 0) {
            return FluidContainerUtils.isFluidContainer(stack) && FluidUtil.getFluidContained(stack) != null;
        }
        return slot == 2 && FluidContainerUtils.isFluidContainer(stack) && FluidUtil.getFluidContained(stack) == null;
    }
    
    @Override
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && super.isCapabilityDisabled(capability, side);
    }
    
    static {
        SLOTS = new int[] { 0, 1, 2, 3 };
    }
}
