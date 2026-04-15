// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import artifacts.client.model.ModelCloak;
import baubles.api.render.IRenderBauble;

public interface IRenderCloak extends IRenderBauble
{
    @SideOnly(Side.CLIENT)
    public static final ModelCloak model = new ModelCloak();
    
    @SideOnly(Side.CLIENT)
    ResourceLocation getTexture();
    
    @Nullable
    @SideOnly(Side.CLIENT)
    ResourceLocation getTextureOverlay();
    
    @SideOnly(Side.CLIENT)
    default void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IRenderBauble.RenderType type, final float partialTicks) {
        if (type == IRenderBauble.RenderType.BODY) {
            IRenderBauble.Helper.rotateIfSneaking(player);
            final boolean armor = !player.func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b();
            GlStateManager.func_179109_b(0.0f, armor ? -0.07f : -0.01f, 0.0f);
            final float s = 0.0625f;
            GlStateManager.func_179152_a(s, s, s);
            GlStateManager.func_179145_e();
            GlStateManager.func_179091_B();
            Minecraft.func_71410_x().field_71446_o.func_110577_a(this.getTexture());
            IRenderCloak.model.render(1.0f);
            if (this.getTextureOverlay() == null) {
                return;
            }
            final float lastLightmapX = OpenGlHelper.lastBrightnessX;
            final float lastLightmapY = OpenGlHelper.lastBrightnessY;
            final int light = 15728880;
            final int lightmapX = light % 65536;
            final int lightmapY = light / 65536;
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)lightmapX, (float)lightmapY);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(this.getTextureOverlay());
            IRenderCloak.model.render(1.0f);
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, lastLightmapX, lastLightmapY);
        }
    }
}
