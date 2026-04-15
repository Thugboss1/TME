// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.polymeriser;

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

public class PolymeriserFX extends MachineComponent implements IRender.DisplayTick
{
    public PolymeriserFX(final IMachine machine) {
        super(machine);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onDisplayTick(final World world, final BlockPos pos, final Random rand) {
        if (!this.getUtil().getProcess().isInProgress()) {
            return;
        }
        final int tick = (int)(world.func_82737_E() % 8L);
        if (tick == 0 || tick == 3) {
            final PolymeriserParticle polymeriserParticle = new PolymeriserParticle(world, pos);
            BinnieCore.getBinnieProxy().getMinecraftInstance().field_71452_i.func_78873_a((Particle)polymeriserParticle);
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static class PolymeriserParticle extends Particle
    {
        private double axisX;
        private double axisZ;
        private double angle;
        
        public PolymeriserParticle(final World world, final BlockPos pos) {
            super(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.8, pos.func_177952_p() + 0.5, 0.0, 0.0, 0.0);
            this.axisX = this.field_187126_f;
            this.axisZ = this.field_187128_h;
            this.angle = 0.7 + (int)(this.field_187122_b.func_82737_E() % 2L) * 3.1415;
            this.field_187129_i = 0.0;
            this.field_187131_k = 0.0;
            this.field_187130_j = -0.006;
            this.field_70547_e = 140;
            this.field_70545_g = 0.0f;
            this.field_190017_n = false;
            this.func_70538_b(0.8f, 0.0f, 1.0f);
            this.func_189213_a();
        }
        
        public void func_189213_a() {
            super.func_189213_a();
            this.angle += 0.1;
            this.field_187130_j = -0.006;
            double dist = 0.2;
            if (this.field_70546_d > 60) {
                if (this.field_70546_d > 120) {
                    dist = 0.1;
                }
                else {
                    dist = 0.2 - 0.1 * ((this.field_70546_d - 60.0f) / 60.0f);
                }
            }
            this.func_187109_b(this.axisX + dist * Math.sin(this.angle), this.field_187127_g, this.axisZ + dist * Math.cos(this.angle));
            if (this.field_70546_d <= 40) {
                this.func_82338_g(this.field_70546_d / 40.0f);
            }
            if (this.field_70546_d > 80) {
                this.func_70538_b(this.field_70552_h + (0.0f - this.field_70552_h) / 10.0f, this.field_70553_i + (1.0f - this.field_70553_i) / 10.0f, this.field_70551_j + (1.0f - this.field_70551_j) / 10.0f);
            }
        }
        
        public int func_70537_b() {
            return 0;
        }
    }
}
