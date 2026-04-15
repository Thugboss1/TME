// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.input;

import javax.annotation.Nonnull;
import java.util.ArrayList;
import java.util.List;

public class CharacterFilter
{
    private List<Character> allowed;
    private List<Character> forbidden;
    
    public CharacterFilter() {
        this.allowed = new ArrayList<Character>();
        this.forbidden = new ArrayList<Character>();
    }
    
    public boolean isAllowed(final char c) {
        if (!this.allowed.isEmpty()) {
            return this.allowed.contains(c);
        }
        return !this.forbidden.contains(c);
    }
    
    public boolean isAllowed(@Nonnull final String charString) {
        return charString == null || charString.length() < 1 || this.isAllowed(charString.charAt(0));
    }
    
    public String filterForAllowedChars(final String text) {
        String s = "";
        if (text == null) {
            return s;
        }
        for (int i = 0; i < text.length(); ++i) {
            if (this.isAllowed(text.charAt(i))) {
                s += text.charAt(i);
            }
        }
        return s;
    }
    
    public void addAllowedCharacters(final char... chars) {
        for (final char c : chars) {
            if (!this.allowed.contains(c)) {
                this.allowed.add(c);
            }
        }
    }
    
    public void addAllowedCharacters(@Nonnull final String... chars) {
        for (final String s : chars) {
            if (s != null) {
                if (s.length() >= 1) {
                    if (!this.allowed.contains(s.charAt(0))) {
                        this.allowed.add(s.charAt(0));
                    }
                }
            }
        }
    }
    
    public void addForbiddenCharacters(final char... chars) {
        for (final char c : chars) {
            if (!this.forbidden.contains(c)) {
                this.forbidden.add(c);
            }
        }
    }
    
    public void addForbiddenCharacters(@Nonnull final String... chars) {
        for (final String s : chars) {
            if (s != null) {
                if (s.length() >= 1) {
                    if (!this.forbidden.contains(s.charAt(0))) {
                        this.forbidden.add(s.charAt(0));
                    }
                }
            }
        }
    }
    
    public static CharacterFilter getDoubleCharacterFiler() {
        final CharacterFilter f = new CharacterFilter();
        f.addAllowedCharacters("0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ".", "-", "+");
        return f;
    }
    
    public static CharacterFilter getIntegerCharacterFiler() {
        final CharacterFilter f = new CharacterFilter();
        f.addAllowedCharacters("0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "-", "+");
        return f;
    }
    
    public static CharacterFilter getBasicFilenameCharacterFilter() {
        final CharacterFilter f = new CharacterFilter();
        f.addAllowedCharacters("a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ".", "_", "-");
        return f;
    }
    
    public static CharacterFilter getFilenameFilterWithUppercaseSupport() {
        final CharacterFilter f = getBasicFilenameCharacterFilter();
        f.addAllowedCharacters("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z");
        return f;
    }
    
    public static CharacterFilter getUrlCharacterFilter() {
        final CharacterFilter f = new CharacterFilter();
        f.addAllowedCharacters("0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", ".", "-", "_", "~", "+", "#", ",", "%", "&", "=", "*", ";", ":", "@", "?", "/", "\\");
        return f;
    }
}
