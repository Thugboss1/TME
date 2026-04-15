// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import java.util.Iterator;
import forestry.core.utils.Translator;
import java.util.EnumSet;
import com.google.common.collect.ArrayListMultimap;
import java.util.List;
import javax.annotation.Nullable;
import java.util.Random;
import com.google.common.collect.ListMultimap;

public class EscritoireTextSource
{
    private static final ListMultimap<Notes, String> researchNotes;
    private static final Random random;
    @Nullable
    private String researchNote;
    @Nullable
    private Notes lastNoteLevel;
    
    public String getText(final EscritoireGame escritoireGame) {
        final Notes noteLevel = getNoteLevel(escritoireGame);
        if (this.lastNoteLevel != noteLevel || this.researchNote == null) {
            this.researchNote = getRandomNote(noteLevel);
            this.lastNoteLevel = noteLevel;
        }
        return this.researchNote;
    }
    
    private static String getRandomNote(final Notes level) {
        final List<String> candidates = EscritoireTextSource.researchNotes.get((Object)level);
        final int index = EscritoireTextSource.random.nextInt(candidates.size());
        return candidates.get(index);
    }
    
    public static Notes getNoteLevel(final EscritoireGame game) {
        final EscritoireGame.Status status = game.getStatus();
        switch (status) {
            case PLAYING: {
                final int bounty = game.getBountyLevel();
                if (bounty >= 16) {
                    return Notes.level1;
                }
                if (bounty > 8) {
                    return Notes.level2;
                }
                if (bounty > 4) {
                    return Notes.level3;
                }
                return Notes.level4;
            }
            case FAILURE: {
                return Notes.failure;
            }
            case SUCCESS: {
                return Notes.success;
            }
            case EMPTY: {
                return Notes.empty;
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        random = new Random();
        researchNotes = (ListMultimap)ArrayListMultimap.create();
        final EnumSet<Notes> multipleTranslationNoteLevels = EnumSet.of(Notes.level1, Notes.level2, Notes.level3, Notes.level4, Notes.success, Notes.failure);
        for (final Notes notesLevel : multipleTranslationNoteLevels) {
            for (int i = 1; i <= 10; ++i) {
                final String key = "for.gui.escritoire.notes." + notesLevel + '.' + i;
                final String note = Translator.translateToLocal(key);
                if (key.equals(note)) {
                    break;
                }
                EscritoireTextSource.researchNotes.put((Object)notesLevel, (Object)note);
            }
        }
        EscritoireTextSource.researchNotes.put((Object)Notes.empty, (Object)Translator.translateToLocal("for.gui.escritoire.instructions"));
    }
    
    private enum Notes
    {
        level1, 
        level2, 
        level3, 
        level4, 
        success, 
        failure, 
        empty;
    }
}
