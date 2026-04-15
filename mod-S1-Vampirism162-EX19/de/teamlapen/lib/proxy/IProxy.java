// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.proxy;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import de.teamlapen.lib.util.ParticleHandler;
import javax.annotation.Nonnull;
import de.teamlapen.lib.util.ISoundReference;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;

public interface IProxy
{
    @Nonnull
    ISoundReference createSoundReference(final SoundEvent p0, final SoundCategory p1, final BlockPos p2, final float p3, final float p4);
    
    @Nonnull
    ISoundReference createSoundReference(final SoundEvent p0, final SoundCategory p1, final double p2, final double p3, final double p4, final float p5, final float p6);
    
    String getActiveLanguage();
    
    ParticleHandler getParticleHandler();
    
    EntityPlayer getPlayerEntity(final MessageContext p0);
    
    List<String> listFormattedStringToWidth(final String p0, final int p1);
}
