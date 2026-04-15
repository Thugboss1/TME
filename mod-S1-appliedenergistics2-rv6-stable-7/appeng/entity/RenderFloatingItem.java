// 
// Decompiled by Procyon v0.6.0
// 

package appeng.entity;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemBlock;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderEntityItem;

@SideOnly(Side.CLIENT)
public class RenderFloatingItem extends RenderEntityItem
{
    public RenderFloatingItem(final RenderManager manager) {
        super(manager, Minecraft.func_71410_x().func_175599_af());
        this.field_76987_f = 0.0f;
    }
    
    public void func_76986_a(final EntityItem entityItem, final double x, final double y, final double z, final float yaw, final float partialTick) {
        if (entityItem instanceof EntityFloatingItem) {
            final EntityFloatingItem efi = (EntityFloatingItem)entityItem;
            if (efi.getProgress() > 0.0) {
                GlStateManager.func_179094_E();
                if (!(efi.func_92059_d().func_77973_b() instanceof ItemBlock)) {
                    GlStateManager.func_179109_b(0.0f, -0.3f, 0.0f);
                }
                else {
                    GlStateManager.func_179109_b(0.0f, -0.2f, 0.0f);
                }
                super.func_76986_a((EntityItem)efi, x, y, z, yaw, 0.0f);
                GlStateManager.func_179121_F();
            }
        }
    }
    
    public boolean shouldBob() {
        return false;
    }
}
