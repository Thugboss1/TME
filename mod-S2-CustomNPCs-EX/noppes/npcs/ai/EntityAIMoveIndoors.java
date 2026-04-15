// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai;

import java.util.Random;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.constants.AiMutex;
import net.minecraft.world.World;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIMoveIndoors extends EntityAIBase
{
    private EntityCreature theCreature;
    private double shelterX;
    private double shelterY;
    private double shelterZ;
    private World world;
    
    public EntityAIMoveIndoors(final EntityCreature par1EntityCreature) {
        this.theCreature = par1EntityCreature;
        this.world = par1EntityCreature.field_70170_p;
        this.func_75248_a((int)AiMutex.PASSIVE);
    }
    
    public boolean func_75250_a() {
        if ((this.theCreature.field_70170_p.func_72935_r() && !this.theCreature.field_70170_p.func_72896_J()) || this.theCreature.field_70170_p.field_73011_w.func_191066_m()) {
            return false;
        }
        final BlockPos pos = new BlockPos(this.theCreature.field_70165_t, this.theCreature.func_174813_aQ().field_72338_b, this.theCreature.field_70161_v);
        if (!this.world.func_175678_i(pos) && this.world.func_175699_k(pos) > 8) {
            return false;
        }
        final Vec3d var1 = this.findPossibleShelter();
        if (var1 == null) {
            return false;
        }
        this.shelterX = var1.field_72450_a;
        this.shelterY = var1.field_72448_b;
        this.shelterZ = var1.field_72449_c;
        return true;
    }
    
    public boolean func_75253_b() {
        return !this.theCreature.func_70661_as().func_75500_f();
    }
    
    public void func_75249_e() {
        this.theCreature.func_70661_as().func_75492_a(this.shelterX, this.shelterY, this.shelterZ, 1.0);
    }
    
    private Vec3d findPossibleShelter() {
        final Random random = this.theCreature.func_70681_au();
        final BlockPos blockpos = new BlockPos(this.theCreature.field_70165_t, this.theCreature.func_174813_aQ().field_72338_b, this.theCreature.field_70161_v);
        for (int i = 0; i < 10; ++i) {
            final BlockPos blockpos2 = blockpos.func_177982_a(random.nextInt(20) - 10, random.nextInt(6) - 3, random.nextInt(20) - 10);
            if (!this.world.func_175678_i(blockpos2) && this.theCreature.func_180484_a(blockpos2) < 0.0f) {
                return new Vec3d((double)blockpos2.func_177958_n(), (double)blockpos2.func_177956_o(), (double)blockpos2.func_177952_p());
            }
        }
        return null;
    }
}
