// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.utils;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.apiculture.genetics.BeeDefinition;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IBeeRoot;

public class Utils
{
    public static IBeeRoot getBeeRoot() {
        return BeeManager.beeRoot;
    }
    
    public static IAlleleBeeSpecies getSpecies(final BeeDefinition species) {
        return species.getGenome().getPrimary();
    }
    
    @Nullable
    public static Item getIC2Item(final String name) {
        return getModItem("ic2", name);
    }
    
    @Nullable
    public static Item getBotaniaItem(final String name) {
        return getModItem("botania", name);
    }
    
    @Nullable
    public static Block getBotaniaBlock(final String name) {
        final ResourceLocation key = new ResourceLocation("botania", name);
        return ForgeRegistries.BLOCKS.containsKey(key) ? ((Block)ForgeRegistries.BLOCKS.getValue(key)) : null;
    }
    
    private static Item getModItem(final String mod, final String name) {
        final ResourceLocation key = new ResourceLocation(mod, name);
        return ForgeRegistries.ITEMS.containsKey(key) ? ((Item)ForgeRegistries.ITEMS.getValue(key)) : null;
    }
    
    @Nullable
    public static <T> T getCapability(final World world, final BlockPos pos, final Capability<T> capability, final EnumFacing facing) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity != null && tileEntity.hasCapability((Capability)capability, facing)) {
            return (T)tileEntity.getCapability((Capability)capability, facing);
        }
        return null;
    }
    
    public static FluidStack getFluidFromName(final String name, final int amount) {
        return FluidRegistry.getFluidStack(name.toLowerCase(), amount);
    }
}
