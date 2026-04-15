// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.proxy;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;

public abstract class CommonProxy implements IProxy
{
    @Override
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
    }
    
    @Nullable
    @Override
    public EntityPlayer getSPPlayer() {
        return null;
    }
}
