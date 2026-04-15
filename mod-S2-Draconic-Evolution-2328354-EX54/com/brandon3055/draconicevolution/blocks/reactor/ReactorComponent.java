// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.reactor;

import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorComponent;
import codechicken.lib.util.RotationUtils;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.render.item.IItemRenderer;
import codechicken.lib.model.ModelRegistryHelper;
import com.brandon3055.draconicevolution.client.render.item.RenderItemReactorComponent;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileReactorComponent;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.brandon3055.brandonscore.registry.Feature;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorEnergyInjector;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorStabilizer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.math.AxisAlignedBB;
import com.brandon3055.draconicevolution.lib.PropertyStringTemp;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import com.brandon3055.brandonscore.registry.IRegistryOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class ReactorComponent extends BlockBCore implements ITileEntityProvider, IRegistryOverride, IRenderOverride
{
    public static final PropertyStringTemp TYPE;
    private static final AxisAlignedBB AABB_INJ_DOWN;
    private static final AxisAlignedBB AABB_INJ_UP;
    private static final AxisAlignedBB AABB_INJ_NORTH;
    private static final AxisAlignedBB AABB_INJ_SOUTH;
    private static final AxisAlignedBB AABB_INJ_WEST;
    private static final AxisAlignedBB AABB_INJ_EAST;
    
    public ReactorComponent() {
        this.func_149711_c(25.0f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)ReactorComponent.TYPE, (Comparable)"stabilizer"));
        this.addName(0, "reactor_stabilizer");
        this.addName(1, "reactor_injector");
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)ReactorComponent.TYPE });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((String)state.func_177229_b((IProperty)ReactorComponent.TYPE)).equals("stabilizer") ? 0 : 1;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)ReactorComponent.TYPE, (Comparable)((meta == 0) ? "stabilizer" : "injector"));
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this, 1, 0));
        list.add((Object)new ItemStack((Block)this, 1, 1));
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)((meta == 0) ? new TileReactorStabilizer() : new TileReactorEnergyInjector());
    }
    
    public void handleCustomRegistration(final Feature feature) {
        GameRegistry.registerTileEntity((Class)TileReactorStabilizer.class, feature.getRegistryName() + "_stabilizer");
        GameRegistry.registerTileEntity((Class)TileReactorEnergyInjector.class, feature.getRegistryName() + "_injector");
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final TileEntity tile = source.func_175625_s(pos);
        if (tile instanceof TileReactorEnergyInjector) {
            switch ((EnumFacing)((TileReactorEnergyInjector)tile).facing.value) {
                case DOWN: {
                    return ReactorComponent.AABB_INJ_DOWN;
                }
                case UP: {
                    return ReactorComponent.AABB_INJ_UP;
                }
                case NORTH: {
                    return ReactorComponent.AABB_INJ_NORTH;
                }
                case SOUTH: {
                    return ReactorComponent.AABB_INJ_SOUTH;
                }
                case WEST: {
                    return ReactorComponent.AABB_INJ_WEST;
                }
                case EAST: {
                    return ReactorComponent.AABB_INJ_EAST;
                }
            }
        }
        return super.func_185496_a(state, source, pos);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        final StateMap deviceStateMap = new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)ReactorComponent.TYPE }).func_178441_a();
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)deviceStateMap);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileReactorStabilizer.class, (TileEntitySpecialRenderer)new RenderTileReactorComponent());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileReactorEnergyInjector.class, (TileEntitySpecialRenderer)new RenderTileReactorComponent());
        ModelRegistryHelper.registerItemRenderer(Item.func_150898_a((Block)this), (IItemRenderer)new RenderItemReactorComponent());
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(world, pos, state, placer, stack);
        final TileEntity te = world.func_175625_s(pos);
        EnumFacing facing = RotationUtils.getPlacedRotation(pos, placer);
        if (placer.func_70093_af()) {
            facing = facing.func_176734_d();
        }
        if (te instanceof TileReactorComponent) {
            ((TileReactorComponent)te).facing.value = (Enum)facing;
            ((TileReactorComponent)te).onPlaced();
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileReactorComponent) {
            ((TileReactorComponent)te).onActivated(playerIn);
        }
        return true;
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te instanceof TileReactorComponent) {
            ((TileReactorComponent)te).onBroken();
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, final World player, final List<String> tooltip, final ITooltipFlag advanced) {
        tooltip.add(I18n.func_135052_a("info.de.shiftReversePlaceLogic.txt", new Object[0]));
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        final TileEntity tileEntity = worldIn.func_175625_s(pos);
        if (tileEntity instanceof TileReactorComponent) {
            return ((TileReactorComponent)tileEntity).rsPower.value;
        }
        return 0;
    }
    
    static {
        TYPE = new PropertyStringTemp("type", new String[] { "stabilizer", "injector" });
        AABB_INJ_DOWN = new AxisAlignedBB(0.0, 0.8849999904632568, 0.0, 1.0, 1.0, 1.0);
        AABB_INJ_UP = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.125, 1.0);
        AABB_INJ_NORTH = new AxisAlignedBB(0.0, 0.0, 0.8849999904632568, 1.0, 1.0, 1.0);
        AABB_INJ_SOUTH = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.125);
        AABB_INJ_WEST = new AxisAlignedBB(0.8849999904632568, 0.0, 0.0, 1.0, 1.0, 1.0);
        AABB_INJ_EAST = new AxisAlignedBB(0.0, 0.0, 0.0, 0.125, 1.0, 1.0);
    }
}
