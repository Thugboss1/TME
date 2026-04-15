// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.gui.widgets;

import java.util.Iterator;
import forestry.core.gui.tooltips.ToolTip;
import forestry.api.genetics.AlleleManager;
import forestry.core.utils.SoundUtil;
import forestry.core.utils.Translator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.core.gui.GuiForestry;
import java.util.Collection;
import net.minecraft.client.renderer.texture.TextureManager;
import forestry.api.genetics.IFilterLogic;
import net.minecraft.client.Minecraft;
import forestry.core.gui.widgets.WidgetManager;
import forestry.sorting.gui.GuiGeneticFilter;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.ImmutableSet;
import forestry.api.genetics.IFilterRuleType;
import forestry.sorting.gui.ISelectableProvider;
import forestry.core.gui.widgets.Widget;

public class RuleWidget extends Widget implements ISelectableProvider<IFilterRuleType>
{
    private static final ImmutableSet<IFilterRuleType> ENTRIES;
    private final EnumFacing facing;
    private final GuiGeneticFilter gui;
    
    public RuleWidget(final WidgetManager manager, final int xPos, final int yPos, final EnumFacing facing, final GuiGeneticFilter gui) {
        super(manager, xPos, yPos);
        this.facing = facing;
        this.gui = gui;
    }
    
    @Override
    public void draw(final int startX, final int startY) {
        final int x = this.xPos + startX;
        final int y = this.yPos + startY;
        final IFilterLogic logic = this.gui.getLogic();
        final IFilterRuleType rule = logic.getRule(this.facing);
        this.draw(this.manager.gui, rule, x, y);
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        if (this.gui.selection.isSame(this)) {
            textureManager.func_110577_a(SelectionWidget.TEXTURE);
            this.gui.func_73729_b(x - 1, y - 1, 212, 0, 18, 18);
        }
    }
    
    @Override
    public Collection<IFilterRuleType> getEntries() {
        return (Collection<IFilterRuleType>)RuleWidget.ENTRIES;
    }
    
    @Override
    public void draw(final GuiForestry gui, final IFilterRuleType selectable, final int x, final int y) {
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(selectable.getTextureMap());
        final TextureAtlasSprite sprite = selectable.getSprite();
        gui.func_175175_a(x, y, sprite, 16, 16);
    }
    
    @Override
    public String getName(final IFilterRuleType selectable) {
        return Translator.translateToLocal("for.gui.filter." + selectable.getUID());
    }
    
    @Override
    public void onSelect(final IFilterRuleType selectable) {
        final IFilterLogic logic = this.gui.getLogic();
        if (logic.setRule(this.facing, selectable)) {
            logic.sendToServer(this.facing, selectable);
        }
        if (this.gui.selection.isSame(this)) {
            this.gui.onModuleClick((ISelectableProvider<Object>)this);
        }
        SoundUtil.playButtonClick();
    }
    
    @Override
    public void handleMouseClick(final int mouseX, final int mouseY, final int mouseButton) {
        if (mouseButton == 1) {
            this.onSelect(AlleleManager.filterRegistry.getDefaultRule());
        }
        else {
            SoundUtil.playButtonClick();
            this.gui.onModuleClick((ISelectableProvider<Object>)this);
        }
    }
    
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        final IFilterLogic logic = this.gui.getLogic();
        final IFilterRuleType rule = logic.getRule(this.facing);
        final ToolTip tooltip = new ToolTip();
        tooltip.add(this.getName(rule));
        return tooltip;
    }
    
    private static ImmutableSet<IFilterRuleType> createEntries() {
        final ImmutableSet.Builder<IFilterRuleType> entries = (ImmutableSet.Builder<IFilterRuleType>)ImmutableSet.builder();
        for (final IFilterRuleType rule : AlleleManager.filterRegistry.getRules()) {
            entries.add((Object)rule);
        }
        return (ImmutableSet<IFilterRuleType>)entries.build();
    }
    
    static {
        ENTRIES = createEntries();
    }
}
