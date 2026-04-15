// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.specials.MasterEnderman;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.net.internal.PacketTeleportPlayer;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.raytracer.RayTracer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.client.settings.KeyBinding;
import com.zeitheron.hammercore.client.UserModule;
import com.zeitheron.hammercore.client.PerUserModule;

@UserModule(username = "_MasterEnderman_")
public class MasterEndermanModule extends PerUserModule
{
    public static final KeyBinding tpKey;
    public boolean lastState;
    
    @Override
    public void preInit() {
        HammerCore.instance.MCFBusObjects.add(this);
    }
    
    @Override
    public void init() {
        ClientRegistry.registerKeyBinding(MasterEndermanModule.tpKey);
        MasterEndermanModule.tpKey.setKeyConflictContext((IKeyConflictContext)KeyConflictContext.IN_GAME);
    }
    
    @SubscribeEvent
    public void clientTick(final TickEvent.ClientTickEvent cte) {
        if (cte.phase != TickEvent.Phase.START) {
            return;
        }
        if (this.lastState != MasterEndermanModule.tpKey.func_151470_d()) {
            if (!(this.lastState = MasterEndermanModule.tpKey.func_151470_d())) {
                return;
            }
            final RayTraceResult hit = RayTracer.retrace((EntityPlayer)Minecraft.func_71410_x().field_71439_g, 128.0);
            if (hit != null && hit.field_72313_a == RayTraceResult.Type.BLOCK) {
                final Vec3d target = new Vec3d((Vec3i)hit.func_178782_a().func_177972_a(hit.field_178784_b)).func_72441_c(0.5, 0.5, 0.5);
                HCNet.INSTANCE.sendToServer(new PacketTeleportPlayer().withTarget(target));
            }
        }
    }
    
    static {
        tpKey = new KeyBinding("TP Keybind", 40, "key.categories.gameplay");
    }
}
