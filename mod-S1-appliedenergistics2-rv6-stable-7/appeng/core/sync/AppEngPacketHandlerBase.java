// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync;

import appeng.core.sync.packets.PacketFluidSlot;
import appeng.core.sync.packets.PacketPaintedEntity;
import appeng.core.sync.packets.PacketCompressedNBT;
import appeng.core.sync.packets.PacketAssemblerAnimation;
import appeng.core.sync.packets.PacketCraftRequest;
import appeng.core.sync.packets.PacketTargetFluidStack;
import appeng.core.sync.packets.PacketTargetItemStack;
import appeng.core.sync.packets.PacketJEIRecipe;
import appeng.core.sync.packets.PacketPatternSlot;
import appeng.core.sync.packets.PacketSwapSlots;
import appeng.core.sync.packets.PacketSwitchGuis;
import appeng.core.sync.packets.PacketClick;
import appeng.core.sync.packets.PacketProgressBar;
import appeng.core.sync.packets.PacketTransitionEffect;
import appeng.core.sync.packets.PacketValueConfig;
import appeng.core.sync.packets.PacketMockExplosion;
import appeng.core.sync.packets.PacketMatterCannon;
import appeng.core.sync.packets.PacketLightning;
import appeng.core.sync.packets.PacketPartPlacement;
import appeng.core.sync.packets.PacketConfigButton;
import appeng.core.sync.packets.PacketMEFluidInventoryUpdate;
import appeng.core.sync.packets.PacketMEInventoryUpdate;
import appeng.core.sync.packets.PacketInventoryAction;
import appeng.core.sync.packets.PacketCompassResponse;
import appeng.core.sync.packets.PacketCompassRequest;
import java.lang.reflect.InvocationTargetException;
import io.netty.buffer.ByteBuf;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

public class AppEngPacketHandlerBase
{
    private static final Map<Class<? extends AppEngPacket>, PacketTypes> REVERSE_LOOKUP;
    
    static {
        REVERSE_LOOKUP = new HashMap<Class<? extends AppEngPacket>, PacketTypes>();
    }
    
    public enum PacketTypes
    {
        PACKET_COMPASS_REQUEST((Class<? extends AppEngPacket>)PacketCompassRequest.class), 
        PACKET_COMPASS_RESPONSE((Class<? extends AppEngPacket>)PacketCompassResponse.class), 
        PACKET_INVENTORY_ACTION((Class<? extends AppEngPacket>)PacketInventoryAction.class), 
        PACKET_ME_INVENTORY_UPDATE((Class<? extends AppEngPacket>)PacketMEInventoryUpdate.class), 
        PACKET_ME_FLUID_INVENTORY_UPDATE((Class<? extends AppEngPacket>)PacketMEFluidInventoryUpdate.class), 
        PACKET_CONFIG_BUTTON((Class<? extends AppEngPacket>)PacketConfigButton.class), 
        PACKET_PART_PLACEMENT((Class<? extends AppEngPacket>)PacketPartPlacement.class), 
        PACKET_LIGHTNING((Class<? extends AppEngPacket>)PacketLightning.class), 
        PACKET_MATTER_CANNON((Class<? extends AppEngPacket>)PacketMatterCannon.class), 
        PACKET_MOCK_EXPLOSION((Class<? extends AppEngPacket>)PacketMockExplosion.class), 
        PACKET_VALUE_CONFIG((Class<? extends AppEngPacket>)PacketValueConfig.class), 
        PACKET_TRANSITION_EFFECT((Class<? extends AppEngPacket>)PacketTransitionEffect.class), 
        PACKET_PROGRESS_VALUE((Class<? extends AppEngPacket>)PacketProgressBar.class), 
        PACKET_CLICK((Class<? extends AppEngPacket>)PacketClick.class), 
        PACKET_SWITCH_GUIS((Class<? extends AppEngPacket>)PacketSwitchGuis.class), 
        PACKET_SWAP_SLOTS((Class<? extends AppEngPacket>)PacketSwapSlots.class), 
        PACKET_PATTERN_SLOT((Class<? extends AppEngPacket>)PacketPatternSlot.class), 
        PACKET_RECIPE_JEI((Class<? extends AppEngPacket>)PacketJEIRecipe.class), 
        PACKET_TARGET_ITEM((Class<? extends AppEngPacket>)PacketTargetItemStack.class), 
        PACKET_TARGET_FLUID((Class<? extends AppEngPacket>)PacketTargetFluidStack.class), 
        PACKET_CRAFTING_REQUEST((Class<? extends AppEngPacket>)PacketCraftRequest.class), 
        PACKET_ASSEMBLER_ANIMATION((Class<? extends AppEngPacket>)PacketAssemblerAnimation.class), 
        PACKET_COMPRESSED_NBT((Class<? extends AppEngPacket>)PacketCompressedNBT.class), 
        PACKET_PAINTED_ENTITY((Class<? extends AppEngPacket>)PacketPaintedEntity.class), 
        PACKET_FLUID_TANK((Class<? extends AppEngPacket>)PacketFluidSlot.class);
        
        private final Class<? extends AppEngPacket> packetClass;
        private final Constructor<? extends AppEngPacket> packetConstructor;
        
        private PacketTypes(final Class<? extends AppEngPacket> c) {
            this.packetClass = c;
            Constructor<? extends AppEngPacket> x = null;
            try {
                x = this.packetClass.getConstructor(ByteBuf.class);
            }
            catch (final NoSuchMethodException ex) {}
            catch (final SecurityException ex2) {}
            this.packetConstructor = x;
            AppEngPacketHandlerBase.REVERSE_LOOKUP.put(this.packetClass, this);
            if (this.packetConstructor == null) {
                throw new IllegalStateException("Invalid Packet Class " + c + ", must be constructable on DataInputStream");
            }
        }
        
        public static PacketTypes getPacket(final int id) {
            return values()[id];
        }
        
        static PacketTypes getID(final Class<? extends AppEngPacket> c) {
            return AppEngPacketHandlerBase.REVERSE_LOOKUP.get(c);
        }
        
        public AppEngPacket parsePacket(final ByteBuf in) throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            return (AppEngPacket)this.packetConstructor.newInstance(in);
        }
    }
}
