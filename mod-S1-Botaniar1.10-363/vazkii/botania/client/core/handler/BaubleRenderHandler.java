// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.item.ModItems;
import net.minecraft.item.Item;
import org.lwjgl.opengl.GL11;
import vazkii.botania.api.item.ICosmeticAttachable;
import vazkii.botania.api.item.IPhantomInkable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import vazkii.botania.common.item.equipment.armor.terrasteel.ItemTerrasteelHelm;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.api.item.IBaubleRender;
import baubles.api.BaublesApi;
import net.minecraft.init.MobEffects;
import vazkii.botania.common.core.handler.ConfigHandler;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public final class BaubleRenderHandler implements LayerRenderer<EntityPlayer>
{
    public void doRenderLayer(@Nonnull final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (!ConfigHandler.renderBaubles || player.func_70660_b(MobEffects.field_76441_p) != null) {
            return;
        }
        final IItemHandler inv = (IItemHandler)BaublesApi.getBaublesHandler(player);
        this.dispatchRenders(inv, player, IBaubleRender.RenderType.BODY, partialTicks);
        if (!inv.getStackInSlot(3).func_190926_b()) {
            this.renderManaTablet(player);
        }
        final float yaw = player.field_70758_at + (player.field_70759_as - player.field_70758_at) * partialTicks;
        final float yawOffset = player.field_70760_ar + (player.field_70761_aq - player.field_70760_ar) * partialTicks;
        final float pitch = player.field_70127_C + (player.field_70125_A - player.field_70127_C) * partialTicks;
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(yawOffset, 0.0f, -1.0f, 0.0f);
        GlStateManager.func_179114_b(yaw - 270.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(pitch, 0.0f, 0.0f, 1.0f);
        this.dispatchRenders(inv, player, IBaubleRender.RenderType.HEAD, partialTicks);
        final ItemStack helm = player.field_71071_by.func_70440_f(3);
        if (!helm.func_190926_b() && helm.func_77973_b() instanceof ItemTerrasteelHelm) {
            ItemTerrasteelHelm.renderOnPlayer(helm, player);
        }
        GlStateManager.func_179121_F();
    }
    
    private void dispatchRenders(final IItemHandler inv, final EntityPlayer player, final IBaubleRender.RenderType type, final float partialTicks) {
        for (int i = 0; i < inv.getSlots(); ++i) {
            final ItemStack stack = inv.getStackInSlot(i);
            if (!stack.func_190926_b()) {
                final Item item = stack.func_77973_b();
                if (item instanceof IPhantomInkable) {
                    final IPhantomInkable inkable = (IPhantomInkable)item;
                    if (inkable.hasPhantomInk(stack)) {
                        continue;
                    }
                }
                if (item instanceof ICosmeticAttachable) {
                    final ICosmeticAttachable attachable = (ICosmeticAttachable)item;
                    final ItemStack cosmetic = attachable.getCosmeticItem(stack);
                    if (!cosmetic.func_190926_b()) {
                        GlStateManager.func_179094_E();
                        GL11.glColor3ub((byte)(-1), (byte)(-1), (byte)(-1));
                        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                        ((IBaubleRender)cosmetic.func_77973_b()).onPlayerBaubleRender(cosmetic, player, type, partialTicks);
                        GlStateManager.func_179121_F();
                        continue;
                    }
                }
                if (item instanceof IBaubleRender) {
                    GlStateManager.func_179094_E();
                    GL11.glColor3ub((byte)(-1), (byte)(-1), (byte)(-1));
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    ((IBaubleRender)stack.func_77973_b()).onPlayerBaubleRender(stack, player, type, partialTicks);
                    GlStateManager.func_179121_F();
                }
            }
        }
    }
    
    private void renderManaTablet(final EntityPlayer player) {
        boolean renderedOne = false;
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stack = player.field_71071_by.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() == ModItems.manaTablet) {
                GlStateManager.func_179094_E();
                Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
                IBaubleRender.Helper.rotateIfSneaking(player);
                final boolean armor = !player.func_184582_a(EntityEquipmentSlot.LEGS).func_190926_b();
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179137_b(0.0, -0.6, 0.0);
                GlStateManager.func_179139_a(0.55, 0.55, 0.55);
                if (renderedOne) {
                    GlStateManager.func_179109_b(0.0f, 0.0f, armor ? 0.55f : 0.5f);
                }
                else {
                    GlStateManager.func_179109_b(0.0f, 0.0f, armor ? -0.55f : -0.5f);
                }
                GlStateManager.func_179152_a(0.75f, 0.75f, 0.75f);
                GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
                final int light = 15728880;
                final int lightmapX = light % 65536;
                final int lightmapY = light / 65536;
                OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)lightmapX, (float)lightmapY);
                Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.NONE);
                GlStateManager.func_179121_F();
                if (renderedOne) {
                    return;
                }
                renderedOne = true;
            }
        }
    }
    
    public boolean func_177142_b() {
        return false;
    }
}
