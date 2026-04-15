// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.proxy.fx;

import com.zeitheron.hammercore.utils.FrictionRotator;
import net.minecraft.entity.Entity;
import com.zeitheron.hammercore.net.IPacket;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.zeitheron.thaumicadditions.net.fxh.FXHPacket;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.thaumicadditions.tiles.TileAuraDisperser;

public class FXHandler
{
    public void spawnAuraDisperserFX(final TileAuraDisperser tile) {
        if (tile == null) {
            return;
        }
        HCNet.INSTANCE.sendToAllAround((IPacket)new FXHPacket(tile.func_174877_v(), 0), new NetworkRegistry.TargetPoint(tile.func_145831_w().field_73011_w.getDimension(), (double)tile.func_174877_v().func_177958_n(), (double)tile.func_174877_v().func_177956_o(), (double)tile.func_174877_v().func_177952_p(), 32.0));
    }
    
    public void renderMob(final Entity entity, final FrictionRotator rotator, final double posX, final double posY, final double posZ, final float partialTicks) {
    }
}
