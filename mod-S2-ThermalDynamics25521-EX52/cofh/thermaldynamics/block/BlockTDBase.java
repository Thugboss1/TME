// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.block;

import java.util.Iterator;
import cofh.core.util.CoreUtils;
import net.minecraft.entity.item.EntityItem;
import cofh.core.block.TileCore;
import cofh.thermaldynamics.duct.attachments.cover.Cover;
import cofh.thermaldynamics.duct.Attachment;
import net.minecraft.tileentity.TileEntity;
import java.util.Collection;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraft.world.IBlockAccess;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.RayTraceResult;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.core.util.helpers.ServerHelper;
import cofh.core.util.helpers.WrenchHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import cofh.core.util.RayTracer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.block.state.IBlockState;
import cofh.thermaldynamics.ThermalDynamics;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import cofh.core.block.BlockCoreTile;

public abstract class BlockTDBase extends BlockCoreTile
{
    protected BlockTDBase(final Material material) {
        super(material, "thermaldynamics");
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149647_a(ThermalDynamics.tabCommon);
    }
    
    public boolean addLandingEffects(final IBlockState state, final WorldServer worldObj, final BlockPos blockPosition, final IBlockState iblockstate, final EntityLivingBase entity, final int numberOfParticles) {
        return true;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final RayTraceResult traceResult = RayTracer.retraceBlock(world, player, pos);
        if (traceResult == null || traceResult.func_178782_a() != pos) {
            return false;
        }
        final PlayerInteractEvent event = (PlayerInteractEvent)new PlayerInteractEvent.RightClickBlock(player, hand, pos, side, traceResult.field_72307_f);
        if (MinecraftForge.EVENT_BUS.post((Event)event) || event.getResult() == Event.Result.DENY) {
            return false;
        }
        if (player.func_70093_af() && WrenchHelper.isHoldingUsableWrench(player, traceResult)) {
            if (ServerHelper.isServerWorld(world)) {
                this.dismantleBlock(world, pos, state, player, false);
                WrenchHelper.usedWrench(player, traceResult);
            }
            return true;
        }
        final TileGrid tile = (TileGrid)world.func_175625_s(pos);
        if (tile == null || tile.func_145837_r()) {
            return false;
        }
        if (WrenchHelper.isHoldingUsableWrench(player, traceResult)) {
            if (ServerHelper.isServerWorld(world)) {
                tile.onWrench(player, side);
            }
            WrenchHelper.usedWrench(player, traceResult);
            return true;
        }
        return tile.openGui(player);
    }
    
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        return this.field_149782_v;
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        return this.field_149781_w / 5.0f;
    }
    
    public ArrayList<ItemStack> dropDelegate(final NBTTagCompound nbt, final IBlockAccess world, final BlockPos pos, final int fortune) {
        final TileEntity tile = world.func_175625_s(pos);
        final IBlockState state = world.func_180495_p(pos);
        final int meta = state.func_177230_c().func_176201_c(state);
        final ArrayList<ItemStack> ret = new ArrayList<ItemStack>();
        if (state.func_177230_c() != this) {
            return ret;
        }
        final ItemStack dropBlock = (tile instanceof TileGrid) ? ((TileGrid)tile).getDrop() : new ItemStack((Block)this, 1, meta);
        if (nbt != null) {
            if (nbt.func_74764_b("Energy")) {
                nbt.func_82580_o("Energy");
            }
            if (!nbt.func_82582_d()) {
                dropBlock.func_77982_d(nbt);
            }
        }
        ret.add(dropBlock);
        if (tile instanceof TileGrid) {
            final TileGrid ductBase = (TileGrid)tile;
            final TileGrid.AttachmentData attachmentData = ductBase.attachmentData;
            if (attachmentData != null) {
                for (final Attachment attachment : attachmentData.attachments) {
                    if (attachment != null) {
                        ret.addAll(attachment.getDrops());
                    }
                }
                for (final Cover cover : attachmentData.covers) {
                    if (cover != null) {
                        ret.addAll(cover.getDrops());
                    }
                }
            }
            ductBase.dropAdditional(ret);
        }
        return ret;
    }
    
    public ArrayList<ItemStack> dismantleDelegate(final NBTTagCompound nbt, final World world, final BlockPos pos, final EntityPlayer player, final boolean returnDrops, final boolean simulate) {
        final TileEntity tile = world.func_175625_s(pos);
        final IBlockState state = world.func_180495_p(pos);
        final int meta = state.func_177230_c().func_176201_c(state);
        final ArrayList<ItemStack> ret = new ArrayList<ItemStack>();
        if (state.func_177230_c() != this) {
            return ret;
        }
        final ItemStack dropBlock = (tile instanceof TileGrid) ? ((TileGrid)tile).getDrop() : new ItemStack((Block)this, 1, meta);
        if (nbt != null) {
            if (nbt.func_74764_b("Energy")) {
                nbt.func_82580_o("Energy");
            }
            if (!nbt.func_82582_d()) {
                dropBlock.func_77982_d(nbt);
            }
        }
        ret.add(dropBlock);
        if (tile instanceof TileGrid) {
            final TileGrid ductBase = (TileGrid)tile;
            final TileGrid.AttachmentData attachmentData = ductBase.attachmentData;
            if (attachmentData != null) {
                for (final Attachment attachment : attachmentData.attachments) {
                    if (attachment != null) {
                        ret.addAll(attachment.getDrops());
                    }
                }
                for (final Cover cover : attachmentData.covers) {
                    if (cover != null) {
                        ret.addAll(cover.getDrops());
                    }
                }
            }
            ductBase.dropAdditional(ret);
        }
        if (!simulate) {
            if (tile instanceof TileCore) {
                ((TileCore)tile).blockDismantled();
            }
            world.func_175698_g(pos);
            if (!returnDrops) {
                for (final ItemStack stack : ret) {
                    final float f = 0.3f;
                    final double x2 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
                    final double y2 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
                    final double z2 = world.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
                    final EntityItem dropEntity = new EntityItem(world, pos.func_177958_n() + x2, pos.func_177956_o() + y2, pos.func_177952_p() + z2, stack);
                    dropEntity.func_174867_a(10);
                    world.func_72838_d((Entity)dropEntity);
                }
                if (player != null) {
                    CoreUtils.dismantleLog(player.func_70005_c_(), (Block)this, meta, pos);
                }
            }
        }
        return ret;
    }
}
