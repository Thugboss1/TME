// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib;

import java.util.ArrayList;
import java.util.HashMap;
import de.teamlapen.lib.lib.entity.IPlayerEventListener;
import de.teamlapen.lib.lib.network.ISyncable;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class HelperRegistry
{
    private static final String TAG = "HelperRegistry";
    private static Map<ResourceLocation, Capability> syncablePlayerCaps;
    private static Map<ResourceLocation, Capability> syncableEntityCaps;
    private static List<Capability> playerEventListenerCaps;
    private static Capability[] playerEventListenerCapsFinal;
    private static ImmutableMap<ResourceLocation, Capability> syncablePlayerCapsFinal;
    private static ImmutableMap<ResourceLocation, Capability> syncableEntityCapsFinal;
    
    public static Capability[] getEventListenerCaps() {
        return HelperRegistry.playerEventListenerCapsFinal;
    }
    
    public static ImmutableMap<ResourceLocation, Capability> getSyncablePlayerCaps() {
        return HelperRegistry.syncablePlayerCapsFinal;
    }
    
    public static ImmutableMap<ResourceLocation, Capability> getSyncableEntityCaps() {
        return HelperRegistry.syncableEntityCapsFinal;
    }
    
    public static void registerSyncableEntityCapability(final Capability capability, final ResourceLocation key, final Class<? extends ISyncable.ISyncableEntityCapabilityInst> clz) {
        if (HelperRegistry.syncableEntityCaps == null) {
            VampLib.log.e("HelperRegistry", "You have to register the syncable property %s (%s) before post init", clz, capability);
            return;
        }
        HelperRegistry.syncableEntityCaps.put(key, capability);
    }
    
    public static void registerSyncablePlayerCapability(final Capability capability, final ResourceLocation key, final Class<? extends ISyncable.ISyncableEntityCapabilityInst> clz) {
        if (HelperRegistry.syncablePlayerCaps == null) {
            VampLib.log.e("HelperRegistry", "You have to register the syncable property %s (%s) before post init", clz, capability);
            return;
        }
        HelperRegistry.syncablePlayerCaps.put(key, capability);
    }
    
    public static void registerPlayerEventReceivingCapability(final Capability capability, final Class<? extends IPlayerEventListener> clz) {
        if (HelperRegistry.playerEventListenerCaps == null) {
            VampLib.log.e("HelperRegistry", "You have to register PlayerEventReceiver BEFORE post init. (" + capability + ")", new Object[0]);
        }
        else {
            HelperRegistry.playerEventListenerCaps.add(capability);
        }
    }
    
    static void finish() {
        HelperRegistry.syncableEntityCapsFinal = (ImmutableMap<ResourceLocation, Capability>)ImmutableMap.copyOf((Map)HelperRegistry.syncableEntityCaps);
        HelperRegistry.syncableEntityCaps = null;
        HelperRegistry.syncablePlayerCapsFinal = (ImmutableMap<ResourceLocation, Capability>)ImmutableMap.copyOf((Map)HelperRegistry.syncablePlayerCaps);
        HelperRegistry.syncablePlayerCaps = null;
        HelperRegistry.playerEventListenerCapsFinal = HelperRegistry.playerEventListenerCaps.toArray(new Capability[HelperRegistry.playerEventListenerCaps.size()]);
        HelperRegistry.playerEventListenerCaps = null;
    }
    
    static {
        HelperRegistry.syncablePlayerCaps = new HashMap<ResourceLocation, Capability>();
        HelperRegistry.syncableEntityCaps = new HashMap<ResourceLocation, Capability>();
        HelperRegistry.playerEventListenerCaps = new ArrayList<Capability>();
    }
}
