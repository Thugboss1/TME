// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button.buttonactions;

import de.keksuccino.konkrete.localization.Locals;
import java.util.Iterator;
import de.keksuccino.fancymenu.api.buttonaction.ButtonActionContainer;
import java.util.ArrayList;
import java.util.List;

public class LegacyButtonActions
{
    public static List<String> getLegacyIdentifiers() {
        final List<String> actionIdentifiers = new ArrayList<String>();
        actionIdentifiers.add("openlink");
        actionIdentifiers.add("sendmessage");
        actionIdentifiers.add("quitgame");
        actionIdentifiers.add("joinserver");
        actionIdentifiers.add("loadworld");
        actionIdentifiers.add("opencustomgui");
        actionIdentifiers.add("opengui");
        actionIdentifiers.add("openfile");
        actionIdentifiers.add("movefile");
        actionIdentifiers.add("copyfile");
        actionIdentifiers.add("deletefile");
        actionIdentifiers.add("renamefile");
        actionIdentifiers.add("downloadfile");
        actionIdentifiers.add("unpackzip");
        actionIdentifiers.add("reloadmenu");
        actionIdentifiers.add("runscript");
        actionIdentifiers.add("runcmd");
        actionIdentifiers.add("closegui");
        actionIdentifiers.add("copytoclipboard");
        actionIdentifiers.add("mimicbutton");
        actionIdentifiers.add("join_last_world");
        return actionIdentifiers;
    }
    
    protected static List<ButtonActionContainer> buildLegacyActionContainers() {
        final List<ButtonActionContainer> actions = new ArrayList<ButtonActionContainer>();
        final List<String> actionIdentifiers = getLegacyIdentifiers();
        for (final String s : actionIdentifiers) {
            final String actionDescKey = "helper.creator.custombutton.config.actiontype." + s + ".desc";
            final String valueDescKey = "helper.creator.custombutton.config.actiontype." + s + ".desc.value";
            final String valueExampleKey = "helper.creator.custombutton.config.actiontype." + s + ".desc.value.example";
            actions.add(buildContainer(s, actionDescKey, valueDescKey, valueExampleKey));
        }
        return actions;
    }
    
    private static ButtonActionContainer buildContainer(final String identifier, final String descLocalizationKey, final String valueDescLocalizationKey, final String valueExampleKey) {
        return new ButtonActionContainer(identifier) {
            @Override
            public String getAction() {
                return identifier;
            }
            
            @Override
            public boolean hasValue() {
                return !valueDescLocalizationKey.equals(Locals.localize(valueDescLocalizationKey, new String[0]));
            }
            
            @Override
            public void execute(final String value) {
            }
            
            @Override
            public String getActionDescription() {
                if (descLocalizationKey != null) {
                    return Locals.localize(descLocalizationKey, new String[0]);
                }
                return null;
            }
            
            @Override
            public String getValueDescription() {
                if (valueDescLocalizationKey != null) {
                    return Locals.localize(valueDescLocalizationKey, new String[0]);
                }
                return null;
            }
            
            @Override
            public String getValueExample() {
                return Locals.localize(valueExampleKey, new String[0]);
            }
        };
    }
}
