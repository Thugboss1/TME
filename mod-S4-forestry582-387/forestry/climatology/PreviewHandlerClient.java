// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology;

import java.util.Iterator;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.block.Block;
import java.util.HashSet;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Set;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import forestry.core.tiles.TileUtil;
import forestry.api.climate.ClimateCapabilities;
import forestry.api.climate.IClimateTransformer;
import forestry.climatology.items.ItemHabitatScreen;
import net.minecraft.util.EnumHand;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import forestry.core.utils.TickHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class PreviewHandlerClient
{
    private final TickHelper tickHelper;
    private final PreviewRenderer renderer;
    
    public PreviewHandlerClient() {
        this.tickHelper = new TickHelper();
        this.renderer = new PreviewRenderer();
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent tickEvent) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player == null) {
            return;
        }
        final World world = player.field_70170_p;
        this.tickHelper.onTick();
        if (this.tickHelper.updateOnInterval(100)) {
            final ItemStack stack = player.func_184586_b(EnumHand.MAIN_HAND);
            if (stack.func_190926_b() || stack.func_77973_b() != ModuleClimatology.getItems().habitatScreen || !ItemHabitatScreen.isValid(stack, player.field_70170_p) || !ItemHabitatScreen.isPreviewModeActive(stack)) {
                this.renderer.clearPreview();
                return;
            }
            final BlockPos currentPos = ItemHabitatScreen.getPosition(stack);
            if (currentPos == null || player.func_70011_f((double)currentPos.func_177958_n(), (double)currentPos.func_177956_o(), (double)currentPos.func_177952_p()) > 128.0) {
                this.renderer.clearPreview();
                return;
            }
            final IClimateTransformer transformer = TileUtil.getInterface(world, currentPos, ClimateCapabilities.CLIMATE_TRANSFORMER, null);
            if (transformer == null) {
                this.renderer.clearPreview();
                return;
            }
            this.renderer.updatePreview(currentPos, transformer.getRange(), transformer.isCircular());
        }
    }
    
    @SubscribeEvent
    public void worldUnloaded(final WorldEvent.Unload event) {
        this.renderer.clearPreview();
    }
    
    private class PreviewRenderer
    {
        private final Set<BlockPos> previewPositions;
        private final AxisAlignedBB boundingBox;
        private boolean addedToBus;
        @Nullable
        private BlockPos previewOrigin;
        private int range;
        private boolean circular;
        
        private PreviewRenderer() {
            this.previewPositions = new HashSet<BlockPos>();
            this.boundingBox = Block.field_185505_j.func_186664_h(0.125);
            this.addedToBus = false;
            this.previewOrigin = null;
            this.range = -1;
        }
        
        public void setPreview(final BlockPos centerPosition, final int range, final boolean circular) {
            this.previewPositions.clear();
            final BlockPos center = new BlockPos(0, 0, 0);
            for (int x = -range; x <= range; ++x) {
                for (int y = -range; y <= range; ++y) {
                    final BlockPos position = centerPosition.func_177982_a(x, 0, y);
                    boolean valid;
                    if (circular) {
                        final double distance = (double)Math.round(center.func_185332_f(x, 0, y));
                        valid = (distance <= range && distance > range - 1);
                    }
                    else {
                        valid = (x == -range || x == range || y == -range || y == range);
                    }
                    if (valid) {
                        this.previewPositions.add(position);
                    }
                }
            }
            this.previewOrigin = centerPosition;
            this.range = range;
            this.circular = circular;
            if (!this.addedToBus) {
                this.addedToBus = true;
                MinecraftForge.EVENT_BUS.register((Object)this);
            }
        }
        
        public boolean isPreviewOrigin(final BlockPos pos) {
            return pos.equals((Object)this.previewOrigin);
        }
        
        @Nullable
        public BlockPos getPreviewOrigin() {
            return this.previewOrigin;
        }
        
        public void updatePreview(final BlockPos centerPosition, final int range, final boolean circular) {
            if (centerPosition == this.previewOrigin || range != this.range || circular != this.circular) {
                this.setPreview(centerPosition, range, circular);
            }
        }
        
        public void clearPreview() {
            this.previewOrigin = null;
            this.circular = false;
            this.range = -1;
            this.previewPositions.clear();
            MinecraftForge.EVENT_BUS.unregister((Object)PreviewHandlerClient.this.renderer);
            this.addedToBus = false;
        }
        
        @SubscribeEvent
        public void onWorldRenderLast(final RenderWorldLastEvent event) {
            if (this.previewPositions.isEmpty()) {
                return;
            }
            final float partialTicks = event.getPartialTicks();
            final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            final double playerX = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
            final double playerY = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
            final double playerZ = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(-playerX, -playerY, -playerZ);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_187441_d(6.0f);
            GlStateManager.func_179090_x();
            for (final BlockPos position : this.previewPositions) {
                final AxisAlignedBB boundingBox = this.boundingBox.func_186670_a(position);
                RenderGlobal.func_189696_b(boundingBox, 0.75f, 0.5f, 0.0f, 0.45f);
            }
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
            GlStateManager.func_179121_F();
        }
    }
}
