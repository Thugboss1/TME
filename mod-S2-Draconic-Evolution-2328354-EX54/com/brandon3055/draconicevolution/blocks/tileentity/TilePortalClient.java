// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import java.util.Random;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.brandonscore.lib.DelayedTask;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3i;
import com.brandon3055.brandonscore.utils.FacingUtils;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.draconicevolution.client.DEParticles;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.Portal;
import net.minecraft.util.EnumFacing;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ITickable;

public class TilePortalClient extends TilePortal implements ITickable
{
    public void func_73660_a() {
        if (this.disabled) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final double distanceMod = Utils.getDistanceAtoB(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, player.field_70165_t, player.field_70163_u, player.field_70161_v);
        if (this.field_145850_b.field_73012_v.nextInt(Math.max((int)(distanceMod * (distanceMod / 5.0)), 1)) == 0) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            if (state.func_177230_c() != DEFeatures.portal) {
                return;
            }
            final EnumFacing.Axis axis = (EnumFacing.Axis)state.func_177229_b((IProperty)Portal.AXIS);
            final double rD1 = this.field_145850_b.field_73012_v.nextDouble();
            final double rD2 = this.field_145850_b.field_73012_v.nextDouble();
            final double rO1 = -0.1 + this.field_145850_b.field_73012_v.nextDouble() * 0.2;
            final double rO2 = -0.1 + this.field_145850_b.field_73012_v.nextDouble() * 0.2;
            if (axis == EnumFacing.Axis.Z && player.field_70161_v < this.field_174879_c.func_177952_p() + 0.5) {
                BCEffectHandler.spawnFX(DEParticles.PORTAL, this.field_145850_b, new Vec3D(this.field_174879_c).add(rD1, rD2, 0.0), new Vec3D(this.field_174879_c).add(rD1 + rO1, rD2 + rO2, 0.75), 256.0, new int[0]);
            }
            else if (axis == EnumFacing.Axis.Z && player.field_70161_v > this.field_174879_c.func_177952_p() + 0.5) {
                BCEffectHandler.spawnFX(DEParticles.PORTAL, this.field_145850_b, new Vec3D(this.field_174879_c).add(rD1, rD2, 1.0), new Vec3D(this.field_174879_c).add(rD1 + rO1, rD2 + rO2, 0.25), 256.0, new int[0]);
            }
            else if (axis == EnumFacing.Axis.X && player.field_70165_t < this.field_174879_c.func_177958_n() + 0.5) {
                BCEffectHandler.spawnFX(DEParticles.PORTAL, this.field_145850_b, new Vec3D(this.field_174879_c).add(0.0, rD1, rD2), new Vec3D(this.field_174879_c).add(0.75, rD1 + rO1, rD2 + rO2), 256.0, new int[0]);
            }
            else if (axis == EnumFacing.Axis.X && player.field_70165_t > this.field_174879_c.func_177958_n() + 0.5) {
                BCEffectHandler.spawnFX(DEParticles.PORTAL, this.field_145850_b, new Vec3D(this.field_174879_c).add(1.0, rD1, rD2), new Vec3D(this.field_174879_c).add(0.25, rD1 + rO1, rD2 + rO2), 256.0, new int[0]);
            }
            else if (axis == EnumFacing.Axis.Y && player.field_70163_u + player.func_70047_e() > this.field_174879_c.func_177956_o() + 0.5) {
                BCEffectHandler.spawnFX(DEParticles.PORTAL, this.field_145850_b, new Vec3D(this.field_174879_c).add(rD1, 1.0, rD2), new Vec3D(this.field_174879_c).add(rD1 + rO1, 0.25, rD2 + rO2), 256.0, new int[0]);
            }
            else if (axis == EnumFacing.Axis.Y && player.field_70163_u + player.func_70047_e() < this.field_174879_c.func_177956_o() + 0.5) {
                BCEffectHandler.spawnFX(DEParticles.PORTAL, this.field_145850_b, new Vec3D(this.field_174879_c).add(rD1, 0.0, rD2), new Vec3D(this.field_174879_c).add(rD1 + rO1, 0.75, rD2 + rO2), 256.0, new int[0]);
            }
        }
    }
    
    @Override
    public void propRenderUpdate(final long updateTime, final boolean reignite) {
        this.updateTime = updateTime;
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177230_c() != DEFeatures.portal) {
            return;
        }
        final EnumFacing.Axis axis = (EnumFacing.Axis)state.func_177229_b((IProperty)Portal.AXIS);
        for (final BlockPos offset : FacingUtils.getAroundAxis(axis)) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)offset));
            if (tile instanceof TilePortalClient && ((TilePortalClient)tile).updateTime != updateTime) {
                ((TilePortalClient)tile).propRenderUpdate(updateTime, reignite);
            }
        }
        if (reignite) {
            final Random rand = this.field_145850_b.field_73012_v;
            this.field_145850_b.func_175688_a(EnumParticleTypes.EXPLOSION_NORMAL, this.field_174879_c.func_177958_n() + rand.nextDouble(), this.field_174879_c.func_177956_o() + rand.nextDouble(), this.field_174879_c.func_177952_p() + rand.nextDouble(), rand.nextDouble() * 0.03, rand.nextDouble() * 0.03, rand.nextDouble() * 0.03, new int[0]);
            DelayedTask.run(3, () -> this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c));
        }
        else {
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
        }
    }
}
