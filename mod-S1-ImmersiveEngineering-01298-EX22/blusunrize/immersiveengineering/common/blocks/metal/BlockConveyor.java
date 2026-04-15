// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.BlockRenderLayer;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import net.minecraftforge.common.property.IUnlistedProperty;
import blusunrize.immersiveengineering.common.blocks.BlockIETileProvider;

public class BlockConveyor extends BlockIETileProvider<BlockTypes_Conveyor>
{
    public static final IUnlistedProperty<ConveyorHandler.IConveyorBelt> ICONEYOR_PASSTHROUGH;
    
    public BlockConveyor() {
        super("conveyor", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_Conveyor.class), ItemBlockIEBase.class, new Object[] { IEProperties.FACING_ALL, IEProperties.TILEENTITY_PASSTHROUGH, BlockConveyor.ICONEYOR_PASSTHROUGH });
        this.func_149711_c(3.0f);
        this.func_149752_b(15.0f);
        this.setBlockLayer(BlockRenderLayer.CUTOUT);
        this.setAllNotNormalBlock();
        this.field_149786_r = 0;
        ConveyorHandler.conveyorBlock = this;
    }
    
    @Override
    public boolean useCustomStateMapper() {
        return true;
    }
    
    @Override
    public boolean appendPropertiesToState() {
        return false;
    }
    
    @Override
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final ResourceLocation key : ConveyorHandler.classRegistry.keySet()) {
            final ItemStack stack = new ItemStack((Block)this);
            ItemNBTHelper.setString(stack, "conveyorType", key.toString());
            list.add((Object)stack);
        }
    }
    
    public void func_190948_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag tooltipFlag) {
        final String flavourKey = this.getTranslationKey(stack) + ".flavour";
        if (I18n.func_94522_b(flavourKey)) {
            tooltip.add(I18n.func_74838_a(flavourKey));
        }
    }
    
    @Override
    public String getTranslationKey(final ItemStack stack) {
        final String subName = ItemNBTHelper.getString(stack, "conveyorType");
        return super.func_149739_a() + "." + subName;
    }
    
    @Override
    public IBlockState getExtendedState(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.getExtendedState(state, world, pos);
        if (state instanceof IExtendedBlockState) {
            final IExtendedBlockState ext = (IExtendedBlockState)state;
            final TileEntity te = world.func_175625_s(pos);
            if (!(te instanceof TileEntityConveyorBelt)) {
                return state;
            }
            state = (IBlockState)ext.withProperty((IUnlistedProperty)BlockConveyor.ICONEYOR_PASSTHROUGH, (Object)((TileEntityConveyorBelt)te).getConveyorSubtype());
        }
        return state;
    }
    
    @Override
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.func_176221_a(state, world, pos);
        return state;
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P();
    }
    
    @Override
    public void onIEBlockPlacedBy(final World world, final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase placer, final ItemStack stack) {
        super.onIEBlockPlacedBy(world, pos, state, side, hitX, hitY, hitZ, placer, stack);
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityConveyorBelt && !(tile instanceof TileEntityConveyorVertical)) {
            final TileEntityConveyorBelt conveyor = (TileEntityConveyorBelt)tile;
            final EnumFacing f = conveyor.facing;
            final ResourceLocation rl = new ResourceLocation(ItemNBTHelper.getString(stack, "conveyorType"));
            final ConveyorHandler.IConveyorBelt subType = ConveyorHandler.getConveyor(rl, conveyor);
            conveyor.setConveyorSubtype(subType);
            tile = world.func_175625_s(pos.func_177972_a(f));
            final TileEntity tileUp = world.func_175625_s(pos.func_177972_a(f).func_177982_a(0, 1, 0));
            if (subType != null && (!(tile instanceof ConveyorHandler.IConveyorTile) || ((ConveyorHandler.IConveyorTile)tile).getFacing() == f.func_176734_d()) && tileUp instanceof ConveyorHandler.IConveyorTile && ((ConveyorHandler.IConveyorTile)tileUp).getFacing() != f.func_176734_d() && world.func_175623_d(pos.func_177982_a(0, 1, 0))) {
                subType.setConveyorDirection(ConveyorHandler.ConveyorDirection.UP);
            }
            tile = world.func_175625_s(pos.func_177972_a(f.func_176734_d()).func_177982_a(0, 1, 0));
        }
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityConveyorVertical) {
            return side == ((TileEntityConveyorVertical)te).facing;
        }
        return te instanceof TileEntityConveyorBelt && side == EnumFacing.DOWN && (((TileEntityConveyorBelt)te).getConveyorSubtype() == null || ((TileEntityConveyorBelt)te).getConveyorSubtype().getConveyorDirection() == ConveyorHandler.ConveyorDirection.HORIZONTAL);
    }
    
    @Override
    public TileEntity createBasicTE(final World world, final BlockTypes_Conveyor meta) {
        return new TileEntityConveyorBelt();
    }
    
    @Override
    public boolean allowHammerHarvest(final IBlockState blockState) {
        return true;
    }
    
    @Override
    public boolean isToolEffective(final String type, final IBlockState state) {
        return type.equals("IE_HAMMER") || super.isToolEffective(type, state);
    }
    
    static {
        ICONEYOR_PASSTHROUGH = (IUnlistedProperty)new IUnlistedProperty<ConveyorHandler.IConveyorBelt>() {
            public String getName() {
                return "iconveyor_passthrough";
            }
            
            public boolean isValid(final ConveyorHandler.IConveyorBelt value) {
                return true;
            }
            
            public Class<ConveyorHandler.IConveyorBelt> getType() {
                return ConveyorHandler.IConveyorBelt.class;
            }
            
            public String valueToString(final ConveyorHandler.IConveyorBelt value) {
                return ConveyorHandler.classRegistry.get(value.getClass()).toString();
            }
        };
    }
}
