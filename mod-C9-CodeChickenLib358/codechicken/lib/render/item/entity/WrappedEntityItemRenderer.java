// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.item.entity;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderEntityItem;

public class WrappedEntityItemRenderer extends RenderEntityItem
{
    private Render<EntityItem> wrapped;
    
    public WrappedEntityItemRenderer(final RenderManager renderManagerIn, final Render<EntityItem> wrapped) {
        super(renderManagerIn, Minecraft.func_71410_x().func_175599_af());
        this.wrapped = wrapped;
    }
    
    public void func_76986_a(final EntityItem entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        final ItemStack stack = entity.func_92059_d();
        final RenderItem renderItem = Minecraft.func_71410_x().func_175599_af();
        final IBakedModel model = renderItem.func_175037_a().func_178089_a(stack);
        if (model instanceof IEntityItemPreRenderCallback) {
            ((IEntityItemPreRenderCallback)model).preEntityRender(entity);
        }
        this.wrapped.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
}
