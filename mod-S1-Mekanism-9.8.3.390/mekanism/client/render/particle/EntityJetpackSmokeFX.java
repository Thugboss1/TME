// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.particle;

import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.ParticleSmokeNormal;

@SideOnly(Side.CLIENT)
public class EntityJetpackSmokeFX extends ParticleSmokeNormal
{
    private static Minecraft mc;
    
    public EntityJetpackSmokeFX(final World world, final double posX, final double posY, final double posZ, final double velX, final double velY, final double velZ) {
        super(world, posX, posY, posZ, velX, velY, velZ, 1.0f);
    }
    
    public int func_189214_a(final float partialTick) {
        return 190 + (int)(20.0f * (1.0f - EntityJetpackSmokeFX.mc.field_71474_y.field_74333_Y));
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        if (this.field_70546_d > 0) {
            super.func_180434_a(buffer, entityIn, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
        }
    }
    
    static {
        EntityJetpackSmokeFX.mc = FMLClientHandler.instance().getClient();
    }
}
