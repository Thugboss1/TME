// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import thaumcraft.common.lib.network.fx.PacketFXFocusPartImpact;
import thaumcraft.common.lib.network.fx.PacketFXShield;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.relauncher.Side;
import thaumcraft.common.lib.network.misc.PacketAuraToClient;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public final class TANetwork
{
    public static final SimpleNetworkWrapper INSTANCE;
    
    private TANetwork() {
    }
    
    public static void init() {
        int id = 0;
        TANetwork.INSTANCE.registerMessage((Class)PacketAuraToClient.class, (Class)PacketAuraToClient.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketParticleEffect.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketConfigSync.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketAugmentableItemSync.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketFractureLocatorUpdate.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketFullWardSync.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketWardUpdate.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketEntityCast.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketFullImpetusNodeSync.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketImpetusNodeUpdate.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketImpetusTransaction.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketRiftJarInstability.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketBiomeUpdate.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketFXShield.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketImpulseBeam.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketImpulseBurst.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketImpulseRailgunProjectile.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((Class)PacketFXFocusPartImpact.class, (Class)PacketFXFocusPartImpact.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketLivingEquipmentChange.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketBaubleChange.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketWispZap.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketFollowingOrb.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketFlightState.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketBoostState.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketRecoil.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericClientMessageHandler(), (Class)PacketTerraformerWork.class, id++, Side.CLIENT);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericServerMessageHandler(), (Class)PacketInteractGUI.class, id++, Side.SERVER);
        TANetwork.INSTANCE.registerMessage((IMessageHandler)new GenericServerMessageHandler(), (Class)PacketElytraBoost.class, id++, Side.SERVER);
    }
    
    static {
        INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("thaumicaugmentation");
    }
}
