// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.energynet;

import net.minecraft.util.IStringSerializable;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.utils.InfoHelper;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalBase;
import java.util.List;
import javax.annotation.Nullable;
import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.Rotation;
import codechicken.lib.vec.Cuboid6;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.brandon3055.draconicevolution.client.model.GlassParticleDummyModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import codechicken.lib.render.item.IItemRenderer;
import codechicken.lib.model.ModelRegistryHelper;
import com.brandon3055.draconicevolution.client.render.item.RenderItemEnergyCrystal;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalWirelessIO;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalDirectIO;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileEnergyCrystal;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalRelay;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import java.util.Locale;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.properties.PropertyEnum;
import com.brandon3055.draconicevolution.api.IHudDisplay;
import com.brandon3055.brandonscore.registry.IRegistryOverride;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class EnergyCrystal extends BlockBCore implements IRenderOverride, IRegistryOverride, IHudDisplay
{
    public static final PropertyEnum<CrystalType> TYPE;
    public static final PropertyInteger TIER;
    
    public EnergyCrystal() {
        super(Material.field_151592_s);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)EnergyCrystal.TYPE, (Comparable)CrystalType.RELAY).func_177226_a((IProperty)EnergyCrystal.TIER, (Comparable)0));
        this.setHarvestLevel("pickaxe", 0);
        for (final CrystalType type : CrystalType.values()) {
            for (int i = 0; i < 3; ++i) {
                this.addName(type.getIndex() * 3 + i, "energy_crystal." + type.name().toLowerCase(Locale.ENGLISH) + "." + ((i == 0) ? "basic" : ((i == 1) ? "wyvern" : "draconic")));
            }
        }
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (int i = 0; i < 9; ++i) {
            list.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)EnergyCrystal.TYPE, (IProperty)EnergyCrystal.TIER });
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)EnergyCrystal.TYPE, (Comparable)CrystalType.fromMeta(meta)).func_177226_a((IProperty)EnergyCrystal.TIER, (Comparable)CrystalType.getTier(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((CrystalType)state.func_177229_b((IProperty)EnergyCrystal.TYPE)).getMeta((int)state.func_177229_b((IProperty)EnergyCrystal.TIER));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return super.func_176221_a(state, worldIn, pos);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCrystalRelay.class, (TileEntitySpecialRenderer)new RenderTileEnergyCrystal());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCrystalDirectIO.class, (TileEntitySpecialRenderer)new RenderTileEnergyCrystal());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCrystalWirelessIO.class, (TileEntitySpecialRenderer)new RenderTileEnergyCrystal());
        ModelRegistryHelper.registerItemRenderer(Item.func_150898_a((Block)this), (IItemRenderer)new RenderItemEnergyCrystal());
        ModelRegistryHelper.register(new ModelResourceLocation(feature.getRegistryName(), "normal"), (IBakedModel)GlassParticleDummyModel.INSTANCE);
        final StateMap deviceStateMap = new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)EnergyCrystal.TIER }).func_178442_a(new IProperty[] { (IProperty)EnergyCrystal.TYPE }).func_178441_a();
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)deviceStateMap);
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return ((CrystalType)state.func_177229_b((IProperty)EnergyCrystal.TYPE)).createTile();
    }
    
    public void handleCustomRegistration(final Feature feature) {
        GameRegistry.registerTileEntity((Class)TileCrystalRelay.class, feature.getModid() + ":energy_relay");
        GameRegistry.registerTileEntity((Class)TileCrystalDirectIO.class, feature.getModid() + ":energy_io");
        GameRegistry.registerTileEntity((Class)TileCrystalWirelessIO.class, feature.getModid() + ":energy_wireless");
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        if (state.func_177229_b((IProperty)EnergyCrystal.TYPE) == CrystalType.CRYSTAL_IO) {
            final TileEntity tile = source.func_175625_s(pos);
            final EnumFacing facing = (tile instanceof TileCrystalDirectIO) ? ((TileCrystalDirectIO)tile).facing.value : EnumFacing.DOWN;
            final Cuboid6 c = new Cuboid6(0.35, 0.0, 0.35, 0.65, 0.425, 0.65);
            c.apply(Rotation.sideRotations[facing.func_176745_a()].at(Vector3.center));
            return c.aabb();
        }
        return new AxisAlignedBB(0.375, 0.125, 0.375, 0.625, 0.875, 0.625);
    }
    
    public AxisAlignedBB func_180640_a(final IBlockState state, final World worldIn, final BlockPos pos) {
        return super.func_180640_a(state, worldIn, pos);
    }
    
    @SideOnly(Side.CLIENT)
    public void addDisplayData(@Nullable final ItemStack stack, final World world, @Nullable final BlockPos pos, final List<String> displayList) {
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileCrystalBase)) {
            return;
        }
        final IBlockState state = world.func_180495_p(pos);
        displayList.add(InfoHelper.HITC() + I18n.func_135052_a("tile.draconicevolution:" + this.nameOverrides.get(((CrystalType)state.func_177229_b((IProperty)EnergyCrystal.TYPE)).getMeta((int)state.func_177229_b((IProperty)EnergyCrystal.TIER))) + ".name", new Object[0]));
        final TileCrystalBase tile = (TileCrystalBase)te;
        tile.addDisplayData(displayList);
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)CrystalType.class);
        TIER = PropertyInteger.func_177719_a("tier", 0, 2);
    }
    
    public enum CrystalType implements IStringSerializable
    {
        RELAY(0) {
            @Override
            public TileEntity createTile() {
                return (TileEntity)new TileCrystalRelay();
            }
        }, 
        CRYSTAL_IO(1) {
            @Override
            public TileEntity createTile() {
                return (TileEntity)new TileCrystalDirectIO();
            }
        }, 
        WIRELESS(2) {
            @Override
            public TileEntity createTile() {
                return (TileEntity)new TileCrystalWirelessIO();
            }
        };
        
        private final int index;
        
        private CrystalType(final int index) {
            this.index = index;
        }
        
        public int getIndex() {
            return this.index;
        }
        
        private static CrystalType fromIndex(final int i) {
            return (i == 0) ? CrystalType.RELAY : ((i == 1) ? CrystalType.CRYSTAL_IO : CrystalType.WIRELESS);
        }
        
        public static CrystalType fromMeta(final int meta) {
            return fromIndex(meta / 3);
        }
        
        public int getMeta(final int tier) {
            return this.getIndex() * 3 + tier;
        }
        
        public static int getTier(final int meta) {
            return meta % 3;
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        public abstract TileEntity createTile();
    }
}
