// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.item;

import com.brandon3055.draconicevolution.client.render.tile.RenderTileDraconiumChest;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import codechicken.lib.util.TransformUtils;
import net.minecraftforge.common.model.IModelState;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import codechicken.lib.render.item.IItemRenderer;

public class RenderItemDraconiumChest implements IItemRenderer
{
    public boolean func_177555_b() {
        return true;
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return TextureUtils.getTexture("draconicevolution:blocks/draconium_block");
    }
    
    public IModelState getTransforms() {
        return (IModelState)TransformUtils.DEFAULT_BLOCK;
    }
    
    public void renderItem(final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        final int colour = ItemNBTHelper.getInteger(stack, "ChestColour", 6553750);
        RenderTileDraconiumChest.render(EnumFacing.NORTH, colour, 0.0, 0.0, 0.0, 0.0f, 0.0f, -1);
    }
}
