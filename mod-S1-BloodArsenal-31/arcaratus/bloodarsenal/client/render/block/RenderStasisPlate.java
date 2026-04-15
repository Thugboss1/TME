// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.client.render.block;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import arcaratus.bloodarsenal.tile.TileStasisPlate;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderStasisPlate extends TileEntitySpecialRenderer<TileStasisPlate>
{
    public static Minecraft mc;
    
    public void render(final TileStasisPlate stasisPlate, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final ItemStack heldStack = stasisPlate.func_70301_a(0);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        this.renderItem(stasisPlate.func_145831_w(), heldStack, stasisPlate);
        GlStateManager.func_179121_F();
    }
    
    private void renderItem(final World world, final ItemStack stack, final TileStasisPlate stasisPlate) {
        final RenderItem itemRenderer = RenderStasisPlate.mc.func_175599_af();
        if (!stack.func_190926_b()) {
            GlStateManager.func_179137_b(0.5, 0.6125, 0.5);
            final EntityItem entityitem = new EntityItem(world, 0.0, 0.0, 0.0, stack);
            entityitem.func_92059_d().func_190920_e(stack.func_190916_E());
            entityitem.field_70290_d = 0.0f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179140_f();
            if (!stasisPlate.getStasis()) {
                final float rotation = (float)(720.0 * (System.currentTimeMillis() & 0x3FFFL) / 16383.0);
                GlStateManager.func_179114_b(rotation, 0.0f, 1.0f, 0.0f);
            }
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
        RenderStasisPlate.mc = Minecraft.func_71410_x();
    }
}
