// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.networking;

import appeng.parts.NullCableBusContainer;
import appeng.api.parts.IFacadePart;
import appeng.api.util.AEPartLocation;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import appeng.tile.networking.CableBusTESR;
import appeng.tile.networking.TileCableBusTESR;
import net.minecraftforge.fml.common.registry.GameRegistry;
import appeng.core.Api;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import appeng.api.util.AEColor;
import net.minecraft.item.EnumDyeColor;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketClick;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.Vec3i;
import javax.annotation.Nullable;
import appeng.api.parts.IFacadeContainer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.particle.ParticleDigging;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.Collection;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import appeng.client.render.cablebus.CableBusBakedModel;
import net.minecraft.client.Minecraft;
import appeng.util.Platform;
import net.minecraft.client.particle.ParticleManager;
import appeng.api.parts.SelectedPart;
import net.minecraft.util.math.Vec3d;
import appeng.api.parts.PartItemStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import java.util.EnumSet;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import appeng.tile.networking.TileCableBus;
import net.minecraft.block.material.Material;
import appeng.helpers.AEGlassMaterial;
import appeng.tile.AEBaseTile;
import appeng.parts.ICableBusContainer;
import appeng.client.render.cablebus.CableBusRenderState;
import appeng.client.UnlistedProperty;
import appeng.integration.abstraction.IAEFacade;
import appeng.block.AEBaseTileBlock;

public class BlockCableBus extends AEBaseTileBlock implements IAEFacade
{
    public static final UnlistedProperty<CableBusRenderState> RENDER_STATE_PROPERTY;
    private static final ICableBusContainer NULL_CABLE_BUS;
    private static Class<? extends AEBaseTile> noTesrTile;
    private static Class<? extends AEBaseTile> tesrTile;
    
    public BlockCableBus() {
        super(AEGlassMaterial.INSTANCE);
        this.func_149713_g(0);
        this.setFullSize(false);
        this.setOpaque(false);
        this.setTileEntity(TileCableBus.class);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[0], new IUnlistedProperty[] { (IUnlistedProperty)BlockCableBus.RENDER_STATE_PROPERTY });
    }
    
    @Override
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final CableBusRenderState renderState = this.cb(world, pos).getRenderState();
        renderState.setWorld(world);
        renderState.setPos(pos);
        return (IBlockState)((IExtendedBlockState)state).withProperty((IUnlistedProperty)BlockCableBus.RENDER_STATE_PROPERTY, (Object)renderState);
    }
    
    public void func_180655_c(final IBlockState state, final World worldIn, final BlockPos pos, final Random rand) {
        this.cb((IBlockAccess)worldIn, pos).randomDisplayTick(worldIn, pos, rand);
    }
    
    public void onNeighborChange(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
        this.cb(w, pos).onNeighborChanged(w, pos, neighbor);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return null;
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess w, final BlockPos pos, final EnumFacing side) {
        return this.cb(w, pos).isProvidingWeakPower(side.func_176734_d());
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public void func_180634_a(final World w, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        this.cb((IBlockAccess)w, pos).onEntityCollision(entityIn);
    }
    
    public int func_176211_b(final IBlockState state, final IBlockAccess w, final BlockPos pos, final EnumFacing side) {
        return this.cb(w, pos).isProvidingStrongPower(side.func_176734_d());
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (state.func_177230_c() != this) {
            return state.func_177230_c().getLightValue(state, world, pos);
        }
        return this.cb(world, pos).getLightValue();
    }
    
    public boolean isLadder(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLivingBase entity) {
        return this.cb(world, pos).isLadder(entity);
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess w, final BlockPos pos, final EnumFacing side) {
        return this.cb(w, pos).isSolidOnSide(side);
    }
    
    public boolean func_176200_f(final IBlockAccess w, final BlockPos pos) {
        return this.cb(w, pos).isEmpty();
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        if (player.field_71075_bZ.field_75098_d) {
            final AEBaseTile tile = this.getTileEntity((IBlockAccess)world, pos);
            if (tile != null) {
                tile.disableDrops();
            }
        }
        return super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess w, final BlockPos pos, EnumFacing side) {
        if (side == null) {
            side = EnumFacing.UP;
        }
        return this.cb(w, pos).canConnectRedstone(EnumSet.of(side));
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final Vec3d v3 = target.field_72307_f.func_178786_a((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
        final SelectedPart sp = this.cb((IBlockAccess)world, pos).selectPart(v3);
        if (sp.part != null) {
            return sp.part.getItemStack(PartItemStack.PICK);
        }
        if (sp.facade != null) {
            return sp.facade.getItemStack();
        }
        return ItemStack.field_190927_a;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addHitEffects(final IBlockState state, final World world, final RayTraceResult target, final ParticleManager effectRenderer) {
        if (Platform.getRandom().nextBoolean()) {
            return true;
        }
        final ICableBusContainer cb = this.cb((IBlockAccess)world, target.func_178782_a());
        final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_184389_a(this.func_176223_P());
        if (!(model instanceof CableBusBakedModel)) {
            return true;
        }
        final CableBusBakedModel cableBusModel = (CableBusBakedModel)model;
        final CableBusRenderState renderState = cb.getRenderState();
        final TextureAtlasSprite texture = Platform.pickRandom(cableBusModel.getParticleTextures(renderState));
        if (texture != null) {
            final double x = target.field_72307_f.field_72450_a;
            final double y = target.field_72307_f.field_72448_b;
            final double z = target.field_72307_f.field_72449_c;
            final Particle fx = new DestroyFX(world, x, y, z, 0.0, 0.0, 0.0, state).func_174846_a(target.func_178782_a()).func_70541_f(0.8f);
            fx.func_187117_a(texture);
            effectRenderer.func_78873_a(fx);
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addDestroyEffects(final World world, final BlockPos pos, final ParticleManager effectRenderer) {
        final ICableBusContainer cb = this.cb((IBlockAccess)world, pos);
        final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_184389_a(this.func_176223_P());
        if (!(model instanceof CableBusBakedModel)) {
            return true;
        }
        final CableBusBakedModel cableBusModel = (CableBusBakedModel)model;
        final CableBusRenderState renderState = cb.getRenderState();
        final List<TextureAtlasSprite> textures = cableBusModel.getParticleTextures(renderState);
        if (!textures.isEmpty()) {
            for (int j = 0; j < 4; ++j) {
                for (int k = 0; k < 4; ++k) {
                    for (int l = 0; l < 4; ++l) {
                        final TextureAtlasSprite texture = Platform.pickRandom(textures);
                        final double d0 = pos.func_177958_n() + (j + 0.5) / 4.0;
                        final double d2 = pos.func_177956_o() + (k + 0.5) / 4.0;
                        final double d3 = pos.func_177952_p() + (l + 0.5) / 4.0;
                        final ParticleDigging particle = new DestroyFX(world, d0, d2, d3, d0 - pos.func_177958_n() - 0.5, d2 - pos.func_177956_o() - 0.5, d3 - pos.func_177952_p() - 0.5, this.func_176223_P()).func_174846_a(pos);
                        particle.func_187117_a(texture);
                        effectRenderer.func_78873_a((Particle)particle);
                    }
                }
            }
        }
        return true;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (Platform.isServer()) {
            this.cb((IBlockAccess)world, pos).onNeighborChanged((IBlockAccess)world, pos, fromPos);
        }
    }
    
    private ICableBusContainer cb(final IBlockAccess w, final BlockPos pos) {
        final TileEntity te = w.func_175625_s(pos);
        ICableBusContainer out = null;
        if (te instanceof TileCableBus) {
            out = ((TileCableBus)te).getCableBus();
        }
        return (out == null) ? BlockCableBus.NULL_CABLE_BUS : out;
    }
    
    @Nullable
    private IFacadeContainer fc(final IBlockAccess w, final BlockPos pos) {
        final TileEntity te = w.func_175625_s(pos);
        IFacadeContainer out = null;
        if (te instanceof TileCableBus) {
            out = ((TileCableBus)te).getCableBus().getFacadeContainer();
        }
        return out;
    }
    
    public void func_180649_a(final World worldIn, final BlockPos pos, final EntityPlayer playerIn) {
        if (Platform.isClient()) {
            final RayTraceResult rtr = Minecraft.func_71410_x().field_71476_x;
            if (rtr != null && rtr.field_72313_a == RayTraceResult.Type.BLOCK && pos.equals((Object)rtr.func_178782_a())) {
                final Vec3d hitVec = rtr.field_72307_f.func_178788_d(new Vec3d((Vec3i)pos));
                if (this.cb((IBlockAccess)worldIn, pos).clicked(playerIn, EnumHand.MAIN_HAND, hitVec)) {
                    NetworkHandler.instance().sendToServer(new PacketClick(pos, rtr.field_178784_b, (float)hitVec.field_72450_a, (float)hitVec.field_72448_b, (float)hitVec.field_72449_c, EnumHand.MAIN_HAND, true));
                }
            }
        }
    }
    
    public void onBlockClickPacket(final World worldIn, final BlockPos pos, final EntityPlayer playerIn, final EnumHand hand, final Vec3d hitVec) {
        this.cb((IBlockAccess)worldIn, pos).clicked(playerIn, hand, hitVec);
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer player, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return this.cb((IBlockAccess)w, pos).activate(player, hand, new Vec3d((double)hitX, (double)hitY, (double)hitZ));
    }
    
    @Override
    public boolean recolorBlock(final World world, final BlockPos pos, final EnumFacing side, final EnumDyeColor color) {
        return this.recolorBlock(world, pos, side, color, null);
    }
    
    public boolean recolorBlock(final World world, final BlockPos pos, final EnumFacing side, final EnumDyeColor color, final EntityPlayer who) {
        try {
            return this.cb((IBlockAccess)world, pos).recolourBlock(side, AEColor.values()[color.ordinal()], who);
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tabs, final NonNullList<ItemStack> itemStacks) {
    }
    
    public void setupTile() {
        this.setTileEntity(BlockCableBus.noTesrTile = Api.INSTANCE.partHelper().getCombinedInstance(TileCableBus.class));
        GameRegistry.registerTileEntity((Class)BlockCableBus.noTesrTile, "appliedenergistics2".toLowerCase() + ":BlockCableBus");
        if (Platform.isClient()) {
            setupTesr();
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static void setupTesr() {
        GameRegistry.registerTileEntity((Class)(BlockCableBus.tesrTile = Api.INSTANCE.partHelper().getCombinedInstance(TileCableBusTESR.class)), "appliedenergistics2".toLowerCase() + ":ClientOnly_TESR_CableBus");
        ClientRegistry.bindTileEntitySpecialRenderer((Class)getTesrTile(), (TileEntitySpecialRenderer)new CableBusTESR());
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return true;
    }
    
    @Override
    public IBlockState getFacadeState(final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        if (side != null) {
            final IFacadeContainer container = this.fc(world, pos);
            if (container != null) {
                final IFacadePart facade = container.getFacade(AEPartLocation.fromFacing(side));
                if (facade != null) {
                    return facade.getBlockState();
                }
            }
        }
        return world.func_180495_p(pos);
    }
    
    public static Class<? extends AEBaseTile> getNoTesrTile() {
        return BlockCableBus.noTesrTile;
    }
    
    public static Class<? extends AEBaseTile> getTesrTile() {
        return BlockCableBus.tesrTile;
    }
    
    static {
        RENDER_STATE_PROPERTY = new UnlistedProperty<CableBusRenderState>("cable_bus_render_state", CableBusRenderState.class);
        NULL_CABLE_BUS = new NullCableBusContainer();
    }
    
    @SideOnly(Side.CLIENT)
    private static class DestroyFX extends ParticleDigging
    {
        DestroyFX(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final double xSpeedIn, final double ySpeedIn, final double zSpeedIn, final IBlockState state) {
            super(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn, state);
        }
    }
}
