// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.api.event;

import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.Event;

public class SchematicTestEvent extends Event
{
    private ItemStack stack;
    private World world;
    private BlockPos pos;
    private boolean isEqual;
    private int index;
    private MultiblockHandler.IMultiblock multiblock;
    private int rotate;
    private int l;
    private int h;
    private int w;
    
    public SchematicTestEvent(final boolean isEqual, final MultiblockHandler.IMultiblock multiblock, final int index, final ItemStack stack, final World world, final BlockPos pos, final int rotate, final int l, final int h, final int w) {
        this.stack = stack;
        this.world = world;
        this.pos = pos;
        this.isEqual = isEqual;
        this.multiblock = multiblock;
        this.index = index;
        this.l = l;
        this.h = h;
        this.w = w;
        this.rotate = rotate;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public ItemStack getItemStack() {
        return this.stack;
    }
    
    public BlockPos getPos() {
        return this.pos;
    }
    
    public void setIsEqual(final boolean equal) {
        this.isEqual = equal;
    }
    
    public boolean isEqual() {
        return this.isEqual;
    }
    
    public int getIndex() {
        return this.index;
    }
    
    public MultiblockHandler.IMultiblock getMultiblock() {
        return this.multiblock;
    }
    
    public EnumFacing getRotate() {
        switch (this.rotate) {
            case 0: {
                return EnumFacing.EAST;
            }
            case 1: {
                return EnumFacing.NORTH;
            }
            case 2: {
                return EnumFacing.WEST;
            }
            default: {
                return EnumFacing.SOUTH;
            }
        }
    }
    
    public int getL() {
        return this.l;
    }
    
    public int getH() {
        return this.h;
    }
    
    public int getW() {
        return this.w;
    }
}
