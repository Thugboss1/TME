// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render;

import net.minecraft.client.particle.Particle;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.ParticleManager;

@SideOnly(Side.CLIENT)
public class CustomEffectRenderer extends ParticleManager
{
    public CustomEffectRenderer() {
        super((World)Minecraft.func_71410_x().field_71441_e, Minecraft.func_71410_x().field_71446_o);
    }
    
    public void func_78873_a(final Particle p) {
    }
}
