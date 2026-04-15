// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite.renders;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockChest;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import java.util.Collection;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import com.chocohead.gravisuite.items.ItemAdvancedDrill;
import com.chocohead.gravisuite.GS_Items;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraftforge.common.MinecraftForge;
import ic2.core.util.ReflectionUtil;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.IResourceManagerReloadListener;

@SideOnly(Side.CLIENT)
public final class PrettyUtil implements IResourceManagerReloadListener
{
    public static final TextureAtlasSprite[] DESTROY_BLOCK_ICONS;
    public static final Minecraft mc;
    private static final Field CUR_BLOCK_DAMAGE_MP;
    
    private static Field getCBDMP() {
        final Field field = ReflectionUtil.getField((Class)PlayerControllerMP.class, new String[] { "e", "field_78770_f", "curBlockDamageMP" });
        if (field == null) {
            throw new RuntimeException("Cannot find curBlockDamageMP!");
        }
        return field;
    }
    
    public PrettyUtil() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        final IResourceManager resourceManager = PrettyUtil.mc.func_110442_L();
        if (resourceManager instanceof IReloadableResourceManager) {
            ((IReloadableResourceManager)resourceManager).func_110542_a((IResourceManagerReloadListener)this);
            return;
        }
        throw new IllegalStateException("ResourceManager is not reloadable?!");
    }
    
    public void func_110549_a(final IResourceManager resourceManager) {
        final TextureMap texturemap = PrettyUtil.mc.func_147117_R();
        for (byte icon = 0; icon < PrettyUtil.DESTROY_BLOCK_ICONS.length; ++icon) {
            PrettyUtil.DESTROY_BLOCK_ICONS[icon] = texturemap.func_110572_b("minecraft:blocks/destroy_stage_" + icon);
        }
    }
    
    @SubscribeEvent
    public void renderAdditionalBlockBounds(final DrawBlockHighlightEvent event) {
        if (event.getSubID() == 0 && event.getTarget().field_72313_a == RayTraceResult.Type.BLOCK) {
            final EntityPlayer player = event.getPlayer();
            final ItemStack stack = player.func_184586_b(EnumHand.MAIN_HAND);
            if (stack != null && stack.func_77973_b() == GS_Items.ADVANCED_DRILL.getInstance() && ItemAdvancedDrill.readDrillMode(stack) == ItemAdvancedDrill.DrillMode.BIG_HOLES) {
                drawAdditionalBlockbreak(event.getContext(), player, event.getPartialTicks(), ItemAdvancedDrill.getBrokenBlocks(player, event.getTarget()));
            }
        }
    }
    
    public static void drawAdditionalBlockbreak(final RenderGlobal context, final EntityPlayer player, final float partialTicks, final Collection<BlockPos> blocks) {
        for (final BlockPos pos : blocks) {
            context.func_72731_b(player, new RayTraceResult(new Vec3d(0.0, 0.0, 0.0), (EnumFacing)null, pos), 0, partialTicks);
        }
        if (PrettyUtil.mc.field_71442_b.func_181040_m()) {
            drawBlockDamageTexture((Entity)player, blocks, partialTicks);
        }
    }
    
    private static float get_curBlockDamageMP(final PlayerControllerMP controller) {
        try {
            return PrettyUtil.CUR_BLOCK_DAMAGE_MP.getFloat(controller);
        }
        catch (final IllegalArgumentException e) {
            throw new RuntimeException("curBlockDamageMP is not a float?! Turns out it was a " + PrettyUtil.CUR_BLOCK_DAMAGE_MP.getType(), e);
        }
        catch (final IllegalAccessException e2) {
            throw new RuntimeException("One job...", e2);
        }
    }
    
    public static void drawBlockDamageTexture(final Entity entity, final Collection<BlockPos> blocks, final float partialTicks) {
        final double x = entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * partialTicks;
        final double y = entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * partialTicks;
        final double z = entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * partialTicks;
        final int progress = (int)(get_curBlockDamageMP(PrettyUtil.mc.field_71442_b) * 10.0f) - 1;
        if (progress < 0) {
            return;
        }
        final TextureAtlasSprite sprite = PrettyUtil.DESTROY_BLOCK_ICONS[progress];
        PrettyUtil.mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179120_a(774, 768, 1, 0);
        GlStateManager.func_179147_l();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.5f);
        GlStateManager.func_179136_a(-3.0f, -3.0f);
        GlStateManager.func_179088_q();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179141_d();
        GlStateManager.func_179094_E();
        final BufferBuilder worldRenderer = Tessellator.func_178181_a().func_178180_c();
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        worldRenderer.func_178969_c(-x, -y, -z);
        final World world = entity.field_70170_p;
        for (final BlockPos pos : blocks) {
            final IBlockState state = world.func_180495_p(pos);
            if (state.func_185904_a() != Material.field_151579_a) {
                final Block block = state.func_177230_c();
                boolean hasBreak = block instanceof BlockChest || block instanceof BlockEnderChest || block instanceof BlockSign || block instanceof BlockSkull;
                if (!hasBreak) {
                    final TileEntity te = world.func_175625_s(pos);
                    hasBreak = (te != null && te.canRenderBreaking());
                }
                if (hasBreak) {
                    continue;
                }
                PrettyUtil.mc.func_175602_ab().func_175020_a(state, pos, sprite, (IBlockAccess)world);
            }
        }
        Tessellator.func_178181_a().func_78381_a();
        worldRenderer.func_178969_c(0.0, 0.0, 0.0);
        GlStateManager.func_179118_c();
        GlStateManager.func_179136_a(0.0f, 0.0f);
        GlStateManager.func_179113_r();
        GlStateManager.func_179141_d();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179121_F();
    }
    
    static {
        DESTROY_BLOCK_ICONS = new TextureAtlasSprite[10];
        mc = Minecraft.func_71410_x();
        CUR_BLOCK_DAMAGE_MP = getCBDMP();
    }
}
