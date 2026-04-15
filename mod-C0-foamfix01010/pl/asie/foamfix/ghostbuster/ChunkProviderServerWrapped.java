// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.ghostbuster;

import net.minecraft.server.MinecraftServer;
import pl.asie.foamfix.FoamFix;
import pl.asie.foamfix.shared.FoamFixShared;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.ChunkProviderServer;

public class ChunkProviderServerWrapped extends ChunkProviderServer
{
    public static boolean debugChunkProviding;
    
    public ChunkProviderServerWrapped(final WorldServer worldServer) {
        super(worldServer, worldServer.func_72863_F().field_73247_e, worldServer.func_72863_F().field_186029_c);
    }
    
    public Chunk func_186025_d(final int x, final int z) {
        if (ChunkProviderServerWrapped.debugChunkProviding) {
            final Chunk chunk = this.func_186026_b(x, z);
            if (chunk != null) {
                return chunk;
            }
            if (!this.field_73251_h.getPersistentChunks().containsKey((Object)new ChunkPos(x, z))) {
                int i = 0;
                final StackTraceElement[] stea = new Throwable().getStackTrace();
                if (stea.length > 1 && stea[1].toString().startsWith("net.minecraft.server.management.PlayerChunkMapEntry")) {
                    i = -1;
                }
                if (i >= 0 && !FoamFixShared.config.gbWrapperCountNotifyBlock) {
                    for (final StackTraceElement ste : stea) {
                        if (ste.toString().startsWith("net.minecraft.world.World.markAndNotifyBlock")) {
                            i = -1;
                            break;
                        }
                    }
                }
                if (i >= 0) {
                    FoamFix.logger.info("Block in chunk [" + x + ", " + z + "] may be ghostloaded!");
                    for (final StackTraceElement ste : stea) {
                        try {
                            final Class c = this.getClass().getClassLoader().loadClass(ste.getClassName());
                            if (MinecraftServer.class.isAssignableFrom(c)) {
                                break;
                            }
                            if (i++ > 0) {
                                FoamFix.logger.info("- " + ste.toString());
                            }
                        }
                        catch (final Exception ex) {}
                    }
                }
            }
        }
        return super.func_186025_d(x, z);
    }
}
