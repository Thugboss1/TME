// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon.button;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.gui.GuiButton;

public class GuiButtonLexicon extends GuiButton
{
    public GuiButtonLexicon(final int id, final int x, final int y, final int width, final int height, final String text) {
        super(id, x, y, width, height, text);
    }
    
    public void func_146113_a(final SoundHandler handler) {
        handler.func_147682_a((ISound)PositionedSoundRecord.func_184371_a(ModSounds.lexiconPage, 1.0f));
    }
}
