// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle.def.thunder;

import com.zeitheron.hammercore.net.internal.thunder.Thunder;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ThunderHelper
{
    public static void thunder(final World world, final Vec3d start, final Vec3d end, final Thunder props, final Thunder.Layer core, final Thunder.Layer aura, Thunder.Fractal fractal) {
        if (fractal == null) {
            fractal = Thunder.Fractal.DEFAULT_FRACTAL;
        }
        final ThunderBoltParticle p = new ThunderBoltParticle(world, start.field_72450_a, start.field_72448_b, start.field_72449_c, end.field_72450_a, end.field_72448_b, end.field_72449_c, props.seed, props.age, props.angleMult);
        fractal.apply(p);
        p.aura = aura;
        p.core = core;
        p.finalizeBolt();
    }
}
