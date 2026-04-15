// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.bdew.lib.nbt.converters.TEnumFacing$;
import net.bdew.lib.nbt.converters.TItemStack$;
import net.bdew.lib.nbt.converters.TFluidStack$;
import net.bdew.lib.nbt.converters.TFluid$;
import net.bdew.lib.nbt.converters.TBoolean$;
import net.bdew.lib.nbt.converters.TBlockPos$;

public final class PimpVanilla$
{
    public static final PimpVanilla$ MODULE$;
    private final TBlockPos$ tBlockPos;
    private final TBoolean$ tBoolean;
    private final TFluid$ tFluid;
    private final TFluidStack$ tFluidStack;
    private final TItemStack$ tItemStack;
    private final TEnumFacing$ tEnumFacing;
    
    static {
        new PimpVanilla$();
    }
    
    public BlockPos pimpBlockPos(final BlockPos p) {
        return p;
    }
    
    public World pimpWorld(final World p) {
        return p;
    }
    
    public IBlockAccess pimpBlockAccess(final IBlockAccess p) {
        return p;
    }
    
    public NBTTagCompound pimpNBT(final NBTTagCompound p) {
        return p;
    }
    
    public IBlockState pimpIBlockSTate(final IBlockState p) {
        return p;
    }
    
    public IExtendedBlockState pimpIExBlockSTate(final IExtendedBlockState p) {
        return p;
    }
    
    public TBlockPos$ tBlockPos() {
        return this.tBlockPos;
    }
    
    public TBoolean$ tBoolean() {
        return this.tBoolean;
    }
    
    public TFluid$ tFluid() {
        return this.tFluid;
    }
    
    public TFluidStack$ tFluidStack() {
        return this.tFluidStack;
    }
    
    public TItemStack$ tItemStack() {
        return this.tItemStack;
    }
    
    public TEnumFacing$ tEnumFacing() {
        return this.tEnumFacing;
    }
    
    private PimpVanilla$() {
        MODULE$ = this;
        this.tBlockPos = TBlockPos$.MODULE$;
        this.tBoolean = TBoolean$.MODULE$;
        this.tFluid = TFluid$.MODULE$;
        this.tFluidStack = TFluidStack$.MODULE$;
        this.tItemStack = TItemStack$.MODULE$;
        this.tEnumFacing = TEnumFacing$.MODULE$;
    }
}
