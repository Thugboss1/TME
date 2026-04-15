// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.block;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import WayofTime.bloodmagic.tile.TileDemonCrucible;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderDemonCrucible extends TileEntitySpecialRenderer<TileDemonCrucible>
{
    public static Minecraft mc;
    public static ResourceLocation resource;
    public static float minHeight;
    public static float maxHeight;
    
    public void render(final TileDemonCrucible tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final ItemStack inputStack = tile.func_70301_a(0);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        this.renderItem(tile.func_145831_w(), inputStack, partialTicks);
        GlStateManager.func_179121_F();
    }
    
    private void renderItem(final World world, final ItemStack stack, final float partialTicks) {
        final RenderItem itemRenderer = RenderDemonCrucible.mc.func_175599_af();
        if (!stack.func_190926_b()) {
            GlStateManager.func_179137_b(0.5, 1.5, 0.5);
            final EntityItem entityitem = new EntityItem(world, 0.0, 0.0, 0.0, stack);
            entityitem.func_92059_d().func_190920_e(1);
            entityitem.field_70290_d = 0.0f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179140_f();
            final float rotation = (float)(720.0 * (System.currentTimeMillis() & 0x3FFFL) / 16383.0);
            GlStateManager.func_179114_b(rotation, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            GlStateManager.func_179123_a();
            RenderHelper.func_74519_b();
            itemRenderer.func_181564_a(entityitem.func_92059_d(), ItemCameraTransforms.TransformType.FIXED);
            RenderHelper.func_74518_a();
            GlStateManager.func_179099_b();
            GlStateManager.func_179145_e();
            GlStateManager.func_179121_F();
        }
    }
    
    static {
        RenderDemonCrucible.mc = Minecraft.func_71410_x();
        RenderDemonCrucible.resource = new ResourceLocation("bloodmagic", "textures/blocks/lifeEssenceStill.png");
        RenderDemonCrucible.minHeight = 0.6497f;
        RenderDemonCrucible.maxHeight = 0.79f;
    }
}
