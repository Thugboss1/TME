// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import com.google.common.collect.ImmutableMap;
import net.minecraft.block.BlockVine;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.block.Block;
import vazkii.botania.common.block.BlockSolidVines;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import vazkii.botania.common.item.ModItems;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityVineBall extends EntityThrowable
{
    private static final DataParameter<Float> GRAVITY;
    private static final Map<EnumFacing, PropertyBool> propMap;
    
    public EntityVineBall(final World world) {
        super(world);
    }
    
    public EntityVineBall(final EntityLivingBase thrower, final boolean gravity) {
        super(thrower.field_70170_p, thrower);
        this.field_70180_af.func_187227_b((DataParameter)EntityVineBall.GRAVITY, (Object)(gravity ? 0.03f : 0.0f));
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityVineBall.GRAVITY, (Object)0.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_70103_a(final byte id) {
        if (id == 3) {
            for (int j = 0; j < 16; ++j) {
                this.field_70170_p.func_175688_a(EnumParticleTypes.ITEM_CRACK, this.field_70165_t, this.field_70163_u, this.field_70161_v, Math.random() * 0.2 - 0.1, Math.random() * 0.25, Math.random() * 0.2 - 0.1, new int[] { Item.func_150891_b(ModItems.vineBall) });
            }
        }
    }
    
    protected void func_70184_a(@Nonnull final RayTraceResult var1) {
        if (!this.field_70170_p.field_72995_K) {
            if (var1 != null) {
                final EnumFacing dir = var1.field_178784_b;
                if (dir != null && dir.func_176740_k() != EnumFacing.Axis.Y) {
                    BlockPos pos = var1.func_178782_a().func_177972_a(dir);
                    boolean first = true;
                    while (pos.func_177956_o() > 0) {
                        final IBlockState state = this.field_70170_p.func_180495_p(pos);
                        final Block block = state.func_177230_c();
                        if (!block.isAir(state, (IBlockAccess)this.field_70170_p, pos)) {
                            break;
                        }
                        final IBlockState stateSet = ModBlocks.solidVines.func_176223_P().func_177226_a((IProperty)EntityVineBall.propMap.get(dir.func_176734_d()), (Comparable)true);
                        if (first && !((BlockSolidVines)ModBlocks.solidVines).func_193395_a(this.field_70170_p, pos, dir)) {
                            break;
                        }
                        first = false;
                        this.field_70170_p.func_180501_a(pos, stateSet, 3);
                        this.field_70170_p.func_175718_b(2001, pos, Block.func_176210_f(stateSet));
                        pos = pos.func_177977_b();
                    }
                }
            }
            this.field_70170_p.func_72960_a((Entity)this, (byte)3);
            this.func_70106_y();
        }
    }
    
    protected float func_70185_h() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityVineBall.GRAVITY);
    }
    
    static {
        GRAVITY = EntityDataManager.func_187226_a((Class)EntityVineBall.class, DataSerializers.field_187193_c);
        propMap = (Map)ImmutableMap.of((Object)EnumFacing.NORTH, (Object)BlockVine.field_176273_b, (Object)EnumFacing.SOUTH, (Object)BlockVine.field_176279_N, (Object)EnumFacing.WEST, (Object)BlockVine.field_176280_O, (Object)EnumFacing.EAST, (Object)BlockVine.field_176278_M);
    }
}
