// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.MathHelper;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.EntityEntry;
import java.lang.reflect.Constructor;
import net.minecraft.entity.Entity;
import vazkii.botania.api.lexicon.LexiconPage;

public class PageEntity extends LexiconPage
{
    Entity dummyEntity;
    int relativeMouseX;
    int relativeMouseY;
    boolean tooltipEntity;
    final int size;
    private Constructor<? extends Entity> entityConstructor;
    
    public PageEntity(final String unlocalizedName, final String entity, final int size) {
        super(unlocalizedName);
        final Class<? extends Entity> entityClass = ((EntityEntry)ForgeRegistries.ENTITIES.getValue(new ResourceLocation(entity))).getEntityClass();
        this.size = size;
        try {
            this.entityConstructor = entityClass.getConstructor(World.class);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderScreen(final IGuiLexiconEntry gui, final int mx, final int my) {
        this.prepDummy();
        final int text_x = gui.getLeft() + 16;
        final int text_y = gui.getTop() + gui.getHeight() - 40;
        final int entity_scale = this.getEntityScale(this.size);
        final int entity_x = gui.getLeft() + gui.getWidth() / 2;
        final int entity_y = gui.getTop() + gui.getHeight() / 2 + MathHelper.func_76141_d(this.dummyEntity.field_70131_O * entity_scale / 2.0f);
        this.renderEntity(gui, this.dummyEntity, entity_x, entity_y, entity_scale, (float)(this.dummyEntity.field_70173_aa * 2));
        PageText.renderText(text_x, text_y, gui.getWidth() - 30, gui.getHeight(), this.getUnlocalizedName());
    }
    
    @SideOnly(Side.CLIENT)
    public int getEntityScale(final int targetSize) {
        float entity_size = this.dummyEntity.field_70130_N;
        if (this.dummyEntity.field_70130_N < this.dummyEntity.field_70131_O) {
            entity_size = this.dummyEntity.field_70131_O;
        }
        return MathHelper.func_76141_d(this.size / entity_size);
    }
    
    @Override
    public void updateScreen() {
        this.prepDummy();
        final Entity dummyEntity = this.dummyEntity;
        ++dummyEntity.field_70173_aa;
    }
    
    @SideOnly(Side.CLIENT)
    public void renderEntity(final IGuiLexiconEntry gui, final Entity entity, final int x, final int y, final int scale, final float rotation) {
        this.dummyEntity.field_70170_p = (World)Minecraft.func_71410_x().field_71441_e;
        GlStateManager.func_179142_g();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, 50.0f);
        GlStateManager.func_179152_a((float)(-scale), (float)scale, (float)scale);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(rotation, 0.0f, 1.0f, 0.0f);
        RenderHelper.func_74519_b();
        Minecraft.func_71410_x().func_175598_ae().field_78735_i = 180.0f;
        Minecraft.func_71410_x().func_175598_ae().func_188391_a(entity, 0.0, 0.0, 0.0, 0.0f, 1.0f, false);
        GlStateManager.func_179121_F();
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
        GlStateManager.func_179090_x();
        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
        if (this.relativeMouseX >= x - this.dummyEntity.field_70130_N * scale / 2.0f - 10.0f && this.relativeMouseY >= y - this.dummyEntity.field_70131_O * scale - 20.0f && this.relativeMouseX <= x + this.dummyEntity.field_70130_N * scale / 2.0f + 10.0f && this.relativeMouseY <= y + 20) {
            this.tooltipEntity = true;
        }
    }
    
    public void prepDummy() {
        if (this.dummyEntity != null) {
            if (!this.dummyEntity.field_70128_L) {
                return;
            }
        }
        try {
            this.dummyEntity = (Entity)this.entityConstructor.newInstance(Minecraft.func_71410_x().field_71441_e);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
