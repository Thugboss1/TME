// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.liquid;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import binnie.core.util.RecipeUtil;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.proxy.BinnieProxy;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import binnie.core.BinnieCore;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import binnie.core.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import binnie.core.ManagerBase;

public class ManagerLiquid extends ManagerBase
{
    public static final String WATER = "water";
    public static final String CREOSOTE = "fluid.creosote";
    private final Map<String, FluidType> fluids;
    
    public ManagerLiquid() {
        this.fluids = new LinkedHashMap<String, FluidType>();
    }
    
    public void createLiquids(final IFluidDefinition[] liquids) {
        for (final IFluidDefinition liquid : liquids) {
            final FluidType type = liquid.getType();
            final BinnieFluid fluid = this.createLiquid(type);
            if (fluid == null) {
                Log.error("Liquid registered incorrectly - {} ", type.getIdentifier());
            }
        }
    }
    
    private BinnieFluid createLiquid(final FluidType fluid) {
        this.fluids.put(fluid.getIdentifier().toLowerCase(), fluid);
        final BinnieFluid bFluid = new BinnieFluid(fluid);
        FluidRegistry.registerFluid((Fluid)bFluid);
        FluidRegistry.addBucketForFluid((Fluid)bFluid);
        createBlock(bFluid);
        return bFluid;
    }
    
    private static void createBlock(final BinnieFluid binnieFluid) {
        final FluidType fluidType = binnieFluid.getType();
        final String name = fluidType.getIdentifier();
        final Block fluidBlock = fluidType.makeBlock();
        fluidBlock.func_149663_c(fluidType.getTranslationKey());
        fluidBlock.setRegistryName(name);
        final BinnieProxy proxy = BinnieCore.getBinnieProxy();
        proxy.registerBlock(fluidBlock);
        final ItemBlock itemBlock = new ItemBlock(fluidBlock);
        itemBlock.setRegistryName(name);
        proxy.registerItem((Item)itemBlock);
        BinnieCore.getBinnieProxy().registerFluidStateMapper(fluidBlock, fluidType);
    }
    
    @Nullable
    public FluidStack getFluidStack(final String name, final int amount) {
        return FluidRegistry.getFluidStack(name.toLowerCase(), amount);
    }
    
    @Nullable
    public FluidStack getFluidStack(final String name) {
        return this.getFluidStack(name, 1000);
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
        final RecipeUtil recipeUtil = new RecipeUtil("binniecore");
        recipeUtil.addShapelessRecipe("glass_container_conversion", FluidContainerType.GLASS.get(1), Items.field_151069_bo);
        recipeUtil.addShapelessRecipe("glass_bottle_conversion", new ItemStack(Items.field_151069_bo), FluidContainerType.GLASS.get(1));
        recipeUtil.addRecipe("glass_container", FluidContainerType.GLASS.get(3), " b ", "g g", " g ", 'g', "blockGlass", 'b', "slabWood");
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void registerSprites(final TextureStitchEvent event) {
        final TextureMap textureMap = Minecraft.func_71410_x().func_147117_R();
        for (final FluidType definition : this.fluids.values()) {
            textureMap.func_174942_a(definition.getFlowing());
            textureMap.func_174942_a(definition.getStill());
        }
    }
    
    public Map<String, FluidType> getFluids() {
        return this.fluids;
    }
}
