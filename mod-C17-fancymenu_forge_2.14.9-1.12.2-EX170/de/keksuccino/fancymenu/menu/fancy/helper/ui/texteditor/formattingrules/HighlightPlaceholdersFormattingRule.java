// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.formattingrules;

import java.util.Iterator;
import java.util.ArrayList;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorScreen;
import java.util.HashMap;
import java.awt.Color;
import java.util.List;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorLine;
import java.util.Map;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.TextStyle;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;

public class HighlightPlaceholdersFormattingRule extends TextEditorFormattingRule
{
    protected TextStyle[] colorsByLevelOfNesting;
    protected Map<TextEditorLine, List<PlaceholderIndexPair>> placeholderIndexes;
    
    public HighlightPlaceholdersFormattingRule() {
        this.colorsByLevelOfNesting = new TextStyle[] { new TextStyle().setColorRGB(new Color(235, 127, 127).getRGB()), new TextStyle().setColorRGB(new Color(235, 201, 127).getRGB()), new TextStyle().setColorRGB(new Color(190, 235, 127).getRGB()), new TextStyle().setColorRGB(new Color(127, 235, 230).getRGB()), new TextStyle().setColorRGB(new Color(127, 158, 235).getRGB()), new TextStyle().setColorRGB(new Color(150, 127, 235).getRGB()), new TextStyle().setColorRGB(new Color(212, 127, 235).getRGB()), new TextStyle().setColorRGB(new Color(245, 54, 54).getRGB()), new TextStyle().setColorRGB(new Color(245, 146, 54).getRGB()), new TextStyle().setColorRGB(new Color(245, 229, 54).getRGB()), new TextStyle().setColorRGB(new Color(105, 245, 54).getRGB()), new TextStyle().setColorRGB(new Color(54, 137, 245).getRGB()) };
        this.placeholderIndexes = new HashMap<TextEditorLine, List<PlaceholderIndexPair>>();
    }
    
    @Override
    public void resetRule(final TextEditorScreen editor) {
        this.placeholderIndexes.clear();
    }
    
    @Override
    public TextStyle getStyle(final char atCharacterInLine, final int atCharacterIndexInLine, final int cursorPosInLine, final TextEditorLine inLine, final int atCharacterIndexTotal, final TextEditorScreen editor) {
        final String s = String.valueOf(atCharacterInLine);
        if (s.equals("{") && inLine.getValue().substring(atCharacterIndexInLine).startsWith("{\"placeholder\":\"")) {
            final int endIndex = findPlaceholderEndIndex(inLine.getValue(), atCharacterIndexInLine);
            if (endIndex > -1) {
                if (!this.placeholderIndexes.containsKey(inLine)) {
                    this.placeholderIndexes.put(inLine, new ArrayList<PlaceholderIndexPair>());
                }
                this.placeholderIndexes.get(inLine).add(new PlaceholderIndexPair(atCharacterIndexInLine, endIndex));
            }
        }
        int depth = this.getDepth(atCharacterIndexInLine, inLine);
        if (depth > -1) {
            if (depth > this.colorsByLevelOfNesting.length - 1) {
                depth = this.colorsByLevelOfNesting.length - 1;
            }
            return this.colorsByLevelOfNesting[depth];
        }
        return null;
    }
    
    private int getDepth(final int charIndex, final TextEditorLine line) {
        if (this.placeholderIndexes.containsKey(line)) {
            int depth = -1;
            for (final PlaceholderIndexPair p : this.placeholderIndexes.get(line)) {
                if (charIndex >= p.start && charIndex <= p.end) {
                    ++depth;
                }
            }
            return depth;
        }
        return -1;
    }
    
    private static int findPlaceholderEndIndex(final String in, final int startIndex) {
        if (in.substring(startIndex).startsWith("{") && (startIndex == 0 || !in.substring(startIndex - 1).startsWith("\\"))) {
            int currentIndex = startIndex + 1;
            int depth = 0;
            for (final char c : in.substring(startIndex + 1).toCharArray()) {
                if (String.valueOf(c).equals("{") && !in.substring(currentIndex - 1).startsWith("\\")) {
                    ++depth;
                }
                else if (String.valueOf(c).equals("}") && !in.substring(currentIndex - 1).startsWith("\\")) {
                    if (depth <= 0) {
                        return currentIndex;
                    }
                    --depth;
                }
                ++currentIndex;
            }
        }
        return -1;
    }
    
    public static class PlaceholderIndexPair
    {
        int start;
        int end;
        
        public PlaceholderIndexPair(final int start, final int end) {
            this.start = start;
            this.end = end;
        }
    }
}
