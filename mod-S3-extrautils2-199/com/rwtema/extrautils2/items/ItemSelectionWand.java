// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.rwtema.extrautils2.utils.helpers.SideHelper;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import java.util.ListIterator;
import java.util.Set;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import java.util.ArrayList;
import com.rwtema.extrautils2.utils.PositionPool;
import java.util.LinkedList;
import java.util.Collection;
import java.util.HashSet;
import net.minecraft.util.math.Vec3i;
import java.util.LinkedHashSet;
import com.rwtema.extrautils2.ExtraUtils2;
import java.util.EnumSet;
import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.MinecraftForge;
import com.rwtema.extrautils2.backend.XUItemFlat;

public abstract class ItemSelectionWand extends XUItemFlat
{
    static double[][][] edgeLines;
    public final String texture;
    public final String name;
    public final int range;
    public final float[] col;
    
    public ItemSelectionWand(final String texture, final String name, final float[] col, final int range) {
        this.texture = texture;
        this.name = name;
        this.col = col;
        this.range = range;
        this.func_77625_d(1);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public int getMaxMetadata() {
        return 0;
    }
    
    public List<BlockPos> getPotentialBlocks(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final int maxBlocks, final ItemStack pickBlock1, final IBlockState blockState, final Block block) {
        if (pos.func_177956_o() >= 255 || pos.func_177956_o() < 0 || world.func_175623_d(pos) || (!world.field_72995_K && !PlayerHelper.isPlayerReal(player))) {
            return (List<BlockPos>)ImmutableList.of();
        }
        if (StackHelper.isNull(pickBlock1)) {
            return (List<BlockPos>)ImmutableList.of();
        }
        if (this.initialCheck(world, pos, side, pickBlock1, blockState)) {
            return (List<BlockPos>)ImmutableList.of();
        }
        final int data = block.func_180651_a(blockState);
        final boolean grassBlock = block == Blocks.field_150349_c || block == Blocks.field_150391_bh;
        final int numBlocks = this.getNumBlocks(player, maxBlocks, pickBlock1, grassBlock);
        if (numBlocks == 0) {
            return (List<BlockPos>)ImmutableList.of();
        }
        final EnumSet<EnumFacing> dirs2Search = EnumSet.allOf(EnumFacing.class);
        dirs2Search.remove(side);
        dirs2Search.remove(side.func_176734_d());
        final boolean sneaking = player.func_70093_af();
        if (ExtraUtils2.proxy.isAltSneaking(player)) {
            if (side.func_96559_d() != 0) {
                final EnumFacing horizontalFacing = player.func_174811_aO().func_176746_e();
                dirs2Search.remove(horizontalFacing);
                dirs2Search.remove(horizontalFacing.func_176734_d());
            }
            else {
                dirs2Search.remove(EnumFacing.WEST);
                dirs2Search.remove(EnumFacing.EAST);
                dirs2Search.remove(EnumFacing.SOUTH);
                dirs2Search.remove(EnumFacing.NORTH);
            }
        }
        else if (sneaking) {
            if (side.func_96559_d() != 0) {
                final EnumFacing horizontalFacing = player.func_174811_aO();
                dirs2Search.remove(horizontalFacing);
                dirs2Search.remove(horizontalFacing.func_176734_d());
            }
            else {
                dirs2Search.remove(EnumFacing.DOWN);
                dirs2Search.remove(EnumFacing.UP);
            }
        }
        if (dirs2Search.isEmpty()) {
            return (List<BlockPos>)ImmutableList.of();
        }
        final LinkedHashSet<Vec3i> vecs = new LinkedHashSet<Vec3i>();
        for (final EnumFacing enumFacing : dirs2Search) {
            vecs.add((Vec3i)BlockPos.field_177992_a.func_177972_a(enumFacing));
        }
        for (final EnumFacing enumFacing : dirs2Search) {
            for (final EnumFacing otherEnumFacing : dirs2Search) {
                final BlockPos offset = BlockPos.field_177992_a.func_177972_a(enumFacing).func_177972_a(otherEnumFacing);
                if (Math.abs(offset.func_177958_n()) < 2 && Math.abs(offset.func_177956_o()) < 2 && Math.abs(offset.func_177952_p()) < 2) {
                    vecs.add((Vec3i)offset);
                }
            }
        }
        final HashSet<IBlockState> states = new HashSet<IBlockState>();
        states.add(blockState);
        for (final IBlockState otherState : block.func_176194_O().func_177619_a()) {
            if (block.func_180651_a(otherState) == data) {
                states.add(otherState);
            }
        }
        if (grassBlock) {
            states.addAll((Collection<?>)Blocks.field_150346_d.func_176194_O().func_177619_a());
        }
        else if (block == Blocks.field_150346_d) {
            states.addAll((Collection<?>)Blocks.field_150349_c.func_176194_O().func_177619_a());
            states.addAll((Collection<?>)Blocks.field_150391_bh.func_176194_O().func_177619_a());
        }
        final LinkedList<BlockPos> queue = new LinkedList<BlockPos>();
        final Set<BlockPos> checkedBlocks = new HashSet<BlockPos>(numBlocks);
        queue.add(pos);
        checkedBlocks.add(pos);
        final PositionPool pool = new PositionPool();
        final List<BlockPos> blocks = new ArrayList<BlockPos>();
        BlockPos p;
        while ((p = queue.poll()) != null && blocks.size() < numBlocks) {
            if (!states.contains(world.func_180495_p(p))) {
                continue;
            }
            if (!this.checkAndAddBlocks(player, world, side, pickBlock1, block, blockState, pool, p, blocks)) {
                continue;
            }
        Label_0763:
            for (final Vec3i offset2 : vecs) {
                final BlockPos p2 = pool.add(p, offset2);
                if (!checkedBlocks.contains(p2)) {
                    checkedBlocks.add(p2);
                    final int d = Math.max(Math.max(Math.abs(p2.func_177958_n() - pos.func_177958_n()), Math.abs(p2.func_177956_o() - pos.func_177956_o())), Math.abs(p2.func_177952_p() - pos.func_177952_p()));
                    final ListIterator<BlockPos> listIterator = queue.listIterator();
                    while (listIterator.hasNext()) {
                        final BlockPos next = listIterator.next();
                        final int d2 = Math.max(Math.max(Math.abs(next.func_177958_n() - pos.func_177958_n()), Math.abs(next.func_177956_o() - pos.func_177956_o())), Math.abs(next.func_177952_p() - pos.func_177952_p()));
                        if (d2 >= d) {
                            listIterator.add(p2);
                            continue Label_0763;
                        }
                    }
                    queue.add(p2);
                }
            }
        }
        return blocks;
    }
    
    protected abstract boolean initialCheck(final World p0, final BlockPos p1, final EnumFacing p2, final ItemStack p3, final IBlockState p4);
    
    protected abstract int getNumBlocks(final EntityPlayer p0, final int p1, final ItemStack p2, final boolean p3);
    
    protected abstract boolean checkAndAddBlocks(final EntityPlayer p0, final World p1, final EnumFacing p2, final ItemStack p3, final Block p4, final IBlockState p5, final PositionPool p6, final BlockPos p7, final List<BlockPos> p8);
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getRenderLayers(@Nullable final ItemStack itemStack) {
        return 2;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean renderLayerIn3D(final ItemStack stack, final int renderPass) {
        return renderPass == 0;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        Textures.register(this.texture + "0");
        Textures.register(this.texture + "1");
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getTexture(@Nullable final ItemStack itemStack, final int renderPass) {
        return this.texture + renderPass;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean renderAsTool() {
        return true;
    }
    
    public ItemStack getStack(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        final Item item = Item.func_150898_a(block);
        if (item == StackHelper.nullItem()) {
            return StackHelper.empty();
        }
        return new ItemStack(item, 1, block.func_180651_a(state));
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void drawSelection(final DrawBlockHighlightEvent event) {
        final ItemStack currentItem = event.getPlayer().func_184614_ca();
        final RayTraceResult target = event.getTarget();
        if (StackHelper.isNull(currentItem) || currentItem.func_77973_b() != this || target.field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        event.setCanceled(true);
        final BlockPos blockPos = target.func_178782_a();
        final EntityPlayer player = event.getPlayer();
        final IBlockState blockState = player.field_70170_p.func_180495_p(blockPos);
        final Block block = blockState.func_177230_c();
        if (block == Blocks.field_150350_a) {
            return;
        }
        final ItemStack pickBlock = this.getStack(player.field_70170_p, blockPos);
        final List<BlockPos> potentialBlocks = this.getPotentialBlocks(player, player.field_70170_p, blockPos, target.field_178784_b, this.range, pickBlock, blockState, block);
        if (potentialBlocks.isEmpty()) {
            return;
        }
        final LinkedHashSet<BlockPos> posSet = new LinkedHashSet<BlockPos>(potentialBlocks);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179090_x();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179097_i();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final IVertexBuffer worldrenderer = IVertexBuffer.getVertexBuffer(tessellator);
        final float scale = 0.52f;
        final float partialTicks = event.getPartialTicks();
        final double d0 = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
        final double d2 = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
        final double d3 = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
        final PositionPool pool = new PositionPool();
        int prevType = -1;
        final EnumFacing[][] edges1 = SideHelper.edges;
        for (int i = 0; i < edges1.length; ++i) {
            final EnumFacing[] edges2 = edges1[i];
            final double[][] line = ItemSelectionWand.edgeLines[i];
            for (final BlockPos pos : posSet) {
                final BlockPos o1 = pool.offset(pos, edges2[0]);
                final boolean a = posSet.contains(o1);
                final boolean b = posSet.contains(pool.offset(pos, edges2[1]));
                int type;
                if (a && b) {
                    if (posSet.contains(pool.offset(o1, edges2[1]))) {
                        continue;
                    }
                    type = 1;
                }
                else if (!a && !b) {
                    type = 1;
                }
                else {
                    type = 2;
                }
                if (type != prevType) {
                    if (prevType != -1) {
                        tessellator.func_78381_a();
                    }
                    worldrenderer.begin(1, DefaultVertexFormats.field_181705_e);
                    if (type == 1) {
                        GlStateManager.func_179131_c(this.col[0], this.col[1], this.col[2], 0.8f);
                        GL11.glLineWidth(4.0f);
                    }
                    else {
                        GlStateManager.func_179131_c(this.col[0], this.col[1], this.col[2], 0.1f);
                        GL11.glLineWidth(2.0f);
                    }
                    prevType = type;
                }
                for (final double[] vec : line) {
                    worldrenderer.pos(pos.func_177958_n() - d0 + vec[0], pos.func_177956_o() - d2 + vec[1], pos.func_177952_p() - d3 + vec[2]).endVertex();
                }
            }
        }
        if (prevType != -1) {
            tessellator.func_78381_a();
        }
        GlStateManager.func_179126_j();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }
    
    static {
        final float offset = 0.50097656f;
        ItemSelectionWand.edgeLines = new double[12][2][3];
        for (int i = 0; i < SideHelper.edges.length; ++i) {
            final EnumFacing[] edge = SideHelper.edges[i];
            final EnumFacing a = edge[0];
            final EnumFacing b = edge[1];
            final EnumFacing c = edge[2];
            ItemSelectionWand.edgeLines[i] = new double[][] { { 0.5f + (a.func_82601_c() + b.func_82601_c() + c.func_82601_c()) * offset, 0.5f + (a.func_96559_d() + b.func_96559_d() + c.func_96559_d()) * offset, 0.5f + (a.func_82599_e() + b.func_82599_e() + c.func_82599_e()) * offset }, { 0.5f + (a.func_82601_c() + b.func_82601_c() - c.func_82601_c()) * offset, 0.5f + (a.func_96559_d() + b.func_96559_d() - c.func_96559_d()) * offset, 0.5f + (a.func_82599_e() + b.func_82599_e() - c.func_82599_e()) * offset } };
        }
    }
}
