// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.TextureManagerForestry;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Iterator;
import forestry.api.genetics.IFilterData;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.AlleleManager;
import java.util.HashSet;
import java.util.Locale;
import forestry.api.genetics.IFilterRule;
import java.util.Set;
import forestry.api.genetics.IFilterRuleType;

public enum DefaultFilterRuleType implements IFilterRuleType
{
    CLOSED(false) {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return false;
        }
    }, 
    ANYTHING(false) {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return true;
        }
    }, 
    ITEM(false) {
        @Override
        public boolean isValid(final ItemStack itemStack, final IFilterData data) {
            return !data.isPresent();
        }
    }, 
    PURE_BREED, 
    NOCTURNAL, 
    PURE_NOCTURNAL, 
    FLYER, 
    PURE_FLYER, 
    CAVE, 
    PURE_CAVE;
    
    private final String uid;
    private final Set<IFilterRule> logic;
    private final boolean isContainer;
    
    private DefaultFilterRuleType() {
        this(true);
    }
    
    private DefaultFilterRuleType(final boolean isContainer) {
        this.uid = "forestry.default." + this.name().toLowerCase(Locale.ENGLISH);
        this.logic = new HashSet<IFilterRule>();
        this.isContainer = isContainer;
    }
    
    public static void init() {
        for (final DefaultFilterRuleType rule : values()) {
            AlleleManager.filterRegistry.registerFilter(rule);
        }
    }
    
    @Override
    public boolean isValid(final ItemStack itemStack, final IFilterData data) {
        for (final IFilterRule logic : this.logic) {
            if (logic.isValid(itemStack, data)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void addLogic(final IFilterRule logic) {
        if (logic == this) {
            throw new IllegalArgumentException();
        }
        this.logic.add(logic);
    }
    
    @Override
    public boolean isContainer() {
        return this.isContainer;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getSprite() {
        return TextureManagerForestry.getInstance().getDefault("analyzer/" + this.name().toLowerCase(Locale.ENGLISH));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ResourceLocation getTextureMap() {
        return TextureManagerForestry.LOCATION_FORESTRY_TEXTURE;
    }
    
    @Override
    public String getUID() {
        return this.uid;
    }
}
