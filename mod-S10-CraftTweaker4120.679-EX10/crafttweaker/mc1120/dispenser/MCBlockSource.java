// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.dispenser;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import crafttweaker.api.world.IFacing;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.block.IBlockState;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.dispenser.IBlockSource;

public class MCBlockSource implements IBlockSource
{
    private final net.minecraft.dispenser.IBlockSource internal;
    
    public MCBlockSource(final net.minecraft.dispenser.IBlockSource internal) {
        this.internal = internal;
    }
    
    @Override
    public double getX() {
        return this.internal.func_82615_a();
    }
    
    @Override
    public double getY() {
        return this.internal.func_82617_b();
    }
    
    @Override
    public double getZ() {
        return this.internal.func_82616_c();
    }
    
    @Override
    public IWorld getWorld() {
        return CraftTweakerMC.getIWorld(this.internal.func_82618_k());
    }
    
    @Override
    public IBlockState getBlockState() {
        return CraftTweakerMC.getBlockState(this.internal.func_189992_e());
    }
    
    @Override
    public IBlockPos getPos() {
        return CraftTweakerMC.getIBlockPos(this.internal.func_180699_d());
    }
    
    @Override
    public IFacing getFacing() {
        return CraftTweakerMC.getIFacing((EnumFacing)this.internal.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a));
    }
    
    @Override
    public Object getInternal() {
        return this.internal;
    }
}
