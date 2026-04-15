// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.genepool;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import binnie.core.BinnieCore;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import binnie.core.machines.IMachine;
import binnie.core.machines.component.IRender;
import binnie.core.machines.MachineComponent;

public class GenepoolFX extends MachineComponent implements IRender.DisplayTick
{
    public GenepoolFX(final IMachine machine) {
        super(machine);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onDisplayTick(final World world, final BlockPos pos, final Random rand) {
        if (this.getUtil().getProcess().isInProgress()) {
            final Particle particle = new GenepoolParticle(world, pos, rand);
            BinnieCore.getBinnieProxy().getMinecraftInstance().field_71452_i.func_78873_a(particle);
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static class GenepoolParticle extends Particle
    {
        public GenepoolParticle(final World world, final BlockPos pos, final Random rand) {
            super(world, pos.func_177958_n() + 0.3 + rand.nextDouble() * 0.4, (double)(pos.func_177956_o() + 1), pos.func_177952_p() + 0.3 + rand.nextDouble() * 0.4, 0.0, 0.0, 0.0);
            this.field_187129_i = 0.0;
            this.field_187131_k = 0.0;
            this.field_187130_j = this.field_187136_p.nextFloat() * 0.01;
            this.field_70547_e = 25;
            this.field_70545_g = 0.0f;
            this.field_190017_n = true;
            this.func_70538_b(0.4f + 0.6f * this.field_187136_p.nextFloat(), 0.6f * this.field_187136_p.nextFloat(), 0.6f + 0.4f * this.field_187136_p.nextFloat());
        }
        
        public void func_189213_a() {
            super.func_189213_a();
            this.func_82338_g((float)Math.cos(1.57 * this.field_70546_d / this.field_70547_e));
        }
        
        public int func_70537_b() {
            return 0;
        }
    }
}
