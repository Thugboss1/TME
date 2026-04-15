// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.machine;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.machine.TileMachine;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import java.util.Collection;
import org.apache.commons.lang3.Validate;
import java.util.List;
import net.minecraftforge.fml.common.ModContainer;
import javax.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;

public class Machine
{
    @Nonnull
    public final String name;
    @Nonnull
    public final ResourceLocation location;
    public final int energyBufferSize;
    public final int energyTransferLimit;
    public final ImmutableList<MachineSlotItem> itemInputs;
    public final ImmutableList<MachineSlotItem> itemOutputs;
    public final ImmutableList<MachineSlotFluid> fluidInputs;
    public final ImmutableList<MachineSlotFluid> fluidOutputs;
    public final String frontTexture;
    public final String frontTextureActive;
    public final MachineRecipeRegistry recipes_registry;
    @Nonnull
    public final EnergyMode energyMode;
    public final int color;
    @Nullable
    public final String textureTop;
    @Nullable
    public final String textureBase;
    @Nullable
    public final String textureBottom;
    @Nullable
    public final String textureTopOverlay;
    public int defaultEnergy;
    public int defaultProcessingTime;
    ModContainer container;
    
    public Machine(@Nonnull final String name, final int energyBufferSize, final int energyTransferLimit, @Nonnull final List<MachineSlotItem> itemInputs, @Nonnull final List<MachineSlotFluid> fluidInputs, @Nonnull final List<MachineSlotItem> itemOutputs, @Nonnull final List<MachineSlotFluid> fluidOutputs, @Nonnull final String frontTexture, @Nonnull final String frontTextureActive, @Nonnull final EnergyMode energyMode, final int color, @Nullable final String textureTop, @Nullable final String textureBase, @Nullable final String textureBottom, @Nullable final String textureTopOverlay) {
        this.recipes_registry = new MachineRecipeRegistry();
        this.defaultEnergy = -1;
        this.defaultProcessingTime = -1;
        this.container = null;
        this.energyTransferLimit = energyTransferLimit;
        this.color = color;
        this.textureTop = textureTop;
        this.textureBase = textureBase;
        this.textureBottom = textureBottom;
        this.textureTopOverlay = textureTopOverlay;
        final ResourceLocation location = new ResourceLocation(name);
        Validate.isTrue(!"minecraft".equals(location.func_110624_b()), "Name %s must be in resource location format and not be in the minecraft domain.", new Object[] { name });
        this.name = location.toString();
        this.location = location;
        this.energyBufferSize = energyBufferSize;
        this.itemInputs = (ImmutableList<MachineSlotItem>)ImmutableList.copyOf((Collection)itemInputs);
        this.itemOutputs = (ImmutableList<MachineSlotItem>)ImmutableList.copyOf((Collection)itemOutputs);
        this.fluidInputs = (ImmutableList<MachineSlotFluid>)ImmutableList.copyOf((Collection)fluidInputs);
        this.fluidOutputs = (ImmutableList<MachineSlotFluid>)ImmutableList.copyOf((Collection)fluidOutputs);
        this.frontTexture = frontTexture;
        this.frontTextureActive = frontTextureActive;
        this.energyMode = energyMode;
    }
    
    public Machine setDefaults(final int energy, final int time) {
        this.defaultEnergy = energy;
        this.defaultProcessingTime = time;
        return this;
    }
    
    public void processingTick(final TileEntity tileMachine, final IMachineRecipe curRecipe, final float processTime, final int n) {
    }
    
    public void clientTick(final TileEntity tileMachine, final boolean active) {
    }
    
    public float getSpeed(final World world, final BlockPos pos, final TileMachine tileMachine) {
        return 1.0f;
    }
    
    @Nullable
    public String getRunError(final World world, final BlockPos pos, final TileMachine tileMachine, final float speed) {
        return null;
    }
    
    public void randomDisplayTick(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand, final TileMachine tileMachine) {
    }
    
    public enum EnergyMode
    {
        USES_ENERGY, 
        GENERATES_ENERGY;
    }
}
