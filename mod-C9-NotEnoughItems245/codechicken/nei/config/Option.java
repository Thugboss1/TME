// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import java.util.List;
import java.util.Iterator;
import codechicken.lib.config.ConfigTag;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.Minecraft;

public abstract class Option
{
    public GuiOptionList.OptionScrollSlot slot;
    public String namespace;
    public final String name;
    public OptionList parent;
    
    public static void playClickSound() {
        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
    }
    
    public Option(final String name) {
        this.namespace = null;
        this.name = name;
    }
    
    public String fullName() {
        return this.namespaced(this.name);
    }
    
    public String configName() {
        return this.fullName().substring(this.configBase().fullName().length() + 1);
    }
    
    public String namespaced(final String name) {
        return (this.namespace == null) ? name : (this.namespace + "." + name);
    }
    
    public String translateN(final String s, final Object... args) {
        return I18n.func_74837_a(this.namespaced(s), args);
    }
    
    public int getHeight() {
        return 20;
    }
    
    private <T> T assertParentOverride(final T elem) {
        if (elem == null) {
            throw new IllegalStateException("Option " + this.fullName() + " does not have a defined parent list. Use OptionList.setOptionList to insert a parent");
        }
        return elem;
    }
    
    public ConfigSet globalConfigSet() {
        return this.assertParentOverride(this.parent.globalConfigSet());
    }
    
    public ConfigSet worldConfigSet() {
        return this.assertParentOverride(this.parent.worldConfigSet());
    }
    
    public OptionList configBase() {
        return this.assertParentOverride(this.parent.configBase());
    }
    
    public boolean worldSpecific() {
        return this.worldSpecific(this.configName());
    }
    
    public boolean worldSpecific(final String s) {
        final ConfigTag tag = this.worldConfigSet().config.getTag(s, false);
        return tag != null && tag.value != null;
    }
    
    public ConfigSet configSet() {
        return this.worldConfig() ? this.worldConfigSet() : this.globalConfigSet();
    }
    
    public ConfigTag renderTag() {
        return this.renderTag(this.configName());
    }
    
    public ConfigTag renderTag(final String s) {
        return ((this.worldConfig() && this.worldSpecific(s)) ? this.worldConfigSet() : this.globalConfigSet()).config.getTag(s);
    }
    
    public ConfigTag getTag() {
        return this.getTag(this.configName());
    }
    
    public ConfigTag getTag(final String s) {
        return this.configSet().config.getTag(s);
    }
    
    public ConfigTag activeTag() {
        return this.activeTag(this.configName());
    }
    
    public ConfigTag activeTag(final String s) {
        return (this.worldSpecific() ? this.worldConfigSet() : this.globalConfigSet()).config.getTag(s);
    }
    
    public boolean worldConfig() {
        return this.slot.getGui().worldConfig();
    }
    
    public boolean defaulting() {
        return this.defaulting(this.configName());
    }
    
    public boolean defaulting(final String s) {
        return this.worldConfig() && !this.worldSpecific(s);
    }
    
    public void useGlobals() {
        this.useGlobal(this.configName());
    }
    
    public void useGlobal(final String s) {
        if (this.worldConfig()) {
            this.worldConfigSet().config.removeTag(s);
        }
    }
    
    public void copyGlobals() {
        this.copyGlobal(this.configName(), true);
    }
    
    public void copyGlobal(final String s) {
        this.copyGlobal(s, false);
    }
    
    public void copyGlobal(final String s, final boolean recursive) {
        if (!this.worldConfig()) {
            return;
        }
        final ConfigTag tag = this.globalConfigSet().config.getTag(s);
        this.worldConfigSet().config.getTag(s).setValue(tag.getValue());
        if (recursive) {
            for (final String s2 : tag.childTagMap().keySet()) {
                this.copyGlobal(s + "." + s2);
            }
        }
    }
    
    public void onAdded(final GuiOptionList.OptionScrollSlot slot) {
        this.slot = slot;
    }
    
    public void onAdded(final OptionList list) {
        this.parent = list;
    }
    
    public void onMouseClicked(final int mx, final int my, final int button) {
    }
    
    public void mouseClicked(final int mx, final int my, final int button) {
    }
    
    public void update() {
    }
    
    public void draw(final int mx, final int my, final float frame) {
    }
    
    public void keyTyped(final char c, final int keycode) {
    }
    
    public List<String> handleTooltip(final int mx, final int my, final List<String> currenttip) {
        return currenttip;
    }
    
    public boolean showWorldSelector() {
        return true;
    }
    
    public boolean hasWorldOverride() {
        return this.worldSpecific();
    }
}
