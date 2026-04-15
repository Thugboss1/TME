// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.world;

import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public class SubWorldServer extends SubWorld
{
    protected SubWorldServer(final WorldServer world) {
        super((World)world);
        this.field_73020_y = this.func_72970_h();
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
