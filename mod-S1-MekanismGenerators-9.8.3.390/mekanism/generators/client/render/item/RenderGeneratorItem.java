// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.render.item;

import java.util.EnumMap;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.client.render.item.ItemLayerWrapper;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.block.states.BlockStateGenerator;
import mekanism.client.render.item.SubTypeItemRenderer;

@SideOnly(Side.CLIENT)
public class RenderGeneratorItem extends SubTypeItemRenderer<BlockStateGenerator.GeneratorType>
{
    public static Map<BlockStateGenerator.GeneratorType, ItemLayerWrapper> modelMap;
    
    protected boolean earlyExit() {
        return true;
    }
    
    protected void renderBlockSpecific(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        final BlockStateGenerator.GeneratorType generatorType = BlockStateGenerator.GeneratorType.get(stack);
        if (generatorType != null) {
            if (generatorType == BlockStateGenerator.GeneratorType.BIO_GENERATOR) {
                RenderBioGeneratorItem.renderStack(stack, transformType);
            }
            else if (generatorType == BlockStateGenerator.GeneratorType.ADVANCED_SOLAR_GENERATOR) {
                RenderAdvancedSolarGeneratorItem.renderStack(stack, transformType);
            }
            else if (generatorType == BlockStateGenerator.GeneratorType.SOLAR_GENERATOR) {
                RenderSolarGeneratorItem.renderStack(stack, transformType);
            }
            else if (generatorType == BlockStateGenerator.GeneratorType.HEAT_GENERATOR) {
                RenderHeatGeneratorItem.renderStack(stack, transformType);
            }
            else if (generatorType == BlockStateGenerator.GeneratorType.GAS_GENERATOR) {
                RenderGasGeneratorItem.renderStack(stack, transformType);
            }
            else if (generatorType == BlockStateGenerator.GeneratorType.WIND_GENERATOR) {
                RenderWindGeneratorItem.renderStack(stack, transformType);
            }
        }
    }
    
    protected void renderItemSpecific(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
    }
    
    @Nullable
    protected ItemLayerWrapper getModel(final BlockStateGenerator.GeneratorType generatorType) {
        return RenderGeneratorItem.modelMap.get(generatorType);
    }
    
    @Nullable
    protected BlockStateGenerator.GeneratorType getType(@Nonnull final ItemStack stack) {
        return BlockStateGenerator.GeneratorType.get(stack);
    }
    
    static {
        RenderGeneratorItem.modelMap = new EnumMap<BlockStateGenerator.GeneratorType, ItemLayerWrapper>(BlockStateGenerator.GeneratorType.class);
    }
}
