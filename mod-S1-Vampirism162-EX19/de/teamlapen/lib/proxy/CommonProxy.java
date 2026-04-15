// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.proxy;

import java.util.Arrays;
import org.apache.commons.lang3.text.WordUtils;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import javax.annotation.Nonnull;
import de.teamlapen.lib.VampLib;
import de.teamlapen.lib.util.ISoundReference;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import de.teamlapen.lib.util.ParticleHandlerServer;
import de.teamlapen.lib.util.ParticleHandler;

public class CommonProxy implements IProxy
{
    final ParticleHandler serverParticleHandler;
    
    public CommonProxy() {
        this.serverParticleHandler = new ParticleHandlerServer();
    }
    
    @Nonnull
    @Override
    public ISoundReference createSoundReference(final SoundEvent event, final SoundCategory category, final BlockPos pos, final float volume, final float pinch) {
        VampLib.log.w("ISoundReference", "Created sound reference server side. Nothing will happen", new Object[0]);
        return new ISoundReference.Dummy();
    }
    
    @Nonnull
    @Override
    public ISoundReference createSoundReference(final SoundEvent event, final SoundCategory category, final double x, final double y, final double z, final float volume, final float pinch) {
        VampLib.log.w("ISoundReference", "Created sound reference server side. Nothing will happen", new Object[0]);
        return new ISoundReference.Dummy();
    }
    
    @Override
    public String getActiveLanguage() {
        return "English";
    }
    
    @Override
    public ParticleHandler getParticleHandler() {
        return this.serverParticleHandler;
    }
    
    @Override
    public EntityPlayer getPlayerEntity(final MessageContext ctx) {
        return (EntityPlayer)ctx.getServerHandler().field_147369_b;
    }
    
    @Override
    public List<String> listFormattedStringToWidth(final String str, final int wrapWidth) {
        return Arrays.asList(WordUtils.wrap(str, wrapWidth / 6, "\n", false).split("\n"));
    }
}
