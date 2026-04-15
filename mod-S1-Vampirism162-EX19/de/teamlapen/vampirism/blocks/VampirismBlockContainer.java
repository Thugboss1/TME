// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import com.google.common.base.Predicate;
import net.minecraft.util.Rotation;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Mirror;
import net.minecraft.block.state.IBlockState;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.BlockContainer;

public abstract class VampirismBlockContainer extends BlockContainer
{
    public static final PropertyDirection FACING;
    private final String registeredName;
    private boolean hasFacing;
    
    public VampirismBlockContainer(final String regName, final Material materialIn) {
        super(materialIn);
        this.hasFacing = false;
        this.func_149647_a(VampirismMod.creativeTab);
        this.setRegistryName("vampirism", regName);
        this.func_149663_c("vampirism." + regName);
        this.registeredName = regName;
    }
    
    public String getRegisteredName() {
        return this.registeredName;
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirrorIn) {
        if (this.hasFacing) {
            return state.func_185907_a(mirrorIn.func_185800_a((EnumFacing)state.func_177229_b((IProperty)VampirismBlockContainer.FACING)));
        }
        return state;
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        if (this.hasFacing) {
            return state.func_177226_a((IProperty)VampirismBlockContainer.FACING, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)VampirismBlockContainer.FACING)));
        }
        return state;
    }
    
    protected void setHasFacing() {
        this.hasFacing = true;
    }
    
    static {
        FACING = PropertyDirection.func_177712_a("facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
    }
}
