// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.client.sound;

import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import thelm.packageddraconic.tile.TileFusionCrafter;
import net.minecraft.client.audio.ITickableSound;
import net.minecraft.client.audio.PositionedSound;

public class FusionCrafterRotationSound extends PositionedSound implements ITickableSound
{
    private TileFusionCrafter tile;
    
    public FusionCrafterRotationSound(final TileFusionCrafter tile) {
        super(DESoundHandler.fusionRotation, SoundCategory.BLOCKS);
        this.tile = tile;
        this.field_147660_d = tile.func_174877_v().func_177958_n() + 0.5f;
        this.field_147661_e = tile.func_174877_v().func_177956_o() + 0.5f;
        this.field_147658_f = tile.func_174877_v().func_177952_p() + 0.5f;
        this.field_147659_g = true;
        this.field_147662_b = 1.5f;
    }
    
    public boolean func_147667_k() {
        return this.tile.func_145837_r() || !this.tile.isWorking;
    }
    
    public void func_73660_a() {
        this.field_147663_c = 0.1f + (this.tile.progress - 1000) / 1000.0f * 1.9f;
    }
}
