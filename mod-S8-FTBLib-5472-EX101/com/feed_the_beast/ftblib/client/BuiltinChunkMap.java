// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client;

import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import com.feed_the_beast.ftblib.lib.math.MathUtils;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.gui.GuiBase;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.misc.ChunkSelectorMap;

public class BuiltinChunkMap extends ChunkSelectorMap
{
    public static final Icon TEX_ENTITY;
    public static final double UV = 0.9375;
    
    @Override
    public void resetMap(final int startX, final int startZ) {
        ThreadReloadChunkSelector.reloadArea((World)Minecraft.func_71410_x().field_71441_e, startX, startZ);
    }
    
    @Override
    public void drawMap(final GuiBase gui, final int ax, final int ay, final int startX, final int startZ) {
        ThreadReloadChunkSelector.updateTexture();
        GlStateManager.func_179098_w();
        GlStateManager.func_179144_i(ThreadReloadChunkSelector.getTextureId());
        GuiHelper.drawTexturedRect(ax, ay, 180, 180, Color4I.WHITE, 0.0, 0.0, 0.9375, 0.9375);
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final int cx = MathUtils.chunk(player.field_70165_t);
        final int cy = MathUtils.chunk(player.field_70161_v);
        if (cx >= startX && cy >= startZ && cx < startX + 15 && cy < startZ + 15) {
            final double x = (cx - startX) * 16.0 + MathUtils.mod(player.field_70165_t, 16.0);
            final double y = (cy - startZ) * 16.0 + MathUtils.mod(player.field_70161_v, 16.0);
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(ax + x * 12.0 / 16.0, ay + y * 12.0 / 16.0, 0.0);
            GlStateManager.func_179094_E();
            GlStateManager.func_179114_b(player.field_70177_z + 180.0f, 0.0f, 0.0f, 1.0f);
            BuiltinChunkMap.TEX_ENTITY.draw(-8, -8, 16, 16);
            GlStateManager.func_179121_F();
            ClientUtils.localPlayerHead.draw(-2, -2, 4, 4);
            GlStateManager.func_179121_F();
        }
    }
    
    static {
        TEX_ENTITY = Icon.getIcon("ftblib:textures/gui/entity.png").withColor(Color4I.WHITE.withAlpha(140));
    }
}
