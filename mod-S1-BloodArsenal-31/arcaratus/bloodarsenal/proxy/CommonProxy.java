// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.proxy;

import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import arcaratus.bloodarsenal.util.handler.EventHandler;
import net.minecraftforge.common.MinecraftForge;

public class CommonProxy
{
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)new EventHandler());
        this.registerRenderers();
    }
    
    public void init() {
    }
    
    public void postInit() {
    }
    
    public void registerRenderers() {
    }
    
    public void registerFluidModels(final Fluid fluid) {
    }
    
    public IAnimationStateMachine load(final ResourceLocation location, final ImmutableMap<String, ITimeValue> parameters) {
        return null;
    }
}
