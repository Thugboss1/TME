// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.particles;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.utils.XURandom;
import com.rwtema.extrautils2.utils.helpers.SplineHelper;
import com.rwtema.extrautils2.RunnableClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.Vec3d;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.network.XUPacketServerToClient;

@NetworkHandler.XUPacket
public class PacketParticleSplineCurve extends XUPacketServerToClient
{
    Vec3d startPos;
    Vec3d endPos;
    Vec3d startVel;
    Vec3d endVel;
    int color;
    
    public PacketParticleSplineCurve() {
    }
    
    public PacketParticleSplineCurve(final Vec3d startPos, final Vec3d endPos, final Vec3d startVel, final Vec3d endVel, final int color) {
        this.startPos = startPos;
        this.endPos = endPos;
        this.startVel = startVel;
        this.endVel = endVel;
        this.color = color;
    }
    
    public static Vec3d matchSpeed(final EntityItem item, final Vec3d v) {
        final double s = 5.0;
        return new Vec3d(v.field_72450_a * s, v.field_72448_b * s, v.field_72449_c * s);
    }
    
    @Override
    public void writeData() throws Exception {
        this.writeVec(this.startPos);
        this.writeVec(this.endPos);
        this.writeVec(this.startVel);
        this.writeVec(this.endVel);
        this.writeInt(this.color);
    }
    
    @Override
    public void readData(final EntityPlayer player) {
        this.startPos = this.readVec();
        this.endPos = this.readVec();
        this.startVel = this.readVec();
        this.endVel = this.readVec();
        this.color = this.readInt();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Runnable doStuffClient() {
        return new RunnableClient() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                final double v = 0.05 / PacketParticleSplineCurve.this.endPos.func_178788_d(PacketParticleSplineCurve.this.startPos).func_72433_c();
                final double[] xParam = SplineHelper.splineParams(PacketParticleSplineCurve.this.startPos.field_72450_a, PacketParticleSplineCurve.this.endPos.field_72450_a, PacketParticleSplineCurve.this.startVel.field_72450_a, PacketParticleSplineCurve.this.endVel.field_72450_a);
                final double[] yParam = SplineHelper.splineParams(PacketParticleSplineCurve.this.startPos.field_72448_b, PacketParticleSplineCurve.this.endPos.field_72448_b, PacketParticleSplineCurve.this.startVel.field_72448_b, PacketParticleSplineCurve.this.endVel.field_72448_b);
                final double[] zParam = SplineHelper.splineParams(PacketParticleSplineCurve.this.startPos.field_72449_c, PacketParticleSplineCurve.this.endPos.field_72449_c, PacketParticleSplineCurve.this.startVel.field_72449_c, PacketParticleSplineCurve.this.endVel.field_72449_c);
                final float f = XURandom.rand.nextFloat() * 0.6f + 0.4f;
                for (double h = v; h <= 1.0; h += v) {
                    final double x = SplineHelper.evalSpline(h, xParam);
                    final double y = SplineHelper.evalSpline(h, yParam);
                    final double z = SplineHelper.evalSpline(h, zParam);
                    Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)new ParticleDot((World)Minecraft.func_71410_x().field_71441_e, x, y, z, (0.8f + XURandom.rand.nextFloat() * 0.2f) * ColorHelper.getRF(PacketParticleSplineCurve.this.color), (0.8f + XURandom.rand.nextFloat() * 0.2f) * ColorHelper.getGF(PacketParticleSplineCurve.this.color), (0.8f + XURandom.rand.nextFloat() * 0.2f) * ColorHelper.getBF(PacketParticleSplineCurve.this.color)));
                }
            }
        };
    }
}
