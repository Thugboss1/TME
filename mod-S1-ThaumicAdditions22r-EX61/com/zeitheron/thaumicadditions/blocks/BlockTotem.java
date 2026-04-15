// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import com.zeitheron.thaumicadditions.api.utils.IOcasionalPositionedEvent;
import net.minecraft.block.Block;

public class BlockTotem extends Block
{
    public final IOcasionalPositionedEvent tick;
    
    public BlockTotem(final String sub, final IOcasionalPositionedEvent tick) {
        super(Material.field_151575_d);
        this.tick = tick;
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149663_c(sub + "_totem");
        this.func_149675_a(true);
        this.func_149711_c(1.5f);
        this.func_149752_b(3.0f);
        this.setHarvestLevel("axe", -1);
    }
    
    public int func_149738_a(final World worldIn) {
        return 200;
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random random) {
        this.tick.updateTick(worldIn, pos, state, random);
    }
}
