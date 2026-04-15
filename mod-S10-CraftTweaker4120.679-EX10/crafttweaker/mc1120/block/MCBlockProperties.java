// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block;

import java.util.Objects;
import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.block.IBlockState;
import net.minecraft.entity.Entity;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.block.IMaterial;
import crafttweaker.api.block.IMobilityFlag;
import net.minecraft.world.World;
import crafttweaker.api.world.IWorld;
import net.minecraft.util.EnumFacing;
import crafttweaker.api.world.IFacing;
import net.minecraft.util.math.BlockPos;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.world.IBlockAccess;
import crafttweaker.api.block.IBlockProperties;

public class MCBlockProperties implements IBlockProperties
{
    private final net.minecraft.block.state.IBlockProperties properties;
    
    public MCBlockProperties(final net.minecraft.block.state.IBlockProperties properties) {
        this.properties = properties;
    }
    
    @Override
    public int getLightValue(final IBlockAccess access, final IBlockPos blockPos) {
        return this.properties.getLightValue((net.minecraft.world.IBlockAccess)access.getInternal(), (BlockPos)blockPos.getInternal());
    }
    
    @Override
    public boolean canProvidePower() {
        return this.properties.func_185897_m();
    }
    
    @Override
    public int getWeakPower(final IBlockAccess access, final IBlockPos blockPos, final IFacing facing) {
        return this.properties.func_185911_a((net.minecraft.world.IBlockAccess)access.getInternal(), (BlockPos)blockPos.getInternal(), (EnumFacing)facing.getInternal());
    }
    
    @Override
    public int getComparatorInputOverride(final IWorld world, final IBlockPos blockPos) {
        return this.properties.func_185888_a((World)world.getInternal(), (BlockPos)blockPos.getInternal());
    }
    
    @Override
    public IMobilityFlag getMobilityFlag() {
        return new MCMobilityFlag(this.properties.func_185905_o());
    }
    
    @Override
    public Object getInternal() {
        return this.properties;
    }
    
    @Override
    public IMaterial getMaterial() {
        return new MCMaterial(this.properties.func_185904_a());
    }
    
    @Override
    public boolean canEntitySpawn(final IEntity entity) {
        return entity.getInternal() instanceof Entity && this.properties.func_189884_a((Entity)entity.getInternal());
    }
    
    @Override
    public boolean causesSuffocation() {
        return this.properties.func_191058_s();
    }
    
    @Override
    public boolean doesSideBlockRendering(final IBlockAccess access, final IBlockPos pos, final IFacing facing) {
        return this.properties.doesSideBlockRendering((net.minecraft.world.IBlockAccess)access.getInternal(), (BlockPos)pos.getInternal(), (EnumFacing)facing.getInternal());
    }
    
    @Override
    public IBlockState getActualState(final IBlockAccess access, final IBlockPos pos) {
        return new MCBlockState(this.properties.func_185899_b((net.minecraft.world.IBlockAccess)access.getInternal(), (BlockPos)pos.getInternal()));
    }
    
    @Override
    public float getBlockHardness(final IWorld world, final IBlockPos pos) {
        return this.properties.func_185887_b((World)world.getInternal(), (BlockPos)pos.getInternal());
    }
    
    @Override
    public int getLightOpacity(final IBlockAccess access, final IBlockPos pos) {
        return this.properties.getLightOpacity((net.minecraft.world.IBlockAccess)access.getInternal(), (BlockPos)pos.getInternal());
    }
    
    @Override
    public float getPlayerRelativeBlockHardness(final IPlayer player, final IWorld world, final IBlockPos pos) {
        if (!(player.getInternal() instanceof EntityPlayer)) {
            return 0.0f;
        }
        return this.properties.func_185903_a((EntityPlayer)player.getInternal(), (World)world.getInternal(), (BlockPos)pos.getInternal());
    }
    
    @Override
    public int getStrongPower(final IBlockAccess access, final IBlockPos pos, final IFacing facing) {
        return this.properties.func_185893_b((net.minecraft.world.IBlockAccess)access.getInternal(), (BlockPos)pos.getInternal(), (EnumFacing)facing.getInternal());
    }
    
    @Override
    public boolean hasCustomBreakingProgress() {
        return this.properties.func_191057_i();
    }
    
    @Override
    public boolean isBlockNormalCube() {
        return this.properties.func_185898_k();
    }
    
    @Override
    public boolean isFullBlock() {
        return this.properties.func_185913_b();
    }
    
    @Override
    public boolean isFullCube() {
        return this.properties.func_185917_h();
    }
    
    @Override
    public boolean isNormalCube() {
        return this.properties.func_185915_l();
    }
    
    @Override
    public boolean isOpaqueCube() {
        return this.properties.func_185914_p();
    }
    
    @Override
    public boolean isSideSolid(final IBlockAccess access, final IBlockPos pos, final IFacing facing) {
        return this.properties.isSideSolid((net.minecraft.world.IBlockAccess)access.getInternal(), (BlockPos)pos.getInternal(), (EnumFacing)facing.getInternal());
    }
    
    @Override
    public boolean useNeighborBrightness() {
        return this.properties.func_185916_f();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCBlockProperties that = (MCBlockProperties)o;
        return Objects.equals(this.properties, that.properties);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.properties);
    }
}
