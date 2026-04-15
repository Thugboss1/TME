// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

import forestry.api.multiblock.IMultiblockLogicAlveary;
import forestry.apiculture.gui.ContainerAlveary;
import net.minecraft.inventory.Container;
import forestry.apiculture.gui.GuiAlveary;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import forestry.core.inventory.IInventoryAdapter;
import forestry.core.owner.IOwnerHandler;
import forestry.api.core.IErrorLogic;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import net.minecraft.util.math.Vec3d;
import forestry.api.apiculture.IBeekeepingLogic;
import forestry.api.apiculture.IBeeHousingInventory;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import net.minecraft.world.biome.Biome;
import forestry.api.climate.IClimateListener;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.inventory.ISidedInventory;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import forestry.api.climate.ClimateCapabilities;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import forestry.api.multiblock.IMultiblockController;
import forestry.apiculture.blocks.BlockAlvearyType;
import forestry.core.tiles.IClimatised;
import forestry.core.tiles.ITitled;
import forestry.core.network.IStreamableGui;
import forestry.core.owner.IOwnedTile;
import forestry.api.multiblock.IAlvearyComponent;
import forestry.api.apiculture.IBeeHousing;
import forestry.core.multiblock.MultiblockTileEntityForestry;

public abstract class TileAlveary extends MultiblockTileEntityForestry<MultiblockLogicAlveary> implements IBeeHousing, IAlvearyComponent, IOwnedTile, IStreamableGui, ITitled, IClimatised
{
    private final String unlocalizedTitle;
    
    protected TileAlveary() {
        this(BlockAlvearyType.PLAIN);
    }
    
    protected TileAlveary(final BlockAlvearyType type) {
        super(new MultiblockLogicAlveary());
        this.unlocalizedTitle = "tile.for.alveary." + type + ".name";
    }
    
    @Override
    public void onMachineAssembled(final IMultiblockController multiblockController, final BlockPos minCoord, final BlockPos maxCoord) {
        if (this.field_145850_b.field_72995_K) {
            this.field_145850_b.func_175704_b(this.func_174877_v(), this.func_174877_v());
        }
        this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), false);
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    @Override
    public void onMachineBroken() {
        if (this.field_145850_b.field_72995_K) {
            this.field_145850_b.func_175704_b(this.func_174877_v(), this.func_174877_v());
        }
        this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), false);
        this.func_70296_d();
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || capability == ClimateCapabilities.CLIMATE_LISTENER || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (super.hasCapability((Capability)capability, facing)) {
            return (T)super.getCapability((Capability)capability, facing);
        }
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            if (facing != null) {
                final SidedInvWrapper sidedInvWrapper = new SidedInvWrapper((ISidedInventory)this.getInternalInventory(), facing);
                return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)sidedInvWrapper);
            }
            final InvWrapper invWrapper = new InvWrapper((IInventory)this.getInternalInventory());
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)invWrapper);
        }
        else {
            if (capability == ClimateCapabilities.CLIMATE_LISTENER) {
                final IClimateListener listener = this.getMultiblockLogic().getController().getClimateListener();
                return (T)ClimateCapabilities.CLIMATE_LISTENER.cast((Object)listener);
            }
            return null;
        }
    }
    
    public Biome getBiome() {
        return this.getMultiblockLogic().getController().getBiome();
    }
    
    @Override
    public Iterable<IBeeModifier> getBeeModifiers() {
        return this.getMultiblockLogic().getController().getBeeModifiers();
    }
    
    @Override
    public Iterable<IBeeListener> getBeeListeners() {
        return this.getMultiblockLogic().getController().getBeeListeners();
    }
    
    @Override
    public IBeeHousingInventory getBeeInventory() {
        return this.getMultiblockLogic().getController().getBeeInventory();
    }
    
    @Override
    public IBeekeepingLogic getBeekeepingLogic() {
        return this.getMultiblockLogic().getController().getBeekeepingLogic();
    }
    
    @Override
    public Vec3d getBeeFXCoordinates() {
        return this.getMultiblockLogic().getController().getBeeFXCoordinates();
    }
    
    @Override
    public EnumTemperature getTemperature() {
        return this.getMultiblockLogic().getController().getTemperature();
    }
    
    @Override
    public EnumHumidity getHumidity() {
        return this.getMultiblockLogic().getController().getHumidity();
    }
    
    @Override
    public int getBlockLightValue() {
        return this.getMultiblockLogic().getController().getBlockLightValue();
    }
    
    @Override
    public boolean canBlockSeeTheSky() {
        return this.getMultiblockLogic().getController().canBlockSeeTheSky();
    }
    
    @Override
    public boolean isRaining() {
        return this.getMultiblockLogic().getController().isRaining();
    }
    
    public IErrorLogic getErrorLogic() {
        return this.getMultiblockLogic().getController().getErrorLogic();
    }
    
    @Override
    public IOwnerHandler getOwnerHandler() {
        return this.getMultiblockLogic().getController().getOwnerHandler();
    }
    
    @Override
    public IInventoryAdapter getInternalInventory() {
        return this.getMultiblockLogic().getController().getInternalInventory();
    }
    
    @Override
    public String getUnlocalizedTitle() {
        return this.unlocalizedTitle;
    }
    
    @Override
    public float getExactTemperature() {
        return this.getMultiblockLogic().getController().getExactTemperature();
    }
    
    @Override
    public float getExactHumidity() {
        return this.getMultiblockLogic().getController().getExactHumidity();
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        this.getMultiblockLogic().getController().writeGuiData(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readGuiData(final PacketBufferForestry data) throws IOException {
        this.getMultiblockLogic().getController().readGuiData(data);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiAlveary(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerAlveary(player.field_71071_by, this);
    }
}
