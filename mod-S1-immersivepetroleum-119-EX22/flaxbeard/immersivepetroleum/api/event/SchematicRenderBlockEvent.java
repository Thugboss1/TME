// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.api.event;

import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.fml.common.eventhandler.Event;

@Cancelable
public class SchematicRenderBlockEvent extends Event
{
    private ItemStack stack;
    private World world;
    private int index;
    private MultiblockHandler.IMultiblock multiblock;
    private int rotate;
    private int l;
    private int h;
    private int w;
    
    public SchematicRenderBlockEvent(final MultiblockHandler.IMultiblock multiblock, final int index, final ItemStack stack, final World world, final int rotate, final int l, final int h, final int w) {
        this.stack = stack;
        this.world = world;
        this.multiblock = multiblock;
        this.index = index;
        this.rotate = rotate;
        this.l = l;
        this.h = h;
        this.w = w;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public ItemStack getItemStack() {
        return this.stack;
    }
    
    public int getIndex() {
        return this.index;
    }
    
    public MultiblockHandler.IMultiblock getMultiblock() {
        return this.multiblock;
    }
    
    public void setItemStack(final ItemStack itemStack) {
        this.stack = itemStack;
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
