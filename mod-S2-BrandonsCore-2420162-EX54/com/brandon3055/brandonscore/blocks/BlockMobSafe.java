// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.blocks;

import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;

public class BlockMobSafe extends BlockBCore
{
    public BlockMobSafe(final Material material) {
        super(material);
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return entity instanceof EntityPlayer;
    }
    
    public void onBlockExploded(final World world, final BlockPos pos, final Explosion explosion) {
    }
    
    public boolean func_149659_a(final Explosion explosionIn) {
        return false;
    }
}
