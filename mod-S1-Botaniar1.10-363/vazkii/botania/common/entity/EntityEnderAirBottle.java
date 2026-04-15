// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import net.minecraft.block.state.IBlockState;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collections;
import com.google.common.base.Predicate;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.pattern.BlockStateMatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityEnderAirBottle extends EntityThrowable
{
    public EntityEnderAirBottle(final World world) {
        super(world);
    }
    
    public EntityEnderAirBottle(final World world, final EntityLivingBase entity) {
        super(world, entity);
    }
    
    protected void func_70184_a(@Nonnull final RayTraceResult pos) {
        if (pos.func_178782_a() != null && !this.field_70170_p.field_72995_K) {
            final List<BlockPos> coordsList = this.getCoordsToPut(pos.func_178782_a());
            this.field_70170_p.func_175718_b(2002, new BlockPos((Entity)this), 8);
            for (final BlockPos coords : coordsList) {
                this.field_70170_p.func_175656_a(coords, Blocks.field_150377_bs.func_176223_P());
                if (Math.random() < 0.1) {
                    this.field_70170_p.func_175718_b(2001, coords, Block.func_176210_f(Blocks.field_150377_bs.func_176223_P()));
                }
            }
            this.func_70106_y();
        }
    }
    
    private List<BlockPos> getCoordsToPut(final BlockPos pos) {
        final List<BlockPos> possibleCoords = new ArrayList<BlockPos>();
        final int range = 4;
        final int rangeY = 4;
        for (final BlockPos bPos : BlockPos.func_177980_a(pos.func_177982_a(-range, -rangeY, -range), pos.func_177982_a(range, rangeY, range))) {
            final IBlockState state = this.field_70170_p.func_180495_p(bPos);
            final Block block = state.func_177230_c();
            if (block.isReplaceableOreGen(state, (IBlockAccess)this.field_70170_p, bPos, (Predicate)BlockStateMatcher.func_177638_a(Blocks.field_150348_b))) {
                possibleCoords.add(bPos);
            }
        }
        Collections.shuffle(possibleCoords, this.field_70146_Z);
        return possibleCoords.stream().limit(64L).collect((Collector<? super Object, ?, List<BlockPos>>)Collectors.toList());
    }
}
