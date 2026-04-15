// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.formattingrules;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.formattingrules.brackets.HighlightSquareBracketsFormattingRule;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.formattingrules.brackets.HighlightRoundBracketsFormattingRule;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.formattingrules.brackets.HighlightCurlyBracketsFormattingRule;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.formattingrules.brackets.HighlightAngleBracketsFormattingRule;
import org.apache.logging.log4j.LogManager;
import java.util.Iterator;
import java.util.ArrayList;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;
import java.util.List;
import org.apache.logging.log4j.Logger;

public class TextEditorFormattingRules
{
    private static final Logger LOGGER;
    private static final List<Class<? extends TextEditorFormattingRule>> RULE_CLASSES;
    
    public static void addRuleAtTop(final Class<? extends TextEditorFormattingRule> rule) {
        if (!TextEditorFormattingRules.RULE_CLASSES.contains(rule)) {
            TextEditorFormattingRules.RULE_CLASSES.add(0, rule);
        }
    }
    
    public static void addRuleAtBottom(final Class<? extends TextEditorFormattingRule> rule) {
        if (!TextEditorFormattingRules.RULE_CLASSES.contains(rule)) {
            TextEditorFormattingRules.RULE_CLASSES.add(rule);
        }
    }
    
    public static List<TextEditorFormattingRule> getRules() {
        final List<TextEditorFormattingRule> r = new ArrayList<TextEditorFormattingRule>();
        for (final Class<? extends TextEditorFormattingRule> rule : TextEditorFormattingRules.RULE_CLASSES) {
            try {
                r.add((TextEditorFormattingRule)rule.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]));
            }
            catch (final Exception e) {
                TextEditorFormattingRules.LOGGER.error("[FANCYMENU] Unable to construct new instance of rule (" + ((rule != null) ? rule.getName() : "NULL") + ")!");
                TextEditorFormattingRules.LOGGER.error("[FANCYMENU] Rules need an empty public constructor!");
                e.printStackTrace();
            }
        }
        return r;
    }
    
    static {
        LOGGER = LogManager.getLogger();
        RULE_CLASSES = new ArrayList<Class<? extends TextEditorFormattingRule>>();
        addRuleAtTop(HighlightPlaceholdersFormattingRule.class);
        addRuleAtBottom(HighlightAngleBracketsFormattingRule.class);
        addRuleAtBottom(HighlightCurlyBracketsFormattingRule.class);
        addRuleAtBottom(HighlightRoundBracketsFormattingRule.class);
        addRuleAtBottom(HighlightSquareBracketsFormattingRule.class);
    }
}
