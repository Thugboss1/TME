// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.crafting;

import net.minecraft.client.renderer.block.model.IBakedModel;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.properties.IProperty;
import java.util.HashMap;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.client.model.IModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.IBlockRendering;
import appeng.block.crafting.BlockCraftingUnit;
import appeng.bootstrap.BlockRenderingCustomizer;

public class CraftingCubeRendering extends BlockRenderingCustomizer
{
    private final String registryName;
    private final BlockCraftingUnit.CraftingUnitType type;
    
    public CraftingCubeRendering(final String registryName, final BlockCraftingUnit.CraftingUnitType type) {
        this.registryName = registryName;
        this.type = type;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
        final ResourceLocation baseName = new ResourceLocation("appliedenergistics2", this.registryName);
        if (this.type != BlockCraftingUnit.CraftingUnitType.MONITOR) {
            rendering.modelCustomizer((loc, model) -> model);
        }
        final ModelResourceLocation defaultModel = new ModelResourceLocation(baseName, "normal");
        final String builtInName = "models/block/crafting/" + this.registryName + "/builtin";
        final ModelResourceLocation builtInModelName = new ModelResourceLocation(new ResourceLocation("appliedenergistics2", builtInName), "normal");
        rendering.builtInModel(builtInName, (IModel)new CraftingCubeModel(this.type));
        rendering.stateMapper(block -> this.mapState(block, defaultModel, builtInModelName));
        if (this.type == BlockCraftingUnit.CraftingUnitType.MONITOR) {
            rendering.tesr(new CraftingMonitorTESR());
        }
    }
    
    private Map<IBlockState, ModelResourceLocation> mapState(final Block block, final ModelResourceLocation defaultModel, final ModelResourceLocation formedModel) {
        final Map<IBlockState, ModelResourceLocation> result = new HashMap<IBlockState, ModelResourceLocation>();
        for (final IBlockState state : block.func_176194_O().func_177619_a()) {
            if (state.func_177229_b((IProperty)BlockCraftingUnit.FORMED)) {
                result.put(state, formedModel);
            }
            else {
                result.put(state, defaultModel);
            }
        }
        return result;
    }
}
