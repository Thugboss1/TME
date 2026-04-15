// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration.jei.base;

import mezz.jei.api.IModRegistry;
import io.github.phantamanta44.threng.integration.jei.ThrEngJei;
import net.minecraft.client.resources.I18n;
import javax.annotation.Nullable;
import mezz.jei.api.gui.IDrawable;
import io.github.phantamanta44.libnine.util.render.TextureRegion;
import crafttweaker.annotations.ModOnly;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeWrapper;
import io.github.phantamanta44.libnine.recipe.IRcp;

@ModOnly("jei")
public abstract class ThrEngJeiCategory<R extends IRcp<?, ?, ?>, W extends IRecipeWrapper> implements IRecipeCategory<W>
{
    private final Class<R> type;
    private final String catId;
    private final String titleKey;
    private final TextureRegion bg;
    @Nullable
    private IDrawable bgDrawable;
    
    public ThrEngJeiCategory(final Class<R> type, final String catId, final String titleKey, final TextureRegion bg) {
        this.bgDrawable = null;
        this.type = type;
        this.catId = catId;
        this.titleKey = titleKey;
        this.bg = bg;
    }
    
    public String getUid() {
        return this.catId;
    }
    
    public String getTitle() {
        return I18n.func_135052_a(this.titleKey, new Object[0]);
    }
    
    public String getModName() {
        return "Lazy AE2";
    }
    
    public IDrawable getBackground() {
        if (this.bgDrawable == null) {
            this.bgDrawable = ThrEngJei.wrapDrawable(this.bg);
        }
        return this.bgDrawable;
    }
    
    public abstract W wrap(final R p0);
    
    public void registerHandler(final IModRegistry registry) {
        registry.handleRecipes((Class)this.type, this::wrap, this.catId);
    }
}
