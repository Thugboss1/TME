// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon;

import com.google.common.collect.ImmutableList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.api.internal.IGuiLexiconEntry;

public abstract class LexiconPage
{
    public String unlocalizedName;
    public boolean skipRegistry;
    
    public LexiconPage(final String unlocalizedName) {
        this.unlocalizedName = unlocalizedName;
    }
    
    @SideOnly(Side.CLIENT)
    public abstract void renderScreen(final IGuiLexiconEntry p0, final int p1, final int p2);
    
    @SideOnly(Side.CLIENT)
    public void updateScreen() {
    }
    
    @SideOnly(Side.CLIENT)
    public void updateScreen(final IGuiLexiconEntry gui) {
        this.updateScreen();
    }
    
    @SideOnly(Side.CLIENT)
    public void onOpened(final IGuiLexiconEntry gui) {
    }
    
    @SideOnly(Side.CLIENT)
    public void onClosed(final IGuiLexiconEntry gui) {
    }
    
    @SideOnly(Side.CLIENT)
    public void onActionPerformed(final IGuiLexiconEntry gui, final GuiButton button) {
    }
    
    @SideOnly(Side.CLIENT)
    public void onKeyPressed(final char c, final int key) {
    }
    
    public void onPageAdded(final LexiconEntry entry, final int index) {
    }
    
    public List<ItemStack> getDisplayedRecipes() {
        return (List<ItemStack>)ImmutableList.of();
    }
    
    public String getUnlocalizedName() {
        return this.unlocalizedName;
    }
    
    public LexiconPage setSkipRegistry() {
        this.skipRegistry = true;
        return this;
    }
}
