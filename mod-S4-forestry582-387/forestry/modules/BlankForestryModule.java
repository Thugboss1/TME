// 
// Decompiled by Procyon v0.6.0
// 

package forestry.modules;

import forestry.core.IResupplyHandler;
import forestry.core.IPickupHandler;
import forestry.core.network.IPacketRegistry;
import javax.annotation.Nullable;
import forestry.core.ISaveEventHandler;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import forestry.api.modules.ForestryModule;
import com.google.common.collect.ImmutableSet;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import forestry.api.modules.IForestryModule;

public class BlankForestryModule implements IForestryModule
{
    @Override
    public Set<ResourceLocation> getDependencyUids() {
        return (Set<ResourceLocation>)ImmutableSet.of((Object)new ResourceLocation("forestry", "core"));
    }
    
    @Override
    public String toString() {
        final ForestryModule forestryModule = this.getClass().getAnnotation(ForestryModule.class);
        if (forestryModule == null) {
            return this.getClass().getSimpleName();
        }
        return forestryModule.name() + " Module";
    }
    
    public boolean processIMCMessage(final FMLInterModComms.IMCMessage message) {
        return false;
    }
    
    public void populateChunk(final IChunkGenerator chunkGenerator, final World world, final Random rand, final int chunkX, final int chunkZ, final boolean hasVillageGenerated) {
    }
    
    public void populateChunkRetroGen(final World world, final Random rand, final int chunkX, final int chunkZ) {
    }
    
    public void decorateBiome(final World world, final Random rand, final BlockPos pos) {
    }
    
    public void registerBackpackItems() {
    }
    
    public void registerCrates() {
    }
    
    public void getHiddenItems(final List<ItemStack> hiddenItems) {
    }
    
    @Nullable
    public ISaveEventHandler getSaveEventHandler() {
        return null;
    }
    
    @Nullable
    public IPacketRegistry getPacketRegistry() {
        return null;
    }
    
    @Nullable
    public IPickupHandler getPickupHandler() {
        return null;
    }
    
    @Nullable
    public IResupplyHandler getResupplyHandler() {
        return null;
    }
}
