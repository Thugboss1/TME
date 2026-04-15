// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.client.scanning;

import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import li.cil.scannable.api.Icons;
import net.minecraft.client.renderer.GlStateManager;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3i;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import li.cil.scannable.common.network.message.MessageStructureRequest;
import net.minecraft.util.math.BlockPos;
import li.cil.scannable.common.network.Network;
import li.cil.scannable.api.scanning.ScanResult;
import java.util.function.Consumer;
import java.util.Iterator;
import li.cil.scannable.common.item.ItemScannerModuleStructure;
import net.minecraft.util.math.Vec3d;
import java.util.Collection;
import li.cil.scannable.common.config.Settings;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import li.cil.scannable.api.prefab.AbstractScanResultProvider;

public final class ScanResultProviderStructure extends AbstractScanResultProvider
{
    public static final ScanResultProviderStructure INSTANCE;
    private static final StructureLocation[] EMPTY;
    private boolean hideExplored;
    private int requestDelay;
    private State state;
    private StructureLocation[] structures;
    
    public ScanResultProviderStructure() {
        this.structures = ScanResultProviderStructure.EMPTY;
    }
    
    public void setStructures(final StructureLocation[] structures) {
        if (this.state != State.WAIT_RESPONSE) {
            return;
        }
        this.structures = structures;
        this.state = State.WAIT_RESULT;
    }
    
    @Override
    public int getEnergyCost(final EntityPlayer player, final ItemStack module) {
        return Settings.getEnergyCostModuleStructure();
    }
    
    @Override
    public void initialize(final EntityPlayer player, final Collection<ItemStack> modules, final Vec3d center, final float radius, final int scanTicks) {
        super.initialize(player, modules, center, radius * 5.0f, scanTicks);
        this.hideExplored = false;
        for (final ItemStack module : modules) {
            this.hideExplored |= ItemScannerModuleStructure.hideExplored(module);
        }
        this.requestDelay = scanTicks / 4;
        this.state = State.WAIT_REQUEST;
        this.structures = ScanResultProviderStructure.EMPTY;
    }
    
    @Override
    public void computeScanResults(final Consumer<ScanResult> callback) {
        switch (this.state) {
            case WAIT_REQUEST: {
                if (this.requestDelay-- > 0) {
                    return;
                }
                Network.INSTANCE.getWrapper().sendToServer((IMessage)new MessageStructureRequest(this.player.func_130014_f_(), new BlockPos(this.center), this.radius, this.hideExplored));
                this.state = State.WAIT_RESPONSE;
                break;
            }
            case WAIT_RESULT: {
                final float renderDistance = (float)(Minecraft.func_71410_x().field_71474_y.field_151451_c * 16);
                final float sqRenderDistance = renderDistance * renderDistance;
                for (final StructureLocation structure : this.structures) {
                    final Vec3d structureCenter = new Vec3d((Vec3i)structure.pos);
                    final Vec3d toStructure = structureCenter.func_178788_d(this.center);
                    if (toStructure.func_189985_c() > sqRenderDistance) {
                        final Vec3d clippedPos = this.center.func_178787_e(toStructure.func_72432_b().func_186678_a((double)(renderDistance - 4.0f)));
                        callback.accept(new ScanResultStructure(structure, clippedPos));
                    }
                    else {
                        callback.accept(new ScanResultStructure(structure, structureCenter));
                    }
                }
                this.structures = ScanResultProviderStructure.EMPTY;
                this.state = State.COMPLETE;
                break;
            }
        }
    }
    
    @Override
    public void render(final Entity entity, final List<ScanResult> results, final float partialTicks) {
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        final double posX = entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * partialTicks;
        final double posY = entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * partialTicks;
        final double posZ = entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * partialTicks;
        final float yaw = entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * partialTicks;
        final float pitch = entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks;
        final Vec3d lookVec = entity.func_70676_i(partialTicks).func_72432_b();
        final Vec3d viewerEyes = entity.func_174824_e(partialTicks);
        final boolean showDistance = entity.func_70093_af();
        final float renderDistance = (float)(Minecraft.func_71410_x().field_71474_y.field_151451_c * 16);
        final float sqRenderDistance = renderDistance * renderDistance;
        for (final ScanResult result : results) {
            final ScanResultStructure resultStructure = (ScanResultStructure)result;
            final Vec3d structureCenter = new Vec3d(resultStructure.structure.pos.func_177958_n() + 0.5, resultStructure.structure.pos.func_177956_o() + 0.5, resultStructure.structure.pos.func_177952_p() + 0.5);
            final Vec3d toStructure = structureCenter.func_178788_d(viewerEyes);
            Vec3d resultPos;
            if (toStructure.func_189985_c() > sqRenderDistance) {
                resultPos = viewerEyes.func_178787_e(toStructure.func_72432_b().func_186678_a((double)(renderDistance / 2.0f)));
            }
            else {
                resultPos = structureCenter;
            }
            final String name = resultStructure.structure.name;
            final ResourceLocation icon = Icons.INFO;
            final float distance = showDistance ? ((float)structureCenter.func_178788_d(viewerEyes).func_72433_c()) : 0.0f;
            AbstractScanResultProvider.renderIconLabel(posX, posY, posZ, yaw, pitch, lookVec, viewerEyes, distance, resultPos, icon, name);
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179126_j();
        GlStateManager.func_179145_e();
    }
    
    @Override
    public void reset() {
        super.reset();
        this.requestDelay = 0;
        this.state = State.WAIT_REQUEST;
        this.structures = ScanResultProviderStructure.EMPTY;
    }
    
    static {
        INSTANCE = new ScanResultProviderStructure();
        EMPTY = new StructureLocation[0];
    }
    
    public static final class StructureLocation
    {
        public final String name;
        public final BlockPos pos;
        
        public StructureLocation(final String name, final BlockPos pos) {
            this.name = name;
            this.pos = pos;
        }
    }
    
    private enum State
    {
        WAIT_REQUEST, 
        WAIT_RESPONSE, 
        WAIT_RESULT, 
        COMPLETE;
    }
    
    private static final class ScanResultStructure implements ScanResult
    {
        private final StructureLocation structure;
        private final Vec3d center;
        private final AxisAlignedBB bounds;
        
        ScanResultStructure(final StructureLocation structure, final Vec3d renderCenter) {
            this.structure = structure;
            this.center = renderCenter;
            this.bounds = new AxisAlignedBB(new BlockPos(renderCenter)).func_72314_b(8.0, 8.0, 8.0);
        }
        
        @Override
        public Vec3d getPosition() {
            return this.center;
        }
        
        @Nullable
        @Override
        public AxisAlignedBB getRenderBounds() {
            return this.bounds;
        }
    }
}
