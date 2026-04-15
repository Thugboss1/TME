// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.util;

import net.ilexiconn.llibrary.client.ClientProxy;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.util.ResourceLocation;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientUtils
{
    private static long lastUpdate;
    
    public static void updateLast() {
        ClientUtils.lastUpdate = System.currentTimeMillis();
    }
    
    public static float updateValue(final float current, final float target) {
        return updateValue(current, target, 0.5f);
    }
    
    public static float updateValue(final float current, final float target, final float factor) {
        final float times = (System.currentTimeMillis() - ClientUtils.lastUpdate) / 16.666666f;
        float off = ((off = target - current) > 0.01f || off < -0.01f) ? (off * (float)Math.pow(factor, times)) : 0.0f;
        return target - off;
    }
    
    public static float interpolate(final float prev, final float current, final float partialTicks) {
        return prev + partialTicks * (current - prev);
    }
    
    public static float interpolateRotation(final float prev, final float current, final float partialTicks) {
        final float shortest = ((current - prev) % 360.0f + 540.0f) % 360.0f - 180.0f;
        return prev + shortest * partialTicks;
    }
    
    public static void setPlayerTexture(final AbstractClientPlayer player, final MinecraftProfileTexture.Type type, final ResourceLocation texture) {
        if (player.func_152122_n() && texture != null) {
            player.func_175155_b().field_187107_a.put(type, texture);
        }
    }
    
    public static void setPlayerSkinType(final AbstractClientPlayer player, final String type) {
        player.func_175155_b().field_178863_g = type;
    }
    
    public static void addPlayerSkinTypeRenderer(final String type, final RenderPlayer renderPlayer) {
        ClientProxy.MINECRAFT.func_175598_ae().getSkinMap().put(type, renderPlayer);
    }
    
    static {
        ClientUtils.lastUpdate = System.currentTimeMillis();
    }
}
