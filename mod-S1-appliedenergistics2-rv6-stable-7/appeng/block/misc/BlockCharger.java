// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.misc;

import org.apache.commons.lang3.tuple.ImmutablePair;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import appeng.client.render.tesr.ModularTESR;
import java.util.function.Function;
import appeng.client.render.renderable.ItemRenderable;
import appeng.client.render.renderable.Renderable;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import java.util.List;
import java.util.Collections;
import appeng.api.util.AEAxisAlignedBB;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.tile.AEBaseTile;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.Minecraft;
import appeng.client.render.effects.LightningFX;
import appeng.core.AppEng;
import appeng.api.AEApi;
import appeng.core.AEConfig;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import appeng.tile.misc.TileCharger;
import appeng.util.Platform;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import appeng.helpers.ICustomCollision;
import appeng.block.AEBaseTileBlock;

public class BlockCharger extends AEBaseTileBlock implements ICustomCollision
{
    public BlockCharger() {
        super(Material.field_151573_f);
        this.func_149713_g(2);
        this.setFullSize(this.setOpaque(false));
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer player, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            return false;
        }
        if (Platform.isServer()) {
            final TileCharger tc = this.getTileEntity((IBlockAccess)w, pos);
            if (tc != null) {
                tc.activate(player);
            }
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World w, final BlockPos pos, final Random r) {
        if (!AEConfig.instance().isEnableEffects()) {
            return;
        }
        if (r.nextFloat() < 0.98) {
            return;
        }
        final AEBaseTile tile = this.getTileEntity((IBlockAccess)w, pos);
        if (tile instanceof TileCharger) {
            final TileCharger tc = (TileCharger)tile;
            if (AEApi.instance().definitions().materials().certusQuartzCrystalCharged().isSameAs(tc.getInternalInventory().getStackInSlot(0))) {
                final double xOff = 0.0;
                final double yOff = 0.0;
                final double zOff = 0.0;
                for (int bolts = 0; bolts < 3; ++bolts) {
                    if (AppEng.proxy.shouldAddParticles(r)) {
                        final LightningFX fx = new LightningFX(w, 0.5 + pos.func_177958_n(), 0.5 + pos.func_177956_o(), 0.5 + pos.func_177952_p(), 0.0, 0.0, 0.0);
                        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)fx);
                    }
                }
            }
        }
    }
    
    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final World w, final BlockPos pos, final Entity thePlayer, final boolean b) {
        final TileCharger tile = this.getTileEntity((IBlockAccess)w, pos);
        if (tile != null) {
            final double twoPixels = 0.125;
            final EnumFacing up = tile.getUp();
            final EnumFacing forward = tile.getForward();
            final AEAxisAlignedBB bb = new AEAxisAlignedBB(0.125, 0.125, 0.125, 0.875, 0.875, 0.875);
            if (up.func_82601_c() != 0) {
                bb.minX = 0.0;
                bb.maxX = 1.0;
            }
            if (up.func_96559_d() != 0) {
                bb.minY = 0.0;
                bb.maxY = 1.0;
            }
            if (up.func_82599_e() != 0) {
                bb.minZ = 0.0;
                bb.maxZ = 1.0;
            }
            switch (forward) {
                case DOWN: {
                    bb.maxY = 1.0;
                    break;
                }
                case UP: {
                    bb.minY = 0.0;
                    break;
                }
                case NORTH: {
                    bb.maxZ = 1.0;
                    break;
                }
                case SOUTH: {
                    bb.minZ = 0.0;
                    break;
                }
                case EAST: {
                    bb.minX = 0.0;
                    break;
                }
                case WEST: {
                    bb.maxX = 1.0;
                    break;
                }
            }
            return Collections.singletonList(bb.getBoundingBox());
        }
        return Collections.singletonList(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));
    }
    
    @Override
    public void addCollidingBlockToList(final World w, final BlockPos pos, final AxisAlignedBB bb, final List<AxisAlignedBB> out, final Entity e) {
        out.add(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));
    }
    
    @SideOnly(Side.CLIENT)
    public static TileEntitySpecialRenderer<TileCharger> createTesr() {
        return new ModularTESR<TileCharger>(new Renderable[] { new ItemRenderable(BlockCharger::getRenderedItem) });
    }
    
    @SideOnly(Side.CLIENT)
    private static Pair<ItemStack, Matrix4f> getRenderedItem(final TileCharger tile) {
        final Matrix4f transform = new Matrix4f();
        transform.translate(new Vector3f(0.5f, 0.4f, 0.5f));
        return (Pair<ItemStack, Matrix4f>)new ImmutablePair((Object)tile.getInternalInventory().getStackInSlot(0), (Object)transform);
    }
}
