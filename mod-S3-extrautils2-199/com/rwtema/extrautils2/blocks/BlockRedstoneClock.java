// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.block.state.BlockStateContainer;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.textures.TextureRedstoneClock;
import com.rwtema.extrautils2.backend.model.Textures;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.PropertyEnumSimple;
import com.rwtema.extrautils2.backend.XUBlockFull;

public class BlockRedstoneClock extends XUBlockFull
{
    public static final PropertyEnumSimple<PowerState> PROPERTY_POWER_STATE;
    public static final int POWER_TIME = 2;
    public static final int TICK_TIME = 20;
    boolean canProvidePower;
    boolean changing;
    
    public BlockRedstoneClock() {
        super(Material.field_151576_e);
        this.canProvidePower = true;
        this.changing = false;
        for (final PowerState powerState : PowerState.values()) {
            powerState.state = this.func_176223_P().func_177226_a((IProperty)BlockRedstoneClock.PROPERTY_POWER_STATE, (Comparable)powerState);
        }
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator(this, (IProperty<?>[])new IProperty[] { (IProperty)BlockRedstoneClock.PROPERTY_POWER_STATE });
    }
    
    @Override
    public void registerTextures() {
        Textures.register("redstone_clock_off");
        Textures.textureNames.put("redstone_clock_on", new TextureRedstoneClock("extrautils2:redstone_clock_on"));
    }
    
    @Override
    public String getTexture(final IBlockState state, final EnumFacing side) {
        if (state.func_177229_b((IProperty)BlockRedstoneClock.PROPERTY_POWER_STATE) == PowerState.DISABLED) {
            return "redstone_clock_off";
        }
        return "redstone_clock_on";
    }
    
    @Nonnull
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return EnumPushReaction.BLOCK;
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos, final EnumFacing side) {
        return (this.canProvidePower && state.func_177229_b((IProperty)BlockRedstoneClock.PROPERTY_POWER_STATE) == PowerState.ENABLED_POWERED) ? 15 : 0;
    }
    
    public boolean shouldCheckWeakPower(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return false;
    }
    
    @Override
    public boolean func_149637_q(final IBlockState state) {
        return true;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        worldIn.func_180497_b(pos, (Block)this, 1, 0);
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    @Override
    public boolean causesDownwardCurrent(final IBlockAccess worldIn, @Nonnull final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    @Override
    public boolean isSideSolid(final IBlockState base_state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    @Override
    public void neighborChangedBase(final IBlockState state, final World worldIn, final BlockPos pos, final Block neighborBlock) {
        if (this.changing || worldIn.field_72995_K) {
            return;
        }
        final boolean powered = this.isPowered((IBlockAccess)worldIn, pos);
        final PowerState value = (PowerState)state.func_177229_b((IProperty)BlockRedstoneClock.PROPERTY_POWER_STATE);
        this.changing = true;
        if (powered && value != PowerState.DISABLED) {
            worldIn.func_180501_a(pos, PowerState.DISABLED.state, 3);
        }
        else if (!powered && value == PowerState.DISABLED) {
            final int l = (int)(worldIn.func_82737_E() % 20L);
            if (l < 2) {
                worldIn.func_180501_a(pos, PowerState.ENABLED_POWERED.state, 3);
                worldIn.func_180497_b(pos, (Block)this, 2 - l, 0);
            }
            else {
                worldIn.func_180501_a(pos, PowerState.ENABLED_NOT_POWERED.state, 3);
                worldIn.func_180497_b(pos, (Block)this, 20 - l, 0);
            }
        }
        this.changing = false;
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (worldIn.field_72995_K) {
            return;
        }
        final PowerState powerState = (PowerState)state.func_177229_b((IProperty)BlockRedstoneClock.PROPERTY_POWER_STATE);
        if (powerState == PowerState.DISABLED) {
            return;
        }
        final int l = (int)(worldIn.func_82737_E() % 20L);
        this.changing = true;
        if (l < 2) {
            worldIn.func_180501_a(pos, PowerState.ENABLED_POWERED.state, 1);
            worldIn.func_180497_b(pos, (Block)this, 2 - l, 0);
        }
        else {
            worldIn.func_180501_a(pos, PowerState.ENABLED_NOT_POWERED.state, 1);
            if (this.isPowered((IBlockAccess)worldIn, pos)) {
                worldIn.func_180501_a(pos, PowerState.DISABLED.state, 3);
            }
            else {
                worldIn.func_180497_b(pos, (Block)this, 20 - l, 0);
            }
        }
        this.changing = false;
    }
    
    private boolean isPowered(final IBlockAccess worldIn, final BlockPos pos) {
        this.canProvidePower = false;
        boolean powered = false;
        for (final EnumFacing side : EnumFacing.values()) {
            if (worldIn.func_175627_a(pos.func_177972_a(side), side) > 0) {
                powered = true;
                break;
            }
        }
        this.canProvidePower = true;
        return powered;
    }
    
    static {
        PROPERTY_POWER_STATE = new PropertyEnumSimple<PowerState>(PowerState.class);
    }
    
    enum PowerState
    {
        ENABLED_NOT_POWERED, 
        ENABLED_POWERED, 
        DISABLED;
        
        public IBlockState state;
    }
}
