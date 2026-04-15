// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.integrations.tinkertoolleveling;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.client.network.NetHandlerPlayClient;
import slimeknights.mantle.network.AbstractPacketThreadsafe;

public class ConfigSyncLevelingPacket extends AbstractPacketThreadsafe
{
    public int newArmorMinModifiers;
    public int maximumLevels;
    public int baseXP;
    public float levelMultiplier;
    public int xpGainCap;
    public float damageToXP;
    
    public ConfigSyncLevelingPacket() {
    }
    
    public ConfigSyncLevelingPacket(final int minModifiers, final int maxLevels, final int xp, final float levelMult, final int xpGainCap, final float damageToXP) {
        this.newArmorMinModifiers = minModifiers;
        this.maximumLevels = maxLevels;
        this.baseXP = xp;
        this.levelMultiplier = levelMult;
        this.xpGainCap = xpGainCap;
        this.damageToXP = damageToXP;
    }
    
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        ModArmorLeveling.newArmorMinModifiers = this.newArmorMinModifiers;
        ModArmorLeveling.maximumLevels = this.maximumLevels;
        ModArmorLeveling.baseXP = this.baseXP;
        ModArmorLeveling.levelMultiplier = this.levelMultiplier;
        ModArmorLeveling.xpGainCap = this.xpGainCap;
        ModArmorLeveling.damageToXP = this.damageToXP;
    }
    
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        throw new UnsupportedOperationException("Client side only!");
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.newArmorMinModifiers = buf.readInt();
        this.maximumLevels = buf.readInt();
        this.baseXP = buf.readInt();
        this.levelMultiplier = buf.readFloat();
        this.xpGainCap = buf.readInt();
        this.damageToXP = buf.readFloat();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.newArmorMinModifiers);
        buf.writeInt(this.maximumLevels);
        buf.writeInt(this.baseXP);
        buf.writeFloat(this.levelMultiplier);
        buf.writeInt(this.xpGainCap);
        buf.writeFloat(this.damageToXP);
    }
}
