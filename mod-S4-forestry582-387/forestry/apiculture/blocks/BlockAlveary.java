// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.blocks;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import forestry.core.utils.ItemTooltipUtil;
import forestry.core.utils.Translator;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import forestry.apiculture.multiblock.IAlvearyControllerInternal;
import forestry.core.utils.NetworkUtil;
import forestry.apiculture.network.packets.PacketAlvearyChange;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.EnumFacing;
import forestry.core.utils.BlockUtil;
import forestry.apiculture.multiblock.MultiblockLogicAlveary;
import forestry.core.tiles.IActivatable;
import forestry.core.tiles.TileUtil;
import forestry.apiculture.multiblock.TileAlveary;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.apiculture.multiblock.TileAlvearyPlain;
import forestry.apiculture.multiblock.TileAlvearySieve;
import forestry.apiculture.multiblock.TileAlvearyStabiliser;
import forestry.apiculture.multiblock.TileAlvearyHygroregulator;
import forestry.apiculture.multiblock.TileAlvearyHeater;
import forestry.apiculture.multiblock.TileAlvearyFan;
import forestry.apiculture.multiblock.TileAlvearySwarmer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import forestry.api.core.Tabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import forestry.apiculture.MaterialBeehive;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.block.properties.PropertyEnum;
import forestry.api.core.IStateMapperRegister;
import forestry.core.blocks.BlockStructure;

public abstract class BlockAlveary extends BlockStructure implements IStateMapperRegister
{
    private static final PropertyEnum<State> STATE;
    private static final PropertyEnum<AlvearyPlainType> PLAIN_TYPE;
    
    public static Map<BlockAlvearyType, BlockAlveary> create() {
        final Map<BlockAlvearyType, BlockAlveary> blockMap = new EnumMap<BlockAlvearyType, BlockAlveary>(BlockAlvearyType.class);
        for (final BlockAlvearyType type : BlockAlvearyType.VALUES) {
            final BlockAlveary block = new BlockAlveary() {
                @Override
                public BlockAlvearyType getAlvearyType() {
                    return type;
                }
            };
            blockMap.put(type, block);
        }
        return blockMap;
    }
    
    public BlockAlveary() {
        super(new MaterialBeehive(false));
        final BlockAlvearyType alvearyType = this.getAlvearyType();
        IBlockState defaultState = this.field_176227_L.func_177621_b();
        if (alvearyType == BlockAlvearyType.PLAIN) {
            defaultState = defaultState.func_177226_a((IProperty)BlockAlveary.PLAIN_TYPE, (Comparable)AlvearyPlainType.NORMAL);
        }
        else if (alvearyType.activatable) {
            defaultState = defaultState.func_177226_a((IProperty)BlockAlveary.STATE, (Comparable)State.OFF);
        }
        this.func_180632_j(defaultState);
        this.func_149711_c(1.0f);
        this.func_149647_a(Tabs.tabApiculture);
        this.setHarvestLevel("axe", 0);
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    public abstract BlockAlvearyType getAlvearyType();
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        final BlockAlvearyType type = this.getAlvearyType();
        switch (type) {
            case SWARMER: {
                return new TileAlvearySwarmer();
            }
            case FAN: {
                return new TileAlvearyFan();
            }
            case HEATER: {
                return new TileAlvearyHeater();
            }
            case HYGRO: {
                return new TileAlvearyHygroregulator();
            }
            case STABILISER: {
                return new TileAlvearyStabiliser();
            }
            case SIEVE: {
                return new TileAlvearySieve();
            }
            default: {
                return new TileAlvearyPlain();
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0, "apiculture/alveary." + this.getAlvearyType());
    }
    
    protected BlockStateContainer func_180661_e() {
        final BlockAlvearyType alvearyType = this.getAlvearyType();
        if (alvearyType == BlockAlvearyType.PLAIN) {
            return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockAlveary.PLAIN_TYPE });
        }
        if (alvearyType.activatable) {
            return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockAlveary.STATE });
        }
        return new BlockStateContainer((Block)this, new IProperty[0]);
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileAlveary tile = TileUtil.getTile(world, pos, TileAlveary.class);
        if (tile == null) {
            return super.func_176221_a(state, world, pos);
        }
        if (tile instanceof IActivatable) {
            if (((IActivatable)tile).isActive()) {
                state = state.func_177226_a((IProperty)BlockAlveary.STATE, (Comparable)State.ON);
            }
            else {
                state = state.func_177226_a((IProperty)BlockAlveary.STATE, (Comparable)State.OFF);
            }
        }
        else if (this.getAlvearyType() == BlockAlvearyType.PLAIN) {
            if (!tile.getMultiblockLogic().getController().isAssembled()) {
                state = state.func_177226_a((IProperty)BlockAlveary.PLAIN_TYPE, (Comparable)AlvearyPlainType.NORMAL);
            }
            else {
                final IBlockState blockStateAbove = world.func_180495_p(pos.func_177984_a());
                final Block blockAbove = blockStateAbove.func_177230_c();
                if (BlockUtil.isWoodSlabBlock(blockStateAbove, blockAbove, world, pos)) {
                    final List<EnumFacing> blocksTouching = getBlocksTouching(world, pos);
                    switch (blocksTouching.size()) {
                        case 3: {
                            state = state.func_177226_a((IProperty)BlockAlveary.PLAIN_TYPE, (Comparable)AlvearyPlainType.ENTRANCE);
                            break;
                        }
                        case 2: {
                            if ((blocksTouching.contains(EnumFacing.SOUTH) && blocksTouching.contains(EnumFacing.EAST)) || (blocksTouching.contains(EnumFacing.NORTH) && blocksTouching.contains(EnumFacing.WEST))) {
                                state = state.func_177226_a((IProperty)BlockAlveary.PLAIN_TYPE, (Comparable)AlvearyPlainType.ENTRANCE_LEFT);
                                break;
                            }
                            state = state.func_177226_a((IProperty)BlockAlveary.PLAIN_TYPE, (Comparable)AlvearyPlainType.ENTRANCE_RIGHT);
                            break;
                        }
                        default: {
                            state = state.func_177226_a((IProperty)BlockAlveary.PLAIN_TYPE, (Comparable)AlvearyPlainType.NORMAL);
                            break;
                        }
                    }
                }
                else {
                    state = state.func_177226_a((IProperty)BlockAlveary.PLAIN_TYPE, (Comparable)AlvearyPlainType.NORMAL);
                }
            }
        }
        return super.func_176221_a(state, world, pos);
    }
    
    private static List<EnumFacing> getBlocksTouching(final IBlockAccess world, final BlockPos blockPos) {
        final List<EnumFacing> touching = new ArrayList<EnumFacing>();
        for (final EnumFacing direction : EnumFacing.field_176754_o) {
            final IBlockState blockState = world.func_180495_p(blockPos.func_177972_a(direction));
            if (blockState.func_177230_c() instanceof BlockAlveary) {
                touching.add(direction);
            }
        }
        return touching;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerStateMapper() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new AlvearyStateMapper(this.getAlvearyType()));
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        TileUtil.actOnTile((IBlockAccess)worldIn, pos, TileAlveary.class, tileAlveary -> {
            final IAlvearyControllerInternal alveary = tileAlveary.getMultiblockLogic().getController();
            alveary.reassemble();
            final BlockPos referenceCoord = alveary.getReferenceCoord();
            NetworkUtil.sendNetworkPacket(new PacketAlvearyChange(referenceCoord), referenceCoord, worldIn);
        });
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (GuiScreen.func_146272_n()) {
            tooltip.add(Translator.translateToLocal("tile.for.alveary.tooltip"));
        }
        else {
            ItemTooltipUtil.addShiftInformation(stack, world, tooltip, flag);
        }
    }
    
    static {
        STATE = PropertyEnum.func_177709_a("state", (Class)State.class);
        PLAIN_TYPE = PropertyEnum.func_177709_a("type", (Class)AlvearyPlainType.class);
    }
    
    private enum State implements IStringSerializable
    {
        ON, 
        OFF;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
    }
    
    private enum AlvearyPlainType implements IStringSerializable
    {
        NORMAL, 
        ENTRANCE, 
        ENTRANCE_LEFT, 
        ENTRANCE_RIGHT;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static class AlvearyStateMapper extends StateMapperBase
    {
        private final BlockAlvearyType type;
        
        public AlvearyStateMapper(final BlockAlvearyType type) {
            this.type = type;
        }
        
        protected ModelResourceLocation func_178132_a(final IBlockState state) {
            final String resourceDomain = ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)state.func_177230_c())).func_110624_b();
            final String resourceLocation = "apiculture/alveary_" + this.type;
            final String propertyString = this.func_178131_a((Map)state.func_177228_b());
            return new ModelResourceLocation(resourceDomain + ':' + resourceLocation, propertyString);
        }
    }
}
