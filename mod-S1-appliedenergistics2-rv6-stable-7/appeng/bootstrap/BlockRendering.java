// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap;

import appeng.bootstrap.components.StateMapperComponent;
import appeng.bootstrap.components.BlockColorComponent;
import java.util.function.BiConsumer;
import appeng.client.render.model.AutoRotatingModel;
import appeng.block.AEBaseTileBlock;
import appeng.bootstrap.components.TesrComponent;
import net.minecraft.block.Block;
import java.util.HashMap;
import net.minecraftforge.client.model.IModel;
import java.util.Map;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.function.BiFunction;

class BlockRendering implements IBlockRendering
{
    @SideOnly(Side.CLIENT)
    private BiFunction<ModelResourceLocation, IBakedModel, IBakedModel> modelCustomizer;
    @SideOnly(Side.CLIENT)
    private IBlockColor blockColor;
    @SideOnly(Side.CLIENT)
    private TileEntitySpecialRenderer<?> tesr;
    @SideOnly(Side.CLIENT)
    private IStateMapper stateMapper;
    @SideOnly(Side.CLIENT)
    private Map<String, IModel> builtInModels;
    
    BlockRendering() {
        this.builtInModels = new HashMap<String, IModel>();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IBlockRendering modelCustomizer(final BiFunction<ModelResourceLocation, IBakedModel, IBakedModel> customizer) {
        this.modelCustomizer = customizer;
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IBlockRendering blockColor(final IBlockColor blockColor) {
        this.blockColor = blockColor;
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IBlockRendering tesr(final TileEntitySpecialRenderer<?> tesr) {
        this.tesr = tesr;
        return this;
    }
    
    @Override
    public IBlockRendering builtInModel(final String name, final IModel model) {
        this.builtInModels.put(name, model);
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IBlockRendering stateMapper(final IStateMapper mapper) {
        this.stateMapper = mapper;
        return this;
    }
    
    void apply(final FeatureFactory factory, final Block block, final Class<?> tileEntityClass) {
        if (this.tesr != null) {
            if (tileEntityClass == null) {
                throw new IllegalStateException("Tried to register a TESR for " + block + " even though no tile entity has been specified.");
            }
            factory.addBootstrapComponent(new TesrComponent<Object>(tileEntityClass, this.tesr));
        }
        if (this.modelCustomizer != null) {
            factory.addModelOverride(block.getRegistryName().func_110623_a(), this.modelCustomizer);
        }
        else if (block instanceof AEBaseTileBlock) {
            factory.addModelOverride(block.getRegistryName().func_110623_a(), (l, m) -> new AutoRotatingModel(m));
        }
        this.builtInModels.forEach(factory::addBuiltInModel);
        if (this.blockColor != null) {
            factory.addBootstrapComponent(new BlockColorComponent(block, this.blockColor));
        }
        if (this.stateMapper != null) {
            factory.addBootstrapComponent(new StateMapperComponent(block, this.stateMapper));
        }
    }
}
