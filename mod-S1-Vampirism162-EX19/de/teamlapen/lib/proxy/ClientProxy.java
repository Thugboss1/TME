// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.proxy;

import org.apache.commons.lang3.StringEscapeUtils;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import net.minecraft.client.audio.ISound;
import de.teamlapen.lib.util.SoundReference;
import net.minecraft.client.audio.PositionedSoundRecord;
import de.teamlapen.lib.util.ISoundReference;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import de.teamlapen.lib.util.ParticleHandlerClient;
import de.teamlapen.lib.util.ParticleHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientProxy extends CommonProxy
{
    private final ParticleHandler clientParticleHandler;
    
    public ClientProxy() {
        this.clientParticleHandler = new ParticleHandlerClient();
    }
    
    @Nonnull
    @Override
    public ISoundReference createSoundReference(final SoundEvent event, final SoundCategory category, final BlockPos pos, final float volume, final float pinch) {
        return new SoundReference((ISound)new PositionedSoundRecord(event, category, volume, pinch, pos));
    }
    
    @Nonnull
    @Override
    public ISoundReference createSoundReference(final SoundEvent event, final SoundCategory category, final double x, final double y, final double z, final float volume, final float pinch) {
        return new SoundReference((ISound)new PositionedSoundRecord(event, category, volume, pinch, (float)x, (float)y, (float)z));
    }
    
    @Override
    public String getActiveLanguage() {
        return Minecraft.func_71410_x().func_135016_M().func_135041_c().toString();
    }
    
    @Override
    public ParticleHandler getParticleHandler() {
        return FMLCommonHandler.instance().getEffectiveSide().isClient() ? this.clientParticleHandler : this.serverParticleHandler;
    }
    
    @Override
    public EntityPlayer getPlayerEntity(final MessageContext ctx) {
        return (EntityPlayer)(ctx.side.isClient() ? Minecraft.func_71410_x().field_71439_g : super.getPlayerEntity(ctx));
    }
    
    @Override
    public List<String> listFormattedStringToWidth(String str, final int wrapWidth) {
        str = StringEscapeUtils.unescapeJava(str);
        return Minecraft.func_71410_x().field_71466_p.func_78271_c(str, wrapWidth);
    }
}
