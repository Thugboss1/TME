// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.world;

import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.server.MinecraftServer;

public class FakeWorldServer extends FakeWorld
{
    protected FakeWorldServer(final MinecraftServer server, final WorldInfo info, final WorldProvider provider, final boolean isRemote) {
        super(server, info, provider, isRemote);
    }
    
    @Override
    protected IChunkProvider func_72970_h() {
        try {
            if (Class.forName("org.spongepowered.common.interfaces.world.gen.IMixinChunkProviderServer") != null) {
                return (IChunkProvider)new ChunkProviderFakeServerSponge(this, this.field_73019_z.func_75763_a(this.field_73011_w), (IChunkGenerator)new ChunkGeneratorFake(this));
            }
        }
        catch (final ClassNotFoundException ex) {}
        return (IChunkProvider)new ChunkProviderFakeServer(this, this.field_73019_z.func_75763_a(this.field_73011_w), (IChunkGenerator)new ChunkGeneratorFake(this));
    }
}
