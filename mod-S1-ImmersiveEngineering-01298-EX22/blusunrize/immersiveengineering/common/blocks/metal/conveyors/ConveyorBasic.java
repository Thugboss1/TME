// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal.conveyors;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;

public class ConveyorBasic implements ConveyorHandler.IConveyorBelt
{
    ConveyorHandler.ConveyorDirection direction;
    int dyeColour;
    public static ResourceLocation texture_on;
    public static ResourceLocation texture_off;
    
    public ConveyorBasic() {
        this.direction = ConveyorHandler.ConveyorDirection.HORIZONTAL;
        this.dyeColour = -1;
    }
    
    @Override
    public ConveyorHandler.ConveyorDirection getConveyorDirection() {
        return this.direction;
    }
    
    @Override
    public boolean changeConveyorDirection() {
        this.direction = ((this.direction == ConveyorHandler.ConveyorDirection.HORIZONTAL) ? ConveyorHandler.ConveyorDirection.UP : ((this.direction == ConveyorHandler.ConveyorDirection.UP) ? ConveyorHandler.ConveyorDirection.DOWN : ConveyorHandler.ConveyorDirection.HORIZONTAL));
        return true;
    }
    
    @Override
    public boolean setConveyorDirection(final ConveyorHandler.ConveyorDirection dir) {
        this.direction = dir;
        return true;
    }
    
    @Override
    public boolean isActive(final TileEntity tile) {
        return tile.func_145831_w().func_175687_A(tile.func_174877_v()) <= 0;
    }
    
    @Override
    public boolean canBeDyed() {
        return true;
    }
    
    @Override
    public boolean setDyeColour(final int colour) {
        if (colour == this.dyeColour) {
            return false;
        }
        this.dyeColour = colour;
        return true;
    }
    
    @Override
    public int getDyeColour() {
        return this.dyeColour;
    }
    
    @Override
    public NBTTagCompound writeConveyorNBT() {
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.func_74768_a("direction", this.direction.ordinal());
        nbt.func_74768_a("dyeColour", this.dyeColour);
        return nbt;
    }
    
    @Override
    public void readConveyorNBT(final NBTTagCompound nbt) {
        this.direction = ConveyorHandler.ConveyorDirection.values()[nbt.func_74762_e("direction")];
        this.dyeColour = (nbt.func_74764_b("dyeColour") ? nbt.func_74762_e("dyeColour") : -1);
    }
    
    @Override
    public ResourceLocation getActiveTexture() {
        return ConveyorBasic.texture_on;
    }
    
    @Override
    public ResourceLocation getInactiveTexture() {
        return ConveyorBasic.texture_off;
    }
    
    static {
        ConveyorBasic.texture_on = new ResourceLocation("immersiveengineering:blocks/conveyor");
        ConveyorBasic.texture_off = new ResourceLocation("immersiveengineering:blocks/conveyor_off");
    }
}
