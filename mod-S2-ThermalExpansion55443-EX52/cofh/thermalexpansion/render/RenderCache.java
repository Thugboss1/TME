// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render;

import net.minecraft.init.Items;
import cofh.core.util.helpers.RenderHelper;
import net.minecraft.tileentity.TileEntity;
import cofh.core.render.RenderUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import cofh.thermalfoundation.item.ItemSecurity;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.block.storage.TileCache;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderCache extends TileEntitySpecialRenderer<TileCache>
{
    public static final RenderCache INSTANCE;
    private static ItemStack lock;
    
    public static void initialize() {
        RenderCache.lock = ItemSecurity.lock.func_77946_l();
    }
    
    public void render(final TileCache tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (tile.getStoredInstance().func_190926_b()) {
            return;
        }
        if (tile.isLocked()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179094_E();
            switch (tile.getFacing()) {
                case 2: {
                    GlStateManager.func_179137_b(x + 0.1875, y + 0.1875, z + 0.29296875);
                    break;
                }
                case 3: {
                    GlStateManager.func_179137_b(x + 0.8125, y + 0.1875, z + 1.0 - 0.29296875);
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 4: {
                    GlStateManager.func_179137_b(x + 0.29296875, y + 0.1875, z + 0.8125);
                    GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 5: {
                    GlStateManager.func_179137_b(x + 1.0 - 0.29296875, y + 0.1875, z + 0.1875);
                    GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
            }
            GlStateManager.func_179139_a(0.0078125, 0.0078125, -0.001953125);
            GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            RenderUtils.setupLight((TileEntity)tile, EnumFacing.field_82609_l[tile.getFacing()]);
            RenderHelper.enableGUIStandardItemLighting();
            RenderHelper.renderItem().func_180450_b(RenderCache.lock, 0, 0);
            GlStateManager.func_179141_d();
            GlStateManager.func_179092_a(516, 0.1f);
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179121_F();
            RenderHelper.enableStandardItemLighting();
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179094_E();
        RenderUtils.renderItemOnBlockSide((TileEntity)tile, tile.getStoredInstance(), tile.getFacing(), x, y, z);
        GlStateManager.func_179121_F();
    }
    
    static {
        INSTANCE = new RenderCache();
        RenderCache.lock = new ItemStack(Items.field_151045_i);
    }
}
