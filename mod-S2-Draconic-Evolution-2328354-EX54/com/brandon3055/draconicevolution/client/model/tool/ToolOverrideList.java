// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.model.tool;

import java.util.HashMap;
import codechicken.lib.model.bakedmodels.ModelProperties;
import codechicken.lib.util.ItemNBTUtils;
import codechicken.lib.math.MathHelper;
import com.brandon3055.draconicevolution.handlers.BowHandler;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.items.tools.DraconicBow;
import com.brandon3055.draconicevolution.items.tools.WyvernBow;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.List;
import java.util.ArrayList;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.function.BiFunction;
import net.minecraft.item.Item;
import java.util.Map;
import net.minecraft.client.renderer.block.model.ItemOverrideList;

public class ToolOverrideList extends ItemOverrideList
{
    private static Map<Item, BiFunction<ItemCameraTransforms.TransformType, IModelState, IModelState>> toolOverrides;
    
    public static void putOverride(final Item item, final BiFunction<ItemCameraTransforms.TransformType, IModelState, IModelState> override) {
        ToolOverrideList.toolOverrides.put(item, override);
    }
    
    public ToolOverrideList() {
        super((List)new ArrayList());
    }
    
    public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
        ItemStack renderStack;
        if (stack.func_77973_b() instanceof WyvernBow || stack.func_77973_b() instanceof DraconicBow) {
            renderStack = stack.func_77946_l();
            if (entity instanceof EntityPlayer && entity.func_184607_cu() == stack && entity.func_184612_cw() > 0) {
                final BowHandler.BowProperties bowProperties = new BowHandler.BowProperties(renderStack, (EntityPlayer)entity);
                final byte pull = (byte)Math.min(MathHelper.floor(entity.func_184612_cw() / (double)bowProperties.getDrawTicks() * 3.0), 3);
                ItemNBTUtils.setByte(renderStack, "render:bow_pull", pull);
            }
        }
        else {
            renderStack = stack;
        }
        return (IBakedModel)new ToolBakedModel(ModelProperties.DEFAULT_ITEM, () -> ToolModelBakery.get2DModel(renderStack), () -> ToolModelBakery.get3DModel(renderStack), ToolOverrideList.toolOverrides.get(stack.func_77973_b()));
    }
    
    static {
        ToolOverrideList.toolOverrides = new HashMap<Item, BiFunction<ItemCameraTransforms.TransformType, IModelState, IModelState>>();
    }
}
