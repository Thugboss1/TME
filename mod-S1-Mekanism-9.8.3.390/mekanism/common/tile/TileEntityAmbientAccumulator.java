// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.InventoryUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.TileUtils;
import mekanism.api.TileNetworkList;
import javax.annotation.Nonnull;
import mekanism.api.gas.GasTankInfo;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import net.minecraft.util.EnumFacing;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.inputs.IntegerInput;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.machines.AmbientGasRecipe;
import mekanism.api.gas.GasTank;
import java.util.Random;
import mekanism.api.gas.IGasHandler;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

public class TileEntityAmbientAccumulator extends TileEntityContainerBlock implements IGasHandler
{
    public static Random gasRand;
    public GasTank collectedGas;
    public int cachedDimensionId;
    public AmbientGasRecipe cachedRecipe;
    
    public TileEntityAmbientAccumulator() {
        super("AmbientAccumulator");
        this.collectedGas = new GasTank(1000);
        this.cachedDimensionId = 0;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(0, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.cachedRecipe == null || this.field_145850_b.field_73011_w.getDimension() != this.cachedDimensionId) {
                this.cachedDimensionId = this.field_145850_b.field_73011_w.getDimension();
                this.cachedRecipe = RecipeHandler.getDimensionGas(new IntegerInput(this.cachedDimensionId));
            }
            if (this.cachedRecipe != null && TileEntityAmbientAccumulator.gasRand.nextDouble() < 0.05 && ((MachineRecipe<INPUT, GasOutput, RECIPE>)this.cachedRecipe).getOutput().applyOutputs(this.collectedGas, false, 1)) {
                ((MachineRecipe<INPUT, GasOutput, RECIPE>)this.cachedRecipe).getOutput().applyOutputs(this.collectedGas, true, 1);
            }
        }
    }
    
    @Override
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        return 0;
    }
    
    @Override
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        return this.collectedGas.draw(amount, doTransfer);
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return false;
    }
    
    @Override
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return type == this.collectedGas.getGasType();
    }
    
    @Nonnull
    @Override
    public GasTankInfo[] getTankInfo() {
        return new GasTankInfo[] { this.collectedGas };
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        TileUtils.addTankData(data, this.collectedGas);
        return data;
    }
    
    @Override
    public void handlePacketData(final ByteBuf data) {
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            TileUtils.readTankData(data, this.collectedGas);
        }
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return InventoryUtils.EMPTY;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.GAS_HANDLER_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.GAS_HANDLER_CAPABILITY) {
            return (T)Capabilities.GAS_HANDLER_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, side);
    }
    
    static {
        TileEntityAmbientAccumulator.gasRand = new Random();
    }
}
