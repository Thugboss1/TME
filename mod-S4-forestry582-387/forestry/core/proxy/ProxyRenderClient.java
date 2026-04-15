// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.proxy;

import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.core.fluids.Fluids;
import net.minecraft.block.Block;
import forestry.core.models.ModelManager;
import forestry.core.render.RenderNaturalistChest;
import forestry.core.tiles.TileNaturalistChest;
import forestry.core.render.RenderAnalyzer;
import forestry.core.tiles.TileAnalyzer;
import forestry.core.render.RenderEscritoire;
import forestry.core.tiles.TileEscritoire;
import forestry.core.render.RenderMill;
import forestry.core.tiles.TileMill;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import forestry.core.render.RenderMachine;
import forestry.core.tiles.TileBase;
import forestry.core.blocks.MachinePropertiesTesr;
import forestry.core.render.TextureMapForestry;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import forestry.core.render.TextureManagerForestry;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyRenderClient extends ProxyRender
{
    @Override
    public boolean fancyGraphicsEnabled() {
        return Minecraft.func_71410_x().field_71474_y.field_74347_j;
    }
    
    @Override
    public void initRendering() {
        final TextureManagerForestry textureManagerForestry = TextureManagerForestry.getInstance();
        final TextureMapForestry textureMap = textureManagerForestry.getTextureMap();
        final Minecraft minecraft = Minecraft.func_71410_x();
        minecraft.field_71446_o.func_110580_a(TextureManagerForestry.getInstance().getGuiTextureMap(), (ITickableTextureObject)textureMap);
    }
    
    @Override
    public void setRenderDefaultMachine(final MachinePropertiesTesr<? extends TileBase> machineProperties, final String gfxBase) {
        machineProperties.setRenderer(new RenderMachine(gfxBase));
    }
    
    @Override
    public void setRenderMill(final MachinePropertiesTesr<? extends TileMill> machineProperties, final String gfxBase) {
        machineProperties.setRenderer(new RenderMill(gfxBase));
    }
    
    @Override
    public void setRenderMill(final MachinePropertiesTesr<? extends TileMill> machineProperties, final String gfxBase, final byte charges) {
        machineProperties.setRenderer(new RenderMill(gfxBase, charges));
    }
    
    @Override
    public void setRenderEscritoire(final MachinePropertiesTesr<? extends TileEscritoire> machineProperties) {
        machineProperties.setRenderer(new RenderEscritoire());
    }
    
    @Override
    public void setRendererAnalyzer(final MachinePropertiesTesr<? extends TileAnalyzer> machineProperties) {
        final RenderAnalyzer renderAnalyzer = new RenderAnalyzer("textures/blocks/analyzer_");
        machineProperties.setRenderer(renderAnalyzer);
    }
    
    @Override
    public void setRenderChest(final MachinePropertiesTesr<? extends TileNaturalistChest> machineProperties, final String textureName) {
        machineProperties.setRenderer(new RenderNaturalistChest(textureName));
    }
    
    @Override
    public void registerModels() {
        ModelManager.getInstance().registerModels();
    }
    
    @Override
    public void registerItemAndBlockColors() {
        ModelManager.getInstance().registerItemAndBlockColors();
    }
    
    @Override
    public void registerFluidStateMapper(final Block block, final Fluids fluid) {
        final ModelResourceLocation fluidLocation = new ModelResourceLocation("forestry:blockforestryfluid", fluid.getTag());
        final StateMapperBase ignoreState = new FluidStateMapper(fluidLocation);
        ModelLoader.setCustomStateMapper(block, (IStateMapper)ignoreState);
        ModelLoader.setCustomMeshDefinition(Item.func_150898_a(block), (ItemMeshDefinition)new FluidItemMeshDefinition(fluidLocation));
        ModelBakery.registerItemVariants(Item.func_150898_a(block), new ResourceLocation[] { (ResourceLocation)fluidLocation });
    }
    
    private static class FluidStateMapper extends StateMapperBase
    {
        private final ModelResourceLocation fluidLocation;
        
        public FluidStateMapper(final ModelResourceLocation fluidLocation) {
            this.fluidLocation = fluidLocation;
        }
        
        protected ModelResourceLocation func_178132_a(final IBlockState iBlockState) {
            return this.fluidLocation;
        }
    }
    
    private static class FluidItemMeshDefinition implements ItemMeshDefinition
    {
        private final ModelResourceLocation fluidLocation;
        
        public FluidItemMeshDefinition(final ModelResourceLocation fluidLocation) {
            this.fluidLocation = fluidLocation;
        }
        
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            return this.fluidLocation;
        }
    }
}
