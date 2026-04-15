// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import java.util.WeakHashMap;
import java.util.UUID;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.world.WorldEvent;
import java.util.Iterator;
import net.minecraftforge.common.util.FakePlayer;
import java.lang.ref.WeakReference;
import net.minecraft.world.World;
import java.util.Map;
import com.mojang.authlib.GameProfile;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class FakePlayerUtil
{
    private static GameProfile IE_PROFILE;
    private static Map<World, WeakReference<FakePlayer>> fakePlayerInstances;
    
    public static FakePlayer getAnyFakePlayer() {
        if (FakePlayerUtil.fakePlayerInstances.isEmpty()) {
            return null;
        }
        final Iterator<WeakReference<FakePlayer>> it = FakePlayerUtil.fakePlayerInstances.values().iterator();
        while (it.hasNext()) {
            final FakePlayer player = it.next().get();
            if (player != null) {
                return player;
            }
            it.remove();
        }
        return null;
    }
    
    public static FakePlayer getFakePlayer(final World w) {
        return FakePlayerUtil.fakePlayerInstances.get(w).get();
    }
    
    @SubscribeEvent
    public static void onLoad(final WorldEvent.Load ev) {
        final World world = ev.getWorld();
        if (world instanceof WorldServer) {
            FakePlayerUtil.fakePlayerInstances.put(world, new WeakReference<FakePlayer>(FakePlayerFactory.get((WorldServer)world, FakePlayerUtil.IE_PROFILE)));
        }
    }
    
    @SubscribeEvent
    public static void onUnload(final WorldEvent.Unload ev) {
        final World world = ev.getWorld();
        if (world instanceof WorldServer) {
            FakePlayerUtil.fakePlayerInstances.remove(world);
        }
    }
    
    static {
        FakePlayerUtil.IE_PROFILE = new GameProfile(UUID.fromString("99562b85-bd1a-4ded-bb1a-c307bf0c0133"), "[ImmersiveEngineering]");
        FakePlayerUtil.fakePlayerInstances = new WeakHashMap<World, WeakReference<FakePlayer>>();
    }
}
