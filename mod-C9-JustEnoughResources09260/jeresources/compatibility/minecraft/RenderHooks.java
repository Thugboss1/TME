// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.compatibility.minecraft;

import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.monster.EntityElderGuardian;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.monster.EntityGiantZombie;
import net.minecraft.entity.monster.EntityShulker;
import jeresources.api.render.IMobRenderHook;

public class RenderHooks
{
    public static final IMobRenderHook ENDER_DRAGON;
    public static final IMobRenderHook BAT;
    public static final IMobRenderHook ELDER_GUARDIAN;
    public static final IMobRenderHook SQUID;
    public static final IMobRenderHook GIANT;
    public static final IMobRenderHook SHULKER;
    
    static {
        ENDER_DRAGON = ((renderInfo, entity) -> {
            GlStateManager.func_179114_b(20.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            renderInfo.pitch = -renderInfo.pitch - 80.0f;
            GlStateManager.func_179114_b((renderInfo.yaw < 90.0f) ? ((renderInfo.yaw < -90.0f) ? 90.0f : (-renderInfo.yaw)) : -90.0f, 0.0f, 1.0f, 0.0f);
            return renderInfo;
        });
        BAT = ((renderInfo, entity) -> {
            GlStateManager.func_179114_b(20.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            renderInfo.pitch = -renderInfo.pitch;
            return renderInfo;
        });
        ELDER_GUARDIAN = ((renderInfo, entity) -> {
            GlStateManager.func_179152_a(0.6f, 0.6f, 0.6f);
            entity.func_190767_di();
            return renderInfo;
        });
        SQUID = ((renderInfo, entity) -> {
            GlStateManager.func_179114_b(50.0f, 1.0f, 0.0f, 0.0f);
            return renderInfo;
        });
        GIANT = ((renderInfo, entity) -> {
            GlStateManager.func_179109_b(0.0f, -2.0f, 0.0f);
            GlStateManager.func_179152_a(0.7f, 0.7f, 0.7f);
            return renderInfo;
        });
        SHULKER = ((renderInfo, entity) -> renderInfo);
    }
}
