// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.formattingrules.brackets;

import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.TextStyle;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorLine;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;

public abstract class HighlightBracketsFormattingRuleBase extends TextEditorFormattingRule
{
    protected TextEditorLine openBracketLine;
    protected int openBracketInLineIndex;
    protected TextEditorLine closeBracketLine;
    protected int closeBracketInLineIndex;
    
    public HighlightBracketsFormattingRuleBase() {
        this.openBracketLine = null;
        this.openBracketInLineIndex = -1;
        this.closeBracketLine = null;
        this.closeBracketInLineIndex = -1;
    }
    
    protected abstract String getOpenBracketChar();
    
    protected abstract String getCloseBracketChar();
    
    protected abstract TextStyle getHighlightStyle();
    
    @Override
    public void resetRule(final TextEditorScreen editor) {
        this.openBracketLine = null;
        this.openBracketInLineIndex = -1;
        this.closeBracketLine = null;
        this.closeBracketInLineIndex = -1;
        final TextEditorLine focusedLine = editor.getFocusedLine();
        if (focusedLine != null && focusedLine.getValue().length() > 0) {
            final String textBeforeCursor = focusedLine.getValue().substring(0, focusedLine.func_146198_h());
            final String textAfterCursor = focusedLine.getValue().substring(focusedLine.func_146198_h());
            final int focusedLineIndex = editor.getFocusedLineIndex();
            if (textAfterCursor.startsWith(this.getOpenBracketChar())) {
                this.openBracketLine = focusedLine;
                this.openBracketInLineIndex = textBeforeCursor.length();
                final List<TextEditorLine> lines = new ArrayList<TextEditorLine>();
                if (focusedLineIndex == editor.getLineCount() - 1) {
                    lines.add(focusedLine);
                }
                else {
                    lines.addAll(editor.textFieldLines.subList(focusedLineIndex, editor.getLineCount()));
                }
                int depth = 1;
                for (final TextEditorLine line : lines) {
                    if (line.getValue().contains(this.getOpenBracketChar()) || line.getValue().contains(this.getCloseBracketChar())) {
                        int inLineIndex = 0;
                        String lineValue = line.getValue();
                        if (line == focusedLine) {
                            lineValue = textAfterCursor.substring(1);
                            inLineIndex = textBeforeCursor.length() + 1;
                        }
                        for (final char c : lineValue.toCharArray()) {
                            final String s = String.valueOf(c);
                            if (s.equals(this.getOpenBracketChar())) {
                                ++depth;
                            }
                            if (s.equals(this.getCloseBracketChar()) && --depth == 0) {
                                this.closeBracketLine = line;
                                this.closeBracketInLineIndex = inLineIndex;
                                return;
                            }
                            ++inLineIndex;
                        }
                    }
                }
            }
            if (textBeforeCursor.endsWith(this.getCloseBracketChar())) {
                this.closeBracketLine = focusedLine;
                this.closeBracketInLineIndex = textBeforeCursor.length() - 1;
                final List<TextEditorLine> lines = new ArrayList<TextEditorLine>();
                if (focusedLineIndex == 0) {
                    lines.add(focusedLine);
                }
                else {
                    lines.addAll(editor.textFieldLines.subList(0, focusedLineIndex + 1));
                }
                Collections.reverse(lines);
                int depth = 1;
                for (final TextEditorLine line : lines) {
                    if (line.getValue().contains(this.getOpenBracketChar()) || line.getValue().contains(this.getCloseBracketChar())) {
                        int inLineIndex = line.getValue().length() - 1;
                        String lineValue = new StringBuilder(line.getValue()).reverse().toString();
                        if (line == focusedLine) {
                            lineValue = new StringBuilder(textBeforeCursor).reverse().toString().substring(1);
                            inLineIndex = lineValue.length() - 1;
                        }
                        for (final char c : lineValue.toCharArray()) {
                            final String s = String.valueOf(c);
                            if (s.equals(this.getCloseBracketChar())) {
                                ++depth;
                            }
                            if (s.equals(this.getOpenBracketChar()) && --depth == 0) {
                                this.openBracketLine = line;
                                this.openBracketInLineIndex = inLineIndex;
                                return;
                            }
                            --inLineIndex;
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public TextStyle getStyle(final char atCharacterInLine, final int atCharacterIndexInLine, final int cursorPosInLine, final TextEditorLine inLine, final int atCharacterIndexTotal, final TextEditorScreen editor) {
        if (this.openBracketLine != null && this.closeBracketLine != null) {
            final String s = String.valueOf(atCharacterInLine);
            if (s.equals(this.getOpenBracketChar()) && inLine == this.openBracketLine && atCharacterIndexInLine == this.openBracketInLineIndex) {
                return this.getHighlightStyle();
            }
            if (s.equals(this.getCloseBracketChar()) && inLine == this.closeBracketLine && atCharacterIndexInLine == this.closeBracketInLineIndex) {
                return this.getHighlightStyle();
            }
        }
        return null;
    }
}
