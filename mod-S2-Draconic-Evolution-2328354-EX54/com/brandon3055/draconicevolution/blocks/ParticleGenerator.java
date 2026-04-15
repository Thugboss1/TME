// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileECStabilizer;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.brandon3055.brandonscore.registry.Feature;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyStorageCore;
import net.minecraft.entity.EntityLivingBase;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyCoreStabilizer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileParticleGenerator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import com.brandon3055.draconicevolution.lib.PropertyStringTemp;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import com.brandon3055.brandonscore.registry.IRegistryOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class ParticleGenerator extends BlockBCore implements ITileEntityProvider, IRegistryOverride, IRenderOverride
{
    public static final PropertyStringTemp TYPE;
    
    public ParticleGenerator() {
        super(Material.field_151573_f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)ParticleGenerator.TYPE, (Comparable)"normal"));
        this.addName(0, "particle_generator");
        this.addName(2, "energy_core_stabilizer");
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)ParticleGenerator.TYPE });
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return state;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)ParticleGenerator.TYPE, (Comparable)ParticleGenerator.TYPE.fromMeta(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ParticleGenerator.TYPE.toMeta((String)state.func_177229_b((IProperty)ParticleGenerator.TYPE));
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this, 1, 0));
        list.add((Object)new ItemStack((Block)this, 1, 2));
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public int func_180651_a(final IBlockState state) {
        return Math.min(this.func_176201_c(state), 2);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)((meta == 0 || meta == 1) ? new TileParticleGenerator() : ((meta == 2 || meta == 3) ? new TileEnergyCoreStabilizer() : null));
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return ((String)state.func_177229_b((IProperty)ParticleGenerator.TYPE)).equals("normal") || ((String)state.func_177229_b((IProperty)ParticleGenerator.TYPE)).equals("inverted");
    }
    
    public int func_149750_m(final IBlockState state) {
        return (((String)state.func_177229_b((IProperty)ParticleGenerator.TYPE)).equals("stabilizer") || ((String)state.func_177229_b((IProperty)ParticleGenerator.TYPE)).equals("stabilizer2")) ? 10 : 0;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return ((String)state.func_177229_b((IProperty)ParticleGenerator.TYPE)).equals("stabilizer2") ? EnumBlockRenderType.INVISIBLE : super.func_149645_b(state);
    }
    
    public AxisAlignedBB func_180640_a(final IBlockState state, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEnergyCoreStabilizer && ((TileEnergyCoreStabilizer)tile).isValidMultiBlock.value) {
            AxisAlignedBB bb = new AxisAlignedBB(tile.func_174877_v());
            if (((TileEnergyCoreStabilizer)tile).multiBlockAxis.func_176716_d() == EnumFacing.Plane.HORIZONTAL) {
                if (((TileEnergyCoreStabilizer)tile).multiBlockAxis == EnumFacing.Axis.X) {
                    bb = bb.func_72314_b(0.0, 1.0, 1.0);
                }
                else {
                    bb = bb.func_72314_b(1.0, 1.0, 0.0);
                }
            }
            else {
                bb = bb.func_72314_b(1.0, 0.0, 1.0);
            }
            return bb;
        }
        return super.func_180640_a(state, world, pos);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (((String)state.func_177229_b((IProperty)ParticleGenerator.TYPE)).equals("normal") || ((String)state.func_177229_b((IProperty)ParticleGenerator.TYPE)).equals("inverted")) {
            if (player.func_70093_af()) {
                world.func_175656_a(pos, state.func_177226_a((IProperty)ParticleGenerator.TYPE, (Comparable)(((String)state.func_177229_b((IProperty)ParticleGenerator.TYPE)).equals("normal") ? "inverted" : "normal")));
            }
            else if (world.field_72995_K) {
                player.openGui((Object)DraconicEvolution.instance, 5, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            }
        }
        else {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileEnergyCoreStabilizer) {
                ((TileEnergyCoreStabilizer)tile).onTileClicked(world, pos, state, player);
            }
        }
        return true;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        world.func_175656_a(pos, state.func_177226_a((IProperty)ParticleGenerator.TYPE, (Comparable)ParticleGenerator.TYPE.fromMeta(stack.func_77952_i())));
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEnergyCoreStabilizer) {
            ((TileEnergyCoreStabilizer)tile).onPlaced();
        }
        else {
            super.func_180633_a(world, pos, state, placer, stack);
        }
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEnergyCoreStabilizer) {
            if (((TileEnergyCoreStabilizer)tile).isValidMultiBlock.value) {
                ((TileEnergyCoreStabilizer)tile).deFormStructure();
            }
            final TileEnergyStorageCore core = ((TileEnergyCoreStabilizer)tile).getCore();
            if (core != null) {
                world.func_175713_t(pos);
                ((TileEnergyCoreStabilizer)tile).validateStructure();
            }
        }
        super.func_180663_b(world, pos, state);
    }
    
    public void handleCustomRegistration(final Feature feature) {
        GameRegistry.registerTileEntity((Class)TileParticleGenerator.class, feature.getRegistryName() + ".particle");
        GameRegistry.registerTileEntity((Class)TileEnergyCoreStabilizer.class, feature.getRegistryName() + ".stabilize");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileEnergyCoreStabilizer.class, (TileEntitySpecialRenderer)new RenderTileECStabilizer());
    }
    
    public boolean registerNormal(final Feature feature) {
        return true;
    }
    
    static {
        TYPE = new PropertyStringTemp("type", new String[] { "normal", "inverted", "stabilizer", "stabilizer2" });
    }
}
