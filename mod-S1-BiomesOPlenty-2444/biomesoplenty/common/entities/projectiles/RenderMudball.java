// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.entities.projectiles;

import net.minecraft.util.ResourceLocation;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.RenderItem;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderMudball extends Render<EntityMudball>
{
    private final RenderItem renderItem;
    
    public RenderMudball(final RenderManager renderManager) {
        super(renderManager);
        this.renderItem = Minecraft.func_71410_x().func_175599_af();
    }
    
    public void doRender(final EntityMudball entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        GlStateManager.func_179091_B();
        GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179114_b(-this.field_76990_c.field_78735_i, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
        this.func_110776_a(TextureMap.field_110575_b);
        this.renderItem.func_181564_a(this.getItemStack(entity), ItemCameraTransforms.TransformType.GROUND);
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    public ItemStack getItemStack(final EntityMudball entity) {
        return new ItemStack(BOPItems.mudball, 1, 0);
    }
    
    protected ResourceLocation getEntityTexture(final EntityMudball entity) {
        return TextureMap.field_110575_b;
    }
}
