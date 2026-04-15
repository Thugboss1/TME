// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.misc;

import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraftforge.event.ForgeEventFactory;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.world.Explosion;

public class FluxExplosion extends Explosion
{
    protected World field_77287_j;
    protected boolean causesFlux;
    
    public static FluxExplosion create(final World world, @Nullable final Entity entity, final double x, final double y, final double z, final float strength, final boolean isFlaming, final boolean isSmoking, final boolean causesFlux) {
        final FluxExplosion explosion = new FluxExplosion(world, entity, x, y, z, strength, isFlaming, isSmoking, causesFlux);
        if (!ForgeEventFactory.onExplosionStart(world, (Explosion)explosion)) {
            explosion.func_77278_a();
            explosion.func_77279_a(true);
        }
        return explosion;
    }
    
    public FluxExplosion(final World worldIn, final Entity entityIn, final double x, final double y, final double z, final float size, final List<BlockPos> affectedPositions) {
        super(worldIn, entityIn, x, y, z, size, (List)affectedPositions);
        this.field_77287_j = worldIn;
        this.causesFlux = false;
    }
    
    public FluxExplosion(final World worldIn, final Entity entityIn, final double x, final double y, final double z, final float size, final boolean flaming, final boolean damagesTerrain, final boolean causesFlux) {
        super(worldIn, entityIn, x, y, z, size, flaming, damagesTerrain);
        this.field_77287_j = worldIn;
        this.causesFlux = causesFlux;
    }
    
    public FluxExplosion(final World worldIn, final Entity entityIn, final double x, final double y, final double z, final float size, final boolean causesFire, final boolean damagesTerrain, final boolean causesFlux, final List<BlockPos> affectedPositions) {
        super(worldIn, entityIn, x, y, z, size, causesFire, damagesTerrain, (List)affectedPositions);
        this.field_77287_j = worldIn;
        this.causesFlux = causesFlux;
    }
    
    public void func_77279_a(final boolean spawnParticles) {
        for (final BlockPos pos : this.func_180343_e()) {
            final IBlockState state = this.field_77287_j.func_180495_p(pos);
            if (this.causesFlux && state.func_185904_a() != Material.field_151579_a) {
                AuraHelper.polluteAura(this.field_77287_j, pos, 1.0f, true);
            }
            if (state.func_185904_a() == Material.field_151579_a) {
                AuraHelper.drainVis(this.field_77287_j, pos, 1.0f, false);
            }
        }
        super.func_77279_a(spawnParticles);
    }
}
