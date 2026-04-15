// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import javax.annotation.Nullable;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketParticleEffect implements IMessage
{
    public static int maxPacketData;
    private double[] data;
    private ParticleEffect effect;
    
    public PacketParticleEffect() {
    }
    
    public PacketParticleEffect(final ParticleEffect particle, final double... d) {
        this.effect = particle;
        this.data = d;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.effect = ParticleEffect.fromID(buf.readInt());
        final int length = buf.readInt();
        this.data = new double[(length > PacketParticleEffect.maxPacketData) ? PacketParticleEffect.maxPacketData : length];
        for (int i = 0; i < this.data.length; ++i) {
            this.data[i] = buf.readDouble();
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.effect.getID());
        buf.writeInt((this.data.length > PacketParticleEffect.maxPacketData) ? PacketParticleEffect.maxPacketData : this.data.length);
        for (int i = 0; i < Math.min(this.data.length, PacketParticleEffect.maxPacketData); ++i) {
            buf.writeDouble(this.data[i]);
        }
    }
    
    public double[] getData() {
        return this.data;
    }
    
    public ParticleEffect getEffect() {
        return this.effect;
    }
    
    static {
        PacketParticleEffect.maxPacketData = 256;
    }
    
    public enum ParticleEffect
    {
        VIS_REGENERATOR(0), 
        VOID_STREAKS(1), 
        WARD(2), 
        POOF(3), 
        SMOKE_SPIRAL(4), 
        CURLY_WISP(5), 
        ESSENTIA_TRAIL(6), 
        EXPLOSION(7), 
        SPARK(8), 
        FIRE(9), 
        FIRE_EXPLOSION(10), 
        GENERIC_SPHERE(11), 
        SPLASH_BATCH(12), 
        SMOKE_LARGE(13), 
        FIRE_MULTIPLE_RAND(14), 
        BLOCK_RUNES(15), 
        FLUX(16), 
        FLUX_BATCH(17), 
        ARC(18);
        
        private int id;
        
        private ParticleEffect(final int i) {
            this.id = i;
        }
        
        public int getID() {
            return this.id;
        }
        
        @Nullable
        public static ParticleEffect fromID(final int id) {
            for (final ParticleEffect effect : values()) {
                if (effect.getID() == id) {
                    return effect;
                }
            }
            return null;
        }
    }
}
