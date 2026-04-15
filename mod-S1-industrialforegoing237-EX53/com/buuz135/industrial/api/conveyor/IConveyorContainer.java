// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.conveyor;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IConveyorContainer
{
    World getConveyorWorld();
    
    BlockPos getConveyorPosition();
    
    void requestSync();
    
    void requestFluidSync();
    
    boolean hasUpgrade(final EnumFacing p0);
    
    void addUpgrade(final EnumFacing p0, final ConveyorUpgradeFactory p1);
    
    void removeUpgrade(final EnumFacing p0, final boolean p1);
    
    List<Integer> getEntityFilter();
    
    public static class Empty implements IConveyorContainer
    {
        @Override
        public World getConveyorWorld() {
            return null;
        }
        
        @Override
        public BlockPos getConveyorPosition() {
            return null;
        }
        
        @Override
        public void requestSync() {
        }
        
        @Override
        public void requestFluidSync() {
        }
        
        @Override
        public boolean hasUpgrade(final EnumFacing facing) {
            return false;
        }
        
        @Override
        public void addUpgrade(final EnumFacing facing, final ConveyorUpgradeFactory factory) {
        }
        
        @Override
        public void removeUpgrade(final EnumFacing facing, final boolean drop) {
        }
        
        @Override
        public List<Integer> getEntityFilter() {
            return new ArrayList<Integer>();
        }
    }
}
