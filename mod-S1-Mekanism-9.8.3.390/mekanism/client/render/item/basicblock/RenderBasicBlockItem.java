// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.item.basicblock;

import java.util.EnumMap;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.client.render.item.ItemLayerWrapper;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.block.states.BlockStateBasic;
import mekanism.client.render.item.SubTypeItemRenderer;

@SideOnly(Side.CLIENT)
public class RenderBasicBlockItem extends SubTypeItemRenderer<BlockStateBasic.BasicBlockType>
{
    public static Map<BlockStateBasic.BasicBlockType, ItemLayerWrapper> modelMap;
    
    @Override
    protected boolean earlyExit() {
        return true;
    }
    
    @Override
    protected void renderBlockSpecific(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        final BlockStateBasic.BasicBlockType basicType = BlockStateBasic.BasicBlockType.get(stack);
        if (basicType != null) {
            if (basicType == BlockStateBasic.BasicBlockType.BIN) {
                RenderBinItem.renderStack(stack, transformType);
            }
            else if (basicType == BlockStateBasic.BasicBlockType.SECURITY_DESK) {
                RenderSecurityDeskItem.renderStack(stack, transformType);
            }
        }
    }
    
    @Override
    protected void renderItemSpecific(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
    }
    
    @Nullable
    @Override
    protected ItemLayerWrapper getModel(final BlockStateBasic.BasicBlockType basicBlockType) {
        return RenderBasicBlockItem.modelMap.get(basicBlockType);
    }
    
    @Nullable
    @Override
    protected BlockStateBasic.BasicBlockType getType(@Nonnull final ItemStack stack) {
        return BlockStateBasic.BasicBlockType.get(stack);
    }
    
    static {
        RenderBasicBlockItem.modelMap = new EnumMap<BlockStateBasic.BasicBlockType, ItemLayerWrapper>(BlockStateBasic.BasicBlockType.class);
    }
}
