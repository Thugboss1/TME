// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.model.data;

import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.jaquadro.minecraft.chameleon.model.ModelData;

public class ConnectedModelData extends ModelData
{
    private final boolean north;
    private final boolean east;
    private final boolean south;
    private final boolean west;
    private final boolean up;
    private final boolean down;
    
    public ConnectedModelData(final IBlockAccess world, final BlockPos pos, final Block block) {
        this.north = (world.func_180495_p(pos.func_177978_c()).func_177230_c() == block);
        this.east = (world.func_180495_p(pos.func_177974_f()).func_177230_c() == block);
        this.south = (world.func_180495_p(pos.func_177968_d()).func_177230_c() == block);
        this.west = (world.func_180495_p(pos.func_177976_e()).func_177230_c() == block);
        this.up = (world.func_180495_p(pos.func_177984_a()).func_177230_c() == block);
        this.down = (world.func_180495_p(pos.func_177977_b()).func_177230_c() == block);
    }
    
    public boolean north() {
        return this.north;
    }
    
    public boolean east() {
        return this.east;
    }
    
    public boolean south() {
        return this.south;
    }
    
    public boolean west() {
        return this.west;
    }
    
    public boolean up() {
        return this.up;
    }
    
    public boolean down() {
        return this.down;
    }
}
