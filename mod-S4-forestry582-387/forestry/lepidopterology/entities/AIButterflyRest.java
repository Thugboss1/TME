// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.entities;

import net.minecraft.block.material.Material;
import net.minecraft.block.IGrowable;
import net.minecraftforge.common.IPlantable;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockWall;
import net.minecraft.block.BlockFence;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;

public class AIButterflyRest extends AIButterflyBase
{
    public AIButterflyRest(final EntityButterfly entity) {
        super(entity);
        this.func_75248_a(3);
    }
    
    public boolean func_75250_a() {
        if (this.entity.getExhaustion() < 1000 && this.entity.canFly()) {
            return false;
        }
        final int x = (int)this.entity.field_70165_t;
        final int y = (int)Math.floor(this.entity.field_70163_u);
        final int z = (int)this.entity.field_70161_v;
        BlockPos pos = new BlockPos(x, y, z);
        if (!this.canLand(pos)) {
            return false;
        }
        pos = pos.func_177982_a(x, -1, z);
        if (this.entity.field_70170_p.func_175623_d(pos)) {
            return false;
        }
        final IBlockState blockState = this.entity.field_70170_p.func_180495_p(pos);
        if (blockState.func_185904_a().func_76224_d()) {
            return false;
        }
        if (!this.entity.getButterfly().isAcceptedEnvironment(this.entity.field_70170_p, x, pos.func_177956_o(), z)) {
            return false;
        }
        this.entity.setDestination(null);
        this.entity.setState(EnumButterflyState.RESTING);
        return true;
    }
    
    public boolean func_75253_b() {
        return (this.entity.getExhaustion() > 0 || !this.entity.canFly()) && !this.entity.func_70090_H();
    }
    
    public void func_75249_e() {
    }
    
    public void func_75251_c() {
    }
    
    public void func_75246_d() {
        this.entity.changeExhaustion(-1);
    }
    
    private boolean canLand(final BlockPos pos) {
        if (!this.entity.field_70170_p.func_175667_e(pos)) {
            return false;
        }
        final IBlockState blockState = this.entity.field_70170_p.func_180495_p(pos);
        final Block block = blockState.func_177230_c();
        if (!block.func_176205_b((IBlockAccess)this.entity.field_70170_p, pos)) {
            return false;
        }
        if (isPlant(blockState)) {
            return true;
        }
        final IBlockState blockStateBelow = this.entity.field_70170_p.func_180495_p(pos.func_177977_b());
        final Block blockBelow = blockStateBelow.func_177230_c();
        return isRest(blockBelow) || blockBelow.isLeaves(blockStateBelow, (IBlockAccess)this.entity.field_70170_p, pos.func_177977_b());
    }
    
    private static boolean isRest(final Block block) {
        return block instanceof BlockFence || block instanceof BlockWall;
    }
    
    private static boolean isPlant(final IBlockState blockState) {
        final Block block = blockState.func_177230_c();
        return block instanceof BlockFlower || block instanceof IPlantable || block instanceof IGrowable || blockState.func_185904_a() == Material.field_151585_k;
    }
}
