// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.teleport;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.world.WorldServer;
import net.minecraft.world.Teleporter;

public class TeleporterBloodMagic extends Teleporter
{
    public TeleporterBloodMagic(final WorldServer worldServer) {
        super(worldServer);
    }
    
    public boolean func_85188_a(final Entity entity) {
        return true;
    }
    
    public void func_85189_a(final long worldTime) {
    }
    
    public boolean func_180620_b(final Entity entityIn, final float rotationYaw) {
        return true;
    }
    
    public void func_180266_a(final Entity entity, final float rotationYaw) {
        entity.func_70012_b((double)MathHelper.func_76128_c(entity.field_70165_t), (double)(MathHelper.func_76128_c(entity.field_70163_u) + 2), (double)MathHelper.func_76128_c(entity.field_70161_v), entity.field_70177_z, entity.field_70125_A);
    }
}
