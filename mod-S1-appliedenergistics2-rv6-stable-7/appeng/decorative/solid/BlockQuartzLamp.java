// 
// Decompiled by Procyon v0.6.0
// 

package appeng.decorative.solid;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.Minecraft;
import appeng.client.render.effects.VibrantFX;
import appeng.core.AppEng;
import appeng.core.AEConfig;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;

public class BlockQuartzLamp extends BlockQuartzGlass
{
    public BlockQuartzLamp() {
        this.func_149715_a(1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World w, final BlockPos pos, final Random r) {
        if (!AEConfig.instance().isEnableEffects()) {
            return;
        }
        if (AppEng.proxy.shouldAddParticles(r)) {
            final double d0 = (r.nextFloat() - 0.5f) * 0.96;
            final double d2 = (r.nextFloat() - 0.5f) * 0.96;
            final double d3 = (r.nextFloat() - 0.5f) * 0.96;
            final VibrantFX fx = new VibrantFX(w, 0.5 + pos.func_177958_n() + d0, 0.5 + pos.func_177956_o() + d2, 0.5 + pos.func_177952_p() + d3, 0.0, 0.0, 0.0);
            Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)fx);
        }
    }
}
