// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.entity.EntityPlayerSP;
import com.brandon3055.draconicevolution.client.render.effect.EffectTrackerCelestialManipulator;
import net.minecraft.client.Minecraft;
import com.brandon3055.draconicevolution.blocks.tileentity.TileCelestialManipulator;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileCelestialManipulator extends TESRBase<TileCelestialManipulator>
{
    public void render(final TileCelestialManipulator te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float a) {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (player == null) {
            return;
        }
        EffectTrackerCelestialManipulator.interpPosX = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
        EffectTrackerCelestialManipulator.interpPosY = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
        EffectTrackerCelestialManipulator.interpPosZ = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
        te.renderEffects(partialTicks);
    }
    
    public boolean isGlobalRenderer(final TileCelestialManipulator te) {
        return true;
    }
}
