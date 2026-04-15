// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.net.fxh;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.thaumicadditions.client.fx.FXShadowBeam;
import com.zeitheron.hammercore.api.lighting.ColoredLightManager;
import com.zeitheron.hammercore.net.PacketContext;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import java.util.List;
import com.zeitheron.hammercore.net.IPacket;

public class FXShadowBeamParticle implements IPacket
{
    private List<Vec3d> positions;
    
    public static FXShadowBeamParticle create(final List<Vec3d> list) {
        final FXShadowBeamParticle p = new FXShadowBeamParticle();
        p.positions = list;
        return p;
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("Count", this.positions.size());
        int i = -1;
        for (final Vec3d v : this.positions) {
            IPacket.Helper.setVec3d(nbt, "P" + ++i, v);
        }
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        final int j = nbt.func_74762_e("Count");
        this.positions = new ArrayList<Vec3d>(j);
        for (int i = 0; i < j; ++i) {
            this.positions.add(IPacket.Helper.getVec3d(nbt, "P" + i));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void executeOnClient2(final PacketContext net) {
        new FXShadowBeam(ColoredLightManager.getClientPlayer().field_70170_p, this.positions.get(0).field_72450_a, this.positions.get(0).field_72448_b, this.positions.get(0).field_72449_c, this.positions).spawn();
    }
}
