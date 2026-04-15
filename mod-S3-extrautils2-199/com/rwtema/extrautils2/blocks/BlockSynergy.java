// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.backend.PropertyEnumSimple;
import net.minecraft.block.state.BlockStateContainer;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.backend.model.XUBlockState;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.backend.model.Box;
import java.util.Locale;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.tile.TileSynergyUnit;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import com.rwtema.extrautils2.backend.IMetaProperty;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockSynergy extends XUBlockStatic
{
    public static final IMetaProperty<SynergyType> TYPE;
    
    public static SynergyType getMeta(final int meta) {
        return (meta >= 0 && meta < SynergyType.values().length) ? SynergyType.values()[meta] : SynergyType.BLANK;
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return XUBlockStateCreator.builder(this).addMetaProperty(BlockSynergy.TYPE).build();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        final TileSynergyUnit synergyUnit = new TileSynergyUnit();
        synergyUnit.synergy_type.value = (SynergyType)state.func_177229_b((IProperty)BlockSynergy.TYPE);
        return synergyUnit;
    }
    
    @Override
    public void getSubBlocksBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> list) {
        for (int i = 0; i < SynergyType.values().length; ++i) {
            list.add(new ItemStack(itemIn, 1, i));
        }
    }
    
    @Nonnull
    @Override
    public IBlockState xuOnBlockPlacedBase(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)BlockSynergy.TYPE, (Comparable)getMeta(meta));
    }
    
    @Override
    public boolean getHasSubtypes() {
        return true;
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel model = new BoxModel();
        model.addBoxI(0, 0, 0, 16, 2, 16);
        for (int i = 0; i < 4; ++i) {
            model.addBoxI(1, 2, 1, 4, 14, 4).rotateY(i);
        }
        final Box box = model.addBoxI(0, 14, 0, 16, 16, 16);
        model.setTextures("synergy/synergy_side", 0, "panel_base", 1, "panel_base");
        final SynergyType value = (SynergyType)state.func_177229_b((IProperty)BlockSynergy.TYPE);
        if (value != SynergyType.BLANK) {
            box.setTextureSides(1, "synergy/synergy_" + ((SynergyType)state.func_177229_b((IProperty)BlockSynergy.TYPE)).name().toLowerCase(Locale.ENGLISH));
        }
        return model;
    }
    
    @Override
    public XUBlockState getStateFromItemStack(@Nullable final ItemStack item) {
        if (StackHelper.isNull(item)) {
            return this.xuBlockState.defaultState;
        }
        return (XUBlockState)this.xuBlockState.defaultState.func_177226_a((IProperty)BlockSynergy.TYPE, (Comparable)getMeta(item.func_77952_i()));
    }
    
    static {
        TYPE = new IMetaProperty.WrapTile<SynergyType, TileSynergyUnit>(TileSynergyUnit.class, (IProperty)new PropertyEnumSimple((Class<Enum>)SynergyType.class), SynergyType.BLANK) {
            @Override
            public SynergyType getValue(final TileSynergyUnit tile) {
                return tile.synergy_type.value;
            }
            
            @Override
            public boolean isVisible() {
                return true;
            }
            
            @Override
            public boolean addLocalization() {
                return true;
            }
        };
    }
    
    public enum SynergyType
    {
        BLANK((BlockPassiveGenerator.GeneratorType)null, (BlockPassiveGenerator.GeneratorType)null), 
        WITHER(BlockPassiveGenerator.GeneratorType.DRAGON_EGG, BlockPassiveGenerator.GeneratorType.FIRE), 
        NETHER(BlockPassiveGenerator.GeneratorType.DRAGON_EGG, BlockPassiveGenerator.GeneratorType.LAVA), 
        VOID(BlockPassiveGenerator.GeneratorType.DRAGON_EGG, BlockPassiveGenerator.GeneratorType.LUNAR), 
        TEMPLE(BlockPassiveGenerator.GeneratorType.DRAGON_EGG, BlockPassiveGenerator.GeneratorType.SOLAR), 
        GUARDIAN(BlockPassiveGenerator.GeneratorType.DRAGON_EGG, BlockPassiveGenerator.GeneratorType.WATER), 
        END(BlockPassiveGenerator.GeneratorType.DRAGON_EGG, BlockPassiveGenerator.GeneratorType.WIND), 
        BRIMSTONE(BlockPassiveGenerator.GeneratorType.FIRE, BlockPassiveGenerator.GeneratorType.LAVA), 
        BLOODMOON(BlockPassiveGenerator.GeneratorType.FIRE, BlockPassiveGenerator.GeneratorType.LUNAR), 
        INCANDESCENCE(BlockPassiveGenerator.GeneratorType.FIRE, BlockPassiveGenerator.GeneratorType.SOLAR), 
        STEAM(BlockPassiveGenerator.GeneratorType.FIRE, BlockPassiveGenerator.GeneratorType.WATER), 
        FIRESTORM(BlockPassiveGenerator.GeneratorType.FIRE, BlockPassiveGenerator.GeneratorType.WIND), 
        MOONQUAKE(BlockPassiveGenerator.GeneratorType.LAVA, BlockPassiveGenerator.GeneratorType.LUNAR), 
        PLASMA(BlockPassiveGenerator.GeneratorType.LAVA, BlockPassiveGenerator.GeneratorType.SOLAR), 
        COBBLESTONE(BlockPassiveGenerator.GeneratorType.LAVA, BlockPassiveGenerator.GeneratorType.WATER), 
        METEOR(BlockPassiveGenerator.GeneratorType.LAVA, BlockPassiveGenerator.GeneratorType.WIND), 
        ECLIPSE(BlockPassiveGenerator.GeneratorType.LUNAR, BlockPassiveGenerator.GeneratorType.SOLAR), 
        LOWTIDE(BlockPassiveGenerator.GeneratorType.LUNAR, BlockPassiveGenerator.GeneratorType.WATER), 
        AURORA(BlockPassiveGenerator.GeneratorType.LUNAR, BlockPassiveGenerator.GeneratorType.WIND), 
        HIGHTIDE(BlockPassiveGenerator.GeneratorType.SOLAR, BlockPassiveGenerator.GeneratorType.WATER), 
        SOLARFLARE(BlockPassiveGenerator.GeneratorType.SOLAR, BlockPassiveGenerator.GeneratorType.WIND), 
        RAIN(BlockPassiveGenerator.GeneratorType.WATER, BlockPassiveGenerator.GeneratorType.WIND);
        
        public BlockPassiveGenerator.GeneratorType a;
        public BlockPassiveGenerator.GeneratorType b;
        public float boost;
        
        private SynergyType(final BlockPassiveGenerator.GeneratorType a, final BlockPassiveGenerator.GeneratorType b) {
            this.boost = 0.05f;
            this.a = a;
            this.b = b;
        }
    }
}
