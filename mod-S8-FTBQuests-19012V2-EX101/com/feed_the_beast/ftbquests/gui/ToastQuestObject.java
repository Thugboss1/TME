// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.audio.SoundHandler;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftbquests.quest.Chapter;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftbquests.quest.QuestObject;
import com.feed_the_beast.ftblib.lib.gui.misc.SimpleToast;

public class ToastQuestObject extends SimpleToast
{
    private final QuestObject object;
    
    public ToastQuestObject(final QuestObject q) {
        this.object = q;
    }
    
    public String getTitle() {
        return I18n.func_135052_a(this.object.getObjectType().getTranslationKey() + ".completed", new Object[0]);
    }
    
    public String getSubtitle() {
        return this.object.getTitle();
    }
    
    public boolean isImportant() {
        return this.object instanceof Chapter;
    }
    
    public Icon getIcon() {
        return this.object.getIcon();
    }
    
    public void playSound(final SoundHandler handler) {
        if (this.object instanceof Chapter) {
            handler.func_147682_a((ISound)PositionedSoundRecord.func_194007_a(SoundEvents.field_194228_if, 1.0f, 1.0f));
        }
    }
}
