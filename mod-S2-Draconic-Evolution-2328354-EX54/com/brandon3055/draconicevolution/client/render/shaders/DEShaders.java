// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.shaders;

import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.client.renderer.OpenGlHelper;
import java.io.IOException;
import codechicken.lib.render.shader.ShaderHelper;
import codechicken.lib.render.shader.ShaderObject;

public class DEShaders
{
    public static ShaderObject reactor;
    public static ShaderObject reactorShield;
    public static ShaderObject reactorBeamI;
    public static ShaderObject reactorBeamO;
    public static ShaderObject reactorBeamE;
    public static ShaderObject energyCrystal_V;
    public static ShaderObject energyCrystal_F;
    public static ShaderObject explosionOverlay;
    public static ShaderObject explosionBlastWave;
    public static ShaderObject explosionLeadingWave;
    public static ShaderObject explosionCoreEffect;
    
    public static void initShaders() throws IOException {
        dispose(DEShaders.reactor);
        dispose(DEShaders.reactorShield);
        dispose(DEShaders.reactorBeamI);
        dispose(DEShaders.reactorBeamO);
        dispose(DEShaders.reactorBeamE);
        dispose(DEShaders.energyCrystal_V);
        dispose(DEShaders.explosionOverlay);
        dispose(DEShaders.explosionBlastWave);
        dispose(DEShaders.explosionLeadingWave);
        dispose(DEShaders.explosionCoreEffect);
        DEShaders.reactor = new ShaderObject(ShaderObject.ShaderType.FRAGMENT, ShaderHelper.readShader(ShaderHelper.getStream("/assets/draconicevolution/shaders/reactor.frag")));
        DEShaders.reactorShield = new ShaderObject(ShaderObject.ShaderType.FRAGMENT, ShaderHelper.readShader(ShaderHelper.getStream("/assets/draconicevolution/shaders/reactor_shield.frag")));
        DEShaders.reactorBeamI = new ShaderObject(ShaderObject.ShaderType.FRAGMENT, ShaderHelper.readShader(ShaderHelper.getStream("/assets/draconicevolution/shaders/reactor_beam_i.frag")));
        DEShaders.reactorBeamO = new ShaderObject(ShaderObject.ShaderType.FRAGMENT, ShaderHelper.readShader(ShaderHelper.getStream("/assets/draconicevolution/shaders/reactor_beam_o.frag")));
        DEShaders.reactorBeamE = new ShaderObject(ShaderObject.ShaderType.FRAGMENT, ShaderHelper.readShader(ShaderHelper.getStream("/assets/draconicevolution/shaders/reactor_beam_e.frag")));
        DEShaders.energyCrystal_V = new ShaderObject(ShaderObject.ShaderType.VERTEX, ShaderHelper.readShader(ShaderHelper.getStream("/assets/draconicevolution/shaders/energy_crystal.vert")));
        DEShaders.energyCrystal_F = new ShaderObject(ShaderObject.ShaderType.FRAGMENT, ShaderHelper.readShader(ShaderHelper.getStream("/assets/draconicevolution/shaders/energy_crystal.frag")));
        DEShaders.explosionOverlay = new ShaderObject(ShaderObject.ShaderType.FRAGMENT, ShaderHelper.readShader(ShaderHelper.getStream("/assets/draconicevolution/shaders/explosion_overlay.frag")));
        DEShaders.explosionBlastWave = new ShaderObject(ShaderObject.ShaderType.FRAGMENT, ShaderHelper.readShader(ShaderHelper.getStream("/assets/draconicevolution/shaders/explosion_blast_wave.frag")));
        DEShaders.explosionLeadingWave = new ShaderObject(ShaderObject.ShaderType.FRAGMENT, ShaderHelper.readShader(ShaderHelper.getStream("/assets/draconicevolution/shaders/explosion_leading_wave.frag")));
        DEShaders.explosionCoreEffect = new ShaderObject(ShaderObject.ShaderType.FRAGMENT, ShaderHelper.readShader(ShaderHelper.getStream("/assets/draconicevolution/shaders/explosion_core_effect.frag")));
    }
    
    public static boolean useShaders() {
        return OpenGlHelper.field_148824_g && DEConfig.useShaders;
    }
    
    private static void dispose(final ShaderObject object) {
        if (object != null) {
            object.disposeObject();
        }
    }
    
    static {
        if (OpenGlHelper.field_148824_g && DEConfig.useShaders) {
            try {
                initShaders();
            }
            catch (final IOException e) {
                throw new RuntimeException("Unable to initialize DEShaders.", e);
            }
        }
    }
}
