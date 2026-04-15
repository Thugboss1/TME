// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.proxy;

import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import WayofTime.bloodmagic.gson.Serializers;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import WayofTime.bloodmagic.ritual.CapabilityRuneType;
import WayofTime.bloodmagic.ritual.IRitualStone;
import net.minecraftforge.common.capabilities.CapabilityManager;
import WayofTime.bloodmagic.teleport.TeleportQueue;
import net.minecraftforge.common.MinecraftForge;

public class CommonProxy
{
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)TeleportQueue.getInstance());
        this.registerRenderers();
    }
    
    public void init() {
        CapabilityManager.INSTANCE.register((Class)IRitualStone.Tile.class, (Capability.IStorage)new CapabilityRuneType.RuneTypeStorage(), (Callable)new CapabilityRuneType.Factory());
    }
    
    public void postInit() {
        DataSerializers.func_187189_a((DataSerializer)Serializers.WILL_TYPE_SERIALIZER);
    }
    
    public void registerRenderers() {
    }
    
    public Object beamCont(final World worldObj, final double xi, final double yi, final double zi, final double tx, final double ty, final double tz, final int type, final int color, final boolean reverse, final float endmod, final Object input, final int impact) {
        return null;
    }
    
    public IAnimationStateMachine load(final ResourceLocation location, final ImmutableMap<String, ITimeValue> parameters) {
        return null;
    }
}
