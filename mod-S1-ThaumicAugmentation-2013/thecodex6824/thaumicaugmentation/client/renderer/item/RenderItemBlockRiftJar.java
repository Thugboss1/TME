// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.item;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.texture.TextureMap;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.client.Minecraft;
import java.util.concurrent.ExecutionException;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.client.renderer.GlStateManager;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import net.minecraft.client.renderer.block.model.IBakedModel;
import thecodex6824.thaumicaugmentation.api.util.FluxRiftReconstructor;
import net.minecraft.item.ItemStack;
import com.google.common.cache.Cache;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;

public class RenderItemBlockRiftJar extends TileEntityItemStackRenderer
{
    protected Cache<ItemStack, FluxRiftReconstructor> rifts;
    protected IBakedModel jar;
    
    public RenderItemBlockRiftJar() {
        this.rifts = (Cache<ItemStack, FluxRiftReconstructor>)CacheBuilder.newBuilder().concurrencyLevel(1).expireAfterAccess(3000L, TimeUnit.MILLISECONDS).maximumSize(250L).build();
    }
    
    public void func_179022_a(final ItemStack stack) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.5f, 0.25f, 0.5f);
        if (stack.func_77942_o()) {
            FluxRiftReconstructor rift = null;
            try {
                rift = (FluxRiftReconstructor)this.rifts.get((Object)stack, () -> new FluxRiftReconstructor(stack.func_77978_p().func_74762_e("seed"), stack.func_77978_p().func_74762_e("size")));
            }
            catch (final ExecutionException ex) {
                ThaumicAugmentation.getLogger().error("FluxRiftReconstructor somehow had an error: " + ex.getMessage());
                return;
            }
            int tess = 6;
            if (stack.func_82836_z() != null) {
                final Entity rv = (Entity)((Minecraft.func_71410_x().func_175606_aa() != null) ? Minecraft.func_71410_x().func_175606_aa() : Minecraft.func_71410_x().field_71439_g);
                final double dist = rv.func_174824_e(Minecraft.func_71410_x().func_184121_ak()).func_72436_e(stack.func_82836_z().func_174791_d());
                if (dist <= 4096.0) {
                    if (dist > 256.0) {
                        tess = 2;
                    }
                    else if (dist > 64.0) {
                        tess = 3;
                    }
                }
                else {
                    tess = 0;
                }
            }
            if (tess > 0) {
                GlStateManager.func_179094_E();
                final AxisAlignedBB box = rift.getBoundingBox();
                GlStateManager.func_179139_a(0.3125 / (Math.max(Math.abs(box.field_72340_a), Math.abs(box.field_72336_d)) + 0.075), 0.375 / (Math.max(Math.abs(box.field_72338_b), Math.abs(box.field_72337_e)) + 0.075), 0.3125 / (Math.max(Math.abs(box.field_72339_c), Math.abs(box.field_72334_f)) + 0.075));
                ThaumicAugmentation.proxy.getRenderHelper().renderFluxRift(rift, 0, Minecraft.func_71410_x().func_184121_ak(), tess, true);
                GlStateManager.func_179121_F();
            }
        }
        if (this.jar == null) {
            this.jar = Minecraft.func_71410_x().func_175602_ab().func_184389_a(TABlocks.RIFT_JAR.func_176223_P());
        }
        GlStateManager.func_179109_b(0.0f, 0.375f, 0.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179147_l();
        Minecraft.func_71410_x().func_175599_af().func_180454_a(stack, this.jar);
        GlStateManager.func_179121_F();
    }
}
