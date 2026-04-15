// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.renderer.blocks;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.model.blocks.ModelMailboxWow;
import noppes.npcs.client.model.blocks.ModelMailboxUS;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class BlockMailboxRenderer extends TileEntitySpecialRenderer
{
    private final ModelMailboxUS model;
    private final ModelMailboxWow model2;
    private static final ResourceLocation text1;
    private static final ResourceLocation text2;
    private static final ResourceLocation text3;
    private int type;
    
    public BlockMailboxRenderer(final int i) {
        this.model = new ModelMailboxUS();
        this.model2 = new ModelMailboxWow();
        this.type = i;
    }
    
    public void func_192841_a(final TileEntity te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        int meta = 0;
        int type = this.type;
        if (te != null && te.func_174877_v() != BlockPos.field_177992_a) {
            meta = (te.func_145832_p() | 0x4);
            type = te.func_145832_p() >> 2;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179145_e();
        GlStateManager.func_179084_k();
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 1.5f, (float)z + 0.5f);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b((float)(90 * meta), 0.0f, 1.0f, 0.0f);
        if (type == 0) {
            this.func_147499_a(BlockMailboxRenderer.text1);
            this.model.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        }
        if (type == 1) {
            this.func_147499_a(BlockMailboxRenderer.text2);
            this.model2.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        }
        if (type == 2) {
            this.func_147499_a(BlockMailboxRenderer.text3);
            this.model2.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        }
        GlStateManager.func_179121_F();
    }
    
    static {
        text1 = new ResourceLocation("customnpcs", "textures/models/mailbox1.png");
        text2 = new ResourceLocation("customnpcs", "textures/models/mailbox2.png");
        text3 = new ResourceLocation("customnpcs", "textures/models/mailbox3.png");
    }
}
