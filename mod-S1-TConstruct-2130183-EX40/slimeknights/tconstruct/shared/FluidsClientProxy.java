// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.shared;

import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import slimeknights.tconstruct.library.Util;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.util.ResourceLocation;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.renderer.texture.TextureMap;
import slimeknights.tconstruct.library.fluid.FluidMolten;
import slimeknights.tconstruct.library.fluid.FluidColored;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.fluids.Fluid;
import slimeknights.tconstruct.common.ClientProxy;

public class FluidsClientProxy extends ClientProxy
{
    @Override
    public void registerModels() {
        super.registerModels();
        this.registerFluidModels(TinkerFluids.searedStone);
        this.registerFluidModels(TinkerFluids.obsidian);
        this.registerFluidModels(TinkerFluids.clay);
        this.registerFluidModels(TinkerFluids.dirt);
        this.registerFluidModels(TinkerFluids.gold);
        this.registerFluidModels(TinkerFluids.emerald);
        this.registerFluidModels(TinkerFluids.glass);
        this.registerFluidModels(TinkerFluids.milk);
        this.registerFluidModels(TinkerFluids.blueslime);
        this.registerFluidModels(TinkerFluids.purpleSlime);
        this.registerFluidModels(TinkerFluids.blood);
    }
    
    @SubscribeEvent
    public void registerTextures(final TextureStitchEvent.Pre event) {
        final TextureMap map = event.getMap();
        map.func_174942_a(FluidColored.ICON_LiquidStill);
        map.func_174942_a(FluidColored.ICON_LiquidFlowing);
        map.func_174942_a(FluidColored.ICON_MilkStill);
        map.func_174942_a(FluidColored.ICON_MilkFlowing);
        map.func_174942_a(FluidColored.ICON_StoneStill);
        map.func_174942_a(FluidColored.ICON_StoneFlowing);
        map.func_174942_a(FluidMolten.ICON_MetalStill);
        map.func_174942_a(FluidMolten.ICON_MetalFlowing);
    }
    
    @Override
    public void registerFluidModels(final Fluid fluid) {
        if (fluid == null) {
            return;
        }
        final Block block = fluid.getBlock();
        if (block != null) {
            final Item item = Item.func_150898_a(block);
            final FluidStateMapper mapper = new FluidStateMapper(fluid);
            if (item != Items.field_190931_a) {
                ModelLoader.registerItemVariants(item, new ResourceLocation[0]);
                ModelLoader.setCustomMeshDefinition(item, (ItemMeshDefinition)mapper);
            }
            ModelLoader.setCustomStateMapper(block, (IStateMapper)mapper);
        }
    }
    
    public static class FluidStateMapper extends StateMapperBase implements ItemMeshDefinition
    {
        public final Fluid fluid;
        public final ModelResourceLocation location;
        
        public FluidStateMapper(final Fluid fluid) {
            this.fluid = fluid;
            this.location = new ModelResourceLocation(Util.getResource("fluid_block"), fluid.getName());
        }
        
        @Nonnull
        protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
            return this.location;
        }
        
        @Nonnull
        public ModelResourceLocation func_178113_a(@Nonnull final ItemStack stack) {
            return this.location;
        }
    }
}
