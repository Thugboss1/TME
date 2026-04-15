// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.particle;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.ParticleBubble;

@SideOnly(Side.CLIENT)
public class EntityScubaBubbleFX extends ParticleBubble
{
    public EntityScubaBubbleFX(final World world, final double posX, final double posY, final double posZ, final double velX, final double velY, final double velZ) {
        super(world, posX, posY, posZ, velX, velY, velZ);
        this.field_70544_f = this.field_187136_p.nextFloat() * 0.2f + 0.3f;
        this.field_70547_e *= 2;
    }
    
    public void func_189213_a() {
        super.func_189213_a();
        ++this.field_70546_d;
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        if (this.field_70546_d > 0) {
            super.func_180434_a(buffer, entityIn, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
        }
    }
}
