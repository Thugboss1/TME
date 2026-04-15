// 
// Decompiled by Procyon v0.6.0
// 

package com.github.mrnerdy42.keywizard.util;

import com.github.mrnerdy42.keywizard.gui.GuiKeyboard;
import com.github.mrnerdy42.keywizard.gui.GuiKeyWizard;

public class KeyboardFactory
{
    public static GuiKeyboard makeKeyboard(final KeyboardLayout layout, final GuiKeyWizard parent, final double x, final double y, final double width, final double height) {
        switch (layout) {
            case QWERTY: {
                return makeQwertyKeyboard(parent, x, y, width, height);
            }
            case NUMPAD: {
                return makeNumpad(parent, x, y, width, height);
            }
            case AUXILIARY: {
                return makeAuxiliary(parent, x, y, width, height);
            }
            default: {
                return null;
            }
        }
    }
    
    private static GuiKeyboard makeQwertyKeyboard(final GuiKeyWizard parent, final double x, final double y, final double width, final double height) {
        final GuiKeyboard kb = new GuiKeyboard(parent, x, y);
        double currentX = 0.0;
        double currentY = 0.0;
        final double keySpacing = 5.0;
        double keyWidth = width / 12.0 - keySpacing;
        final double keyHeight = height / 15.0;
        currentX = addHorizontalRow(kb, 59, 68, 0.0, currentY, keyWidth, keyHeight, keySpacing);
        kb.addKey(currentX, currentY, keyWidth, keyHeight, 87);
        currentX += keyWidth + keySpacing;
        kb.addKey(currentX, currentY, keyWidth, keyHeight, 88);
        currentY += keyHeight + keySpacing;
        keyWidth = width / 15.0 - keySpacing;
        kb.addKey(0.0, currentY, keyWidth, keyHeight, 41);
        currentX = keyWidth + keySpacing;
        currentX = addHorizontalRow(kb, 2, 13, currentX, currentY, keyWidth, keyHeight, keySpacing);
        kb.addKey(currentX, currentY, keyWidth * 2.0 + 5.0, keyHeight, 14);
        currentY += keyHeight + keySpacing;
        kb.addKey(0.0, currentY, keyWidth * 2.0 + keySpacing, keyHeight, 15);
        currentX = keyWidth * 2.0 + keySpacing * 2.0;
        currentX = addHorizontalRow(kb, 16, 27, currentX, currentY, keyWidth, keyHeight, keySpacing);
        kb.addKey(currentX, currentY, keyWidth, keyHeight, 43);
        currentY += keyHeight + keySpacing;
        kb.addKey(0.0, currentY, keyWidth * 2.0 + keySpacing, keyHeight, 58);
        currentX = keyWidth * 2.0 + keySpacing * 2.0;
        currentX = addHorizontalRow(kb, 30, 40, currentX, currentY, keyWidth, keyHeight, keySpacing);
        kb.addKey(currentX, currentY, keyWidth * 2.0 + keySpacing, keyHeight, 28);
        currentY += keyHeight + keySpacing;
        kb.addKey(0.0, currentY, keyWidth * 2.0 + keySpacing, keyHeight, 42);
        currentX = keyWidth * 2.0 + keySpacing * 2.0;
        currentX = addHorizontalRow(kb, 44, 53, currentX, currentY, keyWidth, keyHeight, keySpacing);
        kb.addKey(currentX, currentY, keyWidth * 3.0 + keySpacing * 2.0, keyHeight, 54);
        currentY += keyHeight + keySpacing;
        keyWidth = width / 7.0 - keySpacing;
        currentX = addHorizontalRow(kb, new int[] { 29, 219, 56, 57, 184, 220, 157 }, 0.0, currentY, keyWidth, keyHeight, keySpacing);
        return kb;
    }
    
    private static GuiKeyboard makeNumpad(final GuiKeyWizard parent, final double x, final double y, final double width, final double height) {
        final GuiKeyboard kb = new GuiKeyboard(parent, x, y);
        double currentX = 0.0;
        double currentY = 0.0;
        final double keySpacing = 5.0;
        final double keyWidth = width / 4.0 - keySpacing;
        final double keyHeight = height / 14.0;
        currentX = addHorizontalRow(kb, new int[] { 181, 55, 74 }, 0.0, currentY, keyWidth, keyHeight, keySpacing);
        kb.addKey(currentX, currentY, keyWidth / 3.0, keyHeight * 2.0 + keySpacing, 78);
        currentX = 0.0;
        currentY += keyHeight + keySpacing;
        addHorizontalRow(kb, 71, 73, currentX, currentY, keyWidth, keyHeight, keySpacing);
        currentY += keyHeight + keySpacing;
        currentX = addHorizontalRow(kb, 75, 77, currentX, currentY, keyWidth, keyHeight, keySpacing);
        kb.addKey(currentX, currentY, keyWidth / 3.0, keyHeight * 3.0 + keySpacing * 2.0, 156);
        currentX = 0.0;
        currentY += keyHeight + keySpacing;
        addHorizontalRow(kb, 79, 81, currentX, currentY, keyWidth, keyHeight, keySpacing);
        currentY += keyHeight + keySpacing;
        kb.addKey(0.0, currentY, keyWidth * 2.0 + keySpacing, keyHeight, 82);
        currentX += keyWidth * 2.0 + keySpacing * 2.0;
        kb.addKey(currentX, currentY, keyWidth, keyHeight, 83);
        return kb;
    }
    
    private static GuiKeyboard makeAuxiliary(final GuiKeyWizard parent, final double x, final double y, final double width, final double height) {
        final GuiKeyboard kb = new GuiKeyboard(parent, x, y);
        double currentX = 0.0;
        double currentY = 0.0;
        final double keySpacing = 5.0;
        final double keyWidth = width / 5.0 - keySpacing;
        final double keyHeight = height / 14.0;
        currentX = addHorizontalRow(kb, new int[] { 183, 70, 197, 100, 101 }, currentX, currentY, keyWidth, keyHeight, keySpacing);
        currentX = 0.0;
        currentY += keyHeight + keySpacing;
        currentX = addHorizontalRow(kb, new int[] { 210, 199, 201, 102, 103 }, currentX, currentY, keyWidth, keyHeight, keySpacing);
        currentX = 0.0;
        currentY += keyHeight + keySpacing;
        currentX = addHorizontalRow(kb, new int[] { 211, 207, 209, 104, 105 }, currentX, currentY, keyWidth, keyHeight, keySpacing);
        currentX = 0.0;
        currentY += keyHeight + keySpacing;
        currentX = addHorizontalRow(kb, new int[] { 203, 205, 200, 208, 113 }, currentX, currentY, keyWidth, keyHeight, keySpacing);
        return kb;
    }
    
    private static double addHorizontalRow(final GuiKeyboard kb, final int startCode, final int endCode, final double startX, final double y, final double width, final double height, final double spacing) {
        double currentX = startX;
        for (int i = startCode; i <= endCode; ++i) {
            kb.addKey(currentX, y, width, height, i);
            currentX += width + spacing;
        }
        return startX + (width * (endCode - startCode + 1) + spacing * (endCode - startCode + 1));
    }
    
    private static double addHorizontalRow(final GuiKeyboard kb, final int[] keys, final double startX, final double y, final double width, final double height, final double spacing) {
        double currentX = startX;
        for (final int k : keys) {
            kb.addKey(currentX, y, width, height, k);
            currentX += width + spacing;
        }
        return startX + (width * keys.length + spacing * keys.length);
    }
}
