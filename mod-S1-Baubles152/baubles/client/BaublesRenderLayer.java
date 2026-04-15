// 
// Decompiled by Procyon v0.6.0
// 

package baubles.client;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.lwjgl.opengl.GL11;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.client.renderer.GlStateManager;
import baubles.api.render.IRenderBauble;
import baubles.api.BaublesApi;
import net.minecraft.init.MobEffects;
import baubles.common.Config;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public final class BaublesRenderLayer implements LayerRenderer<EntityPlayer>
{
    public void doRenderLayer(@Nonnull final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (!Config.renderBaubles || player.func_70660_b(MobEffects.field_76441_p) != null) {
            return;
        }
        final IBaublesItemHandler inv = BaublesApi.getBaublesHandler(player);
        this.dispatchRenders(inv, player, IRenderBauble.RenderType.BODY, partialTicks);
        final float yaw = player.field_70758_at + (player.field_70759_as - player.field_70758_at) * partialTicks;
        final float yawOffset = player.field_70760_ar + (player.field_70761_aq - player.field_70760_ar) * partialTicks;
        final float pitch = player.field_70127_C + (player.field_70125_A - player.field_70127_C) * partialTicks;
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(yawOffset, 0.0f, -1.0f, 0.0f);
        GlStateManager.func_179114_b(yaw - 270.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(pitch, 0.0f, 0.0f, 1.0f);
        this.dispatchRenders(inv, player, IRenderBauble.RenderType.HEAD, partialTicks);
        GlStateManager.func_179121_F();
    }
    
    private void dispatchRenders(final IBaublesItemHandler inv, final EntityPlayer player, final IRenderBauble.RenderType type, final float partialTicks) {
        for (int i = 0; i < inv.getSlots(); ++i) {
            final ItemStack stack = inv.getStackInSlot(i);
            if (stack != null && !stack.func_190926_b()) {
                final Item item = stack.func_77973_b();
                if (item instanceof IRenderBauble) {
                    GlStateManager.func_179094_E();
                    GL11.glColor3ub((byte)(-1), (byte)(-1), (byte)(-1));
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    ((IRenderBauble)stack.func_77973_b()).onPlayerBaubleRender(stack, player, type, partialTicks);
                    GlStateManager.func_179121_F();
                }
            }
        }
    }
    
    public boolean func_177142_b() {
        return false;
    }
}
