// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block;

import java.util.Objects;
import crafttweaker.mc1120.creativetabs.MCCreativeTab;
import crafttweaker.api.creativetabs.ICreativeTab;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import crafttweaker.api.world.IFacing;
import net.minecraft.world.World;
import java.util.Optional;
import crafttweaker.api.world.IExplosion;
import javax.annotation.Nullable;
import crafttweaker.api.entity.IEntity;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.block.IBlockState;
import net.minecraft.block.Block;
import crafttweaker.api.block.IBlockDefinition;

public class MCBlockDefinition implements IBlockDefinition
{
    private final Block block;
    
    public MCBlockDefinition(final Block block) {
        this.block = block;
    }
    
    public Block getInternalBlock() {
        return this.block;
    }
    
    @Override
    public String getId() {
        return this.block.getRegistryName().toString();
    }
    
    @Override
    public String getDisplayName() {
        return this.block.func_149732_F();
    }
    
    @Override
    public Object getInternal() {
        return this.block;
    }
    
    @Override
    public void setLightOpacity(final int lightOpacity) {
        this.block.func_149713_g(lightOpacity);
    }
    
    @Override
    public float getLightOpacity() {
        return (float)this.block.func_149717_k(this.block.func_176223_P());
    }
    
    @Override
    public float getLightOpacity(final IBlockState state) {
        return (float)this.block.func_149717_k(CraftTweakerMC.getBlockState(state));
    }
    
    @Override
    public float getLightOpacity(final IBlockState state, final IWorld world, final IBlockPos pos) {
        return (float)this.block.getLightOpacity(CraftTweakerMC.getBlockState(state), (IBlockAccess)CraftTweakerMC.getWorld(world), CraftTweakerMC.getBlockPos(pos));
    }
    
    @Override
    public void setLightLevel(final float lightLevel) {
        this.block.func_149715_a(lightLevel);
    }
    
    @Override
    public float getLightLevel() {
        return (float)this.block.func_149750_m(this.block.func_176223_P());
    }
    
    @Override
    public float getLightLevel(final IBlockState state) {
        return (float)this.block.func_149750_m(CraftTweakerMC.getBlockState(state));
    }
    
    @Override
    public float getLightLevel(final IBlockState state, final IWorld world, final IBlockPos pos) {
        return (float)this.block.getLightValue(CraftTweakerMC.getBlockState(state), (IBlockAccess)CraftTweakerMC.getWorld(world), CraftTweakerMC.getBlockPos(pos));
    }
    
    @Override
    public void setResistance(final float resistance) {
        this.block.func_149752_b(resistance * 5.0f / 3.0f);
    }
    
    @Override
    public float getResistance() {
        return this.block.func_149638_a((Entity)null);
    }
    
    @Override
    public float getResistance(final IWorld world, final IBlockPos pos, @Nullable final IEntity entity, @Nullable final IExplosion explosion) {
        return this.block.getExplosionResistance(CraftTweakerMC.getWorld(world), CraftTweakerMC.getBlockPos(pos), CraftTweakerMC.getEntity(entity), CraftTweakerMC.getExplosion(explosion));
    }
    
    @Override
    public void setHardness(final float hardness) {
        this.block.func_149711_c(hardness);
    }
    
    @Override
    public float getHardness() {
        return this.block.field_149782_v;
    }
    
    @Override
    public void setUnbreakable() {
        this.block.func_149722_s();
    }
    
    @Override
    public boolean getTickRandomly() {
        return this.block.func_149653_t();
    }
    
    @Override
    public void setTickRandomly(final boolean tickRandomly) {
        this.block.func_149675_a(tickRandomly);
    }
    
    @Override
    public void setHarvestLevel(final String toolClass, final int level) {
        this.setHarvestLevel(toolClass, level, null);
    }
    
    @Override
    public void setHarvestLevel(final String toolClass, final int level, @Nullable final IBlockState state) {
        if (state == null) {
            this.block.setHarvestLevel(toolClass, level);
        }
        else {
            this.block.setHarvestLevel(toolClass, level, CraftTweakerMC.getBlockState(state));
        }
    }
    
    @Override
    public int getHarvestLevel() {
        return this.block.getHarvestLevel(this.block.func_176223_P());
    }
    
    @Override
    public int getHarvestLevel(final IBlockState state) {
        return this.block.getHarvestLevel(CraftTweakerMC.getBlockState(state));
    }
    
    @Override
    public String getHarvestTool() {
        return Optional.ofNullable(this.block.getHarvestTool(this.block.func_176223_P())).orElse("");
    }
    
    @Override
    public String getHarvestTool(final IBlockState state) {
        return Optional.ofNullable(this.block.getHarvestTool(CraftTweakerMC.getBlockState(state))).orElse("");
    }
    
    @Override
    public int tickRate(final IWorld world) {
        return this.block.func_149738_a((World)world.getInternal());
    }
    
    @Override
    public boolean canPlaceBlockOnSide(final IWorld world, final IBlockPos pos, final IFacing facing) {
        return this.block.func_176198_a((World)world.getInternal(), (BlockPos)pos.getInternal(), (EnumFacing)facing.getInternal());
    }
    
    @Override
    public boolean canPlaceBlockAt(final IWorld world, final IBlockPos pos) {
        return this.block.func_176196_c((World)world.getInternal(), (BlockPos)pos.getInternal());
    }
    
    @Override
    public boolean canSpawnInBlock() {
        return this.block.func_181623_g();
    }
    
    @Override
    public String getUnlocalizedName() {
        return this.block.func_149739_a();
    }
    
    @Override
    public ICreativeTab getCreativeTabToDisplayOn() {
        return MCCreativeTab.getICreativeTab(this.block.func_149708_J());
    }
    
    @Override
    public void setCreativeTab(final ICreativeTab creativeTab) {
        this.block.func_149647_a(CraftTweakerMC.getCreativeTabs(creativeTab));
    }
    
    @Override
    public IBlockState getDefaultState() {
        return new MCBlockState(this.block.func_176223_P());
    }
    
    @Override
    public float getSlipperiness(final IBlockState state, final crafttweaker.api.world.IBlockAccess access, final IBlockPos pos, final IEntity entity) {
        return this.block.getSlipperiness((net.minecraft.block.state.IBlockState)state.getInternal(), (IBlockAccess)access.getInternal(), (BlockPos)pos.getInternal(), (Entity)entity.getInternal());
    }
    
    @Override
    public void setDefaultSlipperiness(final float defaultSlipperiness) {
        this.block.setDefaultSlipperiness(defaultSlipperiness);
    }
    
    @Override
    public IBlockState getStateFromMeta(final int meta) {
        return new MCBlockState(this.block.func_176203_a(meta));
    }
    
    @Override
    public boolean isToolEffective(final String type, final IBlockState state) {
        return this.block.isToolEffective(type, CraftTweakerMC.getBlockState(state));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCBlockDefinition that = (MCBlockDefinition)o;
        return Objects.equals(this.block, that.block);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.block);
    }
}
