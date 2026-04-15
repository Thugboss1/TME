// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.backend.entries.BlockClassEntry;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.entries.IItemStackMaker;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import com.rwtema.extrautils2.backend.PropertyEnumSimple;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockSimpleDecorative extends XUBlockStatic
{
    public static final PropertyEnumSimple<Type> TYPE;
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return XUBlockStateCreator.builder(this).addDropProperties((IProperty)BlockSimpleDecorative.TYPE).build();
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        return BoxModel.newStandardBlock(((Type)state.func_177229_b((IProperty)BlockSimpleDecorative.TYPE)).texture);
    }
    
    public float getEnchantPowerBonus(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() != this) {
            return 0.0f;
        }
        final Type value = (Type)state.func_177229_b((IProperty)BlockSimpleDecorative.TYPE);
        return value.getEnchantBonus();
    }
    
    static {
        TYPE = new PropertyEnumSimple<Type>(Type.class);
    }
    
    public enum Type implements IItemStackMaker
    {
        BLOCK_ENCHANTED("blockEnchantedMetal", "enchanted_block") {
            @Override
            public void addRecipes() {
            }
            
            @Override
            public float getEnchantBonus() {
                return 5.0f;
            }
        }, 
        BLOCK_DEMONIC("blockDemonicMetal", "demon_block") {
            @Override
            public void addRecipes() {
            }
        }, 
        BLOCK_EVIL("blockEvilMetal", "evil_infused_ingot_block") {
            @Override
            public void addRecipes() {
            }
        };
        
        public final String oreName;
        public final String texture;
        
        private Type(final String oreName, final String texture) {
            this.oreName = oreName;
            this.texture = texture;
        }
        
        public abstract void addRecipes();
        
        @Override
        public ItemStack newStack() {
            return this.newStack(1);
        }
        
        @Override
        public ItemStack newStack(final int num) {
            final BlockClassEntry<BlockSimpleDecorative> simpleDecorative = XU2Entries.simpleDecorative;
            return simpleDecorative.newStack(num, simpleDecorative.value.func_176223_P().func_177226_a((IProperty)BlockSimpleDecorative.TYPE, (Comparable)this));
        }
        
        public float getEnchantBonus() {
            return 0.0f;
        }
    }
}
