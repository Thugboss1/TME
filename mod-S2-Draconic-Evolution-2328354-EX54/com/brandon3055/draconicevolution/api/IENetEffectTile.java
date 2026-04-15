// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api;

import java.util.LinkedList;
import com.brandon3055.draconicevolution.client.render.effect.CrystalGLFXBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.blocks.energynet.rendering.ENetFXHandler;

public interface IENetEffectTile extends ICrystalLink
{
    ENetFXHandler createServerFXHandler();
    
    @SideOnly(Side.CLIENT)
    ENetFXHandler createClientFXHandler();
    
    @SideOnly(Side.CLIENT)
    CrystalGLFXBase createStaticFX();
    
    LinkedList<Byte> getFlowRates();
    
    int getTier();
    
    int getIDHash();
    
    default boolean hasStaticFX() {
        return true;
    }
}
