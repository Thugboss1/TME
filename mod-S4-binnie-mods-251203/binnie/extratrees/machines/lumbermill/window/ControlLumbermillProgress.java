// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.lumbermill.window;

import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.extratrees.core.ExtraTreeTexture;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.ItemModelMesher;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import org.lwjgl.opengl.GL11;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.Area;
import net.minecraft.world.World;
import binnie.extratrees.machines.lumbermill.recipes.LumbermillRecipeManager;
import net.minecraft.client.Minecraft;
import binnie.core.gui.renderer.RenderUtil;
import net.minecraft.item.ItemBlock;
import binnie.core.gui.minecraft.Window;
import binnie.core.api.gui.IPoint;
import binnie.core.api.gui.ITexture;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.CraftGUI;
import net.minecraft.client.renderer.GlStateManager;
import binnie.core.gui.minecraft.MinecraftGUI;
import binnie.core.gui.window.Panel;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.resource.textures.Texture;
import binnie.core.gui.minecraft.control.ControlProgressBase;

public class ControlLumbermillProgress extends ControlProgressBase
{
    private static final Texture SAW;
    private static final Texture SAW_2;
    private float oldProgress;
    private float animation;
    
    protected ControlLumbermillProgress(final IWidget parent, final int x, final int y) {
        super(parent, x, y, 66, 18);
        this.oldProgress = 0.0f;
        this.animation = 0.0f;
        new Panel(this, 0, 0, 66, 18, MinecraftGUI.PanelType.BLACK);
    }
    
    @Override
    public void onUpdateClient() {
        super.onUpdateClient();
        if (this.oldProgress != this.progress) {
            this.oldProgress = this.progress;
            this.animation += 5.0f;
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderForeground(final int guiWidth, final int guiHeight) {
        GlStateManager.func_179140_f();
        final int sawX = (int)(63.0f * this.progress);
        CraftGUI.RENDER.texture(ControlLumbermillProgress.SAW, new Point(sawX, -8 + Math.round(6.0f * (float)Math.sin(this.animation))));
        final ItemStack item = Window.get(this).getInventory().func_70301_a(0);
        if (item.func_190926_b()) {
            return;
        }
        GlStateManager.func_179140_f();
        Block block = null;
        if (item.func_77973_b() instanceof ItemBlock) {
            block = ((ItemBlock)item.func_77973_b()).func_179223_d();
        }
        if (block == null) {
            return;
        }
        final TextureAtlasSprite icon = this.getWoodSprite(item);
        for (int i = 0; i < 4; ++i) {
            RenderUtil.drawSprite(new Point(1 + i * 16, 1), icon);
        }
        final ItemStack result = LumbermillRecipeManager.getPlankProduct(item, (World)Minecraft.func_71410_x().field_71441_e);
        if (result.func_190926_b()) {
            return;
        }
        Block block2 = null;
        if (result.func_77973_b() instanceof ItemBlock) {
            block2 = ((ItemBlock)result.func_77973_b()).func_179223_d();
        }
        if (block2 == null) {
            return;
        }
        final TextureAtlasSprite sprite = this.getWoodSprite(result);
        final IPoint pos = this.getAbsolutePosition();
        CraftGUI.RENDER.limitArea(new Area(pos.add(Point.ZERO), new Point(Math.round(this.progress * 64.0f) + 2, 18)), guiWidth, guiHeight);
        GL11.glEnable(3089);
        for (int j = 0; j < 4; ++j) {
            RenderUtil.drawSprite(new Point(1 + j * 16, 1), sprite);
        }
        GL11.glDisable(3089);
        CraftGUI.RENDER.texture(ControlLumbermillProgress.SAW, new Point(sawX, -8 + Math.round(6.0f * (float)Math.sin(this.animation))));
        CraftGUI.RENDER.texture(ControlLumbermillProgress.SAW_2, new Point(sawX + 2, -8 + Math.round(6.0f * (float)Math.sin(this.animation))));
    }
    
    @SideOnly(Side.CLIENT)
    private TextureAtlasSprite getWoodSprite(final ItemStack stack) {
        final Minecraft mc = Minecraft.func_71410_x();
        final RenderItem renderItem = Minecraft.func_71410_x().func_175599_af();
        final ItemModelMesher modelMesher = renderItem.func_175037_a();
        final IBakedModel model = modelMesher.func_178089_a(stack);
        final TextureAtlasSprite sprite = model.func_177554_e();
        if (sprite == mc.func_147117_R().func_174944_f()) {
            return this.getWoodSprite(new ItemStack(Blocks.field_150364_r));
        }
        return sprite;
    }
    
    static {
        SAW = new StandardTexture(0, 0, 6, 32, ExtraTreeTexture.GUI);
        SAW_2 = new StandardTexture(2, 0, 4, 32, ExtraTreeTexture.GUI);
    }
}
