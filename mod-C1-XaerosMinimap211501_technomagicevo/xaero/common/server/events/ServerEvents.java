// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.server.events;

import xaero.common.server.level.LevelMapProperties;
import java.nio.file.Path;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import xaero.common.server.XaeroMinimapServer;

public class ServerEvents
{
    private XaeroMinimapServer minimapServer;
    
    public ServerEvents(final XaeroMinimapServer minimapServer) {
        this.minimapServer = minimapServer;
    }
    
    public void onPlayerWorldJoin(final EntityPlayer player) {
        final MinecraftServer mcServer = player.field_70170_p.func_73046_m();
        final Path propertiesPath = mcServer.func_71254_M().func_186352_b(mcServer.func_71270_I(), "xaeromap.txt").toPath();
        try {
            final LevelMapProperties properties = this.minimapServer.getLevelProperties(propertiesPath);
            this.minimapServer.getModMain().getNetwork().sendTo((IMessage)properties, (EntityPlayerMP)player);
        }
        catch (final Throwable t) {
            t.printStackTrace();
            ((EntityPlayerMP)player).field_71135_a.func_194028_b((ITextComponent)new TextComponentTranslation("gui.xaero_error_loading_properties", new Object[0]));
        }
    }
}
