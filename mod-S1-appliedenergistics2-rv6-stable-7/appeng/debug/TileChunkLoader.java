// 
// Decompiled by Procyon v0.6.0
// 

package appeng.debug;

import java.util.Iterator;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.ChunkPos;
import appeng.core.AELog;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import appeng.core.AppEng;
import appeng.util.Platform;
import net.minecraftforge.common.ForgeChunkManager;
import net.minecraft.util.ITickable;
import appeng.tile.AEBaseTile;

public class TileChunkLoader extends AEBaseTile implements ITickable
{
    private boolean requestTicket;
    private ForgeChunkManager.Ticket ct;
    
    public TileChunkLoader() {
        this.requestTicket = true;
        this.ct = null;
    }
    
    public void func_73660_a() {
        if (this.requestTicket) {
            this.requestTicket = false;
            this.initTicket();
        }
    }
    
    private void initTicket() {
        if (Platform.isClient()) {
            return;
        }
        this.ct = ForgeChunkManager.requestTicket((Object)AppEng.instance(), this.field_145850_b, ForgeChunkManager.Type.NORMAL);
        if (this.ct == null) {
            final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
            if (server != null) {
                final List<EntityPlayerMP> pl = server.func_184103_al().func_181057_v();
                for (final EntityPlayerMP p : pl) {
                    p.func_145747_a((ITextComponent)new TextComponentString("Can't chunk load.."));
                }
            }
            return;
        }
        AELog.info("New Ticket " + this.ct.toString(), new Object[0]);
        ForgeChunkManager.forceChunk(this.ct, new ChunkPos(this.field_174879_c.func_177958_n() >> 4, this.field_174879_c.func_177952_p() >> 4));
    }
    
    public void func_145843_s() {
        if (Platform.isClient()) {
            return;
        }
        AELog.info("Released Ticket " + this.ct.toString(), new Object[0]);
        ForgeChunkManager.releaseTicket(this.ct);
    }
}
