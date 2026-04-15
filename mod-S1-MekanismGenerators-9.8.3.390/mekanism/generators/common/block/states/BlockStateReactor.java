// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.block.states;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import mekanism.generators.common.tile.reactor.TileEntityReactorLaserFocusMatrix;
import mekanism.generators.common.tile.reactor.TileEntityReactorGlass;
import mekanism.generators.common.tile.reactor.TileEntityReactorLogicAdapter;
import mekanism.generators.common.tile.reactor.TileEntityReactorPort;
import mekanism.generators.common.tile.reactor.TileEntityReactorFrame;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;
import mekanism.common.util.LangUtils;
import java.util.Locale;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import mekanism.common.tile.prefab.TileEntityElectricBlock;
import java.util.function.Supplier;
import net.minecraft.util.IStringSerializable;
import mekanism.generators.common.GeneratorsBlocks;
import com.google.common.base.Predicate;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import mekanism.generators.common.block.BlockReactor;
import net.minecraft.block.properties.PropertyBool;
import net.minecraftforge.common.property.ExtendedBlockState;

public class BlockStateReactor extends ExtendedBlockState
{
    public static final PropertyBool activeProperty;
    
    public BlockStateReactor(final BlockReactor block, final PropertyEnum<ReactorBlockType> typeProperty) {
        super((Block)block, new IProperty[] { (IProperty)typeProperty, (IProperty)BlockStateReactor.activeProperty }, new IUnlistedProperty[0]);
    }
    
    static {
        activeProperty = PropertyBool.func_177716_a("active");
    }
    
    public enum ReactorBlock
    {
        REACTOR_BLOCK, 
        REACTOR_GLASS;
        
        private PropertyEnum<ReactorBlockType> predicatedProperty;
        
        public PropertyEnum<ReactorBlockType> getProperty() {
            if (this.predicatedProperty == null) {
                this.predicatedProperty = (PropertyEnum<ReactorBlockType>)PropertyEnum.func_177708_a("type", (Class)ReactorBlockType.class, (Predicate)new ReactorBlockPredicate(this));
            }
            return this.predicatedProperty;
        }
        
        public Block getBlock() {
            switch (this) {
                case REACTOR_BLOCK: {
                    return GeneratorsBlocks.Reactor;
                }
                case REACTOR_GLASS: {
                    return GeneratorsBlocks.ReactorGlass;
                }
                default: {
                    return null;
                }
            }
        }
    }
    
    public enum ReactorBlockType implements IStringSerializable
    {
        REACTOR_CONTROLLER(ReactorBlock.REACTOR_BLOCK, 0, "ReactorController", 10, (Supplier<TileEntityElectricBlock>)TileEntityReactorController::new, true), 
        REACTOR_FRAME(ReactorBlock.REACTOR_BLOCK, 1, "ReactorFrame", -1, (Supplier<TileEntityElectricBlock>)TileEntityReactorFrame::new, false), 
        REACTOR_PORT(ReactorBlock.REACTOR_BLOCK, 2, "ReactorPort", -1, (Supplier<TileEntityElectricBlock>)TileEntityReactorPort::new, true), 
        REACTOR_LOGIC_ADAPTER(ReactorBlock.REACTOR_BLOCK, 3, "ReactorLogicAdapter", 15, (Supplier<TileEntityElectricBlock>)TileEntityReactorLogicAdapter::new, false), 
        REACTOR_GLASS(ReactorBlock.REACTOR_GLASS, 0, "ReactorGlass", -1, (Supplier<TileEntityElectricBlock>)TileEntityReactorGlass::new, false), 
        LASER_FOCUS_MATRIX(ReactorBlock.REACTOR_GLASS, 1, "ReactorLaserFocusMatrix", -1, (Supplier<TileEntityElectricBlock>)TileEntityReactorLaserFocusMatrix::new, false);
        
        public ReactorBlock blockType;
        public int meta;
        public String name;
        public int guiId;
        public Supplier<TileEntityElectricBlock> tileEntitySupplier;
        public boolean activable;
        
        private ReactorBlockType(final ReactorBlock b, final int i, final String s, final int j, final Supplier<TileEntityElectricBlock> tileClass, final boolean activeState) {
            this.blockType = b;
            this.meta = i;
            this.name = s;
            this.guiId = j;
            this.tileEntitySupplier = tileClass;
            this.activable = activeState;
        }
        
        public static ReactorBlockType get(final Block block, final int meta) {
            if (block instanceof BlockReactor) {
                return get(((BlockReactor)block).getReactorBlock(), meta);
            }
            return null;
        }
        
        public static ReactorBlockType get(final ReactorBlock block, final int meta) {
            for (final ReactorBlockType type : values()) {
                if (type.meta == meta && type.blockType == block) {
                    return type;
                }
            }
            return null;
        }
        
        public static ReactorBlockType get(final ItemStack stack) {
            return get(Block.func_149634_a(stack.func_77973_b()), stack.func_77952_i());
        }
        
        public TileEntity create() {
            return (this.tileEntitySupplier != null) ? ((TileEntity)this.tileEntitySupplier.get()) : null;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        public String getDescription() {
            return LangUtils.localize("tooltip." + this.name);
        }
        
        public ItemStack getStack(final int amount) {
            return new ItemStack(this.blockType.getBlock(), amount, this.meta);
        }
        
        public boolean hasActiveTexture() {
            return this.activable;
        }
    }
    
    public static class ReactorBlockPredicate implements Predicate<ReactorBlockType>
    {
        public ReactorBlock basicBlock;
        
        public ReactorBlockPredicate(final ReactorBlock type) {
            this.basicBlock = type;
        }
        
        public boolean apply(final ReactorBlockType input) {
            return input.blockType == this.basicBlock;
        }
    }
    
    public static class ReactorBlockStateMapper extends StateMapperBase
    {
        @Nonnull
        protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
            final BlockReactor block = (BlockReactor)state.func_177230_c();
            final ReactorBlockType type = (ReactorBlockType)state.func_177229_b((IProperty)block.getTypeProperty());
            final StringBuilder builder = new StringBuilder();
            final String nameOverride = null;
            if (type.hasActiveTexture()) {
                builder.append(BlockStateReactor.activeProperty.func_177701_a());
                builder.append("=");
                builder.append(state.func_177229_b((IProperty)BlockStateReactor.activeProperty));
            }
            if (builder.length() == 0) {
                builder.append("normal");
            }
            final ResourceLocation baseLocation = new ResourceLocation("mekanismgenerators", (nameOverride != null) ? nameOverride : type.func_176610_l());
            return new ModelResourceLocation(baseLocation, builder.toString());
        }
    }
}
