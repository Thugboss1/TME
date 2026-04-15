// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IBaubleRender
{
    void onPlayerBaubleRender(final ItemStack p0, final EntityPlayer p1, final RenderType p2, final float p3);
    
    public static final class Helper
    {
        public static void rotateIfSneaking(final EntityPlayer player) {
            if (player.func_70093_af()) {
                applySneakingRotation();
            }
        }
        
        public static void applySneakingRotation() {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
            GlStateManager.func_179114_b(28.647888f, 1.0f, 0.0f, 0.0f);
        }
        
        public static void translateToHeadLevel(final EntityPlayer player) {
            GlStateManager.func_179109_b(0.0f, -player.getDefaultEyeHeight(), 0.0f);
            if (player.func_70093_af()) {
                GlStateManager.func_179109_b(0.25f * MathHelper.func_76126_a(player.field_70125_A * 3.1415927f / 180.0f), 0.25f * MathHelper.func_76134_b(player.field_70125_A * 3.1415927f / 180.0f), 0.0f);
            }
        }
        
        public static void translateToFace() {
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, -4.35f, -1.27f);
        }
        
        public static void defaultTransforms() {
            GlStateManager.func_179137_b(0.0, 3.0, 1.0);
            GlStateManager.func_179139_a(0.55, 0.55, 0.55);
        }
        
        public static void translateToChest() {
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, -3.2f, -0.85f);
        }
    }
    
    public enum RenderType
    {
        BODY, 
        HEAD;
    }
}
