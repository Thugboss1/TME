// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.backend.entries.BlockClassEntry;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.entries.IItemStackMaker;
import net.minecraft.block.state.BlockStateContainer;
import com.rwtema.extrautils2.backend.model.BoxModel;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.PropertyEnumSimple;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockDecorativeBedrock extends XUBlockStatic
{
    public static final PropertyEnumSimple<Type> TYPE;
    
    public BlockDecorativeBedrock() {
        super(Material.field_151576_e);
        this.func_149722_s();
        this.func_149752_b(6000000.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return false;
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return XUBlockStateCreator.builder(this).addDropProperties((IProperty)BlockDecorativeBedrock.TYPE).build();
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        return BoxModel.newStandardBlock(((Type)state.func_177229_b((IProperty)BlockDecorativeBedrock.TYPE)).texture);
    }
    
    static {
        TYPE = new PropertyEnumSimple<Type>(Type.class);
    }
    
    public enum Type implements IItemStackMaker
    {
        BEDROCK_BRICKS("bedrock_bricks"), 
        BEDROCK_SLABS("bedrock_slab"), 
        BEDROCK_COBBLESTONE("bedrock_cobblestone");
        
        public final String texture;
        
        private Type(final String texture) {
            this.texture = texture;
        }
        
        @Override
        public ItemStack newStack() {
            final BlockClassEntry<BlockSimpleDecorative> simpleDecorative = XU2Entries.simpleDecorative;
            return simpleDecorative.newStack(1, simpleDecorative.value.func_176223_P().func_177226_a((IProperty)BlockDecorativeBedrock.TYPE, (Comparable)this));
        }
    }
}
