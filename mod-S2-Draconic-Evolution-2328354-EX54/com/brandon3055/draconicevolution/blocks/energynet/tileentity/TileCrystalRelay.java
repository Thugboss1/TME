// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.energynet.tileentity;

import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.client.render.effect.CrystalFXRing;
import com.brandon3055.draconicevolution.client.render.effect.CrystalGLFXBase;
import com.brandon3055.draconicevolution.blocks.energynet.EnergyCrystal;

public class TileCrystalRelay extends TileCrystalBase
{
    @Override
    public EnergyCrystal.CrystalType getType() {
        return EnergyCrystal.CrystalType.RELAY;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public CrystalGLFXBase createStaticFX() {
        return new CrystalFXRing(this.field_145850_b, this);
    }
    
    public Vec3D getBeamLinkPos(final BlockPos linkTo) {
        final Vec3D thisVec = Vec3D.getCenter(this.field_174879_c);
        final Vec3D targVec = Vec3D.getCenter(linkTo);
        final double dist = thisVec.distXZ(targVec);
        final double offM = 0.4;
        if (dist != 0.0) {
            final double xDist = thisVec.x - targVec.x;
            final double zDist = thisVec.z - targVec.z;
            final double xOff = xDist / dist;
            final double zOff = zDist / dist;
            return thisVec.subtract(xOff * offM, 0.0, zOff * offM);
        }
        if (this.field_174879_c.func_177956_o() > linkTo.func_177956_o()) {
            return thisVec.subtract(0.0, 0.4, 0.0);
        }
        return thisVec.subtract(0.0, -0.4, 0.0);
    }
    
    public boolean renderBeamTermination() {
        return true;
    }
}
